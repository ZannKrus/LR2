package com.example.lr2;

import android.os.Bundle;
import android.text.TextWatcher;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.TextView;

import androidx.activity.EdgeToEdge;
import androidx.annotation.NonNull;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

public class MainActivity extends AppCompatActivity {

    private static final String KEY_OPERAND1 = "OPERAND1";
    private static final String KEY_OPERAND2 = "OPERAND2";
    private static final String KEY_OPERATOR = "OPERATOR";
    private static final String KEY_RESULT = "RESULT";
    private EditText editTextOperand1, editTextOperand2;
    private TextView textViewOperator, textViewResult;
    private Button buttonAdd, buttonSubtract, buttonMultiply, buttonDivide, buttonClear;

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
        //инициализация полей и кнопок
        initViews();

        //прослушка изменения полей и нажатия кнопок
        setListeners();

        //восстановление полсе поворота экрана
        if (savedInstanceState != null) {
            editTextOperand1.setText(savedInstanceState.getString(KEY_OPERAND1));
            editTextOperand2.setText(savedInstanceState.getString(KEY_OPERAND2));
            textViewOperator.setText(savedInstanceState.getString(KEY_OPERATOR));
            textViewResult.setText(savedInstanceState.getString(KEY_RESULT));
        }
    }

    private void initViews() {
        editTextOperand1 = findViewById(R.id.editTextOperand1);
        editTextOperand2 = findViewById(R.id.editTextOperand2);
        textViewOperator = findViewById(R.id.textViewOperator);
        textViewResult = findViewById(R.id.textViewResult);
        buttonAdd = findViewById(R.id.buttonAdd);
        buttonSubtract = findViewById(R.id.buttonSubtract);
        buttonMultiply = findViewById(R.id.buttonMultiply);
        buttonDivide = findViewById(R.id.buttonDivide);
        buttonClear = findViewById(R.id.buttonClear);
    }

    private void setListeners() {

        View.OnClickListener operatorListener = v -> {
            Button b = (Button) v;
            textViewOperator.setText(b.getText().toString());
            calculate();
        };

        buttonAdd.setOnClickListener(operatorListener);
        buttonSubtract.setOnClickListener(operatorListener);
        buttonMultiply.setOnClickListener(operatorListener);
        buttonDivide.setOnClickListener(operatorListener);

        buttonClear.setOnClickListener(v -> {
            editTextOperand1.setText("");
            editTextOperand2.setText("");
            textViewResult.setText("0.0");
        });

        TextWatcher textWatcher = new TextWatcher() {
            @Override
            public void beforeTextChanged(CharSequence s, int start, int count, int after) {}

            @Override
            public void onTextChanged(CharSequence s, int start, int before, int count) {}

            @Override
            public void afterTextChanged(android.text.Editable s) {
                calculate();
            }

        };
        editTextOperand1.addTextChangedListener(textWatcher);
        editTextOperand2.addTextChangedListener(textWatcher);

    }

    private void calculate() {
        String operand1Str = editTextOperand1.getText().toString();
        String operand2Str = editTextOperand2.getText().toString();

        if (operand1Str.isEmpty()
            || operand2Str.isEmpty()
            || operand1Str.equals(".")
            || operand2Str.equals(".")
            || operand1Str.equals("-")
            || operand2Str.equals("-")
        ) {
            textViewResult.setText("0.0");
            return;
        }
        try {
            double operand1 = Double.parseDouble(operand1Str);
            double operand2 = Double.parseDouble(operand2Str);
            String operator = textViewOperator.getText().toString();
            double result = 0.0;

            switch (operator) {
                case "+":
                    result = operand1 + operand2;
                    break;
                case "-":
                    result = operand1 - operand2;
                    break;
                case "*":
                    result = operand1 * operand2;
                    break;
                case "/":
                    result = operand1 / operand2;
                    break;
            }
            if (operand2 == 0.0 && operator.equals("/")) {
                textViewResult.setText("Ошибка! Деление на 0!");
                return;
            }
            if (result == (long) result) {
                textViewResult.setText(String.format("%d", (long) result));
            } else {
                textViewResult.setText(String.format("%s", result));
            }
        } catch (NumberFormatException e) {
            textViewResult.setText("Ошибка");
        }
    }

    // Сохранение состояния перед уничтожением Activity (для сохранения состояния при повороте экрана)
    @Override
    protected void onSaveInstanceState(@NonNull Bundle outState) {
        super.onSaveInstanceState(outState);
        outState.putString(KEY_OPERAND1, editTextOperand1.getText().toString());
        outState.putString(KEY_OPERAND2, editTextOperand2.getText().toString());
        outState.putString(KEY_OPERATOR, textViewOperator.getText().toString());
        outState.putString(KEY_RESULT, textViewResult.getText().toString());
    }
}