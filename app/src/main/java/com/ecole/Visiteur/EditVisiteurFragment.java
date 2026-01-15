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

public class EditVisiteurFragment extends Fragment {

    private Button retour;

    @Override
    public View onCreateView(@NonNull LayoutInflater inflater, @Nullable ViewGroup container,
                             @Nullable Bundle savedInstanceState) {

        View view = inflater.inflate(R.layout.edit_visiteur_fragment, container, false);

        retour = view.findViewById(R.id.backVisiteur);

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