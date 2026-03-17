package com.example.ynd_pos.Fragment;

import android.os.Bundle;

import androidx.annotation.NonNull;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentManager;
import androidx.lifecycle.Lifecycle;
import androidx.viewpager2.adapter.FragmentStateAdapter;

import com.google.gson.Gson;

import java.util.ArrayList;

public class ProductDetailFragmentAdapter extends FragmentStateAdapter  {

    private String fragment1Container;
    private ArrayList<String> arrayList;

    public void setData(String container, ArrayList arrayList)
    {
        fragment1Container = container;
        this.arrayList = arrayList;
    }

    public ProductDetailFragmentAdapter(@NonNull FragmentManager fragmentManager, @NonNull Lifecycle lifecycle) {
        super(fragmentManager, lifecycle);
    }

    @NonNull
    @Override
    public Fragment createFragment(int position) {
        ProductDetailFragment fragment1 = new ProductDetailFragment();

        Bundle bundle = new Bundle();
        //Gson gson = new Gson();
        bundle.putString("fragment1Container", fragment1Container);
        bundle.putSerializable("fragment2Container", arrayList);
        fragment1.setArguments(bundle);

        return fragment1;
//        return new ProductDetailFragment();
        //return new ProductDetailFragment();
    }

    @Override
    public int getItemCount() {
        return 1;
    }
}
