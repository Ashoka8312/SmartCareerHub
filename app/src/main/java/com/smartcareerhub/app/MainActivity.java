package com.smartcareerhub.app;

import android.app.Activity;
import android.app.AlertDialog;
import android.os.Bundle;
import android.graphics.Color;
import android.graphics.Typeface;
import android.widget.*;
import com.google.android.gms.ads.*;

public class MainActivity extends Activity {
    LinearLayout root, content;
    int navy = Color.rgb(20, 42, 78), blue = Color.rgb(36, 105, 190);

    @Override
    public void onCreate(Bundle b) {
        super.onCreate(b);
        MobileAds.initialize(this, status -> {});

        root = new LinearLayout(this);
        root.setOrientation(LinearLayout.VERTICAL);
        root.setBackgroundColor(Color.rgb(246,248,252));

        TextView header = new TextView(this);
        header.setText("Smart Career Hub");
        header.setTextSize(23);
        header.setTextColor(Color.WHITE);
        header.setTypeface(null, Typeface.BOLD);
        header.setPadding(20,24,20,20);
        header.setBackgroundColor(navy);
        root.addView(header);

        LinearLayout nav = new LinearLayout(this);
        nav.setPadding(6,8,6,8);
        nav.setBackgroundColor(Color.WHITE);

        String[] tabs = {"Home","Resume","Interview","Tools"};
        for (String t : tabs) {
            Button btn = new Button(this);
            btn.setText(t);
            btn.setTextSize(11);
            btn.setAllCaps(false);
            nav.addView(btn, new LinearLayout.LayoutParams(0,-2,1));
            btn.setOnClickListener(v -> show(t));
        }
        root.addView(nav);

        ScrollView scroll = new ScrollView(this);
        content = new LinearLayout(this);
        content.setOrientation(LinearLayout.VERTICAL);
        content.setPadding(16,12,16,20);
        scroll.addView(content);
        root.addView(scroll, new LinearLayout.LayoutParams(-1,0,1));

        AdView ad = new AdView(this);
        ad.setAdSize(AdSize.BANNER);
        ad.setAdUnitId("ca-app-pub-1040230951031977/5616593958");
        root.addView(ad);
        ad.loadAd(new AdRequest.Builder().build());

        setContentView(root);
        show("Home");
    }

    void show(String page) {
        content.removeAllViews();

        if (page.equals("Home")) {
            title("Welcome to Smart Career Hub");
            text("Career aur job preparation ke useful tools ek hi jagah.");
            card("Resume Builder","Professional resume banane ke liye Resume tab kholen.");
            card("Interview Preparation","Common interview questions aur sample answers padhen.");
            card("Career Guidance","Job search karte waqt company aur vacancy details verify karein.");
            card("Important","Yeh app job ya income ki guarantee nahi deti. Kisi bhi job ke liye paise na dein.");
        }

        else if (page.equals("Resume")) {
            title("Resume Builder");
            EditText name = field("Full name");
            EditText phone = field("Phone number");
            EditText email = field("Email");
            EditText skills = field("Skills");
            EditText education = field("Education");
            EditText experience = field("Experience");

            Button make = button("Create Resume");
            content.addView(make);

            make.setOnClickListener(v -> {
                String result = name.getText()+"\n"+phone.getText()+" | "+email.getText()
                    +"\n\nEDUCATION\n"+education.getText()
                    +"\n\nSKILLS\n"+skills.getText()
                    +"\n\nEXPERIENCE\n"+experience.getText();

                new AlertDialog.Builder(this)
                    .setTitle("Your Resume")
                    .setMessage(result)
                    .setPositiveButton("OK",null)
                    .show();
            });
        }

        else if (page.equals("Interview")) {
            title("Interview Preparation");
            qa("Tell me about yourself","Apna naam, education, skills aur job ke liye suitability 30-60 seconds me batayein.");
            qa("What are your strengths?","Apni 2-3 strengths batayein aur unka example dein.");
            qa("Why should we hire you?","Role se judi skills batayein aur samjhayen ki aap kaise contribute karenge.");
            qa("Where do you see yourself in 5 years?","Learning, responsibility aur career growth par focus karein.");
        }

        else if (page.equals("Tools")) {
            title("EMI Calculator");
            EditText principal = field("Loan amount (₹)");
            EditText rate = field("Annual interest rate (%)");
            EditText months = field("Tenure (months)");

            Button calc = button("Calculate EMI");
            content.addView(calc);

            TextView result = new TextView(this);
            result.setTextSize(17);
            result.setPadding(4,16,4,16);
            content.addView(result);

            calc.setOnClickListener(v -> {
                try {
                    double p = Double.parseDouble(principal.getText().toString());
                    double r = Double.parseDouble(rate.getText().toString())/1200.0;
                    int n = Integer.parseInt(months.getText().toString());

                    if (p <= 0 || n <= 0 || r < 0) throw new Exception();

                    double emi = r == 0 ? p/n :
                        p*r*Math.pow(1+r,n)/(Math.pow(1+r,n)-1);

                    result.setText(String.format("Estimated monthly EMI: ₹%.2f",emi));
                } catch(Exception e) {
                    result.setText("Valid details enter karein.");
                }
            });

            text("Yeh estimate hai. Bank ke charges aur terms alag ho sakte hain.");
        }
    }

    void title(String s) {
        TextView v = new TextView(this);
        v.setText(s);
        v.setTextSize(21);
        v.setTextColor(navy);
        v.setTypeface(null,Typeface.BOLD);
        v.setPadding(4,10,4,12);
        content.addView(v);
    }

    void text(String s) {
        TextView v = new TextView(this);
        v.setText(s);
        v.setTextSize(15);
        v.setTextColor(Color.DKGRAY);
        v.setPadding(4,6,4,12);
        content.addView(v);
    }

    void card(String h,String d) {
        LinearLayout box = new LinearLayout(this);
        box.setOrientation(1);
        box.setPadding(14,12,14,12);
        box.setBackgroundColor(Color.WHITE);

        TextView a = new TextView(this);
        a.setText(h);
        a.setTextSize(17);
        a.setTextColor(blue);
        a.setTypeface(null,1);

        TextView b = new TextView(this);
        b.setText(d);
        b.setTextSize(14);
        b.setTextColor(Color.DKGRAY);

        box.addView(a);
        box.addView(b);

        LinearLayout.LayoutParams lp = new LinearLayout.LayoutParams(-1,-2);
        lp.setMargins(0,6,0,8);
        content.addView(box,lp);
    }

    void qa(String q,String a) {
        Button b = button(q);
        content.addView(b);
        b.setOnClickListener(v ->
            new AlertDialog.Builder(this)
                .setTitle(q).setMessage(a)
                .setPositiveButton("OK",null).show());
    }

    EditText field(String hint) {
        EditText e = new EditText(this);
        e.setHint(hint);
        e.setTextSize(15);
        content.addView(e,new LinearLayout.LayoutParams(-1,-2));
        return e;
    }

    Button button(String s) {
        Button b = new Button(this);
        b.setText(s);
        b.setAllCaps(false);
        b.setTextColor(Color.WHITE);
        b.setBackgroundTintList(
            android.content.res.ColorStateList.valueOf(blue));
        return b;
    }
}
