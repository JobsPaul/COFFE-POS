package com.example.ynd_pos;

import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.GridLayoutManager;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import android.graphics.drawable.ColorDrawable;
import android.os.Bundle;
import android.view.Window;
import android.view.WindowManager;

import com.example.ynd_pos.AdapterView.RecyclerAdapterHoldBill;
import com.example.ynd_pos.AdapterView.RecyclerAdapterHoldBillDetail;
import com.example.ynd_pos.Model.ICallAdapterHoldBill;

import java.util.ArrayList;

public class HoldBillMenuActivity extends AppCompatActivity implements ICallAdapterHoldBill {

    RecyclerView recyclerView, recyclerViewDetail;
    RecyclerAdapterHoldBill recyclerAdapterHoldBill;
    RecyclerAdapterHoldBillDetail recyclerAdapterHoldBillDetail;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_hold_bill_menu);

        getSupportActionBar().hide();
        getSupportActionBar().setBackgroundDrawable(new ColorDrawable(getResources()
                .getColor(R.color.brown)));
        Window window = getWindow();
        window.addFlags(WindowManager.LayoutParams.FLAG_DRAWS_SYSTEM_BAR_BACKGROUNDS);
        window.clearFlags(WindowManager.LayoutParams.FLAG_TRANSLUCENT_STATUS);
        window.setStatusBarColor(getResources().getColor(R.color.brown));

        ArrayList<String> listTest = new ArrayList<String>();
        listTest.add("Volvo");
        listTest.add("BMW");
        listTest.add("Ford");
        listTest.add("Mazda");
        listTest.add("Volvo");
        listTest.add("BMW");
        listTest.add("Ford");
        listTest.add("Mazda");

//        ArrayList<String> listTestDetail = new ArrayList<String>();
//        listTestDetail.add("Volvo");
//        listTestDetail.add("BMW");
//        listTestDetail.add("Ford");
//        listTestDetail.add("Mazda");
//        listTestDetail.add("Volvo");
//        listTestDetail.add("BMW");
//        listTestDetail.add("Ford");
//        listTestDetail.add("Mazda");

        recyclerView = findViewById(R.id.listHoldBillRecyclerView);
        LinearLayoutManager llm = new LinearLayoutManager(this);
        recyclerAdapterHoldBill = new RecyclerAdapterHoldBill(listTest, HoldBillMenuActivity.this, this);
        llm.setOrientation(LinearLayoutManager.VERTICAL);
        recyclerView.setLayoutManager(llm);
//        recyclerView.setLayoutManager(new GridLayoutManager(this, 3));
        recyclerView.setAdapter(recyclerAdapterHoldBill);

//        recyclerViewDetail = findViewById(R.id.listHoldBillDetailRecyclerView);
//        LinearLayoutManager llm2 = new LinearLayoutManager(this);
//        recyclerAdapterHoldBillDetail = new RecyclerAdapterHoldBillDetail(listTestDetail, HoldBillMenuActivity.this);
//        llm2.setOrientation(LinearLayoutManager.VERTICAL);
//        recyclerViewDetail.setLayoutManager(llm2);
//        recyclerViewDetail.setAdapter(recyclerAdapterHoldBillDetail);
    }

    @Override
    public void onAdapterItemClick(ArrayList<String> item) {
        System.out.println("ควย : " + item);
        recyclerViewDetail = findViewById(R.id.listHoldBillDetailRecyclerView);
        LinearLayoutManager llm2 = new LinearLayoutManager(this);
        recyclerAdapterHoldBillDetail = new RecyclerAdapterHoldBillDetail(item, HoldBillMenuActivity.this);
        llm2.setOrientation(LinearLayoutManager.VERTICAL);
        recyclerViewDetail.setLayoutManager(llm2);
        recyclerViewDetail.setAdapter(recyclerAdapterHoldBillDetail);
    }
}