package com.example.ynd_pos.ApiCaller;

import android.content.Context;
import android.view.View;
import android.widget.Toast;

import com.example.ynd_pos.Model.ICallBackAuthentication;
import com.example.ynd_pos.Model.UsersModel;
import com.example.ynd_pos.Webservice.URLs;

import java.util.List;

import cn.pedant.SweetAlert.SweetAlertDialog;
import retrofit2.Call;
import retrofit2.Callback;
import retrofit2.Response;
import retrofit2.Retrofit;
import retrofit2.converter.gson.GsonConverterFactory;

public class AuthenticationApiCaller {
    public Context context;
    AuthenticationHolderApi authenticationHolderApi;
    Retrofit retrofit;

    public AuthenticationApiCaller(Context contextApi) {
        context = contextApi;
    }

    public void getUserLists(final ICallBackAuthentication.GetUserSuccess getUserSuccess, ICallBackAuthentication.GetUserFailed getUserFailed) {
        retrofit = new Retrofit.Builder()
                .baseUrl(URLs.ROOT_URL_Base)
                .addConverterFactory(GsonConverterFactory.create())
                .build();

        authenticationHolderApi = retrofit.create(AuthenticationHolderApi.class);
        Call<List<UsersModel>> call = authenticationHolderApi.GetInvoiceList();
        call.enqueue(new Callback<List<UsersModel>>() {
            @Override
            public void onResponse(Call<List<UsersModel>> call, Response<List<UsersModel>> response) {
                int codeStatus = response.code();
                if (codeStatus >= 200 && codeStatus < 300) {
                    //Success
                    getUserSuccess.getUserSuccess(response.body());

                } else if (codeStatus == 401) {
                    //Unauthenticated
                    Toast.makeText(context.getApplicationContext(), "Unauthenticated!", Toast.LENGTH_SHORT).show();
                    getUserFailed.getUserFailed("Unauthenticated", codeStatus);
                } else if (codeStatus >= 400 && codeStatus < 500) {
                    //ClientError
                    Toast.makeText(context.getApplicationContext(), "Client error!", Toast.LENGTH_SHORT).show();
                    getUserFailed.getUserFailed("Client error", codeStatus);
                } else if (codeStatus >= 500 && codeStatus < 600) {
                    //ServerError
                    Toast.makeText(context.getApplicationContext(), "Server error!", Toast.LENGTH_SHORT).show();
                    getUserFailed.getUserFailed("Server error", codeStatus);
                } else {
                    //Unexpected response
                    Toast.makeText(context.getApplicationContext(), "Unexpected!", Toast.LENGTH_SHORT).show();
                    getUserFailed.getUserFailed("Unexpected", codeStatus);
                }
            }
            @Override
            public void onFailure(Call<List<UsersModel>> call, Throwable t) {
                getUserFailed.getUserFailed("Unexpected", 0);
            }
        });
    }

}
