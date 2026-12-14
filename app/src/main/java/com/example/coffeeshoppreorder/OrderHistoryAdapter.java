package com.example.coffeeshoppreorder;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ArrayAdapter;
import android.widget.ImageView;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;

import java.util.List;

public class OrderHistoryAdapter extends ArrayAdapter<OrderDatabaseHelper.OrderItem> {

    public interface OnDeleteClickListener {
        void onDeleteClick(OrderDatabaseHelper.OrderItem item);
    }

    private final OnDeleteClickListener deleteClickListener;

    public OrderHistoryAdapter(@NonNull Context context, @NonNull List<OrderDatabaseHelper.OrderItem> orders, OnDeleteClickListener deleteClickListener) {
        super(context, 0, orders);
        this.deleteClickListener = deleteClickListener;
    }

    @NonNull
    @Override
    public View getView(int position, @Nullable View convertView, @NonNull ViewGroup parent) {
        View view = convertView;
        if (view == null) {
            view = LayoutInflater.from(getContext()).inflate(R.layout.item_order_history, parent, false);
        }

        OrderDatabaseHelper.OrderItem item = getItem(position);
        if (item != null) {
            TextView tvOrderId = view.findViewById(R.id.tvHistoryOrderId);
            TextView tvCustomerName = view.findViewById(R.id.tvHistoryCustomerName);
            TextView tvTotalPrice = view.findViewById(R.id.tvHistoryTotalPrice);
            TextView tvMenuAndServing = view.findViewById(R.id.tvHistoryMenuAndServing);
            TextView tvCustomizations = view.findViewById(R.id.tvHistoryCustomizations);
            TextView tvNotes = view.findViewById(R.id.tvHistoryNotes);
            ImageView btnDeleteOrder = view.findViewById(R.id.btnDeleteOrder);

            tvOrderId.setText(String.format("#%03d", item.id));
            tvCustomerName.setText(item.customerName);
            tvTotalPrice.setText("Rp " + String.format("%,d", item.totalPrice).replace(',', '.'));
            tvMenuAndServing.setText(item.menuItem + " • " + item.servingType);
            tvCustomizations.setText("Add-ons: " + item.addons + " • Gula: " + item.sweetness + "%");
            tvNotes.setText("Catatan: " + (item.notes != null ? item.notes : "-"));

            if (btnDeleteOrder != null) {
                btnDeleteOrder.setOnClickListener(v -> {
                    if (deleteClickListener != null) {
                        deleteClickListener.onDeleteClick(item);
                    }
                });
            }
        }

        return view;
    }
}