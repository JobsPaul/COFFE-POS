package com.example.ynd_pos.Fragment;

import android.app.Activity;
import android.content.Context;
import android.os.Bundle;

import androidx.fragment.app.Fragment;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.ExpandableListAdapter;
import android.widget.ExpandableListView;

import com.example.ynd_pos.AdapterExpandable.MainExpandableAdapter;
import com.example.ynd_pos.Model.ProductMoreChildDataModel;
import com.example.ynd_pos.ProductOrderMenuActivity;
import com.example.ynd_pos.R;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/**
 * A simple {@link Fragment} subclass.
 * Use the {@link ProductDetailFragment#newInstance} factory method to
 * create an instance of this fragment.
 */
public class ProductDetailFragment extends Fragment {

    // TODO: Rename parameter arguments, choose names that match
    // the fragment initialization parameters, e.g. ARG_ITEM_NUMBER
    private static final String ARG_PARAM1 = "param1";
    private static final String ARG_PARAM2 = "param2";

    // TODO: Rename and change types of parameters
    private String mParam1;
    private String mParam2;

    public interface onSomeEventListener {
        void someEvent(String s);
    }

    onSomeEventListener someEventListener;

    List<String> listGroup;
    List<String> listChild;
    ArrayList<ProductMoreChildDataModel> list;
    Map<String, List<ProductMoreChildDataModel>> productDetailCollection2;
    ArrayList<ProductMoreChildDataModel> checkBox;
    Map<String, List<String>> productDetailCollection;
    //ExpandableListView expandableListView;
    ExpandableListAdapter expandableListAdapter;

    Button buttonCancelProductDetail;

    MainExpandableAdapter expandableCustomAdapter;
    ExpandableListView expandableListView;
    List<String> headerData = new ArrayList<>();
    HashMap<String, ArrayList<ProductMoreChildDataModel>> childData;
    ProductMoreChildDataModel productMoreChildDataModel;
    Context mContext;
    ArrayList<ProductMoreChildDataModel> addSweet, addTopping, addMix;

    private ProductDetailFragment fragment1Container;


    @Override
    public void onAttach(Activity activity) {
        super.onAttach(activity);
        try {
            someEventListener = (onSomeEventListener) activity;
        } catch (ClassCastException e) {
            throw new ClassCastException(activity.toString() + " must implement onSomeEventListener");
        }
    }

    public ProductDetailFragment() {
        // Required empty public constructor
    }

    // TODO: Rename and change types and number of parameters
    public static ProductDetailFragment newInstance(String param1, String param2) {
        ProductDetailFragment fragment = new ProductDetailFragment();
        Bundle args = new Bundle();
        args.putString(ARG_PARAM1, param1);
        args.putString(ARG_PARAM2, param2);
        fragment.setArguments(args);
        return fragment;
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
//        return inflater.inflate(R.layout.fragment_product_detail, container, false);
        ViewGroup root = (ViewGroup) inflater.inflate(R.layout.fragment_product_detail, null);
        mContext = getContext();

        buttonCancelProductDetail = (Button) root.findViewById(R.id.cancelProductDetailBtn);

        listGroup = new ArrayList<>();

        headerData = new ArrayList<>();
        childData = new HashMap<String, ArrayList<ProductMoreChildDataModel>>();
        addSweet = new ArrayList<>();
        addTopping = new ArrayList<>();
        addMix = new ArrayList<>();

        // link listview from activity_main.xml
        expandableListView = root.findViewById(R.id.elvProductDetail);

        headerData.add("ADD SWEET");
        productMoreChildDataModel = new ProductMoreChildDataModel(1, "หวานมาก", 10, false);
        addSweet.add(productMoreChildDataModel);
        productMoreChildDataModel = new ProductMoreChildDataModel(2, "หวานกลาง", 10, false);
        addSweet.add(productMoreChildDataModel);
        productMoreChildDataModel = new ProductMoreChildDataModel(3, "หวานน้อย", 10, false);
        addSweet.add(productMoreChildDataModel);

        childData.put(headerData.get(0), addSweet);

        headerData.add("ADD TOPPING");
        productMoreChildDataModel = new ProductMoreChildDataModel(1, "ไข่มุข", 5, false);
        addTopping.add(productMoreChildDataModel);
        productMoreChildDataModel = new ProductMoreChildDataModel(2, "เกล็ดขนมปัง", 5, false);
        addTopping.add(productMoreChildDataModel);
        productMoreChildDataModel = new ProductMoreChildDataModel(3, "ปีโป้", 5, false);
        addTopping.add(productMoreChildDataModel);

        childData.put(headerData.get(1), addTopping);

        headerData.add("ADD MIX");
        productMoreChildDataModel = new ProductMoreChildDataModel(1, "ร้อน", 5, false);
        addMix.add(productMoreChildDataModel);
        productMoreChildDataModel = new ProductMoreChildDataModel(2, "เย็น", 5, false);
        addMix.add(productMoreChildDataModel);
        productMoreChildDataModel = new ProductMoreChildDataModel(3, "ปั่น", 5, false);
        addMix.add(productMoreChildDataModel);

        childData.put(headerData.get(2), addMix);

        //set adapter to list view
        expandableCustomAdapter = new MainExpandableAdapter(mContext, headerData, childData);
        expandableListView.setAdapter(expandableCustomAdapter);


//        String data = "";
//        if(getArguments() != null) {
//            System.out.println("555555 : " + getArguments().get("message"));
//            ArrayList<String> thumbs= (ArrayList<String>)getArguments().get("message2");
//            for (String i : thumbs) {
//                System.out.println("REST : " + i);
//            }
////            data = String.valueOf(getArguments().get("message"));
//
//            data = dataReciceve(getArguments().get("message").toString());
//        }

//
//        String test = dataReciceve(data);

//        Bundle bundle = this.getArguments();
//        String data2 = bundle.getString("message");
//
//        textView.setText("dasdasdasdasdasdas");
//
//        System.out.println("Result2 : " + data);
        String data = "";
        if(getArguments() != null) {
            data = dataReciceve(getArguments().get("fragment1Container").toString());
            System.out.println("Result2 : " + getArguments().get("fragment1Container").toString());
            ArrayList<String> thumbs= (ArrayList<String>)getArguments().get("fragment2Container");
            for (String i : thumbs) {
                System.out.println("REST : " + i);
            }
        }


        String finalData = data;
        buttonCancelProductDetail.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                ProductOrderMenuActivity menuActivity = new ProductOrderMenuActivity();
                menuActivity.viewPagerDetail.setVisibility(View.INVISIBLE);
                someEventListener.someEvent(finalData);

                ArrayList<ProductMoreChildDataModel> asianCountries2 =  MainExpandableAdapter.asianCountries;
                for (ProductMoreChildDataModel i : asianCountries2) {
                    System.out.println("DATA 2 : " + i.getTitleProduct() + "           ITEM : "+ i.getPriceProductMore());
                }
            }
        });

        return root;
    }

    private String dataReciceve(String data) {
        String finalData = "";
        if (data != "") {
            finalData = data;
        }
        else {
            finalData = "NO";
        }
        return finalData;
    }
}