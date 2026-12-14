package com.example.coffeeshoppreorder;

import android.content.Intent;
import android.os.Bundle;
import android.widget.Button;
import androidx.appcompat.app.AppCompatActivity;
import com.google.android.material.button.MaterialButton;
import com.google.android.material.card.MaterialCardView;

public class MainActivity extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        MaterialCardView cardMenu1 = findViewById(R.id.cardMenu1);
        MaterialCardView cardMenu2 = findViewById(R.id.cardMenu2);
        MaterialCardView cardMenu3 = findViewById(R.id.cardMenu3);
        MaterialCardView btnHeaderHistory = findViewById(R.id.btnHeaderHistory);
        MaterialButton btnHeroOrder = findViewById(R.id.btnHeroOrder);
        Button btnOpenOrderForm = findViewById(R.id.btnOpenOrderForm);
        Button btnOpenHistory = findViewById(R.id.btnOpenHistory);

        cardMenu1.setOnClickListener(v -> openOrderForm(0));
        cardMenu2.setOnClickListener(v -> openOrderForm(1));
        cardMenu3.setOnClickListener(v -> openOrderForm(2));

        if (btnHeroOrder != null) {
            btnHeroOrder.setOnClickListener(v -> openOrderForm(0));
        }

        btnOpenOrderForm.setOnClickListener(v -> openOrderForm(0));

        Runnable openHistoryRunnable = () -> {
            Intent intent = new Intent(MainActivity.this, OrderHistoryActivity.class);
            startActivity(intent);
        };

        if (btnHeaderHistory != null) {
            btnHeaderHistory.setOnClickListener(v -> openHistoryRunnable.run());
        }

        btnOpenHistory.setOnClickListener(v -> openHistoryRunnable.run());
    }

    private void openOrderForm(int menuIndex) {
        Intent intent = new Intent(MainActivity.this, OrderFormActivity.class);
        intent.putExtra("MENU_INDEX", menuIndex);
        startActivity(intent);
    }
}