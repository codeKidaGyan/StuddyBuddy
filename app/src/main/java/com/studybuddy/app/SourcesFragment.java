package com.studybuddy.app;

import android.content.Intent;
import android.net.Uri;
import android.os.Bundle;
import androidx.fragment.app.Fragment;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import com.google.android.material.card.MaterialCardView;

public class SourcesFragment extends Fragment {

    MaterialCardView srcSE, srcDMDW, srcIOT, srcDBMS, srcDSA;

    @Override
    public View onCreateView(LayoutInflater inflater, ViewGroup container,
                             Bundle savedInstanceState) {

        View view = inflater.inflate(R.layout.fragment_sources, container, false);

        srcSE = view.findViewById(R.id.srcSE);
        srcDMDW = view.findViewById(R.id.srcDMDW);
        srcIOT = view.findViewById(R.id.srcIOT);
        srcDBMS = view.findViewById(R.id.srcDBMS);
        srcDSA = view.findViewById(R.id.srcDSA);

        srcSE.setOnClickListener(v ->
                openYouTube("https://www.youtube.com/playlist?list=PLxCzCOWd7aiEed7SKZBnC6ypFDWYLRvB2"));

        srcDMDW.setOnClickListener(v ->
                openYouTube("https://www.youtube.com/playlist?list=PLxCzCOWd7aiHexyDzYgry0YZN29e7HdNB"));

        srcIOT.setOnClickListener(v ->
                openYouTube("https://www.youtube.com/playlist?list=PLgwJf8NK-2e6FvFUItZbGYnKiqjrlLpCb"));

        srcDBMS.setOnClickListener(v ->
                openYouTube("https://www.youtube.com/playlist?list=PLxCzCOWd7aiFAN6I8CuViBuCdJgiOkT2Y"));

        srcDSA.setOnClickListener(v ->
                openYouTube("https://www.youtube.com/playlist?list=PLfqMhTWNBTe137I_EPQd34TsgV6IO55pt"));

        return view;
    }

    private void openYouTube(String url) {
        Intent intent = new Intent(Intent.ACTION_VIEW, Uri.parse(url));
        startActivity(intent);
    }
}