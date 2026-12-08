package com.example.myapplication;

import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.TextView;

import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowCompat;
import androidx.core.view.WindowInsetsCompat;

public class MainActivity extends AppCompatActivity {
    private EditText Namebox;
    private TextView txt;
    private EditText WordOne;
    private EditText WordTwo;

    private Button subName;
    private Button sameCheck;


    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);

        WindowCompat.enableEdgeToEdge(getWindow());
        setContentView(R.layout.activity_main);

        Namebox = findViewById(R.id.NameBox);
        txt = findViewById(R.id.ResText);
        WordOne = findViewById(R.id.WordoneBox);
        WordTwo = findViewById(R.id.WordtwoBox);
        subName = findViewById(R.id.SubmitButton);
        sameCheck = findViewById(R.id.CheckButton);

        sameCheck.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                String txt1 = WordOne.getText().toString();
                String txt2 = WordTwo.getText().toString();
                if(txt1.equals(txt2)){
                    txt.setText("BOth the words are same ");
                }
                else{
                    txt.setText("Words arent same ");
                }
            }
        });
        subName.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                String text = Namebox.getText().toString();
                txt.setText(text);
            }
        });
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });
    }
}
