package com.ecole.Adapter;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.BaseAdapter;
import android.widget.TextView;

import com.ecole.Model.Visiteur;
import com.ecole.R;

import java.util.List;

public class VisiteurAdapter extends BaseAdapter {
    private Context context;
    private List<Visiteur> visiteurList;
    private LayoutInflater inflater;

    public VisiteurAdapter(Context context, List<Visiteur> visiteurList) {
        this.context = context;
        this.visiteurList = visiteurList;
        this.inflater = LayoutInflater.from(context);
    }


    @Override
    public int getCount() {
        return visiteurList.size();
    }

    @Override
    public Visiteur getItem(int position) {
        return visiteurList.get(position);
    }

    @Override
    public long getItemId(int i) {
        return 0;
    }

    @Override
    public View getView(int i, View view, ViewGroup viewGroup) {
        view = inflater.inflate(R.layout.element_liste_visiteur, null);

        Visiteur element = getItem(i);

        String numElement = element.getNumVisiteur();
        String nomElement = element.getNomVisiteur();

        TextView numElementView = view.findViewById(R.id.numVisiteur);
        numElementView.setText(numElement);
        TextView nomElementView = view.findViewById(R.id.nomVisiteur);
        nomElementView.setText(nomElement);


        return view;
    }
}
