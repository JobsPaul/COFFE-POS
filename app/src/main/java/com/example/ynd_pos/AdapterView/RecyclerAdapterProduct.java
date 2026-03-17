package com.example.ynd_pos.AdapterView;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;

import com.example.ynd_pos.Model.ICallAdapterHoldBill;
import com.example.ynd_pos.Model.ICallAdapterProduct;
import com.example.ynd_pos.R;

import java.util.ArrayList;

public class RecyclerAdapterProduct extends RecyclerView.Adapter<RecyclerAdapterProduct.ViewHolder> {

    ArrayList<String> holdProduct;
    Context context;
    ICallAdapterProduct adapterProduct;

    public RecyclerAdapterProduct(ArrayList<String> holdProduct, Context context, ICallAdapterProduct adapterProduct) {
        this.holdProduct = holdProduct;
        this.context = context;
        this.adapterProduct = adapterProduct;
    }

    @NonNull
    @Override
    public RecyclerAdapterProduct.ViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        LayoutInflater layoutInflater = LayoutInflater.from(parent.getContext());
        View view = layoutInflater.inflate(R.layout.listview_card_product, parent, false);
        RecyclerAdapterProduct.ViewHolder viewHolder = new RecyclerAdapterProduct.ViewHolder(view);
        return viewHolder;
    }

    @Override
    public void onBindViewHolder(@NonNull RecyclerAdapterProduct.ViewHolder holder, int position) {

    }

    @Override
    public int getItemCount() {
        return holdProduct.size();
    }

    public class ViewHolder extends RecyclerView.ViewHolder {
        Button viewListHoldBillButton;

        public ViewHolder(@NonNull View itemView) {
            super(itemView);
            viewListHoldBillButton = itemView.findViewById(R.id.viewListHoldBillButton);

            viewListHoldBillButton.setOnClickListener(new View.OnClickListener() {
                @Override
                public void onClick(View view) {
                    adapterProduct.onAdapterItemClick(holdProduct);
                }
            });
        }
    }
}
