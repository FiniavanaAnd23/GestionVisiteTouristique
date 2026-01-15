package com.ecole.Visiteur;

import androidx.lifecycle.ViewModelProvider;

import android.content.Intent;
import android.os.AsyncTask;
import android.os.Bundle;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.fragment.app.Fragment;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.ListView;

import com.ecole.AccueilActivity;
import com.ecole.MainActivity;
import com.ecole.Model.Visiter;
import com.ecole.R;

import org.json.JSONArray;
import org.json.simple.parser.JSONParser;
import org.json.simple.parser.ParseException;

import java.io.IOException;
import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.ExecutionException;

import okhttp3.OkHttpClient;
import okhttp3.Request;
import okhttp3.Response;

public class ListeVisiteurFragment extends Fragment {

    private ListView listView;
    private Button addVisiteur, retour;

    @Override
    public View onCreateView(@NonNull LayoutInflater inflater, @Nullable ViewGroup container,
                             @Nullable Bundle savedInstanceState) {

        View view = inflater.inflate(R.layout.liste_visiteur_fragment, container, false);

        listView = view.findViewById(R.id.listeVisiteur);
        addVisiteur = view.findViewById(R.id.ajoutListVisiteur);
        retour = view.findViewById(R.id.btn_retour_liste_visiteur);

        afficheListeVisite visite = new afficheListeVisite();
        try {
            List l = visite.execute().get();
        } catch (ExecutionException e) {
            e.printStackTrace();
        } catch (InterruptedException e) {
            e.printStackTrace();
        }

        addVisiteur.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Intent intent = new Intent(getContext(), AccueilActivity.class);
                intent.putExtra("name", ""+5);
                startActivity(intent);
            }
        });

        retour.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Intent intent = new Intent(getContext(), MainActivity.class);
                startActivity(intent);
            }
        });

        return view;
    }

    private class afficheListeVisite extends AsyncTask<Void, Void, List> {

        OkHttpClient cl = new OkHttpClient();

        @Override
        protected List doInBackground(Void... voids) {
            Request request = new Request.Builder().url("http://10.0.2.2/visiteurs").build();
            System.out.println(request);

            return null;
        }
    }
}