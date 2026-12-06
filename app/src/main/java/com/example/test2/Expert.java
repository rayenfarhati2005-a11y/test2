package com.example.test2;

public class Expert {

    private String nom;
    private String specialite;
    private double tarifHoraire;
    private String telephone;
    private String email;
    private double latitude;
    private double longitude;
    private boolean estDisponible;
    private int iconeResId;

    // إنشاء كائن جديد من نوع Expert
    public Expert(String nom, String specialite,
                  double tarifHoraire, String telephone,
                  String email, double latitude,
                  double longitude, boolean estDisponible,
                  int iconeResId) {

        this.nom = nom;
        this.specialite = specialite;
        this.tarifHoraire = tarifHoraire;
        this.telephone = telephone;
        this.email = email;
        this.latitude = latitude;
        this.longitude = longitude;
        this.estDisponible = estDisponible;
        this.iconeResId = iconeResId;
    }

    // إرجاع اسم الخبير
    public String getNom() {
        return nom;
    }

    // إرجاع الاختصاص
    public String getSpecialite() {
        return specialite;
    }

    // إرجاع السعر بالساعة
    public double getTarifHoraire() {
        return tarifHoraire;
    }

    // إرجاع رقم الهاتف
    public String getTelephone() {
        return telephone;
    }

    // إرجاع البريد الإلكتروني
    public String getEmail() {
        return email;
    }

    // إرجاع خط العرض
    public double getLatitude() {
        return latitude;
    }

    // إرجاع خط الطول
    public double getLongitude() {
        return longitude;
    }

    // التحقق من توفر الخبير
    public boolean isEstDisponible() {
        return estDisponible;
    }

    // إرجاع أيقونة الاختصاص
    public int getIconeResId() {
        return iconeResId;
    }
}