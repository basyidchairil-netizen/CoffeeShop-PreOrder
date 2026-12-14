package com.example.coffeeshoppreorder;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.AdapterView;
import android.widget.ArrayAdapter;
import android.widget.Button;
import android.widget.CheckBox;
import android.widget.ImageView;
import android.widget.RadioButton;
import android.widget.RadioGroup;
import android.widget.SeekBar;
import android.widget.Spinner;
import android.widget.TextView;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

import com.google.android.material.textfield.TextInputEditText;
import com.google.android.material.textfield.TextInputLayout;

import java.util.ArrayList;
import java.util.List;

public class OrderFormActivity extends AppCompatActivity {

    private TextInputLayout tilCustomerName, tilPin;
    private TextInputEditText etCustomerName, etPin, etNotes;
    private Spinner spinnerMenu;
    private RadioGroup rgServingType;
    private RadioButton rbDineIn;
    private CheckBox cbExtraShot, cbLessIce;
    private SeekBar seekBarSweetness;
    private TextView tvSweetnessValue, tvTotalPricePreview;

    private OrderDatabaseHelper databaseHelper;

    private final String[] menuItemsDisplay = {
            "Kopi Susu Gula Aren (Rp 18.000)",
            "Iced Americano (Rp 15.000)",
            "Matcha Latte (Rp 20.000)",
            "Caramel Macchiato (Rp 22.000)"
    };

    private final String[] menuNamesClean = {
            "Kopi Susu Gula Aren",
            "Iced Americano",
            "Matcha Latte",
            "Caramel Macchiato"
    };

