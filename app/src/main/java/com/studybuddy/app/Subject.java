package com.studybuddy.app;

public class Subject {

    private String title;
    private String pdfUrl;

    public Subject() {
        // Required empty constructor for Firestore
    }

    public Subject(String title, String pdfUrl) {
        this.title = title;
        this.pdfUrl = pdfUrl;
    }

    public String getTitle() {
        return title;
    }

    public String getPdfUrl() {
        return pdfUrl;
    }
}