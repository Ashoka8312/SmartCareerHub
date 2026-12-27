
package com.smartcareerhub.app;

import android.app.Activity;
import android.app.AlertDialog;
import android.os.Bundle;
import android.graphics.Color;
import android.graphics.Typeface;
import android.graphics.drawable.GradientDrawable;
import android.view.Gravity;
import android.widget.*;
import com.google.android.gms.ads.*;

public class MainActivity extends Activity {

    LinearLayout root, content, nav;
    int navy = Color.rgb(18, 43, 82);
    int blue = Color.rgb(38, 105, 205);
    int bg = Color.rgb(245, 248, 253);
    int dark = Color.rgb(35, 47, 65);

    @Override
    public void onCreate(Bundle b) {
        super.onCreate(b);

        MobileAds.initialize(this, status -> {});

        root = new LinearLayout(this);
        root.setOrientation(1);
        root.setBackgroundColor(bg);

        LinearLayout header = new LinearLayout(this);
        header.setOrientation(1);
        header.setPadding(20, 22, 20, 20);
        header.setBackgroundColor(navy);

        TextView brand = new TextView(this);
        brand.setText("SMART CAREER HUB");
        brand.setTextColor(Color.WHITE);
        brand.setTextSize(21);
        brand.setTypeface(null, Typeface.BOLD);

        TextView subtitle = new TextView(this);
        subtitle.setText("Your Career. Your Future. | आपका भविष्य");
        subtitle.setTextColor(Color.rgb(210,225,250));
        subtitle.setTextSize(12);

        header.addView(brand);
        header.addView(subtitle);
        root.addView(header);

        ScrollView scroll = new ScrollView(this);
        content = new LinearLayout(this);
        content.setOrientation(1);
        content.setPadding(16, 16, 16, 20);
        scroll.addView(content);
        root.addView(scroll, new LinearLayout.LayoutParams(-1, 0, 1));

        nav = new LinearLayout(this);
        nav.setGravity(Gravity.CENTER);
        nav.setBackgroundColor(Color.WHITE);

        String[] tabs = {"Home", "Jobs", "Resume", "Learn", "Tools"};

        for (String tab : tabs) {
            Button b1 = new Button(this);
            b1.setText(tab);
            b1.setTextSize(10);
            b1.setAllCaps(false);
            b1.setTextColor(navy);
            nav.addView(b1, new LinearLayout.LayoutParams(0, -2, 1));
            b1.setOnClickListener(v -> showPage(tab));
        }

        root.addView(nav);

        AdView ad = new AdView(this);
        ad.setAdSize(AdSize.BANNER);
        ad.setAdUnitId("ca-app-pub-3940256099942544/6300978111");
        root.addView(ad, new LinearLayout.LayoutParams(-1, -2));
        ad.loadAd(new AdRequest.Builder().build());

        setContentView(root);
        showPage("Home");
    }

