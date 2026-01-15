package com.ecole.Site;

import androidx.lifecycle.ViewModelProvider;

import android.content.Intent;
import android.os.Bundle;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.fragment.app.Fragment;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;

import com.ecole.AccueilActivity;
import com.ecole.R;

public class AjoutSiteFragment extends Fragment {

    private Button ajout, retour;

    @Override
    public View onCreateView(@NonNull LayoutInflater inflater, @Nullable ViewGroup container,
                             @Nullable Bundle savedInstanceState) {
        View view = inflater.inflate(R.layout.ajout_site_fragment, container, false);

        ajout = view.findViewById(R.id.ajouterSite);
        retour = view.findViewById(R.id.btn_retour_ajout_site);

        retour.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Intent intent = new Intent(getContext(), AccueilActivity.class);
                intent.putExtra("name", ""+1);
                startActivity(intent);
            }
        });


        return view;
    }

}