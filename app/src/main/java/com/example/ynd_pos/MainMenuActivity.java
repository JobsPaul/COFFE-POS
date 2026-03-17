package com.example.ynd_pos;

import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import android.app.Dialog;
import android.content.Intent;
import android.graphics.drawable.ColorDrawable;
import android.os.Bundle;
import android.view.View;
import android.view.Window;
import android.view.WindowManager;
import android.widget.ImageButton;

import com.example.ynd_pos.AdapterView.RecyclerAdapterHoldBill;
import com.example.ynd_pos.AdapterView.RecyclerAdapterHoldBillDetail;
import com.example.ynd_pos.AdapterView.RecyclerAdapterPaymentOrder;
import com.example.ynd_pos.Model.ICallAdapterHoldBill;

import java.util.ArrayList;

public class MainMenuActivity extends AppCompatActivity {

    ImageButton imageButtonCoffeeMenu, imageButtonOtherMenu;
    RecyclerView recyclerView, recyclerViewDetail;
    RecyclerAdapterPaymentOrder recyclerAdapterPaymentOrder;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main_menu);

        getSupportActionBar().hide();
        getSupportActionBar().setBackgroundDrawable(new ColorDrawable(getResources()
                .getColor(R.color.brown)));
        Window window = getWindow();
        window.addFlags(WindowManager.LayoutParams.FLAG_DRAWS_SYSTEM_BAR_BACKGROUNDS);
        window.clearFlags(WindowManager.LayoutParams.FLAG_TRANSLUCENT_STATUS);
        window.setStatusBarColor(getResources().getColor(R.color.brown));

        imageButtonCoffeeMenu = findViewById(R.id.imageButtonMenuCoffee);
        imageButtonCoffeeMenu.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
//                final Dialog dialog = new Dialog(MainMenuActivity.this);
//                dialog.requestWindowFeature(Window.FEATURE_NO_TITLE);
//                dialog.setCancelable(true);
//                dialog.setContentView(R.layout.alert_dialog_payment_order);
//
//                recyclerView = dialog.findViewById(R.id.listPayBillRecyclerView);
//
//                dialog.show();

                ArrayList<String> listTest = new ArrayList<String>();
                listTest.add("Volvo");
                listTest.add("BMW");
                listTest.add("Ford");
                listTest.add("Mazda");
                listTest.add("Volvo");
                listTest.add("BMW");
                listTest.add("Ford");
                listTest.add("Mazda");

                Intent goToProductOrderMenu = new Intent(MainMenuActivity.this, ProductOrderMenuActivity.class);
                startActivity(goToProductOrderMenu);

//                LinearLayoutManager llm = new LinearLayoutManager(MainMenuActivity.this);
//                recyclerAdapterPaymentOrder = new RecyclerAdapterPaymentOrder(listTest, MainMenuActivity.this);
//                llm.setOrientation(LinearLayoutManager.VERTICAL);
//                recyclerView.setLayoutManager(llm);
//                recyclerView.setAdapter(recyclerAdapterPaymentOrder);
            }
        });

        imageButtonOtherMenu = findViewById(R.id.imageButton7);
        imageButtonOtherMenu.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                final Dialog dialog = new Dialog(MainMenuActivity.this);
                dialog.requestWindowFeature(Window.FEATURE_NO_TITLE);
                dialog.setCancelable(true);
                dialog.setContentView(R.layout.alert_dialog_choice);

                dialog.show();
            }
        });
    }
}