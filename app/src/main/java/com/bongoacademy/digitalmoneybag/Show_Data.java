package com.bongoacademy.digitalmoneybag;

import android.content.Intent;
import android.database.Cursor;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.BaseAdapter;
import android.widget.Button;
import android.widget.ImageView;
import android.widget.ListView;
import android.widget.TextView;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

import java.util.ArrayList;
import java.util.HashMap;

public class Show_Data extends AppCompatActivity {


    TextView tvTitle;
    ListView listView;



    DatabaseHelper dbHelper;

    public static boolean EXPENSE = true;

    ArrayList<HashMap<String,String>>arrayList;
            HashMap<String,String>hashMap;




    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.show_data);
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });

        tvTitle=findViewById(R.id.tvTitle);
        listView=findViewById(R.id.listView);
        dbHelper=new DatabaseHelper(this);




        if (EXPENSE == true )tvTitle.setText("Showing All Expense");
        else tvTitle.setText("Showing All Income");



        loadData();





    }






    /////////////////===================================================================


    public void loadData(){


        Cursor cursor = null;

        if (EXPENSE==true)cursor = dbHelper.getAllExpense();
        else cursor = dbHelper.getAllIncome();



       // Cursor cursor = dbHelper.getAllExpense();
        if (cursor != null & cursor.getCount()>0) {

            arrayList = new ArrayList<>();

            while (cursor.moveToNext()) {

                int id = cursor.getInt(0);
                double amount = cursor.getDouble(1);
                String reason = cursor.getString(2);
                long time = cursor.getLong(3);
                //int id =cursor.getInt(1);

                hashMap = new HashMap<>();
                hashMap.put("id", "" + id);
                hashMap.put("amount", "" + amount);
                hashMap.put("reason", "" + reason);
                hashMap.put("time", String.valueOf(time));
                arrayList.add(hashMap);


                listView.setAdapter(new MyAdapter());

            }

        }else{
            tvTitle.append("\n\n No Data Found");
        }





    }






    /////////////////===================================================================



    public class MyAdapter extends BaseAdapter{


        @Override
        public int getCount() {
            return arrayList.size();
        }

        @Override
        public Object getItem(int position) {
            return null;
        }

        @Override
        public long getItemId(int position) {
            return 0;
        }

        @Override
        public View getView(int position, View convertView, ViewGroup parent) {

            LayoutInflater inflater = getLayoutInflater();
            View myView = inflater.inflate(R.layout.item,parent,false);


            ImageView image =myView.findViewById(R.id.image);
            TextView date =myView.findViewById(R.id.date);
            TextView tvReason =myView.findViewById(R.id.tvReason);
            TextView tvAmount =myView.findViewById(R.id.tvAmount);
            TextView tvDelet =myView.findViewById(R.id.tvDelet);
            TextView tvEdit = myView.findViewById(R.id.tvEdit);

            hashMap=arrayList.get(position);
            String id = hashMap.get("id");
            String amount = hashMap.get("amount");
            String reason = hashMap.get("reason");
            String time = hashMap.get("time");



            date.setText(DatabaseHelper.TimeFormatter.formatTimestamp(Long.parseLong(time)));

            tvReason.setText(reason);
            tvAmount.setText(amount);
           // date.setText(time);







            if (EXPENSE) {
                image.setImageResource(R.drawable.expense); // Replace with your expense image
            } else {
                image.setImageResource(R.drawable.income);  // Replace with your income image
            }




            tvEdit.setOnClickListener(new View.OnClickListener() {
                @Override
                public void onClick(View v) {
                    Intent intent = new Intent(Show_Data.this, EditTransactionActivity.class);
                    intent.putExtra("id", Integer.parseInt(id));
                    intent.putExtra("table", EXPENSE ? "expense" : "income");
                    intent.putExtra("amount", Double.parseDouble(amount));
                    intent.putExtra("reason", reason);
                    startActivity(intent);

                    loadData();
                }
            });


            tvDelet.setOnClickListener(new View.OnClickListener() {
                @Override
                public void onClick(View v) {

                    
                    if (EXPENSE==true){
                        dbHelper.deletbyExpense(id);
                    }else {
                        dbHelper.deletbyIncome(id);
                    }




                    loadData();

                }
            });









            return myView;
        }
    }











}