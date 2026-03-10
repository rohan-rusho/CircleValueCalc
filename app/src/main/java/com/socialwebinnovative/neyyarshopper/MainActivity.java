package com.socialwebinnovative.neyyarshopper;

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
import java.util.Locale;

public class MainActivity extends AppCompatActivity {

    private EditText editTextRadius, editTextDiameter;
    private AppCompatButton btnCalculate, btnCopy, btnShare, btnReset;
    private CardView resultCard;
    private TextView textResult;
    private String resultText = "";

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        editTextRadius = findViewById(R.id.editTextRadius);
        editTextDiameter = findViewById(R.id.editTextDiameter);
        btnCalculate = findViewById(R.id.btnCalculate);
        btnCopy = findViewById(R.id.btnCopy);
        btnShare = findViewById(R.id.btnShare);
        btnReset = findViewById(R.id.btnReset);
        resultCard = findViewById(R.id.resultCard);
        textResult = findViewById(R.id.textResult);

        resultCard.setVisibility(View.VISIBLE);
        textResult.setText("Circle area will appear here.");
        btnCopy.setVisibility(View.GONE);
        btnShare.setVisibility(View.GONE);

        btnCalculate.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                calculateArea();
            }
        });

        btnCopy.setOnClickListener(v -> copyResult());
        btnShare.setOnClickListener(v -> shareResult());
        btnReset.setOnClickListener(v -> resetFields());
    }

    private void calculateArea() {
        String radiusStr = editTextRadius.getText().toString().trim();
        String diameterStr = editTextDiameter.getText().toString().trim();

        double radius = -1;

        if (!radiusStr.isEmpty() && !diameterStr.isEmpty()) {
            Toast.makeText(this, "Enter either radius OR diameter, not both.", Toast.LENGTH_SHORT).show();
            btnCopy.setVisibility(View.GONE);
            btnShare.setVisibility(View.GONE);
            resultText = "";
            textResult.setText("Circle area will appear here.");
            return;
        }
        try {
            if (!radiusStr.isEmpty()) {
                radius = Double.parseDouble(radiusStr);
            } else if (!diameterStr.isEmpty()) {
                double diameter = Double.parseDouble(diameterStr);
                radius = diameter / 2.0;
            } else {
                Toast.makeText(this, "Enter radius or diameter.", Toast.LENGTH_SHORT).show();
                btnCopy.setVisibility(View.GONE);
                btnShare.setVisibility(View.GONE);
                resultText = "";
                textResult.setText("Circle area will appear here.");
                return;
            }

            if (radius < 0) {
                resultText = "Radius must be ≥ 0.";
            } else {
                double area = Math.PI * radius * radius;
                resultText = String.format(Locale.US, "Circle area: %.4f", area);
            }
            textResult.setText(resultText);
            btnCopy.setVisibility(View.VISIBLE);
            btnShare.setVisibility(View.VISIBLE);
        } catch (NumberFormatException e) {
            Toast.makeText(this, "Input valid numbers only.", Toast.LENGTH_SHORT).show();
            btnCopy.setVisibility(View.GONE);
            btnShare.setVisibility(View.GONE);
        }
    }

    private void copyResult() {
        if (resultText.isEmpty()) return;
        ClipboardManager clipboard = (ClipboardManager) getSystemService(Context.CLIPBOARD_SERVICE);
        ClipData clip = ClipData.newPlainText("CircleValueCalc Result", resultText);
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
        editTextRadius.setText("");
        editTextDiameter.setText("");
        resultText = "";
        textResult.setText("Circle area will appear here.");
        btnCopy.setVisibility(View.GONE);
        btnShare.setVisibility(View.GONE);
    }
}