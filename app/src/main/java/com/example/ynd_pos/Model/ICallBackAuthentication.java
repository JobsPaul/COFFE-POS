package com.example.ynd_pos.Model;

import java.util.List;

public interface ICallBackAuthentication {
    interface GetUserSuccess {
        void getUserSuccess(List<UsersModel> data);
    }

    interface GetUserFailed {
        void getUserFailed(String data, int statusCode);
    }
}
