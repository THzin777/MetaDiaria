package br.ulbra.meta;

import androidx.appcompat.app.AppCompatActivity;
import android.os.Bundle;
import android.view.View;
import android.widget.*;

public class MainActivity extends AppCompatActivity {

    EditText peso, idade, consumo;
    Button btnSedentario, btnModerado, btnIntenso, btnCalcular;
    TextView tvResultado;
    String atividadeSelecionada = "Sedentário"; // padrão

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        peso = findViewById(R.id.peso);
        idade = findViewById(R.id.idade);
        consumo = findViewById(R.id.consumo);
        btnSedentario = findViewById(R.id.btnSedentario);
        btnModerado = findViewById(R.id.btnModerado);
        btnIntenso = findViewById(R.id.btnIntenso);
        btnCalcular = findViewById(R.id.btnCalcular);
        tvResultado = findViewById(R.id.tvResultado);


        btnSedentario.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                atividadeSelecionada = "Sedentário";
                Toast.makeText(MainActivity.this, "Atividade: Sedentário", Toast.LENGTH_SHORT).show();
            }
        });

        btnModerado.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                atividadeSelecionada = "Moderado";
                Toast.makeText(MainActivity.this, "Atividade: Moderado", Toast.LENGTH_SHORT).show();
            }
        });

        btnIntenso.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                atividadeSelecionada = "Intenso";
                Toast.makeText(MainActivity.this, "Atividade: Intenso", Toast.LENGTH_SHORT).show();
            }
        });

        btnCalcular.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                if(peso.getText().toString().isEmpty() ||
                        idade.getText().toString().isEmpty() ||
                        consumo.getText().toString().isEmpty()){
                    Toast.makeText(MainActivity.this, "Preencha todos os campos!", Toast.LENGTH_SHORT).show();
                    return;
                }

                double p = Double.parseDouble(peso.getText().toString());
                int i = Integer.parseInt(idade.getText().toString());
                double consumido = Double.parseDouble(consumo.getText().toString());

                double consumoBase = p * 35;
                double extra = 0;

                if (atividadeSelecionada.equals("Moderado")) {
                    extra = 300;
                } else if (atividadeSelecionada.equals("Intenso")) {
                    extra = 600;
                }

                double consumoTotal = consumoBase + extra;
                double restante = consumoTotal - consumido;
                if (restante < 0) restante = 0;

                // CORRIGIDO: Uso correto do '\n' para quebra de linha e String.format para formatação.
                tvResultado.setText(
                        "Meta diária: " + String.format("%.2f", consumoTotal) + " ml\n" +
                                "Já consumido: " + String.format("%.2f", consumido) + " ml\n" +
                                "Restante: " + String.format("%.2f", restante) + " ml");
            }
        });
    }
}