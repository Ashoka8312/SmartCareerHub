
package com.smartcareerhub.app;

import android.app.*;
import android.os.*;
import android.content.*;
import android.graphics.*;
import android.graphics.drawable.GradientDrawable;
import android.graphics.pdf.PdfDocument;
import android.net.Uri;
import android.view.*;
import android.widget.*;
import com.google.android.gms.ads.*;
import java.io.OutputStream;
import java.util.Locale;

public class MainActivity extends Activity {

    LinearLayout root, content, nav;
    int navy=Color.rgb(18,42,82);
    int blue=Color.rgb(38,105,205);
    int pale=Color.rgb(241,246,253);
    int ink=Color.rgb(38,51,70);
    String language="Both";
    String lastPage="Home";

    EditText rName,rPhone,rEmail,rCity;
    EditText rObjective,rEducation,rSkills,rExperience;

    final int PDF_REQUEST=4101;

    int dp(float n){
        return (int)(n*getResources().getDisplayMetrics().density+.5f);
    }

    GradientDrawable shape(int color,int radius){
        GradientDrawable d=new GradientDrawable();
        d.setColor(color);
        d.setCornerRadius(dp(radius));
        return d;
    }

    LinearLayout column(){
        LinearLayout l=new LinearLayout(this);
        l.setOrientation(1);
        return l;
    }

    TextView txt(String s,int size,int color,boolean bold){
        TextView t=new TextView(this);
        t.setText(s);
        t.setTextSize(size);
        t.setTextColor(color);
        if(bold)t.setTypeface(null,1);
        return t;
    }

    @Override
    public void onCreate(Bundle b){
        super.onCreate(b);

        getWindow().setStatusBarColor(navy);
        getWindow().setNavigationBarColor(Color.WHITE);

        MobileAds.initialize(this,status->{});

        root=column();
        root.setBackgroundColor(pale);
        setContentView(root);

        LinearLayout header=new LinearLayout(this);
        header.setGravity(Gravity.CENTER_VERTICAL);
        header.setPadding(dp(16),dp(15),dp(12),dp(15));
        header.setBackgroundColor(navy);

        LinearLayout brand=column();
        brand.addView(txt("SMART CAREER HUB",19,Color.WHITE,true));
        brand.addView(txt("CAREER • SKILLS • GROWTH",10,0xFFD7E5FF,true));

        header.addView(brand,new LinearLayout.LayoutParams(0,-2,1));

        Button lang=new Button(this);
        lang.setText("हिं / EN");
        lang.setTextColor(Color.WHITE);
        lang.setTextSize(11);
        lang.setAllCaps(false);
        lang.setBackground(shape(blue,18));

        lang.setOnClickListener(v->{
            language=language.equals("Both")?"Hindi":
                    language.equals("Hindi")?"English":"Both";
            show(lastPage);
        });

        header.addView(lang);
        root.addView(header);

        ScrollView scroll=new ScrollView(this);
        content=column();
        content.setPadding(dp(15),dp(15),dp(15),dp(18));
        scroll.addView(content);

        root.addView(scroll,new LinearLayout.LayoutParams(-1,0,1));

        nav=new LinearLayout(this);
        nav.setBackgroundColor(Color.WHITE);
        nav.setPadding(dp(3),dp(7),dp(3),dp(7));
        root.addView(nav);

        addNav("Home","⌂");
        addNav("Resources","▣");
        addNav("Resume","▤");
        addNav("Interview","✦");
        addNav("Tools","⚙");

        show("Home");
    }

    void addNav(String name,String icon){
        LinearLayout item=column();
        item.setGravity(Gravity.CENTER);

        item.addView(txt(icon,20,blue,true));
        item.addView(txt(name,10,ink,true));

        item.setOnClickListener(v->show(name));

        nav.addView(item,new LinearLayout.LayoutParams(0,-2,1));
    }

