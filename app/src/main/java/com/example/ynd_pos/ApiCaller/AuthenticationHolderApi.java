package com.example.ynd_pos.ApiCaller;

import com.example.ynd_pos.Model.UsersModel;
import com.example.ynd_pos.Webservice.URLs;

import java.util.List;

import retrofit2.Call;
import retrofit2.http.GET;

public interface AuthenticationHolderApi {
    @GET(URLs.ROOT_URL_GetUser)
    Call<List<UsersModel>> GetInvoiceList();
}
