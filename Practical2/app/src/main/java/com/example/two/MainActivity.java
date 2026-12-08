package com.example.two;

import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.TextView;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

public class MainActivity extends AppCompatActivity {
    private EditText NumOne;
    private EditText NumTwo;
    private Button add;
    private Button sub;
    private Button mul;
    private Button div;
    private TextView res;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_main);

        NumOne=findViewById(R.id.NumOne);
        NumTwo=findViewById(R.id.NumTwo);
        res=findViewById(R.id.Result);
        add=findViewById(R.id.addButton);
        sub=findViewById(R.id.subButon);
        mul=findViewById(R.id.mulButton);
        div=findViewById(R.id.divButton);

        add.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                double a = Double.parseDouble(NumOne.getText().toString());
                double b = Double.parseDouble(NumTwo.getText().toString());
                double addR = a + b ;
                String txt = Double.toString(addR);
                res.setText(txt);
            }
        });

        sub.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                double a = Double.parseDouble(NumOne.getText().toString());
                double b = Double.parseDouble(NumTwo.getText().toString());
                double subR = a - b ;
                String txt = Double.toString(subR);
                res.setText(txt);
            }
        });

        mul.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                double a = Double.parseDouble(NumOne.getText().toString());
                double b = Double.parseDouble(NumTwo.getText().toString());
                double mulR = a * b ;
                String txt = Double.toString(mulR);
                res.setText(txt);
            }
        });
        div.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                double a = Double.parseDouble(NumOne.getText().toString());
                double b = Double.parseDouble(NumTwo.getText().toString());
                if (b==0)
                {
                    String txt = "CANT DIVIDE BY 0";
                    res.setText(txt);
                }
                else{
                double divR = a / b ;
                String txt = Double.toString(divR);
                res.setText(txt);
                }
            }
        });

        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });
    }
}