package com.ecole.Adapter;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.BaseAdapter;
import android.widget.TextView;

import com.ecole.Model.Visiter;
import com.ecole.R;

import java.util.List;

public class VisiterAdapter extends BaseAdapter {

    private Context context;
    private List<Visiter> visiterList;
    private LayoutInflater inflater;

    public VisiterAdapter(Context context, List<Visiter> visiterList) {
        this.context = context;
        this.visiterList = visiterList;
        this.inflater = LayoutInflater.from(context);
    }


    @Override
    public int getCount() {
        return visiterList.size();
    }

    @Override
    public Object getItem(int position) {
        return visiterList.get(position);
    }

    @Override
    public long getItemId(int position) {
        return 0;
    }

    @Override
    public View getView(int position, View convertView, ViewGroup parent) {
        convertView = inflater.inflate(R.layout.element_liste_visiter, null);

        Visiter element = (Visiter) getItem(position);

        String numElementSite = element.getNumSite();
        String numElementVisiteur = element.getNumVisiteur();

        TextView numElementSiteView = convertView.findViewById(R.id.numSiteVisiter);
        numElementSiteView.setText(numElementSite);
        TextView nomElementVisView = convertView.findViewById(R.id.numVisiteurVisiter);
        nomElementVisView.setText(numElementVisiteur);

        return convertView;
    }
}

