package com.example.ex132026;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.RadioButton;
import android.widget.RadioGroup;

import androidx.appcompat.app.AppCompatActivity;
import androidx.core.view.WindowCompat;

public class MainActivity extends AppCompatActivity{

    EditText et1;
    EditText et2;
    Button btn;
    RadioGroup rg;
    RadioButton rb1, rb2, rb3;
    int base,jump,num;


    public void done(View view){
        String str1 = et1.getText().toString();
        String str2 = et2.getText().toString();
        if(!str1.isEmpty() &&!str2.isEmpty()){
            num=Integer.parseInt(str1);
            jump=Integer.parseInt(str2);
        }
        if(rb1.isChecked()==true){
            base=2;
        }
        if(rb2.isChecked()==true){
            base=10;
        }
        if(rb3.isChecked()==true){
            base=16;
        }

        Intent si=new Intent(this,MainActivity2.class);
        si.putExtra("num",num);
        si.putExtra("jump",jump);

        if(base!=0){
            si.putExtra("base",base);
            startActivity(si);
        }
    }

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        WindowCompat.enableEdgeToEdge(getWindow());
        setContentView(R.layout.activity_main);

        rb1 = findViewById(R.id.rb1);
        rb2 = findViewById(R.id.rb2);
        rb3 = findViewById(R.id.rb3);
        btn=findViewById(R.id.btn);
        et1=findViewById(R.id.et1);
        et2=findViewById(R.id.et2);
        rg=findViewById(R.id.rg);

    }
    @Override
    protected void onResume() {
        super.onResume();
        et1.setText("");
        et2.setText("");
        rg.clearCheck();
    }
}
