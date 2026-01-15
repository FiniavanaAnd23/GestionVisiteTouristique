package com.ecole.Site;


import android.content.Intent;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.ListView;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.fragment.app.Fragment;

import com.ecole.AccueilActivity;
import com.ecole.Adapter.SiteAdapter;
import com.ecole.MainActivity;
import com.ecole.Model.Site;
import com.ecole.R;

import java.util.ArrayList;
import java.util.List;


public class ListeSiteFragment extends Fragment {

    private ListView listView;
    private Button addSite, retour;

    @Override
    public View onCreateView(@NonNull LayoutInflater inflater, @Nullable ViewGroup container,
                             @Nullable Bundle savedInstanceState) {

        View view = inflater.inflate(R.layout.fragment_liste_site, container, false);

        listView = view.findViewById(R.id.listeSite);
        addSite = view.findViewById(R.id.ajoutListSite);
        retour = view.findViewById(R.id.btn_retour_liste_site);

        List<Site> site = new ArrayList<>();
        site.add(new Site("gfhxdh","hdfhdhfhfdhf","dfhdf",20000));
        site.add(new Site("dfyyyyy","dydfyd","dydfydf",20000));
        site.add(new Site("trteye","eyyeye","eyetye",20000));
        site.add(new Site("eyyyy","yyutiui","tuitui",20000));
        site.add(new Site("tiuit","mmmnnb","uuyiyyi",20000));
        site.add(new Site("yti","","yiuoyioyi",20000));

        listView.setAdapter(new SiteAdapter(getContext(), site));

        addSite.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Intent intent = new Intent(getContext(), AccueilActivity.class);
                intent.putExtra("name", ""+6);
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

}