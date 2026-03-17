package com.example.ynd_pos.Presenter;

import android.app.Activity;
import android.content.Context;

import com.example.ynd_pos.ApiCaller.AuthenticationApiCaller;
import com.example.ynd_pos.Model.AuthenticationValidate;
import com.example.ynd_pos.Model.ICallBackAuthentication;
import com.example.ynd_pos.Model.UsersModel;
import com.example.ynd_pos.R;

import java.util.List;

import cn.pedant.SweetAlert.SweetAlertDialog;

public class LoginPresenter implements AuthenticationValidate.Presenter {
    AuthenticationValidate.View view;
    public Context context;
    Activity activity;
    SweetAlertDialog loadingAlertDialog;

    public LoginPresenter(AuthenticationValidate.View view, Context context) {
        this.view = view;
        this.context = context;
//        this.activity = activity;
    }

    @Override
    public void getUserList() {

//        loadingAlertDialog = new SweetAlertDialog(activity, SweetAlertDialog.PROGRESS_TYPE);
//        loadingAlertDialog.getProgressHelper().setBarColor(context.getResources().getColor(R.color.brown));
//        loadingAlertDialog.setTitleText("กำลังเชื่อมต่ออินเตอร์เน็ต ...");
//        loadingAlertDialog.setCancelable(true);
//        loadingAlertDialog.setCanceledOnTouchOutside(false);
//        loadingAlertDialog.show();

        AuthenticationApiCaller apiCaller = new AuthenticationApiCaller(context);
        apiCaller.getUserLists(new ICallBackAuthentication.GetUserSuccess() {
            @Override
            public void getUserSuccess(List<UsersModel> data) {
                //loadingAlertDialog.dismiss();
                view.onSuccess(data);
            }
        }, new ICallBackAuthentication.GetUserFailed() {
            @Override
            public void getUserFailed(String data, int statusCode) {
                //loadingAlertDialog.dismiss();
                view.onError(data, statusCode);
            }
        });
    }
}
