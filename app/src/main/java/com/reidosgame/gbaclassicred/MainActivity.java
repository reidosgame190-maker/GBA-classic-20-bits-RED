package com.reidosgame.gbaclassicred;

import android.app.Activity;
import android.os.Bundle;
import android.graphics.Color;
import android.view.Gravity;
import android.widget.*;

public class MainActivity extends Activity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);

        LinearLayout tela = new LinearLayout(this);
        tela.setOrientation(LinearLayout.VERTICAL);
        tela.setGravity(Gravity.CENTER);
        tela.setPadding(20,20,20,20);
        tela.setBackgroundColor(Color.rgb(120,0,0));

        TextView titulo = new TextView(this);
        titulo.setText("GBA CLASSIC RED");
        titulo.setTextSize(28);
        titulo.setTextColor(Color.WHITE);
        titulo.setGravity(Gravity.CENTER);

        TextView visor = new TextView(this);
        visor.setText("INSIRA SUA ROM GBA");
        visor.setTextSize(20);
        visor.setTextColor(Color.BLACK);
        visor.setGravity(Gravity.CENTER);
        visor.setBackgroundColor(Color.LTGRAY);

        Button abrir = new Button(this);
        abrir.setText("ABRIR JOGO");

        abrir.setOnClickListener(v -> {
            Toast.makeText(this,
                "Seletor de jogos em breve!",
                Toast.LENGTH_SHORT).show();
        });

        tela.addView(titulo);
        tela.addView(visor,
            new LinearLayout.LayoutParams(-1,300));
        tela.addView(abrir);

        setContentView(tela);
    }
}
