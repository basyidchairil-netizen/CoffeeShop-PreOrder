package com.example.coffeeshoppreorder;

import android.content.Intent;
import android.os.Bundle;
import android.widget.Button;
import android.widget.TextView;
import androidx.appcompat.app.AppCompatActivity;

public class OrderReceiptActivity extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_order_receipt);

        TextView tvQueueCode = findViewById(R.id.tvQueueCode);
        TextView tvReceiptName = findViewById(R.id.tvReceiptName);
        TextView tvReceiptMenu = findViewById(R.id.tvReceiptMenu);
        TextView tvReceiptServing = findViewById(R.id.tvReceiptServing);
        TextView tvReceiptAddons = findViewById(R.id.tvReceiptAddons);
        TextView tvReceiptSweetness = findViewById(R.id.tvReceiptSweetness);
        TextView tvReceiptNotes = findViewById(R.id.tvReceiptNotes);
        TextView tvReceiptTotalPrice = findViewById(R.id.tvReceiptTotalPrice);

        Button btnViewHistory = findViewById(R.id.btnViewHistory);
        Button btnBackToHome = findViewById(R.id.btnBackToHome);

        Intent intent = getIntent();
        long orderId = intent.getLongExtra("ORDER_ID", 1);
        String customerName = intent.getStringExtra("CUSTOMER_NAME");
        String menuItem = intent.getStringExtra("MENU_ITEM");
        String servingType = intent.getStringExtra("SERVING_TYPE");
        String addons = intent.getStringExtra("ADDONS");
        int sweetness = intent.getIntExtra("SWEETNESS", 50);
        String notes = intent.getStringExtra("NOTES");
        int totalPrice = intent.getIntExtra("TOTAL_PRICE", 0);

        tvQueueCode.setText(String.format("#%03d", orderId));
        tvReceiptName.setText(customerName != null ? customerName : "-");
        tvReceiptMenu.setText(menuItem != null ? menuItem : "-");
        tvReceiptServing.setText(servingType != null ? servingType : "-");
        tvReceiptAddons.setText(addons != null ? addons : "Tidak Ada");
        tvReceiptSweetness.setText(sweetness + "%");
        tvReceiptNotes.setText(notes != null && !notes.isEmpty() ? notes : "-");
        tvReceiptTotalPrice.setText("Rp " + String.format("%,d", totalPrice).replace(',', '.'));

        btnViewHistory.setOnClickListener(v -> {
            Intent historyIntent = new Intent(OrderReceiptActivity.this, OrderHistoryActivity.class);
            startActivity(historyIntent);
        });

        btnBackToHome.setOnClickListener(v -> {
            Intent homeIntent = new Intent(OrderReceiptActivity.this, MainActivity.class);
            homeIntent.addFlags(Intent.FLAG_ACTIVITY_CLEAR_TOP | Intent.FLAG_ACTIVITY_SINGLE_TOP);
            startActivity(homeIntent);
            finish();
        });
    }
}