    void heading(String title,String subtitle){
        content.removeAllViews();
        content.addView(txt(title,23,navy,true));

        TextView sub=txt(subtitle,12,0xFF69778B,false);
        sub.setPadding(0,dp(5),0,dp(15));
        content.addView(sub);
    }

    Button makeButton(String title){
        Button b=new Button(this);
        b.setText(title);
        b.setTextSize(12);
        b.setAllCaps(false);
        b.setTextColor(Color.WHITE);
        b.setBackground(shape(blue,12));
        return b;
    }

    void card(String icon,String title,String description,
              String action,Runnable task){

        LinearLayout box=column();
        box.setPadding(dp(14),dp(13),dp(14),dp(13));
        box.setBackground(shape(Color.WHITE,17));

        box.addView(txt(icon+"  "+title,16,navy,true));

        TextView desc=txt(description,12,ink,false);
        desc.setPadding(0,dp(8),0,dp(10));
        box.addView(desc);

        Button b=makeButton(action);
        b.setOnClickListener(v->task.run());
        box.addView(b);

        LinearLayout.LayoutParams p=
            new LinearLayout.LayoutParams(-1,-2);
        p.bottomMargin=dp(12);
        content.addView(box,p);
    }

    void show(String page){
        lastPage=page;

        if(page.equals("Home"))home();
        if(page.equals("Resources"))resources();
        if(page.equals("Resume"))resume();
        if(page.equals("Interview"))interview();
        if(page.equals("Tools"))tools();
    }

    void home(){
        heading("Build Your Career",
                "Learn • Prepare • Grow");

        LinearLayout hero=column();
        hero.setPadding(dp(18),dp(20),dp(18),dp(20));
        hero.setBackground(shape(navy,20));

        hero.addView(txt("YOUR FUTURE STARTS HERE",
                11,0xFFBFD6FF,true));

        hero.addView(txt("Make Your Next Career Move",
                21,Color.WHITE,true));

        TextView intro=txt(
            "Create a professional resume, prepare for interviews and learn useful skills.",
            13,Color.WHITE,false);

        intro.setPadding(0,dp(10),0,0);
        hero.addView(intro);
        content.addView(hero);

        card("▤","Resume Builder",
             "Create and download your professional PDF resume.",
             "Create Resume",()->show("Resume"));

        card("▣","Career Resources",
             "Official recruitment portals and application guidance.",
             "Explore Resources",()->show("Resources"));

        card("✦","Interview Preparation",
             "Common questions, answers and practice quiz.",
             "Start Practice",()->show("Interview"));

        card("⚙","Career Tools",
             "EMI calculator and digital safety.",
             "Open Tools",()->show("Tools"));

        addAd();
    }

    void addAd(){
        LinearLayout box=column();
        box.setPadding(dp(8),dp(8),dp(8),dp(8));
        box.setBackground(shape(Color.WHITE,12));

        box.addView(txt("ADVERTISEMENT",10,ink,true));

        AdView ad=new AdView(this);
        ad.setAdSize(AdSize.BANNER);
        ad.setAdUnitId(
            "ca-app-pub-1040230951031977/5616593958"
        );

        box.addView(ad,new LinearLayout.LayoutParams(-1,dp(50)));
        content.addView(box);

        ad.loadAd(new AdRequest.Builder().build());
    }

    void resources(){
        heading("Career Resources",
                "No live job listings or automatic job updates.");

        resource("National Career Service",
            "Government career and employment resources.",
            "https://www.ncs.gov.in/");

        resource("UPSC",
            "Official examination notifications.",
            "https://upsc.gov.in/");

        resource("SSC",
            "Staff Selection Commission official portal.",
            "https://ssc.gov.in/");

        resource("Railway Recruitment",
            "Official Railway recruitment portal.",
            "https://www.rrbcdg.gov.in/");

        card("✓","Application Safety",
            "Verify eligibility, dates and fees before applying.",
            "Safety Checklist",()->new AlertDialog.Builder(this)
                .setTitle("Safety Checklist")
                .setMessage(
                    "1. Verify the official notice.\n"+
                    "2. Check eligibility.\n"+
                    "3. Confirm application dates.\n"+
                    "4. Never share OTP or passwords.\n"+
                    "5. Save your application receipt.")
                .setPositiveButton("OK",null).show());
    }

