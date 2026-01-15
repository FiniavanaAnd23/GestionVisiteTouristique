package com.ecole.Adapter;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.BaseAdapter;
import android.widget.TextView;

import com.ecole.Model.Site;
import com.ecole.R;

import java.util.List;

public class SiteAdapter extends BaseAdapter {

    private Context context;
    private List<Site> siteList;
    private LayoutInflater inflater;

    public SiteAdapter(Context context, List<Site> siteList) {
        this.context = context;
        this.siteList = siteList;
        this.inflater = LayoutInflater.from(context);
    }


    @Override
    public int getCount() {
        return siteList.size();
    }

    @Override
    public Object getItem(int position) {
        return siteList.get(position);
    }

    @Override
    public long getItemId(int position) {
        return 0;
    }

    @Override
    public View getView(int i, View convertView, ViewGroup parent) {
        convertView = inflater.inflate(R.layout.element_liste_site, null);

        Site element = (Site) getItem(i);

        String numElement = element.getNumSite();
        String nomElement = element.getNomSite();

        TextView numElementView = convertView.findViewById(R.id.numSite);
        numElementView.setText(numElement);
        TextView nomElementView = convertView.findViewById(R.id.nomSite);
        nomElementView.setText(nomElement);

        return convertView;
    }
}
