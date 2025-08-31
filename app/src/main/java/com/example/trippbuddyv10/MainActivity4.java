package com.example.trippbuddyv10;

import android.content.SharedPreferences;
import android.os.Bundle;
import android.view.View;
import android.widget.AdapterView;
import android.widget.ArrayAdapter;
import android.widget.Button;
import android.widget.EditText;
import android.widget.Spinner;
import android.widget.TextView;
import android.widget.Toast;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

public class MainActivity4 extends AppCompatActivity {

    SharedPreferences sharedPreferences;
    final String PREFS_NAME = "TripPrefs";
    final String KEY_TRIPS = "SavedTrips";
    final String KEY_TRIP_COUNT = "TripCount";

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        Themes.applyTheme(this);
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_main4);
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });
        Spinner spinner = findViewById(R.id.spinner);
        String[] activities = {"Sightseeing", "Hiking", "Dining", "Museum Tour", "Bungee Jumping", "Swimming"};
        int[] costs = {150, 300, 350, 250, 550, 70};

        ArrayAdapter<String> adapter = new ArrayAdapter<>(this,android.R.layout.simple_spinner_item, activities);
        adapter.setDropDownViewResource(android.R.layout.simple_spinner_dropdown_item);
        spinner.setAdapter(adapter);

        spinner.setOnItemSelectedListener(new AdapterView.OnItemSelectedListener()
        {
            @Override
            public void onItemSelected(AdapterView<?> parent, View view, int position, long id)
            {
                String activity = activities[position];
                int cost = costs[position];
                Toast.makeText(getApplicationContext(), "You chose " + activity + " (Cost: R" + cost + ")", Toast.LENGTH_LONG).show();

            }
            @Override
            public void onNothingSelected(AdapterView<?> parent)
            {
                Toast.makeText(getApplicationContext(), "Please choose an activity", Toast.LENGTH_LONG).show();
            }
        });

        EditText etDestination = findViewById(R.id.etDestination);
        EditText etNotes = findViewById(R.id.etNotes);
        EditText etCustomExpenses = findViewById(R.id.etCustomExpense);
        EditText etStartDate = findViewById(R.id.etStartDate);
        EditText etEndDate = findViewById(R.id.etEndDate);
        Button btnSaveTrip = findViewById(R.id.button);
        sharedPreferences = getSharedPreferences(PREFS_NAME, MODE_PRIVATE);


        btnSaveTrip.setOnClickListener(new View.OnClickListener()
        {
            @Override
            public void onClick(View v)
            {
                String destination = etDestination.getText().toString().trim();
                String notes = etNotes.getText().toString().trim();
                String startDate = etStartDate.getText().toString().trim();
                String endDate = etEndDate.getText().toString().trim();
                String expenseInput = etCustomExpenses.getText().toString().trim();

                if(destination.isEmpty() || notes.isEmpty() || startDate.isEmpty() || endDate.isEmpty() || expenseInput.isEmpty())
                {
                    Toast.makeText(MainActivity4.this, "Please fill in all fields", Toast.LENGTH_SHORT).show();
                    return;
                }
                double expense;
                try 
                {
                    expense = Double.parseDouble(expenseInput);
                }
                catch (NumberFormatException e)
                {
                    Toast.makeText(MainActivity4.this, "Invalid expense number", Toast.LENGTH_SHORT).show();
                    return;
                }
                if(expense < 0)
                {
                    Toast.makeText(MainActivity4.this, "Expense cannot be negative", Toast.LENGTH_SHORT).show();
                    return;
                }

                double customExpense = Double.parseDouble(expenseInput);
                int position = spinner.getSelectedItemPosition();
                double activityCost = costs[position];
                double total = customExpense + activityCost;

                double discount = 0;
                if (3 >= 3)
                {
                    discount = total * 0.10;
                }
                double finalBudget = total - discount;

                String savedTrips = sharedPreferences.getString(KEY_TRIPS, "");

                String newTrip = "Destination: " + destination +
                        "\nNotes: " + notes +
                        "\nActivity: " + spinner.getSelectedItem().toString() +
                        "\nCustom Expense: R" + customExpense +
                        "\nActivity Cost: R" + activityCost +
                        "\nTotal: R" + total +
                        "\nDiscount: R" + discount +
                        "\nFinal Budget: R" + finalBudget +
                        "\nStart: " + startDate +
                        "\nEnd: " + endDate + "\n\n";

                String updatedTrips = savedTrips + newTrip;
                SharedPreferences.Editor editor = sharedPreferences.edit();
                editor.putString(KEY_TRIPS, updatedTrips);

                int tripCount = sharedPreferences.getInt(KEY_TRIP_COUNT, 0) + 1;
                editor.putInt(KEY_TRIP_COUNT, tripCount);
                editor.apply();

                TextView display = findViewById(R.id.tvSummary);
                display.setText(
                        "Total: R" + total +
                        "\nDiscount: R" + discount +
                        "\nFinal Budget: R" + finalBudget);
                Toast.makeText(MainActivity4.this, "Trip saved successfully!", Toast.LENGTH_SHORT).show();
            }
        });
    }
}