    void resource(String title,String desc,String url){
        card("▣",title,desc,"Open Official Website",()->{
            try{
                startActivity(new Intent(
                    Intent.ACTION_VIEW,Uri.parse(url)));
            }catch(Exception e){
                Toast.makeText(this,"Browser unavailable",
                    Toast.LENGTH_SHORT).show();
            }
        });
    }

    EditText field(String title,String hint){
        TextView label=txt(title,12,navy,true);
        label.setPadding(0,dp(8),0,dp(4));
        content.addView(label);

        EditText e=new EditText(this);
        e.setTextSize(14);
        e.setHint(hint);
        e.setPadding(dp(12),dp(9),dp(12),dp(9));
        e.setBackground(shape(Color.WHITE,11));

        content.addView(e,new LinearLayout.LayoutParams(-1,-2));
        return e;
    }

    String value(EditText e){
        return e==null?"":e.getText().toString().trim();
    }

    void resume(){
        heading("Professional Resume Builder",
                "Fill your details and create a PDF.");

        rName=field("Full Name","Your full name");
        rPhone=field("Mobile Number","Phone number");
        rEmail=field("Email","Email address");
        rCity=field("City","City and state");
        rObjective=field("Career Objective","Your career goal");
        rEducation=field("Education","Qualification and year");
        rSkills=field("Skills","Your skills");
        rExperience=field("Experience","Work experience or Fresher");

        Button preview=makeButton("Preview Resume");
        content.addView(preview);
        preview.setOnClickListener(v->previewResume());

        Button download=makeButton("Download PDF");
        content.addView(download);
        download.setOnClickListener(v->savePDF());

        Button share=makeButton("Save and Share PDF");
        content.addView(share);
        share.setOnClickListener(v->savePDF());
    }

    String resumeText(){
        return value(rName)+"\n"+
            value(rCity)+"\n"+
            value(rPhone)+" | "+value(rEmail)+
            "\n\nCAREER OBJECTIVE\n"+value(rObjective)+
            "\n\nEDUCATION\n"+value(rEducation)+
            "\n\nSKILLS\n"+value(rSkills)+
            "\n\nEXPERIENCE\n"+value(rExperience);
    }

    boolean validResume(){
        if(value(rName).isEmpty()){
            rName.setError("Enter your name");
            return false;
        }
        if(value(rPhone).isEmpty()&&value(rEmail).isEmpty()){
            rEmail.setError("Enter phone or email");
            return false;
        }
        return true;
    }

    void previewResume(){
        if(!validResume())return;

        new AlertDialog.Builder(this)
            .setTitle("Resume Preview")
            .setMessage(resumeText())
            .setPositiveButton("Close",null)
            .show();
    }

    void savePDF(){
        if(!validResume())return;

        Intent i=new Intent(Intent.ACTION_CREATE_DOCUMENT);
        i.addCategory(Intent.CATEGORY_OPENABLE);
        i.setType("application/pdf");
        i.putExtra(Intent.EXTRA_TITLE,"SmartCareerHub_Resume.pdf");

        startActivityForResult(i,PDF_REQUEST);
    }

    @Override
    protected void onActivityResult(int request,int result,Intent data){
        super.onActivityResult(request,result,data);

        if(request==PDF_REQUEST&&result==RESULT_OK&&data!=null){
            Uri uri=data.getData();

            try{
                createPDF(uri);

                new AlertDialog.Builder(this)
                    .setTitle("Resume Saved")
                    .setMessage("PDF saved successfully. Share it now?")
                    .setPositiveButton("Share",(d,w)->sharePDF(uri))
                    .setNegativeButton("Done",null)
                    .show();

            }catch(Exception e){
                Toast.makeText(this,"PDF error: "+e.getMessage(),
                    Toast.LENGTH_LONG).show();
            }
        }
    }

