package com.example.ynd_pos.AdapterExpandable;

import android.content.Context;
import android.graphics.Typeface;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.BaseExpandableListAdapter;
import android.widget.CheckBox;
import android.widget.ImageView;
import android.widget.TextView;

import com.example.ynd_pos.Model.ProductMoreChildDataModel;
import com.example.ynd_pos.R;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public class MainExpandableAdapter extends BaseExpandableListAdapter {
    //Initializing variables
    private List<String> headerData;
    public static HashMap<String, ArrayList<ProductMoreChildDataModel>> childData;
    private Context mContext;
    private LayoutInflater layoutInflater;
    ProductMoreChildDataModel childDataModel;
    public static ArrayList<ProductMoreChildDataModel> asianCountries = new ArrayList<>();
    public static ArrayList<ProductMoreChildDataModel> asianCountries2 = new ArrayList<>();

    public MainExpandableAdapter(Context mContext, List<String> headerData,
                                 HashMap<String, ArrayList<ProductMoreChildDataModel>> childData) {
        this.mContext = mContext;
        this.headerData = headerData;
        this.childData = childData;
        this.layoutInflater = (LayoutInflater) mContext.getSystemService(Context.LAYOUT_INFLATER_SERVICE);
    }

    @Override
    public int getGroupCount() {
        return this.headerData.size();
    }

    @Override
    public int getChildrenCount(int headPosition) {
        return this.childData.get(this.headerData.get(headPosition)).size();
    }

    @Override
    public Object getGroup(int headPosition) {
        return this.headerData.get(headPosition);
    }

    @Override
    public Object getChild(int headPosition, int childPosition) {
        return this.childData.get(this.headerData.get(headPosition))
                .get(childPosition);
    }

    @Override
    public long getGroupId(int headPosition) {
        return headPosition;
    }

    @Override
    public long getChildId(int headPosition, int childPosition) {
        return this.childData.get(this.headerData.get(headPosition))
                .get(childPosition).getIdProductMore();
    }

    @Override
    public boolean hasStableIds() {
        return false;
    }

    @Override
    public View getGroupView(int headPosition, boolean is_expanded, View view, ViewGroup headGroup) {
        String heading = (String) getGroup(headPosition);
        if (view==null){
            view = layoutInflater.inflate(R.layout.group_item,null);
        }
        TextView headerTv = view.findViewById(R.id.list_group);
        headerTv.setText(heading+"");
        return view;
    }

    @Override
    public View getChildView(int headPosition, int childPosition, boolean islastChild, View view, ViewGroup viewGroup) {
        ProductMoreChildDataModel child = (ProductMoreChildDataModel) getChild(headPosition, childPosition);
        String head = (String) getGroup(headPosition);

        if (view == null) {
            view = layoutInflater.inflate(R.layout.child_item, null);
        }

        CheckBox checkList = (CheckBox) view.findViewById(R.id.checkBoxList);
        TextView nameProductMore = (TextView) view.findViewById(R.id.textViewListName);
        TextView priceProductMore = (TextView) view.findViewById(R.id.textViewPrice);
        checkList.setChecked(child.getCheckStatusProductMore());

        nameProductMore.setText(child.getTitleProduct());
        priceProductMore.setText(String.valueOf(child.getPriceProductMore()));

        checkList.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                if (checkList.isChecked()) {
                    childDataModel = new ProductMoreChildDataModel((int) child.getIdProductMore(), child.getTitleProduct(), child.getPriceProductMore(),true);
                    asianCountries2 = childData.get(head);
                    asianCountries2.set(childPosition, childDataModel);
                    // asianCountries2.set(childPosition, childDataModel);
//                    for (ChildDataModel i : asianCountries2) {
//                        System.out.println("DATA 2 : " + i.detail + "           ITEM : "+ i.check);
//                    }
                    childDataModel = new ProductMoreChildDataModel((int) child.getIdProductMore(), child.getTitleProduct(), child.getPriceProductMore(),true);
                    asianCountries.add(childDataModel);
                }
                else {
                    childDataModel = new ProductMoreChildDataModel((int) child.getIdProductMore(), child.getTitleProduct(), child.getPriceProductMore(),false);
                    asianCountries2 = childData.get(head);
                    asianCountries2.set(childPosition, childDataModel);
//                    for (ChildDataModel i : asianCountries2) {
//                        System.out.println("DATA 2 : " + i.detail + "           ITEM : "+ i.check);
//                    }
                    asianCountries.removeIf(t -> t.getIdProductMore() == child.getIdProductMore() && t.getTitleProduct() == child.getTitleProduct());
                }
            }
        });


//        final CheckBox filterCheckBox = view.findViewById(R.id.filterNameCheckBox);
//
//        if (childCheckboxState.size() > 0) {
//            if (childCheckboxState.get(i1) != null) {
//                if (childCheckboxState.get(i1) == 0) {
//                    filterCheckBox.setChecked(true);
//                } else {
//                    filterCheckBox.setChecked(true);
//                }
//            }
//        }
//
//        filterCheckBox.setOnClickListener(new View.OnClickListener() {
//            @Override
//            public void onClick(View v) {
//                System.out.println("INDEX1 : " +i1);
//                if (filterCheckBox.isChecked()) {
//                    childCheckboxState.put(i1, 1);
//                } else {
//                    childCheckboxState.put(i1, 0);
//                }
//                notifyDataSetChanged();
//
//            }
//        });


//        if (i == 1) {
//            filterCheckBox.setChecked(checkBox.get(i1));
//        }
//        else if (i == 2) {
//            filterCheckBox.setChecked(checkBox.get(i1));
//        }
//        else {
//            filterCheckBox.setChecked(checkBox.get(i1));
//        }

//        for (String item: listCollection2.keySet()) {
//            System.out.println("TEST : " + item);
//        }


//        filterCheckBox.setChecked(checkBox.get(i1));

//        filterCheckBox.setOnClickListener(new View.OnClickListener() {
//            @Override
//            public void onClick(View view) {
//                //boolean list = checkBox.get(i);
//                //checkBox.set(i1, true);
//                notifyDataSetChanged();
//            }
//        });


        return view;
    }

    @Override
    public boolean isChildSelectable(int i, int i1) {
        return true;
    }
}
