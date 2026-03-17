package com.example.ynd_pos.Fragment;

import androidx.annotation.NonNull;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import androidx.fragment.app.FragmentManager;
import androidx.lifecycle.Lifecycle;
import androidx.viewpager2.adapter.FragmentStateAdapter;

public class ProductOrderFragmentAdapter extends FragmentStateAdapter {
    public ProductOrderFragmentAdapter(@NonNull FragmentManager fragmentManager, @NonNull Lifecycle lifecycle) {
        super(fragmentManager, lifecycle);
    }

    @NonNull
    @Override
    public Fragment createFragment(int position) {
        switch (position) {
            case 1 :return new TeaProductFragment();
        }
        return new CoffeeProductFragment();
    }

    @Override
    public int getItemCount() {
        return 2;
    }
}
