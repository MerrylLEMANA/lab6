package com.example.lab6;

import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.TextView;
import androidx.appcompat.app.AppCompatActivity;

public class LoginActivity extends AppCompatActivity {

    private EditText edtUsername, edtPassword;
    private TextView loginTxt;
    private Button btnLogin;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_login);

        edtUsername = findViewById(R.id.edtUsername);
        edtPassword = findViewById(R.id.edtPassword);
        loginTxt = findViewById(R.id.loginTxt);
        btnLogin = findViewById(R.id.btnLogin);

        btnLogin.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                String username = edtUsername.getText().toString();
                String password = edtPassword.getText().toString();
                String result = validate(username, password);
                loginTxt.setText(result);
            }
        });
    }

    /**
     * Valide les identifiants de connexion.
     * @param username le nom d'utilisateur
     * @param password le mot de passe
     * @return un message de résultat
     */
    public static String validate(String username, String password) {
        if (username == null || username.isEmpty()) {
            return "Name is invalid";
        }
        if (password == null || password.isEmpty()) {
            return "Password is invalid";
        }
        return "Login successful";
    }
}