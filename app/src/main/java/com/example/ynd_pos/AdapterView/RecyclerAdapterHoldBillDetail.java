package com.example.ynd_pos.AdapterView;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;

import com.example.ynd_pos.R;

import java.util.ArrayList;

public class RecyclerAdapterHoldBillDetail extends RecyclerView.Adapter<RecyclerAdapterHoldBillDetail.ViewHolder> {
    ArrayList<String> holdBillListDetail;
    Context context;

    public RecyclerAdapterHoldBillDetail(ArrayList<String> holdBillListDetail, Context context) {
        this.holdBillListDetail = holdBillListDetail;
        this.context = context;
    }

    @NonNull
    @Override
    public RecyclerAdapterHoldBillDetail.ViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        LayoutInflater layoutInflater = LayoutInflater.from(parent.getContext());
        View view = layoutInflater.inflate(R.layout.listview_hold_bill_detail, parent, false);
        RecyclerAdapterHoldBillDetail.ViewHolder viewHolder = new RecyclerAdapterHoldBillDetail.ViewHolder(view);
        return viewHolder;
    }

    @Override
    public void onBindViewHolder(@NonNull RecyclerAdapterHoldBillDetail.ViewHolder holder, int position) {

    }

    @Override
    public int getItemCount() {
        return holdBillListDetail.size();
    }

    public class ViewHolder extends RecyclerView.ViewHolder {

        public ViewHolder(@NonNull View itemView) {
            super(itemView);
        }
    }
}
