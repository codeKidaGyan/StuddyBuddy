package com.studybuddy.app;

import android.os.Bundle;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

import com.github.barteksc.pdfviewer.PDFView;
import com.studybuddy.app.R;

public class PdfActivity extends AppCompatActivity {

    PDFView pdfView;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_pdf);

        pdfView = findViewById(R.id.pdfView);

        String pdfPath = getIntent().getStringExtra("pdfFile");

        if (pdfPath != null) {

            try {
                pdfView.fromAsset(pdfPath)
                        .enableSwipe(true)
                        .swipeHorizontal(false)
                        .enableDoubletap(true)
                        .load();
            } catch (Exception e) {
                e.printStackTrace();
                Toast.makeText(this, "Error loading PDF", Toast.LENGTH_SHORT).show();
                finish();
            }

        } else {
            Toast.makeText(this, "PDF file not found", Toast.LENGTH_SHORT).show();
            finish();
        }
    }
}