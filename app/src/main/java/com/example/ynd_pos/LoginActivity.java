package com.example.ynd_pos;

import androidx.appcompat.app.AppCompatActivity;

import android.annotation.SuppressLint;
import android.content.Intent;
import android.content.res.ColorStateList;
import android.graphics.drawable.ColorDrawable;
import android.os.Bundle;
import android.view.View;
import android.view.Window;
import android.view.WindowManager;
import android.widget.Adapter;
import android.widget.AdapterView;
import android.widget.ArrayAdapter;
import android.widget.AutoCompleteTextView;
import android.widget.Button;
import android.widget.EditText;
import android.widget.TextView;
import android.widget.Toast;

import com.example.ynd_pos.ApiCaller.AuthenticationHolderApi;
import com.example.ynd_pos.Model.AuthenticationValidate;
import com.example.ynd_pos.Model.UsersModel;
import com.example.ynd_pos.Presenter.LoginPresenter;
import com.example.ynd_pos.Webservice.URLs;

import java.util.ArrayList;
import java.util.List;

import cn.pedant.SweetAlert.SweetAlertDialog;
import retrofit2.Call;
import retrofit2.Callback;
import retrofit2.Response;
import retrofit2.Retrofit;
import retrofit2.converter.gson.GsonConverterFactory;

public class LoginActivity extends AppCompatActivity implements AuthenticationValidate.View {

    AutoCompleteTextView autoCompleteTextView;
    AuthenticationValidate.Presenter authenticationValidate;
    Button loginButton;
    EditText passwordEditText;
    ArrayList<UsersModel> userList = new ArrayList<>();
    ArrayList<String> usernameList = new ArrayList<>();
    //Alert
    SweetAlertDialog sweetLoadingAlertDialog, sweetSuccessAlertDialog;
    //validate
    String username;


    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_login);

        getSupportActionBar().hide();
        getSupportActionBar().setBackgroundDrawable(new ColorDrawable(getResources()
                .getColor(R.color.brown)));
        Window window = getWindow();
        window.addFlags(WindowManager.LayoutParams.FLAG_DRAWS_SYSTEM_BAR_BACKGROUNDS);
        window.clearFlags(WindowManager.LayoutParams.FLAG_TRANSLUCENT_STATUS);
        window.setStatusBarColor(getResources().getColor(R.color.brown));

        authenticationValidate = new LoginPresenter(LoginActivity.this, getApplicationContext());
        authenticationValidate.getUserList();

        autoCompleteTextView = findViewById(R.id.usernameAutoCompleteTextview);
        loginButton = findViewById(R.id.loginButton);
        passwordEditText = findViewById(R.id.passwordTextInputEditText);

        String[] Subject = new String[]{"Android", "Flutter", "React Native"};

        autoCompleteTextView.setOnItemClickListener(new AdapterView.OnItemClickListener() {
            @Override
            public void onItemClick(AdapterView<?> parent, View view, int position, long id) {
                Toast.makeText(getApplicationContext(), "" + autoCompleteTextView.getText().toString(), Toast.LENGTH_SHORT).show();
            }
        });

        loginButton.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                String password = passwordEditText.getText().toString();
                System.out.println("OK : " + username);
                System.out.println("OK : " + password);

                Intent intent = new Intent(LoginActivity.this, MainMenuActivity.class);
                startActivity(intent);
                finish();
            }
        });

    }

    @Override
    public void onSuccess(List<UsersModel> data) {
        System.out.println("Success" + data);
        for (UsersModel i : data) {
            UsersModel usersModel = new UsersModel();
            usersModel.setEmpId(i.empId);
            usersModel.setUsername(i.username);
            usersModel.setfName(i.fName);
            userList.add(usersModel);
            usernameList.add(usersModel.getfName());
        }

        @SuppressLint("ResourceType") ArrayAdapter adapter = new ArrayAdapter(this, R.menu.users_menu, usernameList);
        autoCompleteTextView.setText(adapter.getItem(0).toString(), false);
        autoCompleteTextView.setAdapter(adapter);
        autoCompleteTextView.setOnItemClickListener(new AdapterView.OnItemClickListener() {
            @Override
            public void onItemClick(AdapterView<?> adapterView, View view, int i, long l) {
                String countUser = String.valueOf(adapterView.getItemAtPosition(i));
                for(UsersModel item : userList) {
                    if (item.getfName().contains(countUser)) {
                        username = item.username;
                        System.out.println("TEST : " + username);
                    }
                }
            }
        });
    }

    @Override
    public void onError(String message, int statusCode) {
        authenticationValidate.getUserList();
//        if (message == "Unauthenticated") {
//            alertDialogAdapterError("Login failed!", "The username or password is incorrect.");
//        } else if (message == "Client error") {
//            alertDialogAdapterError("Login failed!", message + " status code : " + statusCode);
//        } else if (message == "Server error") {
//            alertDialogAdapterError("Login failed!", message + " status code : " + statusCode);
//        } else {
//            alertDialogAdapterError("Login failed!", message + " status code : " + statusCode);
//            System.out.println("TEST : " + username);
//        }
    }


    private void alertDialogAdapterError(String titleText, String contentText) {
        //sweetLoadingAlertDialog.dismissWithAnimation();
        SweetAlertDialog alertDialog = new SweetAlertDialog(LoginActivity.this, SweetAlertDialog.ERROR_TYPE);
        alertDialog.setTitleText(titleText);
        alertDialog.setContentText(contentText);
        alertDialog.setConfirmButton("OK", new SweetAlertDialog.OnSweetClickListener() {
            @Override
            public void onClick(SweetAlertDialog sweetAlertDialog) {
                authenticationValidate.getUserList();
                alertDialog.dismissWithAnimation();
            }
        });
        alertDialog.show();
        alertDialog.getButton(SweetAlertDialog.BUTTON_CONFIRM).setBackgroundTintList(ColorStateList.valueOf(getResources().getColor(R.color.brown)));
        alertDialog.getButton(SweetAlertDialog.BUTTON_CONFIRM).setBackgroundColor(getResources().getColor(R.color.brown));
    }

}