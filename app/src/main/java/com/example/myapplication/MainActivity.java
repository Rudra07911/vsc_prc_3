package com.example.myapplication;

import android.os.Bundle;
import android.widget.Button;
import android.widget.EditText;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

public class MainActivity extends AppCompatActivity {

    EditText outputBox;
    int inputOne = -1;
    int inputTwo = -1;
    int digit = -1;
    String op = "";
    int[] resultArr;

    int[] buildNumber(int inputOne, int inputTwo, int digit, String op) {
        if (inputOne == -1) {
            inputOne = digit;
            outputBox.setText(Integer.toString(inputOne));
        } else if (inputOne != -1 && op.equals("")) {
            inputOne = (inputOne * 10) + digit;
            outputBox.setText(Integer.toString(inputOne));
        } else if (inputOne != -1 && !op.equals("") && inputTwo != -1) {
            inputTwo = (inputTwo * 10) + digit;
            outputBox.setText(Integer.toString(inputTwo));
        } else {
            inputTwo = digit;
            outputBox.setText(Integer.toString(inputTwo));
        }

        return new int[]{inputOne, inputTwo};
    }

    int calculate(int inputOne, int inputTwo, String op) {
        if (op.equals("+")) {
            int ans = inputOne + inputTwo;
            outputBox.setText(Integer.toString(ans));
            return ans;
        } else if (op.equals("-")) {
            int ans = inputOne - inputTwo;
            outputBox.setText(Integer.toString(ans));
            return ans;
        } else if (op.equals("*")) {
            int ans = inputOne * inputTwo;
            outputBox.setText(Integer.toString(ans));
            return ans;
        } else if (op.equals("/")) {
            int ans = -1;
            if (inputTwo != 0) {
                ans = inputOne / inputTwo;
                outputBox.setText(Integer.toString(ans));
            } else {
                outputBox.setText("cant be divide by zero");
            }
            return ans;
        } else {
            return -1;
        }
    }

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_main);
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });

        Button eqButton = findViewById(R.id.eqButton);
        Button clrButton = findViewById(R.id.clrButton);
        Button numNineButton = findViewById(R.id.numNineButton);
        Button addButton = findViewById(R.id.addButton);

        Button numSixButton = findViewById(R.id.numSixButton);
        Button numSevenButton = findViewById(R.id.numSevenButton);
        Button numEightButton = findViewById(R.id.numEightButton);
        Button subButton = findViewById(R.id.subButton);

        Button numFiveButton = findViewById(R.id.numFiveButton);
        Button numFourButton = findViewById(R.id.numFourButton);
        Button numThreeButton = findViewById(R.id.numThreeButton);
        Button mulButton = findViewById(R.id.mulButton);

        Button numZeroButton = findViewById(R.id.numZeroButton);
        Button numOneButton = findViewById(R.id.numOneButton);
        Button numTwoButton = findViewById(R.id.numTwoButton);
        Button divButton = findViewById(R.id.divButton);

        outputBox = findViewById(R.id.outputBox);

        eqButton.setOnClickListener(e -> {
            inputOne = calculate(inputOne, inputTwo, op);
            inputTwo = -1;
            op = "";
        });

        clrButton.setOnClickListener(e -> {
            outputBox.setText("");
            inputOne = -1;
            inputTwo = -1;
            op = "";
        });

        numNineButton.setOnClickListener(e -> {
            digit = 9;
            resultArr = buildNumber(inputOne, inputTwo, digit, op);
            inputOne = resultArr[0];
            inputTwo = resultArr[1];
        });

        numEightButton.setOnClickListener(e -> {
            digit = 8;
            resultArr = buildNumber(inputOne, inputTwo, digit, op);
            inputOne = resultArr[0];
            inputTwo = resultArr[1];
        });

        numSevenButton.setOnClickListener(e -> {
            digit = 7;
            resultArr = buildNumber(inputOne, inputTwo, digit, op);
            inputOne = resultArr[0];
            inputTwo = resultArr[1];
        });

        numSixButton.setOnClickListener(e -> {
            digit = 6;
            resultArr = buildNumber(inputOne, inputTwo, digit, op);
            inputOne = resultArr[0];
            inputTwo = resultArr[1];
        });

        numFiveButton.setOnClickListener(e -> {
            digit = 5;
            resultArr = buildNumber(inputOne, inputTwo, digit, op);
            inputOne = resultArr[0];
            inputTwo = resultArr[1];
        });

        numFourButton.setOnClickListener(e -> {
            digit = 4;
            resultArr = buildNumber(inputOne, inputTwo, digit, op);
            inputOne = resultArr[0];
            inputTwo = resultArr[1];
        });

        numThreeButton.setOnClickListener(e -> {
            digit = 3;
            resultArr = buildNumber(inputOne, inputTwo, digit, op);
            inputOne = resultArr[0];
            inputTwo = resultArr[1];
        });

        numTwoButton.setOnClickListener(e -> {
            digit = 2;
            resultArr = buildNumber(inputOne, inputTwo, digit, op);
            inputOne = resultArr[0];
            inputTwo = resultArr[1];
        });

        numOneButton.setOnClickListener(e -> {
            digit = 1;
            resultArr = buildNumber(inputOne, inputTwo, digit, op);
            inputOne = resultArr[0];
            inputTwo = resultArr[1];
        });

        numZeroButton.setOnClickListener(e -> {
            digit = 0;
            resultArr = buildNumber(inputOne, inputTwo, digit, op);
            inputOne = resultArr[0];
            inputTwo = resultArr[1];
        });

        addButton.setOnClickListener(e -> {
            op = "+";
            outputBox.setText(op);
        });

        subButton.setOnClickListener(e -> {
            op = "-";
            outputBox.setText(op);
        });

        mulButton.setOnClickListener(e -> {
            op = "*";
            outputBox.setText(op);
        });

        divButton.setOnClickListener(e -> {
            op = "/";
            outputBox.setText(op);
        });
    }
}