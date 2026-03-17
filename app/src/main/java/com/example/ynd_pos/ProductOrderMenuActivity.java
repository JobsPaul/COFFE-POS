package com.example.ynd_pos;

import androidx.appcompat.app.AppCompatActivity;
import androidx.fragment.app.FragmentManager;
import androidx.fragment.app.FragmentTransaction;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import androidx.viewpager.widget.ViewPager;
import androidx.viewpager2.widget.ViewPager2;

import android.annotation.SuppressLint;
import android.app.Dialog;
import android.content.Intent;
import android.graphics.drawable.ColorDrawable;
import android.os.Bundle;
import android.view.View;
import android.view.Window;
import android.view.WindowManager;
import android.widget.Button;
import android.widget.TableLayout;

import com.example.ynd_pos.AdapterView.RecyclerAdapterHoldBill;
import com.example.ynd_pos.AdapterView.RecyclerAdapterHoldBillDetail;
import com.example.ynd_pos.AdapterView.RecyclerAdapterPaymentOrder;
import com.example.ynd_pos.AdapterView.RecyclerAdapterProduct;
import com.example.ynd_pos.AdapterView.RecyclerAdapterProductDetail;
import com.example.ynd_pos.Fragment.CoffeeProductFragment;
import com.example.ynd_pos.Fragment.ProductDetailFragment;
import com.example.ynd_pos.Fragment.ProductDetailFragmentAdapter;
import com.example.ynd_pos.Fragment.ProductOrderFragmentAdapter;
import com.example.ynd_pos.Fragment.TeaProductFragment;
import com.google.android.material.tabs.TabLayout;
import com.google.gson.Gson;

import java.util.ArrayList;