    void createPDF(Uri uri)throws Exception{
        PdfDocument pdf=new PdfDocument();

        PdfDocument.PageInfo info=
            new PdfDocument.PageInfo.Builder(595,842,1).create();

        PdfDocument.Page page=pdf.startPage(info);
        Canvas canvas=page.getCanvas();
        Paint p=new Paint(3);

        p.setColor(navy);
        canvas.drawRect(0,0,595,145,p);

        p.setColor(Color.WHITE);
        p.setTextSize(27);
        p.setTypeface(Typeface.DEFAULT_BOLD);
        canvas.drawText(value(rName),40,58,p);

        p.setTextSize(12);
        p.setTypeface(Typeface.DEFAULT);
        canvas.drawText(value(rCity)+" | "+value(rPhone)+
            " | "+value(rEmail),40,88,p);

        String[] heads={
            "CAREER OBJECTIVE","EDUCATION","SKILLS","EXPERIENCE"
        };

        String[] vals={
            value(rObjective),value(rEducation),
            value(rSkills),value(rExperience)
        };

        float y=190;

        for(int i=0;i<heads.length;i++){
            p.setColor(blue);
            p.setTextSize(14);
            p.setTypeface(Typeface.DEFAULT_BOLD);
            canvas.drawText(heads[i],40,y,p);
            y+=24;

            p.setColor(ink);
            p.setTextSize(12);
            p.setTypeface(Typeface.DEFAULT);

            String[] lines=vals[i].split("\\n");
            for(String line:lines){
                canvas.drawText(line,40,y,p);
                y+=19;
            }
            y+=15;
        }

        pdf.finishPage(page);

        OutputStream out=getContentResolver().openOutputStream(uri);
        if(out==null)throw new Exception("File unavailable");

        pdf.writeTo(out);
        out.close();
        pdf.close();
    }

    void sharePDF(Uri uri){
        Intent i=new Intent(Intent.ACTION_SEND);
        i.setType("application/pdf");
        i.putExtra(Intent.EXTRA_STREAM,uri);
        i.addFlags(Intent.FLAG_GRANT_READ_URI_PERMISSION);
        startActivity(Intent.createChooser(i,"Share Resume"));
    }

    void interview(){
        heading("Interview Preparation",
                "Learn answers and practise.");

        question("Tell me about yourself",
            "Introduce your education, skills and strengths.");

        question("Why should we hire you?",
            "Explain your genuine skills and how you can contribute.");

        question("What are your strengths?",
            "Choose real strengths and give examples.");

        question("How do you handle pressure?",
            "Explain how you prioritise tasks and stay calm.");

        card("✓","Practice Quiz",
            "Test your interview readiness.",
            "Start Quiz",()->quiz(0,0));
    }

    void question(String q,String answer){
        card("Q",q,"Tap below to view a sample answer.",
            "View Answer",()->new AlertDialog.Builder(this)
                .setTitle(q).setMessage(answer)
                .setPositiveButton("OK",null).show());
    }

    String[] questions={
        "A good resume should be:",
        "Before applying, you should:",
        "A professional email should be:",
        "Interview answers should be:",
        "Should you share your OTP?"
    };

    String[][] options={
        {"Clear and relevant","Very long","Full of graphics"},
        {"Check eligibility","Pay an agent","Ignore dates"},
        {"Clear and respectful","Only emojis","Unclear"},
        {"Honest and specific","False answers","Unrelated"},
        {"Never","If asked","By phone"}
    };

