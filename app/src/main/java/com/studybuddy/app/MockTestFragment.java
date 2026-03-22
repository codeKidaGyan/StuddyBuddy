package com.studybuddy.app;

import android.content.Intent;
import android.os.Bundle;
import android.os.CountDownTimer;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.*;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.fragment.app.Fragment;

import org.json.JSONArray;
import org.json.JSONObject;

import java.io.InputStream;
import java.util.ArrayList;
import java.util.Collections;

public class MockTestFragment extends Fragment {

    TextView tvQuestion, tvTimer;
    RadioGroup radioGroup;
    RadioButton optionA, optionB, optionC, optionD;
    Button btnNext;

    Button btnDSA, btnDBMS, btnDMDW, btnIOT, btnSWE;

    ArrayList<Question> questionList = new ArrayList<>();

    int currentIndex = 0;
    int score = 0;

    CountDownTimer countDownTimer;
    long timePerQuestion = 30000;

    String selectedSubject = "dsa.json";

    public MockTestFragment(){}

    @Nullable
    @Override
    public View onCreateView(@NonNull LayoutInflater inflater,
                             ViewGroup container,
                             Bundle savedInstanceState) {

        View view = inflater.inflate(R.layout.fragment_mock_test, container, false);

        tvQuestion = view.findViewById(R.id.tvQuestion);
        tvTimer = view.findViewById(R.id.tvTimer);

        radioGroup = view.findViewById(R.id.radioGroup);

        optionA = view.findViewById(R.id.optionA);
        optionB = view.findViewById(R.id.optionB);
        optionC = view.findViewById(R.id.optionC);
        optionD = view.findViewById(R.id.optionD);

        btnNext = view.findViewById(R.id.btnNext);

        btnDSA = view.findViewById(R.id.btnDSA);
        btnDBMS = view.findViewById(R.id.btnDBMS);
        btnDMDW = view.findViewById(R.id.btnDMDW);
        btnIOT = view.findViewById(R.id.btnIOT);
        btnSWE = view.findViewById(R.id.btnSWE);

        // Hide question section initially
        tvQuestion.setVisibility(View.GONE);
        radioGroup.setVisibility(View.GONE);
        btnNext.setVisibility(View.GONE);
        tvTimer.setVisibility(View.GONE);

        btnNext.setOnClickListener(v -> checkAnswer());

        // Subject buttons
        btnDSA.setOnClickListener(v -> startTest("dsa.json"));
        btnDBMS.setOnClickListener(v -> startTest("dbms.json"));
        btnDMDW.setOnClickListener(v -> startTest("dmdw.json"));
        btnIOT.setOnClickListener(v -> startTest("iot.json"));
        btnSWE.setOnClickListener(v -> startTest("swe.json"));

        return view;
    }

    private void startTest(String subjectFile){

        selectedSubject = subjectFile;

        // Show question section
        tvQuestion.setVisibility(View.VISIBLE);
        radioGroup.setVisibility(View.VISIBLE);
        btnNext.setVisibility(View.VISIBLE);
        tvTimer.setVisibility(View.VISIBLE);

        // Hide subject buttons
        btnDSA.setVisibility(View.GONE);
        btnDBMS.setVisibility(View.GONE);
        btnDMDW.setVisibility(View.GONE);
        btnIOT.setVisibility(View.GONE);
        btnSWE.setVisibility(View.GONE);

        loadQuestions();
    }

    private void loadQuestions(){

        questionList.clear();

        try{

            InputStream is = requireContext().getAssets().open(selectedSubject);

            int size = is.available();
            byte[] buffer = new byte[size];

            is.read(buffer);
            is.close();

            String json = new String(buffer,"UTF-8");

            JSONArray jsonArray = new JSONArray(json);

            for(int i=0;i<jsonArray.length();i++){

                JSONObject obj = jsonArray.getJSONObject(i);

                Question q = new Question(
                        obj.getString("question"),
                        obj.getString("option1"),
                        obj.getString("option2"),
                        obj.getString("option3"),
                        obj.getString("option4"),
                        obj.getString("answer")
                );

                questionList.add(q);
            }

            Collections.shuffle(questionList);

            if(questionList.size()>20){
                questionList = new ArrayList<>(questionList.subList(0,20));
            }

            currentIndex = 0;
            score = 0;

            showQuestion();

        }catch(Exception e){

            Toast.makeText(getContext(),
                    "Error loading questions",
                    Toast.LENGTH_SHORT).show();

            e.printStackTrace();
        }
    }

    private void showQuestion(){

        if(questionList.isEmpty()) return;

        if(currentIndex == questionList.size() - 1){
            btnNext.setText("Submit");
        }else{
            btnNext.setText("Next");
        }

        Question q = questionList.get(currentIndex);

        tvQuestion.setText(q.getQuestion());

        optionA.setText(q.getOption1());
        optionB.setText(q.getOption2());
        optionC.setText(q.getOption3());
        optionD.setText(q.getOption4());

        radioGroup.clearCheck();

        startTimer();
    }

    private void startTimer(){

        if(countDownTimer!=null) countDownTimer.cancel();

        countDownTimer = new CountDownTimer(timePerQuestion,1000){

            @Override
            public void onTick(long millisUntilFinished){
                tvTimer.setText("Time: "+millisUntilFinished/1000);
            }

            @Override
            public void onFinish(){
                checkAnswer();
            }

        }.start();
    }

    private void checkAnswer(){

        if(countDownTimer!=null) countDownTimer.cancel();

        int selectedId = radioGroup.getCheckedRadioButtonId();

        if(selectedId!=-1){

            RadioButton selected = requireView().findViewById(selectedId);

            String selectedText = selected.getText().toString();

            if(selectedText.equals(questionList.get(currentIndex).getAnswer())){
                score++;
            }
        }

        // CHECK IF LAST QUESTION
        if(currentIndex == questionList.size() - 1){
            finishTest();
            return;
        }

        currentIndex++;
        showQuestion();
    }

    private void finishTest() {

        Intent intent = new Intent(requireContext(), ResultActivity.class);
        intent.putExtra("score", score);
        intent.putExtra("total", questionList.size());

        startActivity(intent);
        requireActivity().overridePendingTransition(0, 0);
    }


}
