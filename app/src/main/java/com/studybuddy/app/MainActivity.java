package com.studybuddy.app;

import android.content.Intent;
import android.os.Bundle;
import android.view.Menu;
import android.view.MenuItem;
import android.widget.Toast;

import com.google.firebase.firestore.FirebaseFirestore;
import java.util.HashMap;
import java.util.Map;

import androidx.annotation.NonNull;
import androidx.appcompat.app.AppCompatActivity;
import androidx.fragment.app.Fragment;

import com.google.android.material.appbar.MaterialToolbar;
import com.google.android.material.bottomnavigation.BottomNavigationView;
import com.google.firebase.auth.FirebaseAuth;

public class MainActivity extends AppCompatActivity {

    BottomNavigationView bottomNavigationView;
    MaterialToolbar toolbar;

    @Override
    protected void onCreate(Bundle savedInstanceState) {

        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        toolbar = findViewById(R.id.topAppBar);
        setSupportActionBar(toolbar);

        bottomNavigationView = findViewById(R.id.bottom_navigation);

        // ---------- FIRESTORE TEST ----------
        FirebaseFirestore db = FirebaseFirestore.getInstance();

        Map<String, Object> testData = new HashMap<>();
        testData.put("name", "Gyanendra");
        testData.put("course", "StudyBuddy Test");

        db.collection("TestCollection")
                .document("TestDoc")
                .set(testData)
                .addOnSuccessListener(unused ->
                        Toast.makeText(this, "Firestore Write Success", Toast.LENGTH_SHORT).show())
                .addOnFailureListener(e ->
                        Toast.makeText(this, "Firestore Failed", Toast.LENGTH_SHORT).show());
        // ------------------------------------

        // ---------- CHECK IF RETURNING FROM RESULT ----------
        String fragment = getIntent().getStringExtra("openFragment");

        if (fragment != null && fragment.equals("mocktest")) {

            loadFragment(new MockTestFragment());

        } else {

            // Default Fragment
            loadFragment(new SubjectsFragment());
        }
        // ----------------------------------------------------

        bottomNavigationView.setOnItemSelectedListener(item -> {

            Fragment fragment1 = null;

            if (item.getItemId() == R.id.nav_subjects) {
                fragment1 = new SubjectsFragment();
            } else if (item.getItemId() == R.id.nav_sources) {
                fragment1 = new SourcesFragment();
            } else if (item.getItemId() == R.id.nav_mock) {
                fragment1 = new MockTestFragment();
            }

            return loadFragment(fragment1);
        });
    }

    private boolean loadFragment(Fragment fragment) {

        if (fragment != null) {

            getSupportFragmentManager()
                    .beginTransaction()
                    .replace(R.id.fragment_container, fragment)
                    .commit();

            return true;
        }

        return false;
    }

    // ---------- MENU ----------
    @Override
    public boolean onCreateOptionsMenu(Menu menu) {

        getMenuInflater().inflate(R.menu.menu_main, menu);
        return true;
    }

    // ---------- LOGOUT ----------
    @Override
    public boolean onOptionsItemSelected(@NonNull MenuItem item) {

        if (item.getItemId() == R.id.action_logout) {

            FirebaseAuth.getInstance().signOut();

            Intent intent = new Intent(MainActivity.this, LoginActivity.class);
            startActivity(intent);
            finish();

            return true;
        }

        return super.onOptionsItemSelected(item);
    }
}


