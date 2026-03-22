package com.studybuddy.app;

import android.content.Intent;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.fragment.app.Fragment;

import com.google.android.material.card.MaterialCardView;

public class SubjectsFragment extends Fragment {

    MaterialCardView btnSE, btnDMDW, btnIOT, btnDBMS, btnDSA;

    public SubjectsFragment() {}

    @Nullable
    @Override
    public View onCreateView(@NonNull LayoutInflater inflater,
                             ViewGroup container,
                             Bundle savedInstanceState) {

        View view = inflater.inflate(R.layout.fragment_subjects, container, false);

        btnSE = view.findViewById(R.id.btnSE);
        btnDMDW = view.findViewById(R.id.btnDMDW);
        btnIOT = view.findViewById(R.id.btnIOT);
        btnDBMS = view.findViewById(R.id.btnDBMS);
        btnDSA = view.findViewById(R.id.btnDSA);

        btnSE.setOnClickListener(v ->
                openPDF("software_engineering/software_engg.pdf"));

        btnDMDW.setOnClickListener(v ->
                openPDF("data_mining/dmdw.pdf"));

        btnIOT.setOnClickListener(v ->
                openPDF("iot/iot.pdf"));

        btnDBMS.setOnClickListener(v ->
                openPDF("dbms/dbms1.pdf"));

        btnDSA.setOnClickListener(v ->
                openPDF("dsa/dsa.pdf"));

        return view;
    }

    private void openPDF(String filePath) {
        Intent intent = new Intent(getActivity(), PdfActivity.class);
        intent.putExtra("pdfFile", filePath);
        startActivity(intent);
    }
}