package com.example.test2;

import android.app.Activity;
import android.os.Bundle;
import android.content.Intent;
import android.net.Uri;
import android.view.View;
import android.widget.Button;
import android.widget.ImageView;
import android.widget.TextView;
import android.widget.Toast;

public class DetailActivity extends Activity {

    private String nom;
    private String specialite;
    private String telephone;
    private String email;

    private double tarif;
    private double latitude;
    private double longitude;

    private boolean disponible;
    private int icone;
    private int position;
    private int total;

    private TextView txtNom;
    private TextView txtSpecialite;
    private TextView txtTarif;
    private TextView txtTelephone;
    private TextView txtEmail;
    private TextView txtDisponibilite;
    private TextView txtRang;

    private ImageView imgIcone;

    private Button btnAppeler;
    private Button btnLocaliser;
    private Button btnDevis;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);

        setContentView(R.layout.activity_detail);

        // ربط عناصر الواجهة
        initialiserVues();

        // استقبال البيانات من MainActivity
        recupererDonnees();

        // عرض معلومات الخبير
        afficherDonnees();

        // تفعيل الأزرار
        configurerBoutons();
    }

    // ربط عناصر XML بالمتغيرات
    private void initialiserVues() {

        imgIcone = findViewById(R.id.detailIcone);

        txtNom = findViewById(R.id.detailNom);
        txtSpecialite = findViewById(R.id.detailSpecialite);
        txtTarif = findViewById(R.id.detailTarif);
        txtTelephone = findViewById(R.id.detailTelephone);
        txtEmail = findViewById(R.id.detailEmail);
        txtDisponibilite = findViewById(R.id.detailDisponibilite);
        txtRang = findViewById(R.id.detailRang);

        btnAppeler = findViewById(R.id.btnAppeler);
        btnLocaliser = findViewById(R.id.btnLocaliser);
        btnDevis = findViewById(R.id.btnDevis);
    }

    // استقبال جميع البيانات
    private void recupererDonnees() {

        Intent intent = getIntent();

        nom = intent.getStringExtra(MainActivity.EXTRA_NOM);

        specialite = intent.getStringExtra(
                MainActivity.EXTRA_SPECIALITE
        );

        tarif = intent.getDoubleExtra(
                MainActivity.EXTRA_TARIF, 0
        );

        telephone = intent.getStringExtra(
                MainActivity.EXTRA_TELEPHONE
        );

        email = intent.getStringExtra(
                MainActivity.EXTRA_EMAIL
        );

        latitude = intent.getDoubleExtra(
                MainActivity.EXTRA_LATITUDE, 0
        );

        longitude = intent.getDoubleExtra(
                MainActivity.EXTRA_LONGITUDE, 0
        );

        disponible = intent.getBooleanExtra(
                MainActivity.EXTRA_DISPONIBLE, false
        );

        icone = intent.getIntExtra(
                MainActivity.EXTRA_ICONE,
                android.R.drawable.ic_menu_manage
        );

        position = intent.getIntExtra(
                MainActivity.EXTRA_POSITION, 1
        );

        total = intent.getIntExtra(
                MainActivity.EXTRA_TOTAL, 12
        );
    }

    // عرض معلومات الخبير
    private void afficherDonnees() {

        txtNom.setText(nom);
        txtSpecialite.setText("Spécialité : " + specialite);

        txtTarif.setText(
                String.format("Tarif : %.0f DT/h", tarif)
        );

        txtTelephone.setText("Téléphone : " + telephone);
        txtEmail.setText("Email : " + email);

        imgIcone.setImageResource(icone);

        if (disponible) {
            txtDisponibilite.setText("Disponible");
            txtDisponibilite.setTextColor(0xFF008000);
        } else {
            txtDisponibilite.setText("Indisponible");
            txtDisponibilite.setTextColor(0xFFFF0000);
        }

        txtRang.setText(
                "Intervenant n°" + position + " sur " + total
        );
    }

    // تفعيل الأزرار الثلاثة
    private void configurerBoutons() {

        btnAppeler.setOnClickListener(v -> appelerExpert());

        btnLocaliser.setOnClickListener(v -> localiserExpert());

        btnDevis.setOnClickListener(v -> demanderDevis());
    }

    // فتح تطبيق الهاتف
    private void appelerExpert() {

        Intent intent = new Intent(
                Intent.ACTION_DIAL,
                Uri.parse("tel:" + telephone)
        );

        // التحقق من وجود تطبيق متوافق
        if (intent.resolveActivity(getPackageManager()) != null) {

            startActivity(intent);

        } else {

            Toast.makeText(
                    this,
                    "Aucune application téléphonique disponible",
                    Toast.LENGTH_LONG
            ).show();
        }
    }

    // فتح تطبيق الخرائط
    private void localiserExpert() {

        Uri location = Uri.parse(
                "geo:" + latitude + "," + longitude
                        + "?q=" + latitude + "," + longitude
                        + "(" + Uri.encode(nom) + ")"
        );

        Intent intent = new Intent(
                Intent.ACTION_VIEW,
                location
        );

        // التحقق من وجود تطبيق خرائط
        if (intent.resolveActivity(getPackageManager()) != null) {

            startActivity(intent);

        } else {

            Toast.makeText(
                    this,
                    "Aucune application de cartographie disponible",
                    Toast.LENGTH_LONG
            ).show();
        }
    }

    // فتح تطبيق البريد الإلكتروني لطلب عرض سعر
    private void demanderDevis() {

        Intent intent = new Intent(
                Intent.ACTION_SENDTO
        );

        intent.setData(
                Uri.parse("mailto:" + Uri.encode(email))
        );

        intent.putExtra(
                Intent.EXTRA_SUBJECT,
                "Demande de devis - SOS Intervention"
        );

        String message =
                "Bonjour " + nom + ",\n\n"
                        + "Je souhaite demander un devis pour votre "
                        + "service de " + specialite + ".\n\n"
                        + "Merci de me communiquer vos disponibilités "
                        + "et votre tarif.\n\n"
                        + "Cordialement,\n"
                        + "VOTRE NOM ET PRENOM COMPLETS";

        intent.putExtra(
                Intent.EXTRA_TEXT,
                message
        );

        // التحقق من وجود تطبيق بريد إلكتروني
        if (intent.resolveActivity(getPackageManager()) != null) {

            startActivity(intent);

        } else {

            Toast.makeText(
                    this,
                    "Aucune application de messagerie disponible",
                    Toast.LENGTH_LONG
            ).show();
        }
    }
}