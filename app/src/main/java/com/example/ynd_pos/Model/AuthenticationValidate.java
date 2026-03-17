package com.example.ynd_pos.Model;

import java.util.List;

public interface AuthenticationValidate {
    interface View {
        void onSuccess(List<UsersModel> data);
        void onError(String message, int statusCode);
    }

    interface Presenter {
        void getUserList();
    }
}
