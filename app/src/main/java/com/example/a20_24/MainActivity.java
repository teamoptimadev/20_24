package com.example.a20_24;


import androidx.appcompat.app.AppCompatActivity;
import android.os.Bundle;
import android.widget.ArrayAdapter;
import android.widget.Button;
import android.widget.Spinner;
import android.widget.TextView;

public class MainActivity extends AppCompatActivity {

    Spinner spinnerMon, spinnerTue, spinnerWed, spinnerThu, spinnerFri;
    Button btnShow;
    TextView textResult;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        spinnerMon = findViewById(R.id.spinnerMon);
        spinnerTue = findViewById(R.id.spinnerTue);
        spinnerWed = findViewById(R.id.spinnerWed);
        spinnerThu = findViewById(R.id.spinnerThu);
        spinnerFri = findViewById(R.id.spinnerFri);

        btnShow = findViewById(R.id.btnShow);
        textResult = findViewById(R.id.textResult);

        String[] subjects = {"Math", "Science", "English", "History", "Computer", "PE"};

        ArrayAdapter<String> adapter =
                new ArrayAdapter<>(this, android.R.layout.simple_spinner_dropdown_item, subjects);

        spinnerMon.setAdapter(adapter);
        spinnerTue.setAdapter(adapter);
        spinnerWed.setAdapter(adapter);
        spinnerThu.setAdapter(adapter);
        spinnerFri.setAdapter(adapter);

        btnShow.setOnClickListener(v -> showTimetable());
    }

    private void showTimetable() {
        String mon = spinnerMon.getSelectedItem().toString();
        String tue = spinnerTue.getSelectedItem().toString();
        String wed = spinnerWed.getSelectedItem().toString();
        String thu = spinnerThu.getSelectedItem().toString();
        String fri = spinnerFri.getSelectedItem().toString();

        String result =
                "Weekly Timetable:\n\n" +
                        "Monday: " + mon + "\n" +
                        "Tuesday: " + tue + "\n" +
                        "Wednesday: " + wed + "\n" +
                        "Thursday: " + thu + "\n" +
                        "Friday: " + fri;

        textResult.setText(result);
    }
}
