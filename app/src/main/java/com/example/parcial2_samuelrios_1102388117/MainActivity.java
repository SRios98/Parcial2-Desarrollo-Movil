package com.example.parcial2_samuelrios_1102388117;


import androidx.appcompat.app.AppCompatActivity;
import android.os.Bundle;
import android.view.View;
import android.view.inputmethod. InputMethodManager;
import android.widget.Button;
import android.widget.EditText;
import android.widget.TextView;
import android.content.Context;
import android.widget.Toast;
import java.math.BigDecimal;

public class MainActivity extends AppCompatActivity {

    private EditText etNumber1, etNumber2;
    private Button btnOperar;
    private TextView tvResult;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        etNumber1 = findViewById(R.id.etNumber1);
        etNumber2 = findViewById(R.id.etNumber2);
        btnOperar = findViewById(R.id.btnOperar);
        tvResult = findViewById(R.id.tvResult);

        btnOperar.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                hideKeyboard();
                sumar();
                restar();
                multiplicar();
                dividir();
            }
        });
    }

    private void multiplicar() {
        String s1 = etNumber1.getText().toString().trim();
        String s2 = etNumber2.getText().toString().trim();

        if (s1.isEmpty() || s2.isEmpty()) {
            Toast.makeText(this, "Ingresa ambos números", Toast.LENGTH_SHORT).show();
            return;
        }

        try {
            BigDecimal n1 = new BigDecimal(s1);
            BigDecimal n2 = new BigDecimal(s2);
            BigDecimal resultado = n1.multiply(n2);

            String resultadoStr = formatBigDecimal(resultado);
            tvResult.append("\n"+"Multiplicación: " + resultadoStr + "\n");

        } catch (NumberFormatException e) {
            Toast.makeText(this, "Formato de número inválido", Toast.LENGTH_SHORT).show();
        }
    }

    private void dividir() {
        String s1 = etNumber1.getText().toString().trim();
        String s2 = etNumber2.getText().toString().trim();

        if (s1.isEmpty() || s2.isEmpty()) {
            Toast.makeText(this, "Ingresa ambos números", Toast.LENGTH_SHORT).show();
            return;
        }

        try {
            BigDecimal n1 = new BigDecimal(s1);
            BigDecimal n2 = new BigDecimal(s2);

            String resultadoDivision;
            if (n2.compareTo(BigDecimal.ZERO) == 0) {
                resultadoDivision = "No se puede dividir entre cero";
            } else {
                BigDecimal resultado = n1.divide(n2, 10, BigDecimal.ROUND_HALF_UP); // 10 decimales
                resultadoDivision = formatBigDecimal(resultado);
            }

            tvResult.append("División: " + resultadoDivision + "\n");

        } catch (NumberFormatException e) {
            Toast.makeText(this, "Formato de número inválido", Toast.LENGTH_SHORT).show();
        }
    }

    private void sumar() {
        String s1 = etNumber1.getText().toString().trim();
        String s2 = etNumber2.getText().toString().trim();

        if (s1.isEmpty() || s2.isEmpty()) {
            Toast.makeText(this, "Ingresa ambos números", Toast.LENGTH_SHORT).show();
            return;
        }

        try {
            BigDecimal n1 = new BigDecimal(s1);
            BigDecimal n2 = new BigDecimal(s2);
            BigDecimal resultado = n1.add(n2);

            String resultadoStr = formatBigDecimal(resultado);
            tvResult.append("Suma: " + resultadoStr + "\n");

        } catch (NumberFormatException e) {
            Toast.makeText(this, "Formato de número inválido", Toast.LENGTH_SHORT).show();
        }
    }

    private void restar() {
        String s1 = etNumber1.getText().toString().trim();
        String s2 = etNumber2.getText().toString().trim();

        if (s1.isEmpty() || s2.isEmpty()) {
            Toast.makeText(this, "Ingresa ambos números", Toast.LENGTH_SHORT).show();
            return;
        }

        try {
            BigDecimal n1 = new BigDecimal(s1);
            BigDecimal n2 = new BigDecimal(s2);
            BigDecimal resultado = n1.subtract(n2);

            String resultadoStr = formatBigDecimal(resultado);
            tvResult.append("Resta: " + resultadoStr + "\n");

        } catch (NumberFormatException e) {
            Toast.makeText(this, "Formato de número inválido", Toast.LENGTH_SHORT).show();
        }
    }

    private String formatBigDecimal(BigDecimal value) {
        // Si es un entero exacto, mostrar sin decimales
        try {
            if (value.stripTrailingZeros().scale() <= 0) {
                return value.toBigInteger().toString();
            } else {
                return value.stripTrailingZeros().toPlainString();
            }
        } catch (Exception e) {
            return value.toPlainString();
        }
    }

    private void hideKeyboard() {
        View view = this.getCurrentFocus();
        if (view != null) {
            InputMethodManager imm = (InputMethodManager) getSystemService(Context.INPUT_METHOD_SERVICE);
            imm.hideSoftInputFromWindow(view.getWindowToken(), 0);
        }
    }

}
