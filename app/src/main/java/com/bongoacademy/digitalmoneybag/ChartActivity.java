package com.bongoacademy.digitalmoneybag;

import android.os.Bundle;
import android.widget.Toast;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

import com.github.mikephil.charting.charts.BarChart;
import com.github.mikephil.charting.charts.PieChart;
import com.github.mikephil.charting.data.BarData;
import com.github.mikephil.charting.data.BarDataSet;
import com.github.mikephil.charting.data.BarEntry;
import com.github.mikephil.charting.data.PieData;
import com.github.mikephil.charting.data.PieDataSet;
import com.github.mikephil.charting.data.PieEntry;
import com.github.mikephil.charting.utils.ColorTemplate;

import java.util.ArrayList;

public class ChartActivity extends AppCompatActivity {



    DatabaseHelper dbHelper;
    PieChart pieChart;
    BarChart barChart;



    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_chart);
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });


        pieChart = findViewById(R.id.pieChart);
        barChart = findViewById(R.id.barChart);
        dbHelper = new DatabaseHelper(this);

        loadChartData();


    }


        private void loadChartData() {
            double totalExpense = dbHelper.calculateTotalExpense();
            double totalIncome = dbHelper.calculateTotalIncome();

            if (totalExpense == 0 && totalIncome == 0) {
                Toast.makeText(this, "No data available!", Toast.LENGTH_SHORT).show();
                return;
            }

            ArrayList<PieEntry> pieEntries = new ArrayList<>();
            pieEntries.add(new PieEntry((float) totalIncome, "Income"));
            pieEntries.add(new PieEntry((float) totalExpense, "Expense"));

            PieDataSet pieDataSet = new PieDataSet(pieEntries, "Spending Overview");
            pieDataSet.setColors(ColorTemplate.COLORFUL_COLORS);
            pieDataSet.setValueTextSize(16f);
            PieData pieData = new PieData(pieDataSet);
            pieChart.setData(pieData);
            pieChart.invalidate();

            ArrayList<BarEntry> barEntries = new ArrayList<>();
            barEntries.add(new BarEntry(1, (float) totalIncome));
            barEntries.add(new BarEntry(2, (float) totalExpense));

            BarDataSet barDataSet = new BarDataSet(barEntries, "Income vs Expense");
            barDataSet.setColors(ColorTemplate.MATERIAL_COLORS);
            barDataSet.setValueTextSize(14f);
            BarData barData = new BarData(barDataSet);
            barChart.setData(barData);
            barChart.invalidate();







    }












}