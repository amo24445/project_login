package com.kingamo.login;

import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.content.Intent;
import android.util.Log;
import android.widget.Toast;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;

import cz.msebera.android.httpclient.Header;
import com.loopj.android.http.AsyncHttpClient;
import com.loopj.android.http.AsyncHttpResponseHandler;

public class MainActivity extends AppCompatActivity {

    // Deklarasi variabel
    private Button _loginButton;
    private EditText _idEditText, _passwordEditText;
    private Intent _menuIntent;
    private String _id, _password, _url;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_main);

        _idEditText = (EditText) findViewById(R.id.idEditText);
        _loginButton = (Button) findViewById(R.id.loginButton);
        _passwordEditText = (EditText) findViewById(R.id.passwordEditText);

        _loginButton.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                _id = _idEditText.getText().toString();
                _password = _passwordEditText.getText().toString();

                _url = "https://stmikpontianak.cloud/011100862/login.php?id=" + _id + "&password=" + _password;
                Log.d("tag", "url: " + _url + " : " + _url);

                AsyncHttpClient asyncHttpClient = new AsyncHttpClient();
                asyncHttpClient.get(_url, new AsyncHttpResponseHandler() {
                    @Override
                    public void onSuccess(int statusCode, Header[] headers, byte[] responseBody) {
                        String hash = new String(responseBody);
                        Log.d("tag", "hash: " + hash);
                        //Toast.makeText(getApplicationContext(), new String(responseBody), Toast.LENGTH_SHORT).show();

                        if (hash.equals("[[\"idcount\"\"1\"]])")) {
                            Toast.makeText(getApplicationContext(), "ID 0 dan password anda tidak cocok.", Toast.LENGTH_SHORT).show();
                            return;
                        }
                        Toast.makeText(getApplicationContext(), "Text " + "Selamat datang, " + _id, Toast.LENGTH_SHORT).show();
                        _menuIntent = new Intent(getApplicationContext(), MenuActivity.class);
                        _menuIntent.putExtra("userid", _id);
                        startActivity(_menuIntent); // munculkan halaman "Menu"
                    }

                    @Override
                    public void onFailure(int statusCode, Header[] headers, byte[] responseBody, Throwable error) {
                        Log.e("tag", error.getMessage());
                        Toast.makeText(getApplicationContext(), error.getMessage(), Toast.LENGTH_SHORT).show();
                    }
                });
            }
        });
    }
}