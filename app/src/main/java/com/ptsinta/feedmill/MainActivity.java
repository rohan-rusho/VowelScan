package com.ptsinta.feedmill;

import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.TextView;
import android.widget.LinearLayout;
import androidx.appcompat.app.AppCompatActivity;

public class MainActivity extends AppCompatActivity {

    private EditText inputText;
    private TextView resultText, resultPlaceholder;
    private Button btnCount, btnShare, btnCopy;
    private LinearLayout actionButtons;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main); // Use your XML file name here

        inputText = findViewById(R.id.inputText);
        resultText = findViewById(R.id.resultText);
        resultPlaceholder = findViewById(R.id.resultPlaceholder);
        btnCount = findViewById(R.id.btnCount);
        btnShare = findViewById(R.id.btnShare);
        btnCopy = findViewById(R.id.btnCopy);
        actionButtons = findViewById(R.id.actionButtons);

        btnCount.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                String text = inputText.getText().toString();
                int vowelCount = countVowels(text);

                resultText.setText(String.valueOf(vowelCount));
                resultPlaceholder.setText("Vowel count:");
                actionButtons.setVisibility(View.VISIBLE);
                btnShare.setVisibility(View.VISIBLE);
                btnCopy.setVisibility(View.VISIBLE);
            }
        });

        btnCopy.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                String countResult = resultText.getText().toString();
                android.content.ClipboardManager clipboard =
                        (android.content.ClipboardManager) getSystemService(CLIPBOARD_SERVICE);
                android.content.ClipData clip = android.content.ClipData.newPlainText("Vowel Count", countResult);
                clipboard.setPrimaryClip(clip);
            }
        });

        btnShare.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                String countResult = resultText.getText().toString();
                String shareText = "Vowel count: " + countResult;
                android.content.Intent shareIntent = new android.content.Intent(android.content.Intent.ACTION_SEND);
                shareIntent.setType("text/plain");
                shareIntent.putExtra(android.content.Intent.EXTRA_TEXT, shareText);
                startActivity(android.content.Intent.createChooser(shareIntent, "Share via"));
            }
        });
    }

    private int countVowels(String input) {
        int count = 0;
        for (char c : input.toLowerCase().toCharArray()) {
            if ("aeiou".indexOf(c) != -1) count++;
        }
        return count;
    }
}