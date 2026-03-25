package my.edu.passwordmanager;

import android.content.Intent;
import android.os.Bundle;
import android.text.Editable;
import android.text.TextWatcher;
import android.widget.EditText;

import androidx.appcompat.app.AlertDialog;
import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import my.edu.passwordmanager.adapter.PasswordAdapter;
import my.edu.passwordmanager.database.DatabaseHelper;
import my.edu.passwordmanager.model.PasswordEntry;

public class MainActivity extends AppCompatActivity {

    RecyclerView recyclerView;
    PasswordAdapter adapter;
    DatabaseHelper db;
    EditText etSearch;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        db = new DatabaseHelper(this);
        recyclerView = findViewById(R.id.recyclerView);
        etSearch = findViewById(R.id.etSearch);
        recyclerView.setLayoutManager(new LinearLayoutManager(this));

        adapter = new PasswordAdapter(db.getAllEntries(), new PasswordAdapter.OnItemClickListener() {
            @Override
            public void onEditClick(PasswordEntry entry) {
                Intent intent = new Intent(MainActivity.this, AddEditActivity.class);
                intent.putExtra("entry_id", entry.getId());
                intent.putExtra("site_name", entry.getSiteName());
                intent.putExtra("username", entry.getUsername());
                intent.putExtra("password", entry.getPassword());
                intent.putExtra("notes", entry.getNotes());
                startActivity(intent);
            }

            @Override
            public void onDeleteClick(PasswordEntry entry) {
                new AlertDialog.Builder(MainActivity.this)
                        .setTitle("Delete")
                        .setMessage("Delete " + entry.getSiteName() + "?")
                        .setPositiveButton("Delete", (dialog, which) -> {
                            db.deleteEntry(entry.getId());
                            loadEntries();
                        })
                        .setNegativeButton("Cancel", null)
                        .show();
            }
        });

        recyclerView.setAdapter(adapter);

        // Filter entries based on search input
        etSearch.addTextChangedListener(new TextWatcher() {
            @Override
            public void beforeTextChanged(CharSequence s, int start, int count, int after) {}
            @Override
            public void onTextChanged(CharSequence s, int start, int before, int count) {
                adapter.setEntries(db.searchEntries(s.toString()));
            }
            @Override
            public void afterTextChanged(Editable s) {}
        });

        findViewById(R.id.btnAdd).setOnClickListener(v ->
                startActivity(new Intent(this, AddEditActivity.class)));

        findViewById(R.id.btnLogout).setOnClickListener(v -> {
            Intent intent = new Intent(MainActivity.this, LoginActivity.class);
            intent.setFlags(Intent.FLAG_ACTIVITY_NEW_TASK | Intent.FLAG_ACTIVITY_CLEAR_TASK);
            startActivity(intent);
        });
    }

    @Override
    protected void onResume() {
        super.onResume();
        loadEntries();
    }

    //Load entries and display in recyclerview
    private void loadEntries() {
        String query = etSearch.getText().toString();
        if (query.isEmpty()) {
            adapter.setEntries(db.getAllEntries());
        } else {
            adapter.setEntries(db.searchEntries(query));
        }
    }
}