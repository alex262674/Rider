package com.rider.auto;
import android.app.*; import android.os.*; import android.content.*; import android.provider.Settings; import android.widget.*;
public class Main extends Activity {
 public void onCreate(Bundle b){super.onCreate(b); LinearLayout l=new LinearLayout(this); l.setOrientation(1); l.setPadding(32,40,32,32); TextView t=new TextView(this); t.setText("Rider Auto — آزمایشی\nابتدا سرویس دسترس‌پذیری را فعال کن. سپس بازی را باز کن و از دکمه شناور شروع کن.\nاین نسخه ممکن است در تشخیص مسیر خطا کند."); t.setTextSize(20); l.addView(t); Button a=new Button(this); a.setText("تنظیمات دسترس‌پذیری"); a.setOnClickListener(v->startActivity(new Intent(Settings.ACTION_ACCESSIBILITY_SETTINGS))); l.addView(a); Button stop=new Button(this); stop.setText("توقف"); stop.setOnClickListener(v->{if(Bot.instance!=null) Bot.instance.stopBot();}); l.addView(stop); setContentView(l); }
}
