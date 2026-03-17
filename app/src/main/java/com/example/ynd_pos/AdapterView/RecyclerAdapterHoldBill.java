package com.example.ynd_pos.AdapterView;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.ImageButton;
import android.widget.ImageView;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;

import com.example.ynd_pos.Model.ICallAdapterHoldBill;
import com.example.ynd_pos.R;

import java.util.ArrayList;

public class RecyclerAdapterHoldBill extends RecyclerView.Adapter<RecyclerAdapterHoldBill.ViewHolder> {
    ArrayList<String> holdBillList;
    Context context;
    ICallAdapterHoldBill adapterHoldBill;

    public RecyclerAdapterHoldBill(ArrayList<String> holdBillList, Context context, ICallAdapterHoldBill adapterHoldBill) {
        this.holdBillList = holdBillList;
        this.context = context;
        this.adapterHoldBill = adapterHoldBill;
    }

    @NonNull
    @Override
    public ViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        LayoutInflater layoutInflater = LayoutInflater.from(parent.getContext());
        View view = layoutInflater.inflate(R.layout.listview_hold_bill, parent, false);
        RecyclerAdapterHoldBill.ViewHolder viewHolder = new RecyclerAdapterHoldBill.ViewHolder(view);
        return viewHolder;
    }

    @Override
    public void onBindViewHolder(@NonNull ViewHolder holder, int position) {

    }

    @Override
    public int getItemCount() {
        return holdBillList.size();
    }

    public class ViewHolder extends RecyclerView.ViewHolder {
        Button viewListHoldBillButton;

        public ViewHolder(@NonNull View itemView) {
            super(itemView);
            viewListHoldBillButton = itemView.findViewById(R.id.viewListHoldBillButton);

            viewListHoldBillButton.setOnClickListener(new View.OnClickListener() {
                @Override
                public void onClick(View view) {
                    adapterHoldBill.onAdapterItemClick(holdBillList);
                }
            });
        }
    }
}
