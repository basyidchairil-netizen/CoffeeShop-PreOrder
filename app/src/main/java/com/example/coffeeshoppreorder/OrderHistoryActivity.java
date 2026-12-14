package com.example.coffeeshoppreorder;

import android.content.Intent;
import android.os.Bundle;
import android.widget.Button;
import android.widget.ListView;
import android.widget.Toast;

import androidx.appcompat.app.AlertDialog;
import androidx.appcompat.app.AppCompatActivity;

import java.util.List;

public class OrderHistoryActivity extends AppCompatActivity {

    private ListView listViewOrders;
    private OrderDatabaseHelper databaseHelper;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_order_history);

        databaseHelper = new OrderDatabaseHelper(this);

        listViewOrders = findViewById(R.id.listViewOrders);
        android.view.View tvEmptyState = findViewById(R.id.tvEmptyState);
        Button btnBackToHomeFromHistory = findViewById(R.id.btnBackToHomeFromHistory);

        if (tvEmptyState != null) {
            listViewOrders.setEmptyView(tvEmptyState);
        }

        if (btnBackToHomeFromHistory != null) {
            btnBackToHomeFromHistory.setOnClickListener(v -> {
                Intent intent = new Intent(OrderHistoryActivity.this, MainActivity.class);
                intent.addFlags(Intent.FLAG_ACTIVITY_CLEAR_TOP | Intent.FLAG_ACTIVITY_SINGLE_TOP);
                startActivity(intent);
                finish();
            });
        }

        listViewOrders.setOnItemClickListener((parent, view, position, id) -> {
            OrderDatabaseHelper.OrderItem selectedOrder = (OrderDatabaseHelper.OrderItem) parent.getItemAtPosition(position);
            if (selectedOrder != null) {
                showDeleteConfirmationDialog(selectedOrder);
            }
        });

        loadOrders();
    }

    private void loadOrders() {
        List<OrderDatabaseHelper.OrderItem> orderList = databaseHelper.getAllOrders();
        OrderHistoryAdapter adapter = new OrderHistoryAdapter(this, orderList, this::showDeleteConfirmationDialog);
        listViewOrders.setAdapter(adapter);
    }

    private void showDeleteConfirmationDialog(OrderDatabaseHelper.OrderItem order) {
        new AlertDialog.Builder(this)
                .setTitle("Hapus Pesanan")
                .setMessage("Apakah Anda yakin ingin menghapus pesanan #" + String.format("%03d", order.id) + " (" + order.customerName + ")?")
                .setPositiveButton("Hapus", (dialog, which) -> {
                    int rowsDeleted = databaseHelper.deleteOrderById(order.id);
                    if (rowsDeleted > 0) {
                        Toast.makeText(OrderHistoryActivity.this, "Pesanan berhasil dihapus", Toast.LENGTH_SHORT).show();
                        loadOrders();
                    } else {
                        Toast.makeText(OrderHistoryActivity.this, "Gagal menghapus pesanan", Toast.LENGTH_SHORT).show();
                    }
                })
                .setNegativeButton("Batal", null)
                .show();
    }

    @Override
    protected void onResume() {
        super.onResume();
        loadOrders();
    }
}