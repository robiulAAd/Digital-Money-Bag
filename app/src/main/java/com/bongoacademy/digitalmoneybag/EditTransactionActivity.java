package com.bongoacademy.digitalmoneybag;

import android.content.ContentValues;
import android.content.Intent;
import android.database.sqlite.SQLiteDatabase;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.Toast;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

public class EditTransactionActivity extends AppCompatActivity {


    EditText etAmount, etReason;
    Button btnUpdate;
    DatabaseHelper  dbHelper;;
    int transactionId;
    String tableName;


    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_edit_transaction);
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });




        etAmount = findViewById(R.id.etAmount);
        etReason = findViewById(R.id.etReason);
        btnUpdate = findViewById(R.id.btnUpdate);
        dbHelper = new DatabaseHelper(this);

        // Get data from Intent
        Intent intent = getIntent();
        transactionId = intent.getIntExtra("id", -1);
        tableName = intent.getStringExtra("table");
        double amount = intent.getDoubleExtra("amount", 0);
        String reason = intent.getStringExtra("reason");

        // Set data in EditText fields
        etAmount.setText(String.valueOf(amount));
        etReason.setText(reason);

        btnUpdate.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                updateTransaction();
            }
        });
    }

    private void updateTransaction() {
        double newAmount = Double.parseDouble(etAmount.getText().toString());
        String newReason = etReason.getText().toString();

        SQLiteDatabase db = dbHelper.getWritableDatabase();
        ContentValues values = new ContentValues();
        values.put("amount", newAmount);
        values.put("reason", newReason);

        int rowsUpdated = db.update(tableName, values, "id = ?", new String[]{String.valueOf(transactionId)});

        if (rowsUpdated > 0) {
            Toast.makeText(this, "Transaction Updated", Toast.LENGTH_SHORT).show();
            finish(); // Close activity
        } else {
            Toast.makeText(this, "Update Failed", Toast.LENGTH_SHORT).show();
        }







    }
}