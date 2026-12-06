package com.example.test2;

import android.app.Activity;
import android.os.Bundle;
import android.content.Intent;
import android.widget.CheckBox;
import android.widget.ListView;

import java.util.ArrayList;

public class MainActivity extends Activity {

    private ListView listExperts;
    private CheckBox checkDisponibles;

    private ArrayList<Expert> tousLesExperts;
    private ArrayList<Expert> expertsAffiches;

    private ExpertAdapter adapter;

    // مفاتيح نقل البيانات باستعمال الأحرف الأولى
    // يجب تعويض XX بالأحرف الأولى من اسمك ولقبك

    public static final String EXTRA_NOM = "XX_EXPERT_NOM";
    public static final String EXTRA_SPECIALITE = "XX_EXPERT_SPECIALITE";
    public static final String EXTRA_TARIF = "XX_EXPERT_TARIF";
    public static final String EXTRA_TELEPHONE = "XX_EXPERT_TELEPHONE";
    public static final String EXTRA_EMAIL = "XX_EXPERT_EMAIL";
    public static final String EXTRA_LATITUDE = "XX_EXPERT_LATITUDE";
    public static final String EXTRA_LONGITUDE = "XX_EXPERT_LONGITUDE";
    public static final String EXTRA_DISPONIBLE = "XX_EXPERT_DISPONIBLE";
    public static final String EXTRA_ICONE = "XX_EXPERT_ICONE";
    public static final String EXTRA_POSITION = "XX_EXPERT_POSITION";
    public static final String EXTRA_TOTAL = "XX_EXPERT_TOTAL";

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);

        setContentView(R.layout.activity_main);

        // ربط العناصر بالواجهةtest
        listExperts = findViewById(R.id.listExperts);
        checkDisponibles = findViewById(R.id.checkDisponibles);

        // تحميل قائمة الخبراء
        tousLesExperts = ExpertData.getExperts();

        expertsAffiches = new ArrayList<>(tousLesExperts);

        // إنشاء Adapter مرة واحدة فقط
        adapter = new ExpertAdapter(this, expertsAffiches);

        listExperts.setAdapter(adapter);

        // تفعيل الفلتر الديناميكي
        checkDisponibles.setOnCheckedChangeListener(
                (buttonView, isChecked) -> {

                    expertsAffiches.clear();

                    if (isChecked) {

                        // عرض الخبراء المتوفرين فقط
                        for (Expert expert : tousLesExperts) {

                            if (expert.isEstDisponible()) {
                                expertsAffiches.add(expert);
                            }
                        }

                    } else {

                        // عرض جميع الخبراء
                        expertsAffiches.addAll(tousLesExperts);
                    }

                    // تحديث نفس Adapter دون إعادة إنشائه
                    adapter.updateExperts(expertsAffiches);
                }
        );

        // التعامل مع النقر على أحد الخبراء
        listExperts.setOnItemClickListener(
                (parent, view, position, id) -> {

                    Expert expert = adapter.getItem(position);
                    if (expert == null) {
                        return;
                    }


                    // إنشاء Intent صريح نحو DetailActivity
                    Intent intent = new Intent(
                            MainActivity.this,
                            DetailActivity.class
                    );

                    // إرسال جميع معلومات الخبير
                    intent.putExtra(EXTRA_NOM, expert.getNom());

                    intent.putExtra(
                            EXTRA_SPECIALITE,
                            expert.getSpecialite()
                    );

                    intent.putExtra(
                            EXTRA_TARIF,
                            expert.getTarifHoraire()
                    );

                    intent.putExtra(
                            EXTRA_TELEPHONE,
                            expert.getTelephone()
                    );

                    intent.putExtra(
                            EXTRA_EMAIL,
                            expert.getEmail()
                    );

                    intent.putExtra(
                            EXTRA_LATITUDE,
                            expert.getLatitude()
                    );

                    intent.putExtra(
                            EXTRA_LONGITUDE,
                            expert.getLongitude()
                    );

                    intent.putExtra(
                            EXTRA_DISPONIBLE,
                            expert.isEstDisponible()
                    );

                    intent.putExtra(
                            EXTRA_ICONE,
                            expert.getIconeResId()
                    );

                    // إرسال ترتيب الخبير في القائمة المعروضة
                    intent.putExtra(
                            EXTRA_POSITION,
                            position + 1
                    );

                    // إرسال عدد الخبراء في القائمة المعروضة
                    intent.putExtra(
                            EXTRA_TOTAL,
                            adapter.getCount()
                    );

                    startActivity(intent);
                }
        );
    }
}