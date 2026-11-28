package com.example.myapplicationj10;

import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.CheckBox;
import android.widget.EditText;
import android.widget.RadioGroup;
import android.widget.TextView;
import android.widget.Toast;
import android.widget.ToggleButton;

import androidx.appcompat.app.AppCompatActivity;

public class MainActivity extends AppCompatActivity {

    RadioGroup radioGroupSize;
    CheckBox cbCheese, cbPepperoni, cbMushrooms, cbOlives, cbBacon;
    ToggleButton toggleUrgent;
    EditText etQuantity;
    Button btnCalc, btnReset;
    TextView tvTotal, tvDetails;

    int MAX_DOP = 3;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        radioGroupSize = findViewById(R.id.radioGroupSize);
        cbCheese = findViewById(R.id.cbCheese);
        cbPepperoni = findViewById(R.id.cbPepperoni);
        cbMushrooms = findViewById(R.id.cbMushrooms);
        cbOlives = findViewById(R.id.cbOlives);
        cbBacon = findViewById(R.id.cbBacon);
        toggleUrgent = findViewById(R.id.toggleUrgent);
        etQuantity = findViewById(R.id.etQuantity);
        btnCalc = findViewById(R.id.btnCalc);
        btnReset = findViewById(R.id.btnReset);
        tvTotal = findViewById(R.id.tvTotal);
        tvDetails = findViewById(R.id.tvDetails);

        btnCalc.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                calculate();
            }
        });

        btnReset.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                reset();
            }
        });
    }

    private void calculate() {
        String qtyStr = etQuantity.getText().toString().trim();
        if (qtyStr.isEmpty()) {
            etQuantity.setError("Введите количество");
            return;
        }
        int qty = Integer.parseInt(qtyStr);
        if (qty < 1 || qty > 10) {
            etQuantity.setError("Количество от 1 до 10");
            return;
        }

        int dopCount = 0;
        int dopSum = 0;
        String dopText = "";

        if (cbCheese.isChecked()) {
            dopCount++;
            dopSum += 50;
            dopText += "сыр ";
        }
        if (cbPepperoni.isChecked()) {
            dopCount++;
            dopSum += 80;
            dopText += "пепперони ";
        }
        if (cbMushrooms.isChecked()) {
            dopCount++;
            dopSum += 60;
            dopText += "грибы ";
        }
        if (cbOlives.isChecked()) {
            dopCount++;
            dopSum += 40;
            dopText += "оливки ";
        }
        if (cbBacon.isChecked()) {
            dopCount++;
            dopSum += 90;
            dopText += "бекон ";
        }

        if (dopCount > MAX_DOP) {
            Toast.makeText(this, "Максимум 3 добавки", Toast.LENGTH_SHORT).show();
            return;
        }
        if (dopCount == 0) {
            dopText = "без добавок";
        }

        int sizeCm = 25;
        int sizePrice = 0;
        int checkedId = radioGroupSize.getCheckedRadioButtonId();
        if (checkedId == R.id.rb30) {
            sizeCm = 30;
            sizePrice = 100;
        } else if (checkedId == R.id.rb35) {
            sizeCm = 35;
            sizePrice = 200;
        }

        int urgentPrice = 0;
        String urgentText = "нет";
        if (toggleUrgent.isChecked()) {
            urgentPrice = 150;
            urgentText = "да";
        }

        int onePizza = 300 + sizePrice + dopSum + urgentPrice;
        int sum = onePizza * qty;
        double total = sum;
        String discountText = "без скидки";
        if (sum > 1500) {
            total = sum * 0.9;
            discountText = "скидка 10%";
        }

        tvTotal.setText("Итог: " + total + " руб.");
        tvDetails.setText("Заказ: пицца " + sizeCm + " см, добавки: " + dopText
                + ", срочно: " + urgentText
                + ", количество: " + qty
                + ", цена одной: " + onePizza
                + ", сумма: " + sum
                + ", " + discountText
                + ", к оплате: " + total + " руб.");
    }

    private void reset() {
        radioGroupSize.check(R.id.rb25);
        cbCheese.setChecked(false);
        cbPepperoni.setChecked(false);
        cbMushrooms.setChecked(false);
        cbOlives.setChecked(false);
        cbBacon.setChecked(false);
        toggleUrgent.setChecked(false);
        etQuantity.setText("");
        etQuantity.setError(null);
        tvTotal.setText("Итог: ");
        tvDetails.setText("");
    }
}