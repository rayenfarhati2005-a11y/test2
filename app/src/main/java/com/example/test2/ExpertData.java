package com.example.test2;

import java.util.ArrayList;

public class ExpertData {
    // إنشاء قائمة الخبراء
    public static ArrayList<Expert> getExperts() {

        ArrayList<Expert> experts = new ArrayList<>();

        // إضافة 12 خبيرا إلى القائمة

        experts.add(new Expert(
                "Ahmed Ben Ali",
                "Plombier",
                35.0,
                "+216 20 000 001",
                "ahmed@example.com",
                36.8065, 10.1815,
                true,
                android.R.drawable.ic_menu_manage
        ));

        experts.add(new Expert(
                "Mohamed Trabelsi",
                "Serrurier",
                55.0,
                "+216 20 000 002",
                "mohamed@example.com",
                36.8000, 10.1800,
                false,
                android.R.drawable.ic_lock_lock
        ));

        experts.add(new Expert(
                "Sami Ben Youssef",
                "Electricien",
                45.0,
                "+216 20 000 003",
                "sami@example.com",
                36.8100, 10.1900,
                true,
                android.R.drawable.ic_menu_info_details
        ));

        experts.add(new Expert(
                "Karim Mansour",
                "Reparateur Telecom",
                60.0,
                "+216 20 000 004",
                "karim@example.com",
                36.8200, 10.1700,
                false,
                android.R.drawable.ic_menu_call
        ));

        experts.add(new Expert(
                "Youssef Amri",
                "Reparateur Machine Cafe",
                40.0,
                "+216 20 000 005",
                "youssef@example.com",
                36.8300, 10.1800,
                true,
                android.R.drawable.ic_menu_manage
        ));

        experts.add(new Expert(
                "Hatem Gharbi",
                "Climatisation",
                70.0,
                "+216 20 000 006",
                "hatem@example.com",
                36.8400, 10.1900,
                false,
                android.R.drawable.ic_menu_compass
        ));

        experts.add(new Expert(
                "Ali Khelifi",
                "Peintre",
                30.0,
                "+216 20 000 007",
                "ali@example.com",
                36.8500, 10.2000,
                true,
                android.R.drawable.ic_menu_edit
        ));

        experts.add(new Expert(
                "Nader Saidi",
                "Menuisier",
                50.0,
                "+216 20 000 008",
                "nader@example.com",
                36.8600, 10.2100,
                true,
                android.R.drawable.ic_menu_manage
        ));

        experts.add(new Expert(
                "Walid Jaziri",
                "Reparateur Electromenager",
                65.0,
                "+216 20 000 009",
                "walid@example.com",
                36.8700, 10.2200,
                false,
                android.R.drawable.ic_menu_manage
        ));

        experts.add(new Expert(
                "Fares Bouazizi",
                "Vitrier",
                45.0,
                "+216 20 000 010",
                "fares@example.com",
                36.8800, 10.2300,
                true,
                android.R.drawable.ic_menu_view
        ));

        experts.add(new Expert(
                "Omar Ayari",
                "Chauffagiste",
                80.0,
                "+216 20 000 011",
                "omar@example.com",
                36.8900, 10.2400,
                false,
                android.R.drawable.ic_menu_manage
        ));

        experts.add(new Expert(
                "Bilel Nasri",
                "Jardinier",
                25.0,
                "+216 20 000 012",
                "bilel@example.com",
                36.9000, 10.2500,
                true,
                android.R.drawable.ic_menu_myplaces
        ));

        return experts;
    }
}
