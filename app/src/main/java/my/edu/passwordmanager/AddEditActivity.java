package my.edu.passwordmanager;

import android.os.Bundle;
import android.text.method.HideReturnsTransformationMethod;
import android.text.method.PasswordTransformationMethod;
import android.widget.Button;
import android.widget.EditText;
import android.widget.ImageButton;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

import my.edu.passwordmanager.database.DatabaseHelper;

public class AddEditActivity extends AppCompatActivity {

    EditText etSiteName, etUsername, etPassword, etNotes;
    ImageButton btnTogglePassword;
    Button btnSave;
    DatabaseHelper db;
    boolean isPasswordVisible = false;
    int entryId = -1;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_add_edit);

        db = new DatabaseHelper(this);
        etSiteName = findViewById(R.id.etSiteName);
        etUsername = findViewById(R.id.etUsername);
        etPassword = findViewById(R.id.etPassword);
        etNotes = findViewById(R.id.etNotes);
        btnSave = findViewById(R.id.btnSave);
        btnTogglePassword = findViewById(R.id.btnTogglePassword);

        btnTogglePassword.setOnClickListener(v -> {
            if (isPasswordVisible) {
                etPassword.setTransformationMethod(PasswordTransformationMethod.getInstance());
                btnTogglePassword.setImageResource(R.drawable.ic_eye_off);
                isPasswordVisible = false;
            } else {
                etPassword.setTransformationMethod(HideReturnsTransformationMethod.getInstance());
                btnTogglePassword.setImageResource(R.drawable.ic_eye);
                isPasswordVisible = true;
            }
            etPassword.setSelection(etPassword.getText().length());
        });

        //Check if editing existing entry or add new one
        if (getIntent().hasExtra("entry_id")) {
            entryId = getIntent().getIntExtra("entry_id", -1);
            etSiteName.setText(getIntent().getStringExtra("site_name"));
            etUsername.setText(getIntent().getStringExtra("username"));
            etPassword.setText(getIntent().getStringExtra("password"));
            etNotes.setText(getIntent().getStringExtra("notes"));
            setTitle("Edit Entry");
        } else {
            setTitle("Add Entry");
        }

        btnSave.setOnClickListener(v -> saveEntry());
    }

    //Validate inputs and save entry to database
    private void saveEntry() {
        String siteName = etSiteName.getText().toString().trim();
        String username = etUsername.getText().toString().trim();
        String password = etPassword.getText().toString().trim();
        String notes = etNotes.getText().toString().trim();

        if (siteName.isEmpty()) { etSiteName.setError("Required!"); return; }
        if (username.isEmpty()) { etUsername.setError("Required!"); return; }
        if (password.isEmpty()) { etPassword.setError("Required!"); return; }

        if (entryId == -1) {
            db.insertEntry(siteName, username, password, notes);
        } else {
            db.updateEntry(entryId, siteName, username, password, notes);
        }
        Toast.makeText(this, "Saved!", Toast.LENGTH_SHORT).show();
        finish();
    }
}