    void showPage(String page) {
        content.removeAllViews();

        if (page.equals("Home")) {
            heading("Welcome to Smart Career Hub");
            paragraph("Build your career with smart tools.\nअपने करियर को बेहतर बनाएँ।");

            card("📄 Resume Builder",
                 "Create a professional resume | अपना Resume बनाएँ",
                 () -> showPage("Resume"));

            card("💼 Job Search",
                 "Explore job search guidance | नौकरी खोजने की जानकारी",
                 () -> showPage("Jobs"));

            card("🎯 Interview Preparation",
                 "Practice interview questions | इंटरव्यू की तैयारी",
                 () -> showPage("Learn"));

            card("🧮 Career Tools",
                 "EMI calculator and useful tools | उपयोगी टूल",
                 () -> showPage("Tools"));

            card("⭐ Career Guidance",
                 "Learn skills and plan your career | करियर की योजना बनाएँ",
                 () -> new AlertDialog.Builder(this)
                     .setTitle("Career Guidance")
                     .setMessage("Set a clear career goal. Learn relevant skills, prepare your resume and verify every job before applying.\n\nअपना लक्ष्य तय करें, जरूरी कौशल सीखें और नौकरी की जानकारी आधिकारिक वेबसाइट से जाँचें।")
                     .setPositiveButton("OK", null).show());

        } else if (page.equals("Jobs")) {
            heading("Job Search | नौकरी खोजें");
            paragraph("Find opportunities through official portals. Vacancies must be checked on the employer's website.");

            card("🇮🇳 National Career Service",
                 "Government job and private job services",
                 () -> openUrl("https://www.ncs.gov.in/"));

            card("🏛️ UPSC",
                 "Civil services and official recruitment",
                 () -> openUrl("https://upsc.gov.in/"));

            card("🚆 Railway Recruitment",
                 "Official railway recruitment information",
                 () -> openUrl("https://www.rrbapply.gov.in/"));

            card("🏢 SSC",
                 "Staff Selection Commission",
                 () -> openUrl("https://ssc.gov.in/"));

            card("⚠️ Job Safety",
                 "Never pay money for a job offer. Verify the employer and vacancy before sharing documents.",
                 () -> new AlertDialog.Builder(this)
                     .setTitle("Job Safety")
                     .setMessage("किसी नौकरी के लिए registration fee या नौकरी पक्की करने के नाम पर पैसे न दें। आधिकारिक वेबसाइट पर जानकारी जाँचें।")
                     .setPositiveButton("OK", null).show());

        } else if (page.equals("Resume")) {
            heading("Resume Builder | रिज्यूमे बनाएँ");
            paragraph("Enter your details to create a resume preview.");

            EditText name = field("Full Name | पूरा नाम");
            EditText phone = field("Phone Number | मोबाइल नंबर");
            EditText email = field("Email Address | ईमेल");
            EditText education = field("Education | शिक्षा");
            EditText skills = field("Skills | कौशल");
            EditText experience = field("Experience | अनुभव");

            Button make = button("Generate Resume | Resume बनाएँ");
            content.addView(make);

            make.setOnClickListener(v -> {
                String result =
                    name.getText().toString() +
                    "\nPhone: " + phone.getText().toString() +
                    "\nEmail: " + email.getText().toString() +
                    "\n\nEDUCATION\n" + education.getText().toString() +
                    "\n\nSKILLS\n" + skills.getText().toString() +
                    "\n\nEXPERIENCE\n" + experience.getText().toString();

                new AlertDialog.Builder(this)
                    .setTitle("Resume Preview")
                    .setMessage(result)
                    .setPositiveButton("OK", null)
                    .show();
            });

            paragraph("Next improvement: PDF export and sharing.");

        } else if (page.equals("Learn")) {
            heading("Interview Preparation");
            paragraph("Practice common interview questions in Hindi and English.");

            qa("Tell me about yourself",
               "Introduce yourself, your education, skills and career goal.\nअपना परिचय, शिक्षा, कौशल और करियर लक्ष्य बताएँ।");

            qa("What are your strengths?",
               "Mention two or three strengths with real examples.\nअपनी दो या तीन खूबियाँ उदाहरण के साथ बताएँ।");

            qa("Why should we hire you?",
               "Explain your relevant skills and willingness to learn.\nअपनी उपयोगी स्किल और सीखने की इच्छा बताएँ।");

            qa("Where do you see yourself in 5 years?",
               "Talk about realistic career growth and learning.\nअपने करियर और सीखने के लक्ष्य बताएँ।");

            qa("What is your weakness?",
               "Mention a genuine area you are improving.\nऐसी कमी बताएँ जिस पर आप काम कर रहे हैं।");

        } else if (page.equals("Tools")) {
            heading("EMI Calculator | EMI कैलकुलेटर");

            EditText principal = field("Loan Amount (₹)");
            EditText rate = field("Annual Interest Rate (%)");
            EditText months = field("Duration in Months");

            Button calculate = button("Calculate EMI");
            content.addView(calculate);

            TextView result = new TextView(this);
            result.setTextSize(18);
            result.setTextColor(navy);
            result.setPadding(8, 18, 8, 18);
            content.addView(result);

            calculate.setOnClickListener(v -> {
                try {
                    double p = Double.parseDouble(principal.getText().toString());
                    double r = Double.parseDouble(rate.getText().toString()) / 1200;
                    int n = Integer.parseInt(months.getText().toString());

                    if (p <= 0 || r < 0 || n <= 0) throw new Exception();

                    double emi = r == 0 ? p/n :
                        p*r*Math.pow(1+r,n)/(Math.pow(1+r,n)-1);

                    result.setText(String.format(
                        "Monthly EMI: ₹%.2f\nTotal Payment: ₹%.2f",
                        emi, emi*n));

                } catch (Exception e) {
                    result.setText("Please enter valid details.\nकृपया सही जानकारी भरें।");
                }
            });

            paragraph("This is an estimate. Actual bank charges may differ.");
        }
    }

