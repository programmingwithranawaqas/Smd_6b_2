package com.example.smd_6b_2;

import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.TextView;
import android.widget.Toast;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

import com.google.android.material.textfield.TextInputEditText;

public class Dashboard extends AppCompatActivity {
    // hooks
    TextInputEditText tietId;
    Button btnCancel, btnSubmit;
    TextView tvResult;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_dashboard);
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });

        init();

        btnCancel.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                finish();
            }
        });

        btnSubmit.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                String id = tietId.getText().toString().trim();
                if(id.length() != 13)
                {
                    //tietId.setError("Invalid Id...");
                    Toast.makeText(Dashboard.this, "Invalid ID", Toast.LENGTH_SHORT).show();
                    return;
                }

                String dob = id.substring(0, 6);
                String year = "20"+dob.substring(0, 2);
                String [] months = {"", "January", "Feb", "March", "April"};
                String month = months[Integer.parseInt(dob.substring(2,4))];
                String gender= (Integer.parseInt(id.substring(6, 10))<5000)?"Female":"Male";
                String validity = (id.charAt(id.length()-1)=='0')?"Invalid":"Valid";
                String citizenship = (id.charAt(10)=='0')?"SA Citizen":"Permanent Resident";

                StringBuilder sb = new StringBuilder();
                sb.append("Date of Birth : ").append(dob.substring(4,6)).append("/").append(month).append("/").append(year);
                sb.append("\n").append("Gender : ").append(gender).append("\n");
                sb.append("CitizenShip : ").append(citizenship).append("\n");
                sb.append("Validity : ").append(validity).append("\n");

                tvResult.setText(sb.toString());


            }
        });


    }

    private void init()
    {
        tietId = findViewById(R.id.tietId);
        btnCancel = findViewById(R.id.btnCancel);
        btnSubmit = findViewById(R.id.btnSubmit);
        tvResult = findViewById(R.id.tvResult);
    }
}