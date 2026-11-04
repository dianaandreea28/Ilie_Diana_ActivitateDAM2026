package com.example.laborator4;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.BaseAdapter;
import android.widget.TextView;

import java.util.List;

public class AdidasAdapter extends BaseAdapter {

    private List<Adidas>adidasi=null;
    private Context context;
    private int resource;

    public AdidasAdapter(Context context, int resource, List<Adidas> adidasi) {
        this.context = context;
        this.resource = resource;
        this.adidasi = adidasi;
    }


    @Override
    public int getCount() {
        return adidasi.size();
    }

    @Override
    public Object getItem(int position) {
        return adidasi.get(position);
    }

    @Override
    public long getItemId(int position) {
        return adidasi.get(position).hashCode();
    }

    @Override
    public View getView(int position, View convertView, ViewGroup parent) {
        LayoutInflater inflater=LayoutInflater.from(context);
        View v=inflater.inflate(resource,parent,false);

        TextView model=v.findViewById(R.id.model);
        TextView pret=v.findViewById(R.id.pret);
        TextView marime=v.findViewById(R.id.marime);
        TextView stoc=v.findViewById(R.id.stoc);

        Adidas adidas=(Adidas) getItem(position);

        model.setText(adidas.getModel());
        pret.setText(String.valueOf(adidas.getPret()));
        marime.setText(String.valueOf(adidas.getMarime()));
        stoc.setText(String.valueOf(adidas.isInStoc()));

        return v;
    }


}
