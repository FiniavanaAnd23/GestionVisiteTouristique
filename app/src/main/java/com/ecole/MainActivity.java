package com.ecole;

import androidx.appcompat.app.AppCompatActivity;
import androidx.cardview.widget.CardView;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;

public class MainActivity extends AppCompatActivity {

    private CardView visiteurCard;
    private CardView siteCard;
    private CardView visiterCard;
    private CardView effectifCard;
    private CardView montantCard;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

            this.visiteurCard = findViewById(R.id.visiteurCard);
            this.siteCard = findViewById(R.id.siteCard);
            this.visiterCard = findViewById(R.id.visiterCard);
            this.effectifCard = findViewById(R.id.effectifCard);
            this.montantCard = findViewById(R.id.montantCard);

            visiteurCard.setOnClickListener(new View.OnClickListener() {
                @Override
                public void onClick(View v) {
                    changePage(0);
                }
            });
            siteCard.setOnClickListener(new View.OnClickListener() {
                @Override
                public void onClick(View v) {
                    changePage(1);
                }
            });
            visiterCard.setOnClickListener(new View.OnClickListener() {
                @Override
                public void onClick(View v) {
                    changePage(2);
                }
            });
            effectifCard.setOnClickListener(new View.OnClickListener() {
                @Override
                public void onClick(View v) {
                    changePage(3);
                }
            });
            montantCard.setOnClickListener(new View.OnClickListener() {
                @Override
                public void onClick(View v) {
                    changePage(4);
                }
            });


        }
        public void changePage(Integer value){

            Intent intent = new Intent(MainActivity.this, AccueilActivity.class);
            intent.putExtra("name", "" + value);
            startActivity(intent);
    }
}