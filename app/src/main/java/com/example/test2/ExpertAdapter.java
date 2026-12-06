package com.example.test2;

import android.content.Context;
import android.graphics.Color;
import android.graphics.Paint;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ArrayAdapter;
import android.widget.ImageView;
import android.widget.TextView;

import java.util.ArrayList;

public class ExpertAdapter extends ArrayAdapter<Expert> {

    // إنشاء Adapter لعرض الخبراء
    public ExpertAdapter(Context context, ArrayList<Expert> experts) {
        super(context, 0, new ArrayList<>(experts));
    }

    // تحديث القائمة دون إنشاء Adapter جديد
    public void updateExperts(ArrayList<Expert> nouvelleListe) {
        clear();
        addAll(nouvelleListe);
        notifyDataSetChanged();
    }

    // إنشاء وعرض كل سطر في القائمة
    @Override
    public View getView(int position, View convertView,
                        ViewGroup parent) {

        View row = convertView;

        if (row == null) {
            row = LayoutInflater.from(getContext()).inflate(
                    R.layout.item_expert,
                    parent,
                    false
            );
        }

        Expert expert = getItem(position);

        ImageView imgIcone = row.findViewById(R.id.imgIcone);
        TextView txtNom = row.findViewById(R.id.txtNom);
        TextView txtSpecialite = row.findViewById(R.id.txtSpecialite);
        TextView txtTarif = row.findViewById(R.id.txtTarif);
        TextView txtDisponibilite = row.findViewById(R.id.txtDisponibilite);

        // عرض معلومات الخبير
        imgIcone.setImageResource(expert.getIconeResId());

        txtNom.setText(expert.getNom());
        txtSpecialite.setText(expert.getSpecialite());

        txtTarif.setText(
                String.format("%.0f DT/h", expert.getTarifHoraire())
        );

        // تحديد حالة التوفر
        if (expert.isEstDisponible()) {
            txtDisponibilite.setText("● Disponible");
            txtDisponibilite.setTextColor(Color.GREEN);
        } else {
            txtDisponibilite.setText("● Indisponible");
            txtDisponibilite.setTextColor(Color.RED);
        }

        // إعادة النمط الافتراضي قبل تطبيق الشروط
        row.setBackgroundColor(Color.WHITE);

        txtTarif.setTextColor(Color.BLACK);
        txtTarif.setPaintFlags(
                txtTarif.getPaintFlags()
                        & (~Paint.STRIKE_THRU_TEXT_FLAG)
        );

        // إذا كان الخبير غير متوفر وسعره أكبر من 50 DT
        if (!expert.isEstDisponible()
                && expert.getTarifHoraire() > 50) {

            row.setBackgroundColor(Color.LTGRAY);

            txtTarif.setTextColor(Color.RED);

            txtTarif.setPaintFlags(
                    txtTarif.getPaintFlags()
                            | Paint.STRIKE_THRU_TEXT_FLAG
            );
        }

        return row;
    }
}
