package com.famsup.worker;
import android.app.Activity;
import android.os.Bundle;
import android.content.Intent;
import android.content.SharedPreferences;
import android.net.Uri;
import android.view.View;
import android.widget.*;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.Locale;
public class MainActivity extends Activity {
 LinearLayout layout; TextView status; EditText amount; SharedPreferences prefs;
 String day(){return new SimpleDateFormat("yyyy-MM-dd",Locale.US).format(new Date());}
 public void onCreate(Bundle b){super.onCreate(b); prefs=getSharedPreferences("local",0); layout=new LinearLayout(this); layout.setOrientation(1); layout.setPadding(32,60,32,32); setContentView(layout);
 TextView title=new TextView(this); title.setText("FAMSUP ASSISTANT V1"); title.setTextSize(26); layout.addView(title);
 TextView info=new TextView(this); info.setText("Assistant local • tâches manuelles\nAucune connexion automatique au compte."); layout.addView(info);
 Button open=new Button(this); open.setText("Ouvrir FamsUp"); layout.addView(open); open.setOnClickListener(v->{try{Intent i=new Intent(Intent.ACTION_VIEW,Uri.parse("https://famsuptasks.com/dashboard")); startActivity(i);}catch(Exception e){Toast.makeText(this,"Navigateur indisponible",0).show();}});
 amount=new EditText(this); amount.setHint("Récompense validée en nairas (₦)"); amount.setInputType(8194); layout.addView(amount);
 Button add=new Button(this); add.setText("Ajouter au total du jour"); layout.addView(add); add.setOnClickListener(v->{try{float n=Float.parseFloat(amount.getText().toString()); if(!Float.isFinite(n)||n<=0)throw new Exception(); prefs.edit().putFloat(day(),prefs.getFloat(day(),0)+n).apply(); amount.setText(""); refresh();}catch(Exception e){amount.setError("Montant invalide");}});
 status=new TextView(this); status.setTextSize(22); layout.addView(status); refresh();
 Button reset=new Button(this); reset.setText("Effacer le total du jour"); layout.addView(reset); reset.setOnClickListener(v->new android.app.AlertDialog.Builder(this).setMessage("Effacer le total du jour ?").setNegativeButton("Annuler",null).setPositiveButton("Effacer",(d,w)->{prefs.edit().remove(day()).apply();refresh();}).show());
 }
 void refresh(){status.setText("Aujourd’hui : "+String.format(Locale.US,"%.2f",prefs.getFloat(day(),0))+" ₦");}
}