    void quiz(int n,int score){
        if(n>=questions.length){
            new AlertDialog.Builder(this)
                .setTitle("Quiz Complete")
                .setMessage("Your Score: "+score+"/5")
                .setPositiveButton("Try Again",(d,w)->quiz(0,0))
                .setNegativeButton("Close",null).show();
            return;
        }

        LinearLayout box=column();
        box.addView(txt("Question "+(n+1)+"/5",12,blue,true));
        box.addView(txt(questions[n],16,navy,true));

        RadioGroup group=new RadioGroup(this);
        for(int j=0;j<3;j++){
            RadioButton rb=new RadioButton(this);
            rb.setId(j);
            rb.setText(options[n][j]);
            group.addView(rb);
        }
        box.addView(group);

        final int[] selected={-1};
        group.setOnCheckedChangeListener((g,id)->selected[0]=id);

        new AlertDialog.Builder(this)
            .setTitle("Practice Quiz")
            .setView(box)
            .setPositiveButton(n==4?"Finish":"Next",(d,w)->{
                if(selected[0]<0){
                    Toast.makeText(this,"Select an answer",
                        Toast.LENGTH_SHORT).show();
                    quiz(n,score);
                }else{
                    quiz(n+1,score+(selected[0]==0?1:0));
                }
            })
            .setNegativeButton("Cancel",null).show();
    }

    void tools(){
        heading("Career Tools",
                "Useful tools and application guidance.");

        card("₹","EMI Calculator",
            "Calculate monthly EMI and total interest.",
            "Open Calculator",this::emi);

        card("✓","Application Checklist",
            "Organise your application documents.",
            "Open Checklist",()->new AlertDialog.Builder(this)
                .setTitle("Application Checklist")
                .setMessage("□ Read official notice\n"+
                    "□ Check eligibility\n"+
                    "□ Prepare documents\n"+
                    "□ Review application\n"+
                    "□ Save receipt")
                .setPositiveButton("OK",null).show());

        card("盾","Digital Safety",
            "Protect your personal information.",
            "Safety Guide",()->new AlertDialog.Builder(this)
                .setTitle("Online Safety")
                .setMessage("Never share OTP, passwords, UPI PIN or card PIN. Use official websites. Avoid advance-fee job scams.")
                .setPositiveButton("OK",null).show());
    }

    EditText dialogField(LinearLayout box,String title,String hint){
        box.addView(txt(title,12,navy,true));
        EditText e=new EditText(this);
        e.setSingleLine(true);
        e.setInputType(8194);
        e.setHint(hint);
        box.addView(e);
        return e;
    }

    void emi(){
        LinearLayout box=column();

        EditText amount=dialogField(box,"Loan Amount","500000");
        EditText rate=dialogField(box,"Annual Interest Rate (%)","10");
        EditText months=dialogField(box,"Duration (Months)","60");

        new AlertDialog.Builder(this)
            .setTitle("EMI Calculator")
            .setView(box)
            .setPositiveButton("Calculate",(d,w)->{
                try{
                    double p=Double.parseDouble(amount.getText().toString());
                    double r=Double.parseDouble(rate.getText().toString())/1200;
                    int n=Integer.parseInt(months.getText().toString());

                    if(p<=0||r<0||n<=0)throw new Exception();

                    double emi=r==0?p/n:
                        p*r*Math.pow(1+r,n)/(Math.pow(1+r,n)-1);

                    String result=String.format(Locale.US,
                        "Monthly EMI: ₹%,.2f\nTotal Payment: ₹%,.2f\nTotal Interest: ₹%,.2f",
                        emi,emi*n,emi*n-p);

                    new AlertDialog.Builder(this)
                        .setTitle("EMI Result")
                        .setMessage(result)
                        .setPositiveButton("OK",null).show();

                }catch(Exception e){
                    Toast.makeText(this,"Enter valid details",
                        Toast.LENGTH_SHORT).show();
                }
            })
            .setNegativeButton("Cancel",null).show();
    }
}
