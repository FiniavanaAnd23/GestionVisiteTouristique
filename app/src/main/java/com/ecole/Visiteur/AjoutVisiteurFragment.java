package com.ecole.Visiteur;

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

public class AjoutVisiteurFragment extends Fragment {

    private Button ajout, retour;

    @Override
    public View onCreateView(@NonNull LayoutInflater inflater, @Nullable ViewGroup container,
                             @Nullable Bundle savedInstanceState) {

        View view = inflater.inflate(R.layout.ajout_visiteur_fragment, container, false);

        ajout = view.findViewById(R.id.ajouterVisiteur);
        retour = view.findViewById(R.id.btn_retour_ajout_visiteur);

        retour.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Intent intent = new Intent(getContext(), AccueilActivity.class);
                intent.putExtra("name", ""+0);
                startActivity(intent);
            }
        });


        return view;
    }
}