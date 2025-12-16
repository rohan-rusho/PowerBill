package com.app.powerbill;

import android.os.Bundle;
import androidx.appcompat.app.AppCompatActivity;
import androidx.cardview.widget.CardView;
import androidx.appcompat.widget.AppCompatButton;
import android.view.View;
import android.widget.EditText;
import android.widget.TextView;
import android.widget.Toast;
import android.content.ClipboardManager;
import android.content.ClipData;
import android.content.Context;
import android.content.Intent;

public class MainActivity extends AppCompatActivity {

    private EditText editTextUnits, editTextRate;
    private AppCompatButton btnCalculate, btnCopy, btnShare, btnReset;
    private CardView resultCard;
    private TextView textPowerBillResult;
    private String resultText = "";

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        editTextUnits = findViewById(R.id.editTextUnits);
        editTextRate = findViewById(R.id.editTextRate);
        btnCalculate = findViewById(R.id.btnCalculateBill);
        btnCopy = findViewById(R.id.btnCopyBill);
        btnShare = findViewById(R.id.btnShareBill);
        btnReset = findViewById(R.id.btnResetBill);
        resultCard = findViewById(R.id.resultCardPowerBill);
        textPowerBillResult = findViewById(R.id.textPowerBillResult);

        resultCard.setVisibility(View.VISIBLE);
        textPowerBillResult.setText("Bill amount will appear here.");
        btnCopy.setVisibility(View.GONE);
        btnShare.setVisibility(View.GONE);

        btnCalculate.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                calculateBill();
            }
        });

        btnCopy.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                copyResult();
            }
        });

        btnShare.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                shareResult();
            }
        });

        btnReset.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                resetFields();
            }
        });
    }

    private void calculateBill() {
        String unitsStr = editTextUnits.getText().toString().trim();
        String rateStr = editTextRate.getText().toString().trim();

        if (unitsStr.isEmpty() || rateStr.isEmpty()) {
            Toast.makeText(this, "Enter units consumed and rate.", Toast.LENGTH_SHORT).show();
            return;
        }

        double units, rate;
        try {
            units = Double.parseDouble(unitsStr.replaceAll("[^0-9.]", ""));
            rate = Double.parseDouble(rateStr.replaceAll("[^0-9.]", ""));
        } catch (Exception e) {
            Toast.makeText(this, "Enter valid numbers.", Toast.LENGTH_SHORT).show();
            return;
        }

        double bill = units * rate;
        resultText = String.format("Bill: %.2f", bill);
        textPowerBillResult.setText(resultText);
        btnCopy.setVisibility(View.VISIBLE);
        btnShare.setVisibility(View.VISIBLE);
    }

    private void copyResult() {
        if (resultText.isEmpty()) return;
        ClipboardManager clipboard = (ClipboardManager) getSystemService(Context.CLIPBOARD_SERVICE);
        ClipData clip = ClipData.newPlainText("PowerBill Result", resultText);
        clipboard.setPrimaryClip(clip);
        Toast.makeText(this, "Copied!", Toast.LENGTH_SHORT).show();
    }

    private void shareResult() {
        if (resultText.isEmpty()) return;
        Intent shareIntent = new Intent(Intent.ACTION_SEND);
        shareIntent.setType("text/plain");
        shareIntent.putExtra(Intent.EXTRA_TEXT, resultText);
        startActivity(Intent.createChooser(shareIntent, "Share Result"));
    }

    private void resetFields() {
        editTextUnits.setText("");
        editTextRate.setText("");
        resultText = "";
        textPowerBillResult.setText("Bill amount will appear here.");
        btnCopy.setVisibility(View.GONE);
        btnShare.setVisibility(View.GONE);
    }
}