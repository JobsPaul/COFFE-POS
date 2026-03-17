package com.example.ynd_pos.Fragment;

import android.app.Activity;
import android.content.Context;
import android.os.Bundle;

import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentManager;
import androidx.recyclerview.widget.GridLayoutManager;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.TextView;

import com.example.ynd_pos.AdapterView.RecyclerAdapterHoldBill;
import com.example.ynd_pos.AdapterView.RecyclerAdapterHoldBillDetail;
import com.example.ynd_pos.AdapterView.RecyclerAdapterProduct;
import com.example.ynd_pos.HoldBillMenuActivity;
import com.example.ynd_pos.Model.ICallAdapterHoldBill;
import com.example.ynd_pos.Model.ICallAdapterProduct;
import com.example.ynd_pos.R;

import java.util.ArrayList;

public class CoffeeProductFragment extends Fragment implements ICallAdapterProduct {

    // TODO: Rename parameter arguments, choose names that match
    // the fragment initialization parameters, e.g. ARG_ITEM_NUMBER
    private static final String ARG_PARAM1 = "param1";
    private static final String ARG_PARAM2 = "param2";

    // TODO: Rename and change types of parameters
    private String mParam1;
    private String mParam2;

    public interface onSomeEventListener {
        void someEvent(ArrayList<String> s);
    }

    onSomeEventListener someEventListener;
    RecyclerView recyclerView;
    RecyclerAdapterProduct recyclerAdapterProduct;

    public CoffeeProductFragment() {
        // Required empty public constructor
    }

    @Override
    public void onAttach(Activity activity) {
        super.onAttach(activity);
        try {
            someEventListener = (onSomeEventListener) activity;
        } catch (ClassCastException e) {
            throw new ClassCastException(activity.toString() + " must implement onSomeEventListener");
        }
    }

    @Override
    public void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        if (getArguments() != null) {
            mParam1 = getArguments().getString(ARG_PARAM1);
            mParam2 = getArguments().getString(ARG_PARAM2);
        }
    }

    @Override
    public View onCreateView(LayoutInflater inflater, ViewGroup container,
                             Bundle savedInstanceState) {
        // Inflate the layout for this fragment
        //return inflater.inflate(R.layout.fragment_coffee_product, container, false);

        ArrayList<String> listTest = new ArrayList<String>();
        listTest.add("Volvo");
        listTest.add("BMW");
        listTest.add("Ford");
        listTest.add("Mazda");
        listTest.add("Volvo");
        listTest.add("BMW");
        listTest.add("Ford");
        listTest.add("Mazda");

        ViewGroup root = (ViewGroup) inflater.inflate(R.layout.fragment_coffee_product, null);

        recyclerView = (RecyclerView) root.findViewById(R.id.listHoldBillRecyclerView);
        LinearLayoutManager llm = new LinearLayoutManager(getActivity());
        recyclerAdapterProduct = new RecyclerAdapterProduct(listTest, getContext(), this::onAdapterItemClick);
        llm.setOrientation(LinearLayoutManager.VERTICAL);
        recyclerView.setLayoutManager(llm);
        recyclerView.setLayoutManager(new GridLayoutManager(getActivity(), 3));
        recyclerView.setAdapter(recyclerAdapterProduct);

        return root;
    }

    @Override
    public void onAdapterItemClick(ArrayList<String> item) {
        System.out.println("OK : " + item);
        someEventListener.someEvent(item);
    }
}