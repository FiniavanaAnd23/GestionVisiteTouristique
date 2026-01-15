package com.ecole.Adapter;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.BaseAdapter;

import com.ecole.Model.Site;
import com.ecole.Model.Visiter;

import java.util.List;

public class MontantAdapter extends BaseAdapter {

    private Context context;
    private List<Visiter> montantList;
    private LayoutInflater inflater;

    public MontantAdapter(Context context, List<Visiter> montantList, LayoutInflater inflater) {
        this.context = context;
        this.montantList = montantList;
        this.inflater = inflater;
    }


    @Override
    public int getCount() {
        return 0;
    }

    @Override
    public Object getItem(int position) {
        return null;
    }

    @Override
    public long getItemId(int position) {
        return 0;
    }

    @Override
    public View getView(int position, View convertView, ViewGroup parent) {
        return null;
    }
}
