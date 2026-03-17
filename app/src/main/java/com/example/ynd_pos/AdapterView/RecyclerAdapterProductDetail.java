package com.example.ynd_pos.AdapterView;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;

import com.example.ynd_pos.R;

import java.util.ArrayList;

public class RecyclerAdapterProductDetail extends RecyclerView.Adapter<RecyclerAdapterProductDetail.ViewHolder> {
    ArrayList<String> productListDetail;
    Context context;

    public RecyclerAdapterProductDetail(ArrayList<String> productListDetail, Context context) {
        this.productListDetail = productListDetail;
        this.context = context;
    }

    @NonNull
    @Override
    public RecyclerAdapterProductDetail.ViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        LayoutInflater layoutInflater = LayoutInflater.from(parent.getContext());
        View view = layoutInflater.inflate(R.layout.listview_product_detail, parent, false);
        RecyclerAdapterProductDetail.ViewHolder viewHolder = new RecyclerAdapterProductDetail.ViewHolder(view);
        return viewHolder;
    }

    @Override
    public void onBindViewHolder(@NonNull ViewHolder holder, int position) {

    }

    @Override
    public int getItemCount() {
        return productListDetail.size();
    }

    public class ViewHolder extends androidx.recyclerview.widget.RecyclerView.ViewHolder {

        public ViewHolder(@NonNull View itemView) {
            super(itemView);
        }
    }
}