    private final int[] menuPrices = {
            18000,
            15000,
            20000,
            22000
    };

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_order_form);

        databaseHelper = new OrderDatabaseHelper(this);

        ImageView btnBackFromForm = findViewById(R.id.btnBackFromForm);
        if (btnBackFromForm != null) {
            btnBackFromForm.setOnClickListener(v -> finish());
        }

        tilCustomerName = findViewById(R.id.tilCustomerName);
        tilPin = findViewById(R.id.tilPin);

        etCustomerName = findViewById(R.id.etCustomerName);
        etNotes = findViewById(R.id.etNotes);
        etPin = findViewById(R.id.etPin);

        spinnerMenu = findViewById(R.id.spinnerMenu);
        rgServingType = findViewById(R.id.rgServingType);
        rbDineIn = findViewById(R.id.rbDineIn);

        cbExtraShot = findViewById(R.id.cbExtraShot);
        cbLessIce = findViewById(R.id.cbLessIce);

        seekBarSweetness = findViewById(R.id.seekBarSweetness);
        tvSweetnessValue = findViewById(R.id.tvSweetnessValue);
        tvTotalPricePreview = findViewById(R.id.tvTotalPricePreview);

        Button btnSubmitOrder = findViewById(R.id.btnSubmitOrder);

        // Populate Spinner
        ArrayAdapter<String> adapter = new ArrayAdapter<>(
                this,
                android.R.layout.simple_spinner_item,
                menuItemsDisplay
        );
        adapter.setDropDownViewResource(android.R.layout.simple_spinner_dropdown_item);
        spinnerMenu.setAdapter(adapter);

        // Pre-select menu item from Intent if passed
        int selectedMenuIndex = getIntent().getIntExtra("MENU_INDEX", 0);
        if (selectedMenuIndex >= 0 && selectedMenuIndex < menuItemsDisplay.length) {
            spinnerMenu.setSelection(selectedMenuIndex);
        }

        // Update price when spinner selection changes
        spinnerMenu.setOnItemSelectedListener(new AdapterView.OnItemSelectedListener() {
            @Override
            public void onItemSelected(AdapterView<?> parent, View view, int position, long id) {
                updateTotalPricePreview();
            }

            @Override
            public void onNothingSelected(AdapterView<?> parent) {}
        });

        // Add-ons listener
        cbExtraShot.setOnCheckedChangeListener((buttonView, isChecked) -> updateTotalPricePreview());
        cbLessIce.setOnCheckedChangeListener((buttonView, isChecked) -> updateTotalPricePreview());

        // SeekBar Sweetness Listener
        seekBarSweetness.setOnSeekBarChangeListener(new SeekBar.OnSeekBarChangeListener() {
            @Override
            public void onProgressChanged(SeekBar seekBar, int progress, boolean fromUser) {
                tvSweetnessValue.setText("Level Gula: " + progress + "%");
            }

            @Override
            public void onStartTrackingTouch(SeekBar seekBar) {}

            @Override
            public void onStopTrackingTouch(SeekBar seekBar) {}
        });

        // Initial price preview
        updateTotalPricePreview();

        // Submit Button Click
        btnSubmitOrder.setOnClickListener(v -> submitOrder());
    }

    private int calculateTotalPrice() {
        int selectedPosition = spinnerMenu.getSelectedItemPosition();
        int basePrice = 0;
        if (selectedPosition >= 0 && selectedPosition < menuPrices.length) {
            basePrice = menuPrices[selectedPosition];
        }
        if (cbExtraShot.isChecked()) {
            basePrice += 5000;
        }
        return basePrice;
    }

    private void updateTotalPricePreview() {
        int total = calculateTotalPrice();
        tvTotalPricePreview.setText(formatRupiah(total));
    }

    private String formatRupiah(int price) {
        return "Rp " + String.format("%,d", price).replace(',', '.');
    }

    private void submitOrder() {
        String customerName = etCustomerName.getText() != null ? etCustomerName.getText().toString().trim() : "";
        String pin = etPin.getText() != null ? etPin.getText().toString().trim() : "";

        boolean isValid = true;

        if (customerName.isEmpty()) {
            tilCustomerName.setError("Nama Pemesan wajib diisi!");
            isValid = false;
        } else {
            tilCustomerName.setError(null);
        }

        if (pin.length() < 4 || pin.length() > 6) {
            tilPin.setError("PIN E-Wallet harus 4-6 digit!");
            isValid = false;
        } else {
            tilPin.setError(null);
        }

        if (!isValid) {
            return;
        }

        int selectedPosition = spinnerMenu.getSelectedItemPosition();
        String selectedMenu = menuNamesClean[selectedPosition];

        String servingType = (rbDineIn != null && rbDineIn.isChecked()) ? "Dine In" : "Take Away";

        List<String> addonsList = new ArrayList<>();
        if (cbExtraShot.isChecked()) {
            addonsList.add("Extra Espresso Shot (+Rp 5.000)");
        }
        if (cbLessIce.isChecked()) {
            addonsList.add("Less Ice");
        }
        String addonsStr = addonsList.isEmpty() ? "Tidak Ada" : String.join(", ", addonsList);

        int sweetness = seekBarSweetness.getProgress();
        String notes = etNotes.getText() != null ? etNotes.getText().toString().trim() : "";
        if (notes.isEmpty()) {
            notes = "-";
        }

        int totalPrice = calculateTotalPrice();

        // Insert to SQLite
        long orderId = databaseHelper.insertOrder(
                customerName,
                selectedMenu,
                servingType,
                addonsStr,
                sweetness,
                notes,
                totalPrice
        );

        if (orderId != -1) {
            Toast.makeText(this, "Pesanan berhasil disimpan!", Toast.LENGTH_SHORT).show();

            // Navigate to OrderReceiptActivity
            Intent intent = new Intent(OrderFormActivity.this, OrderReceiptActivity.class);
            intent.putExtra("ORDER_ID", orderId);
            intent.putExtra("CUSTOMER_NAME", customerName);
            intent.putExtra("MENU_ITEM", selectedMenu);
            intent.putExtra("SERVING_TYPE", servingType);
            intent.putExtra("ADDONS", addonsStr);
            intent.putExtra("SWEETNESS", sweetness);
            intent.putExtra("NOTES", notes);
            intent.putExtra("TOTAL_PRICE", totalPrice);
            startActivity(intent);
            finish();
        } else {
            Toast.makeText(this, "Gagal menyimpan pesanan ke database.", Toast.LENGTH_SHORT).show();
        }
    }
}