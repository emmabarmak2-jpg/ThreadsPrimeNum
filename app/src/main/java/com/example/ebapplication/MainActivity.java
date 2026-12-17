package com.example.ebapplication;

import android.os.Bundle;
import android.widget.Button;
import android.widget.EditText;
import android.widget.TextView;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

public class MainActivity extends AppCompatActivity {

    // הגדרת המשתנים של רכיבי המסך
    EditText numberInput;
    Button searchButton;
    TextView resultText;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        // קישור בין המשתנים לרכיבים שבקובץ XML
        numberInput = findViewById(R.id.numberInput);
        searchButton = findViewById(R.id.searchButton);
        resultText = findViewById(R.id.resultText);

        // כאשר המשתמש לוחץ על כפתור החיפוש
        searchButton.setOnClickListener(v -> {

            // קבלת המספר שהמשתמש הכניס
            String input = numberInput.getText().toString();

            // בדיקה אם המשתמש לא הכניס מספר
            if (input.isEmpty()) {
                Toast.makeText(this, "Please enter a number",
                        Toast.LENGTH_SHORT).show();
                return;
            }

            // המרת הטקסט למספר שלם
            int number = Integer.parseInt(input);

            // בדיקה שהמספר חיובי
            if (number < 2) {
                resultText.setText("No prime numbers found.");
                return;
            }

            // הצגת הודעה בזמן החיפוש
            resultText.setText("Searching...");

            // יצירת Thread חדש לביצוע החיפוש
            new Thread(() -> {

                // משתנה שיכיל את כל המספרים הראשוניים
                StringBuilder result = new StringBuilder();

                // מעבר על כל המספרים מ-2 ועד המספר שהמשתמש הכניס
                for (int i = 2; i <= number; i++) {

                    boolean isPrime = true;

                    // בדיקה אם המספר מתחלק במספר אחר
                    for (int j = 2; j <= Math.sqrt(i); j++) {

                        if (i % j == 0) {
                            isPrime = false;
                            break;
                        }
                    }

                    // אם המספר ראשוני, מוסיפים אותו לתוצאה
                    if (isPrime) {
                        result.append(i).append(", ");
                    }
                }

                // העברת התוצאה למסך הראשי של האפליקציה
                runOnUiThread(() -> {

                    // הצגת המספרים הראשוניים
                    resultText.setText(result.toString());

                });

            }).start(); // הפעלת ה-Thread

        });
    }
}
