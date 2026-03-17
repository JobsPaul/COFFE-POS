package com.example.ynd_pos.AdapterView;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;

import com.example.ynd_pos.Model.ICallAdapterHoldBill;
import com.example.ynd_pos.R;

import java.util.ArrayList;

public class RecyclerAdapterPaymentOrder extends RecyclerView.Adapter<RecyclerAdapterPaymentOrder.ViewHolder> {
    ArrayList<String> paymentOrderList;
    Context context;

    public RecyclerAdapterPaymentOrder(ArrayList<String> paymentOrderList, Context context) {
        this.paymentOrderList = paymentOrderList;
        this.context = context;
    }

    @NonNull
    @Override
    public RecyclerAdapterPaymentOrder.ViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        LayoutInflater layoutInflater = LayoutInflater.from(parent.getContext());
        View view = layoutInflater.inflate(R.layout.listview_payment_order, parent, false);
        RecyclerAdapterPaymentOrder.ViewHolder viewHolder = new RecyclerAdapterPaymentOrder.ViewHolder(view);
        return viewHolder;
    }

    @Override
    public void onBindViewHolder(@NonNull RecyclerAdapterPaymentOrder.ViewHolder holder, int position) {

    }

    @Override
    public int getItemCount() {
        return paymentOrderList.size();
    }

    public class ViewHolder extends RecyclerView.ViewHolder {

        public ViewHolder(@NonNull View itemView) {
            super(itemView);

        }
    }
}