public class ProductOrderMenuActivity extends AppCompatActivity implements CoffeeProductFragment.onSomeEventListener, ProductDetailFragment.onSomeEventListener, TeaProductFragment.onSomeEventListener2 {
    TabLayout tableLayout;
    public static ViewPager2 viewPager, viewPagerDetail;
    ProductOrderFragmentAdapter adapter;
    ProductDetailFragmentAdapter adapterDetail;
    RecyclerView recyclerViewDetail;
    RecyclerAdapterProductDetail recyclerAdapterProduct;
    Button buttonPayOrderMenu, buttonHoldOrderMenu;
    RecyclerView recyclerView;
    RecyclerAdapterPaymentOrder recyclerAdapterPaymentOrder;


    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_product_order_menu);

        getSupportActionBar().hide();
        getSupportActionBar().setBackgroundDrawable(new ColorDrawable(getResources()
                .getColor(R.color.brown)));
        Window window = getWindow();
        window.addFlags(WindowManager.LayoutParams.FLAG_DRAWS_SYSTEM_BAR_BACKGROUNDS);
        window.clearFlags(WindowManager.LayoutParams.FLAG_TRANSLUCENT_STATUS);
        window.setStatusBarColor(getResources().getColor(R.color.brown));

        tableLayout = findViewById(R.id.tab_Layout);
        viewPager = findViewById(R.id.view_pager);
        viewPagerDetail = findViewById(R.id.view_pagerDetail);
        buttonPayOrderMenu = findViewById(R.id.buttonPayOrderMenu);
        buttonHoldOrderMenu = findViewById(R.id.buttonHoldOrderMenu);

        FragmentManager fragmentManager = getSupportFragmentManager();
        adapter = new ProductOrderFragmentAdapter(fragmentManager, getLifecycle());
        viewPager.setAdapter(adapter);

        tableLayout.addOnTabSelectedListener(new TabLayout.OnTabSelectedListener() {
            @Override
            public void onTabSelected(TabLayout.Tab tab) {
                viewPager.setCurrentItem(tab.getPosition());
            }

            @Override
            public void onTabUnselected(TabLayout.Tab tab) {

            }

            @Override
            public void onTabReselected(TabLayout.Tab tab) {

            }
        });

        viewPager.registerOnPageChangeCallback(new ViewPager2.OnPageChangeCallback() {
            @Override
            public void onPageSelected(int position) {
//                super.onPageSelected(position);
                tableLayout.selectTab(tableLayout.getTabAt(position));
            }
        });

        buttonPayOrderMenu.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                final Dialog dialog = new Dialog(ProductOrderMenuActivity.this);
                dialog.requestWindowFeature(Window.FEATURE_NO_TITLE);
                dialog.setCancelable(true);
                dialog.setContentView(R.layout.alert_dialog_payment_order);

                recyclerView = dialog.findViewById(R.id.listPayBillRecyclerView);
                ArrayList<String> listTest = new ArrayList<String>();
                listTest.add("Volvo");
                listTest.add("BMW");
                listTest.add("Ford");
                listTest.add("Mazda");
                listTest.add("Volvo");
                listTest.add("BMW");
                listTest.add("Ford");
                listTest.add("Mazda");

                LinearLayoutManager llm = new LinearLayoutManager(ProductOrderMenuActivity.this);
                recyclerAdapterPaymentOrder = new RecyclerAdapterPaymentOrder(listTest, ProductOrderMenuActivity.this);
                llm.setOrientation(LinearLayoutManager.VERTICAL);
                recyclerView.setLayoutManager(llm);
                recyclerView.setAdapter(recyclerAdapterPaymentOrder);

                dialog.show();
            }
        });

        buttonHoldOrderMenu.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                Intent goToProductOrderMenu = new Intent(ProductOrderMenuActivity.this, HoldBillMenuActivity.class);
                startActivity(goToProductOrderMenu);
            }
        });

    }


    @Override
    public void someEvent(ArrayList<String> s) {
        recyclerViewDetail = findViewById(R.id.listHoldBillDetailRecyclerViewFragment);
        LinearLayoutManager llm2 = new LinearLayoutManager(this);
        recyclerAdapterProduct = new RecyclerAdapterProductDetail(s, this);
        llm2.setOrientation(LinearLayoutManager.VERTICAL);
        recyclerViewDetail.setLayoutManager(llm2);
        recyclerViewDetail.setAdapter(recyclerAdapterProduct);

        viewPagerDetail.setVisibility(View.VISIBLE);
        FragmentManager fragmentManager = getSupportFragmentManager();
        adapterDetail = new ProductDetailFragmentAdapter(fragmentManager, getLifecycle());
        adapterDetail.setData("ส่งข้อมูล", s);
        viewPagerDetail.setAdapter(adapterDetail);



//        ProductDetailFragment fragInfo = new ProductDetailFragment();
//        Bundle bundle = new Bundle();
//        String myMessage = "Stackoverflow is cool ควยยยยยย!";
//        bundle.putString("message", myMessage );
////        bundle.putSerializable("message2", s );
//        fragInfo.setArguments(bundle);
//
//        FragmentTransaction fragmentTransaction =  getSupportFragmentManager().beginTransaction();
//        fragmentTransaction.replace(R.id.view_pagerDetail, fragInfo).commit();

//        getSupportFragmentManager().beginTransaction()
//                .replace(R.id.productDetailFragment, fragInfo)
//                .commit();

//        getSupportFragmentManager()
//                .beginTransaction()
//                .replace(R.id.productDetailFragment, fragInfo)
//                .commit();

    }

    @Override
    public void someEvent(String s) {
        System.out.println("บักสันดานหมาาา : " + s);
    }

    @Override
    public void someEvent2(ArrayList<String> s) {
        System.out.println("บักสันดานหมาาา2 : " + s);

        recyclerViewDetail = findViewById(R.id.listHoldBillDetailRecyclerViewFragment);
        LinearLayoutManager llm2 = new LinearLayoutManager(this);
        recyclerAdapterProduct = new RecyclerAdapterProductDetail(s, this);
        llm2.setOrientation(LinearLayoutManager.VERTICAL);
        recyclerViewDetail.setLayoutManager(llm2);
        recyclerViewDetail.setAdapter(recyclerAdapterProduct);

        viewPagerDetail.setVisibility(View.VISIBLE);
        FragmentManager fragmentManager = getSupportFragmentManager();
        adapterDetail = new ProductDetailFragmentAdapter(fragmentManager, getLifecycle());
        adapterDetail.setData("ส่งข้อมูล", s);
        viewPagerDetail.setAdapter(adapterDetail);
    }
}