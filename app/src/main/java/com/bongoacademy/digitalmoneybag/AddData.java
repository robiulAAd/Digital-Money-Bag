package com.bongoacademy.digitalmoneybag;
import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.TextView;
import android.widget.Toast;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

public class AddData extends AppCompatActivity {


    TextView tvTitle;
    EditText edammount,edreason;
    Button button;
    DatabaseHelper dbHelper;


    public static boolean EXPENSE = true;

    public double ammount;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.add_data);


        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });





        tvTitle=findViewById(R.id.tvTitle);
        edammount=findViewById(R.id.edammount);
        edreason=findViewById(R.id.edreason);
        button=findViewById(R.id.button);
        dbHelper =new DatabaseHelper(this);



        if (EXPENSE==true)tvTitle.setText("ADD Expense");
        else tvTitle.setText("ADD Income");


        button.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {





                String sAmmount = edammount.getText().toString();
                String reason = edreason.getText().toString();
              //  Double ammount = Double.parseDouble(sAmmount);







                        if (sAmmount.isEmpty()) {
                            Toast.makeText(AddData.this, "আপনার Amount এর ঘর টা ফিলাপ করুন\n\n", Toast.LENGTH_LONG).show();
                            return; // Stop execution if validation fails
                        } else if (reason.isEmpty()) {
                            Toast.makeText(AddData.this, "আপনার Reason এর ঘর টা ফিলাপ করুন\n\n", Toast.LENGTH_LONG).show();
                            return;
                        }

                        // double ammount;
                        try {
                            ammount = Double.parseDouble(sAmmount);
                        } catch (NumberFormatException e) {
                            Toast.makeText(AddData.this, "Invalid number format", Toast.LENGTH_LONG).show();
                            return; // Stop execution if number parsing fails
                        }






















                if (EXPENSE==true){

                    dbHelper.addExpense(ammount,reason);
                    tvTitle.setText("Expense Added");


                }else {


                    dbHelper.addIncome(ammount,reason);
                    tvTitle.setText("Income Added");


                }

















            }
        });











    }






    @Override
    public void onBackPressed() {
        super.onBackPressed();
    }
}