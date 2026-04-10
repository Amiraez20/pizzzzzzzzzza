package com.example.pizza.Adapter;
import android.content.Context;
import android.view.*;
import android.widget.*;
import com.example.pizza.R;
import com.example.pizza.Pizza;
import java.util.List;
public class Adapterforpizza extends BaseAdapter{
    private final Context ct;
    private final List<Pizza> piz;

    public Adapterforpizza(Context ct, List<Pizza> piz) {
        this.ct = ct;
        this.piz = piz;
    }

    @Override public int getCount() { return piz.size(); }
    @Override public Object getItem(int i) { return piz.get(i); }
    @Override public long getItemId(int i) { return piz.get(i).getId(); }

    @Override
    public View getView(int pospiz, View cView, ViewGroup parent) {
        if (cView == null)
            cView = LayoutInflater.from(ct).inflate(R.layout.row, parent, false);

        ImageView img = cView.findViewById(R.id.Pic);
        TextView tvNom = cView.findViewById(R.id.name);
        TextView tvMeta = cView.findViewById(R.id.Meta);

        Pizza p = piz.get(pospiz);
        img.setImageResource(p.getImageRes());
        tvNom.setText(p.getNom());
        tvMeta.setText(p.getDuree() + " - " + p.getPrix() + " $");

        return cView;
    }
}
