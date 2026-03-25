package my.edu.passwordmanager;

import android.content.Intent;
import android.content.SharedPreferences;
import android.os.Bundle;
import android.text.method.HideReturnsTransformationMethod;
import android.text.method.PasswordTransformationMethod;
import android.widget.Button;
import android.widget.EditText;
import android.widget.ImageButton;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

public class LoginActivity extends AppCompatActivity {

    private static final String PREFS_NAME = "PasswordManagerPrefs";
    private static final String KEY_MASTER_PASSWORD = "master_password";
    private static final String DEFAULT_PASSWORD = "admin123";

    EditText etMasterPassword;
    Button btnLogin;
    ImageButton btnTogglePassword;
    boolean isPasswordVisible = false;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_login);

        etMasterPassword = findViewById(R.id.etMasterPassword);
        btnLogin = findViewById(R.id.btnLogin);
        btnTogglePassword = findViewById(R.id.btnTogglePassword);

        //Toggle password visibility on/off
        btnTogglePassword.setOnClickListener(v -> {
            if (isPasswordVisible) {
                etMasterPassword.setTransformationMethod(PasswordTransformationMethod.getInstance());
                btnTogglePassword.setImageResource(R.drawable.ic_eye_off);
                isPasswordVisible = false;
            } else {
                etMasterPassword.setTransformationMethod(HideReturnsTransformationMethod.getInstance());
                btnTogglePassword.setImageResource(R.drawable.ic_eye);
                isPasswordVisible = true;
            }
            etMasterPassword.setSelection(etMasterPassword.getText().length());
        });


        //Verify entered password against saved master password
        btnLogin.setOnClickListener(v -> {
            String entered = etMasterPassword.getText().toString().trim();
            String savedPassword = getSavedPassword();

            if (entered.isEmpty()) {
                etMasterPassword.setError("Please enter your password!");
                return;
            }
            if (entered.equals(savedPassword)) {
                startActivity(new Intent(LoginActivity.this, MainActivity.class));
                finish();
            } else {
                Toast.makeText(this, "Wrong password! Try again.", Toast.LENGTH_SHORT).show();
                etMasterPassword.setText("");
            }
        });
    }

    private String getSavedPassword() {
        SharedPreferences prefs = getSharedPreferences(PREFS_NAME, MODE_PRIVATE);
        return prefs.getString(KEY_MASTER_PASSWORD, DEFAULT_PASSWORD);
    }
}