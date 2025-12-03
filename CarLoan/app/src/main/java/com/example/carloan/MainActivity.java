package com.example.carloan;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.TextView;

import androidx.appcompat.app.ActionBarDrawerToggle;
import androidx.appcompat.app.AppCompatActivity;
import androidx.appcompat.widget.Toolbar;
import androidx.drawerlayout.widget.DrawerLayout;
import com.google.android.material.navigation.NavigationView;

public class MainActivity extends AppCompatActivity {

    private EditText vehiclePrice, downPayment, loanPeriod, interestRate;
    private TextView loanAmount, totalInterest, totalPayment, monthlyPayment;
    private DrawerLayout drawerLayout;
    private ActionBarDrawerToggle toggle;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        // Initialize UI elements
        vehiclePrice = findViewById(R.id.vehicle_price);
        downPayment = findViewById(R.id.down_payment);
        loanPeriod = findViewById(R.id.loan_period);
        interestRate = findViewById(R.id.interest_rate);
        loanAmount = findViewById(R.id.loan_amount);
        totalInterest = findViewById(R.id.total_interest);
        totalPayment = findViewById(R.id.total_payment);
        monthlyPayment = findViewById(R.id.monthly_payment);
        Button calculateButton = findViewById(R.id.calculate_button);

        // Set up toolbar
        Toolbar toolbar = findViewById(R.id.toolbar2);
        setSupportActionBar(toolbar);

        Button homeBtn = findViewById(R.id.button1);
        Button aboutBtn = findViewById(R.id.button2);

        homeBtn.setOnClickListener(v -> {
        });

        aboutBtn.setOnClickListener(v -> {
            startActivity(new Intent(MainActivity.this, AboutActivity.class));
        });



        // Handle calculate button click
        calculateButton.setOnClickListener(v -> {
            // Get inputs
            double vehiclePriceVal = Double.parseDouble(vehiclePrice.getText().toString());
            double downPaymentVal = Double.parseDouble(downPayment.getText().toString());
            int loanPeriodVal = Integer.parseInt(loanPeriod.getText().toString());
            double interestRateVal = Double.parseDouble(interestRate.getText().toString());

            // Perform calculations
            double loanAmountVal = vehiclePriceVal - downPaymentVal;
            double totalInterestVal = loanAmountVal * (interestRateVal / 100) * loanPeriodVal;
            double totalPaymentVal = loanAmountVal + totalInterestVal;
            double monthlyPaymentVal = totalPaymentVal / (loanPeriodVal * 12);

            // Display results
            loanAmount.setText("Loan Amount: RM" + loanAmountVal);
            totalInterest.setText("Total Interest: RM" + totalInterestVal);
            totalPayment.setText("Total Payment: RM" + totalPaymentVal);
            monthlyPayment.setText("Monthly Payment: RM" + monthlyPaymentVal);
        });
    }
}