    void heading(String s) {
        TextView t = new TextView(this);
        t.setText(s);
        t.setTextSize(21);
        t.setTextColor(navy);
        t.setTypeface(null, Typeface.BOLD);
        t.setPadding(4, 8, 4, 12);
        content.addView(t);
    }

    void paragraph(String s) {
        TextView t = new TextView(this);
        t.setText(s);
        t.setTextSize(14);
        t.setTextColor(dark);
        t.setPadding(4, 4, 4, 14);
        content.addView(t);
    }

    void card(String title, String description, Runnable action) {
        LinearLayout box = new LinearLayout(this);
        box.setOrientation(1);
        box.setPadding(16, 15, 16, 15);
        box.setBackground(shape(Color.WHITE, 16));

        TextView h = new TextView(this);
        h.setText(title);
        h.setTextSize(17);
        h.setTextColor(blue);
        h.setTypeface(null, Typeface.BOLD);

        TextView d = new TextView(this);
        d.setText(description);
        d.setTextSize(13);
        d.setTextColor(dark);
        d.setPadding(0, 7, 0, 0);

        box.addView(h);
        box.addView(d);

        LinearLayout.LayoutParams lp =
            new LinearLayout.LayoutParams(-1, -2);
        lp.setMargins(0, 0, 0, 12);
        content.addView(box, lp);

        box.setOnClickListener(v -> action.run());
    }

    void qa(String question, String answer) {
        Button b = button(question);
        content.addView(b);
        b.setOnClickListener(v ->
            new AlertDialog.Builder(this)
                .setTitle(question)
                .setMessage(answer)
                .setPositiveButton("OK", null)
                .show());
    }

    EditText field(String hint) {
        EditText e = new EditText(this);
        e.setHint(hint);
        e.setTextSize(14);
        e.setSingleLine(true);
        e.setPadding(12, 8, 12, 8);
        e.setBackground(shape(Color.WHITE, 10));

        LinearLayout.LayoutParams lp =
            new LinearLayout.LayoutParams(-1, -2);
        lp.setMargins(0, 0, 0, 12);
        content.addView(e, lp);
        return e;
    }

    Button button(String s) {
        Button b = new Button(this);
        b.setText(s);
        b.setTextSize(13);
        b.setAllCaps(false);
        b.setTextColor(Color.WHITE);
        b.setBackgroundTintList(
            android.content.res.ColorStateList.valueOf(blue));
        return b;
    }

    GradientDrawable shape(int color, int radius) {
        GradientDrawable d = new GradientDrawable();
        d.setColor(color);
        d.setCornerRadius(radius);
        return d;
    }

    void openUrl(String url) {
        try {
            startActivity(new android.content.Intent(
                android.content.Intent.ACTION_VIEW,
                android.net.Uri.parse(url)));
        } catch (Exception e) {
            Toast.makeText(this, "Unable to open link", Toast.LENGTH_SHORT).show();
        }
    }
}
