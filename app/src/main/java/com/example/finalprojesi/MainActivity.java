package com.example.finalprojesi;

import android.os.Bundle;
import android.widget.ArrayAdapter;
import android.widget.Button;
import android.widget.EditText;
import android.widget.Spinner;
import android.widget.TextView;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import java.util.ArrayList;
import java.util.List;

public class MainActivity extends AppCompatActivity {

    EditText etname, etsurname;
    Spinner sp1,sp2,sp3,sp4,sp5;
    EditText etv1,etv2,etv3,etv4,etv5;
    EditText etf1,etf2,etf3,etf4,etf5;
    Button buhesapla;
    RecyclerView rvsonuclar;
    TextView tvGpa;

    List<Ders> dersler = new ArrayList<>();
    SQLiteDBHelper db;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        db = new SQLiteDBHelper(this);
        etname=findViewById(R.id.etname);
        etsurname=findViewById(R.id.etsurname);

        sp1=findViewById(R.id.sp1);
        sp2=findViewById(R.id.sp2);
        sp3=findViewById(R.id.sp3);
        sp4=findViewById(R.id.sp4);
        sp5=findViewById(R.id.sp5);

        String[] krediler = { "Kredi Seçin", "2 Kredi", "3 Kredi", "4 Kredi", "5 Kredi", "6 Kredi"};

        ArrayAdapter<String> krediAdapter =
                new ArrayAdapter<>(this, android.R.layout.simple_spinner_item, krediler);
        krediAdapter.setDropDownViewResource(android.R.layout.simple_spinner_dropdown_item);

        sp1.setAdapter(krediAdapter);
        sp2.setAdapter(krediAdapter);
        sp3.setAdapter(krediAdapter);
        sp4.setAdapter(krediAdapter);
        sp5.setAdapter(krediAdapter);

        etv1=findViewById(R.id.etv1);
        etv2=findViewById(R.id.etv2);
        etv3=findViewById(R.id.etv3);
        etv4=findViewById(R.id.etv4);
        etv5=findViewById(R.id.etv5);

        etf1=findViewById(R.id.etf1);
        etf2=findViewById(R.id.etf2);
        etf3=findViewById(R.id.etf3);
        etf4=findViewById(R.id.etf4);
        etf5=findViewById(R.id.etf5);

        buhesapla=findViewById(R.id.buhesapla);
        rvsonuclar=findViewById(R.id.rvsonuclar);
        tvGpa = findViewById(R.id.tvGpa);

        rvsonuclar.setLayoutManager(new LinearLayoutManager(this));

        buhesapla.setOnClickListener(v -> hesapla());
    }

    public int krediAl(Spinner sp){

        if(sp.getSelectedItem() == null)
            return 0;

        String secim = sp.getSelectedItem().toString();

        if(secim.equals("Kredi Seçin"))
            return 0;

        return Integer.parseInt(secim.split(" ")[0]);
    }


    double ortHesap(double v, double f){
        return v*0.4 + f*0.6;
    }

    String harf(double o){
        if(o>=90) return "AA";
        else if(o>=85) return "BA";
        else if(o>=80) return "BB";
        else if(o>=70) return "CB";
        else if(o>=60) return "CC";
        else if(o>=50) return "DC";
        else if(o>=40) return "DD";
        else return "FF";
    }

    double harf4(String h){
        switch (h){
            case "AA": return 4;
            case "BA": return 3.5;
            case "BB": return 3;
            case "CB": return 2.5;
            case "CC": return 2;
            case "DC": return 1.5;
            case "DD": return 1;
            default: return 0;
        }
    }

    void hesapla() {

        dersler.clear();

        Spinner[] sp = {sp1, sp2, sp3, sp4, sp5};
        EditText[] vize = {etv1, etv2, etv3, etv4, etv5};
        EditText[] fin  = {etf1, etf2, etf3, etf4, etf5};

        double toplam = 0;
        int toplamKredi = 0;

        for (int i = 0; i < 5; i++) {

            int kredi = krediAl(sp[i]);

            // Kredi seçilmediyse o dersi atla
            if(kredi == 0)
                continue;

            // Boş ise 0 kabul et
            String vStr = vize[i].getText().toString().trim();
            String fStr = fin[i].getText().toString().trim();

            if(vStr.isEmpty()) vStr = "0";
            if(fStr.isEmpty()) fStr = "0";

            double v = Double.parseDouble(vStr);
            double f = Double.parseDouble(fStr);

            double o = ortHesap(v, f);
            String h = harf(o);

            dersler.add(new Ders(kredi, v, f, o, h));

            toplam += harf4(h) * kredi;
            toplamKredi += kredi;
        }

        if(toplamKredi != 20){
            Toast.makeText(this, "Toplam kredi 20 olmalıdır.", Toast.LENGTH_LONG).show();
            return;
        }

        double gpa = toplam / toplamKredi;

        tvGpa.setText("Genel Ortalama " + String.format("%.2f", gpa));

        rvsonuclar.setAdapter(new DersAdapter(dersler));

        String ad = etname.getText().toString().trim();
        String soyad = etsurname.getText().toString().trim();

        if(ad.isEmpty() || soyad.isEmpty()){
            Toast.makeText(this, "Lütfen ad ve soyad giriniz.", Toast.LENGTH_LONG).show();
            return;
        }

        db.ekle(ad, soyad, gpa);

    }
}
