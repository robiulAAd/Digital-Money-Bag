package com.bongoacademy.digitalmoneybag;

import androidx.appcompat.app.AppCompatActivity;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.RelativeLayout;
import android.widget.TextView;

public class MainActivity extends AppCompatActivity {


    TextView tvFinalBalance,tvTotalExpense,tvAddExpense,tvShowAllDataExpanse,tvTotalIncome,tvAddIncome,tvShowAllDataIncome;


    RelativeLayout layExpense,layIncome;


    DatabaseHelper dbHelper;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);



        layExpense = findViewById(R.id.layExpense);
        layIncome = findViewById(R.id.layIncome);
        tvFinalBalance = findViewById(R.id.tvFinalBalance);
        tvTotalExpense = findViewById(R.id.tvTotalExpense);
        tvAddExpense = findViewById(R.id.tvAddExpense);
        tvShowAllDataExpanse = findViewById(R.id.tvShowAllDataExpanse);
        tvTotalIncome = findViewById(R.id.tvTotalIncome);
        tvAddIncome = findViewById(R.id.tvAddIncome);
        tvShowAllDataIncome = findViewById(R.id.tvShowAllDataIncome);
        dbHelper = new DatabaseHelper(this);





        layExpense.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {

                AddData.EXPENSE=true;
                startActivity(new Intent(MainActivity.this, ChartActivity.class));


            }
        });



        layIncome.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {

                AddData.EXPENSE=true;
                startActivity(new Intent(MainActivity.this, ChartActivity.class));


            }
        });





        tvAddExpense.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {

                AddData.EXPENSE=true;
                startActivity(new Intent(MainActivity.this, AddData.class));


            }
        });



        tvAddIncome.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {

                AddData.EXPENSE = false ;
                startActivity(new Intent(MainActivity.this, AddData.class));


            }
        });


        tvShowAllDataExpanse.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {

                Show_Data.EXPENSE = true;
                startActivity(new Intent(MainActivity.this, Show_Data.class));

            }
        });


        tvShowAllDataIncome.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {

                Show_Data.EXPENSE = false;
                startActivity(new Intent(MainActivity.this, Show_Data.class));

            }
        });














    }

    public void updateUi(){

        tvTotalExpense.setText("BDT" + dbHelper.calculateTotalExpense() );
        tvTotalIncome.setText("BDT" + dbHelper.calculateTotalIncome() );

        double blance =dbHelper.calculateTotalIncome()-dbHelper.calculateTotalExpense();

        tvFinalBalance.setText("BDT" + blance);


    }

    @Override
    protected void onPostResume() {
        super.onPostResume();

        updateUi();
    }


//===================================================================
}