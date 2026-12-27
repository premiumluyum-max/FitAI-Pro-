package com.fitai.pro;
import android.app.*;import android.os.*;import android.content.*;import android.graphics.Color;import android.view.*;import android.widget.*;
public class MainActivity extends Activity {
 LinearLayout root; android.content.SharedPreferences prefs; int green=0xffa3e635; Handler h=new Handler(); int remaining=0; TextView timer;
 public void onCreate(Bundle b){super.onCreate(b);prefs=getSharedPreferences("fitness",0);home();}
 void page(String title){ScrollView s=new ScrollView(this);root=new LinearLayout(this);root.setOrientation(1);root.setPadding(24,40,24,40);root.setBackgroundColor(0xff101510);s.addView(root);setContentView(s);label(title,30);}
 TextView label(String t,int size){TextView v=new TextView(this);v.setText(t);v.setTextSize(size);v.setTextColor(Color.WHITE);v.setPadding(8,16,8,16);root.addView(v);return v;}
 void btn(String t,Runnable r){Button b=new Button(this);b.setText(t);b.setTextColor(Color.BLACK);b.setBackgroundTintList(android.content.res.ColorStateList.valueOf(green));root.addView(b);b.setOnClickListener(v->r.run());}
 void home(){page("FitAI PRO");label("Günlük fitness takibin",20);label("Su: "+prefs.getInt("water",0)+" ml  |  Kalori: "+prefs.getInt("cal",0)+" kcal",18);btn("Antrenman",()->workout());btn("Beslenme ve su",()->nutrition());btn("Gelişim",()->progress());btn("AI canlı destek",()->support());btn("Hesap bağlantıları",()->accounts());}
 void back(){btn("Ana ekran",()->home());}
 void workout(){page("Antrenman");label("Başlangıç • Evde",20);for(String x:new String[]{"Squat • 3 × 10","Duvar şınavı • 3 × 8","Glute bridge • 3 × 12","Plank • 3 × 20 sn"}){CheckBox c=new CheckBox(this);c.setText(x);c.setTextColor(Color.WHITE);root.addView(c);}timer=label("Dinlenme: 60 sn",24);btn("60 saniye başlat",()->{remaining=60;h.removeCallbacks(tick);h.post(tick);});back();}
 Runnable tick=new Runnable(){public void run(){if(timer!=null)timer.setText("Dinlenme: "+remaining+" sn");if(remaining>0){remaining--;h.postDelayed(this,1000);}}};
 EditText number(String hint){EditText e=new EditText(this);e.setHint(hint);e.setInputType(8194);root.addView(e);return e;}
 void nutrition(){page("Beslenme ve su");label("Su: "+prefs.getInt("water",0)+" ml",20);btn("+ 250 ml su",()->{prefs.edit().putInt("water",prefs.getInt("water",0)+250).apply();nutrition();});EditText e=number("Kalori (kcal)");btn("Kalori ekle",()->{try{int n=Integer.parseInt(e.getText().toString());if(n>=0)prefs.edit().putInt("cal",prefs.getInt("cal",0)+n).apply();nutrition();}catch(Exception ex){}});btn("Sayaçları sıfırla",()->{prefs.edit().remove("water").remove("cal").apply();nutrition();});back();}
 void progress(){page("Gelişim");label("Son kilo: "+prefs.getString("weight","Kayıt yok"),20);EditText e=number("Kilo (kg)");btn("Kaydet",()->{try{float n=Float.parseFloat(e.getText().toString());if(n>0&&n<500)prefs.edit().putString("weight",n+" kg").apply();progress();}catch(Exception ex){}});back();}
 void support(){page("AI canlı destek");label("Uygulama içi AI bağlantısı henüz etkin değil.",18);btn("ChatGPT web sitesini aç",()->startActivity(new Intent(Intent.ACTION_VIEW,android.net.Uri.parse("https://chatgpt.com/"))));back();}
 void accounts(){page("Hesap bağlantıları");label("Google ile giriş: yapılandırma bekleniyor.\nChatGPT hesabı: entegrasyon onayı bekleniyor.\nŞimdilik kayıtlar cihazda saklanır.",18);back();}
}