package com.example.calculadora;

import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.Toast;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

public class CalculaViagemActivity extends AppCompatActivity implements View.OnClickListener{

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_calcula_viagem);
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });

        Button btVoltar2 = findViewById(R.id.btVoltar2);
        btVoltar2.setOnClickListener(this);

        Button btCalcularViagem = findViewById(R.id.btCalculaViagem);
        btCalcularViagem.setOnClickListener(this);
    }

    @Override
    public void onClick(View v) {
        if (v.getId() == R.id.btVoltar2) {
            finish();
        } else if (v.getId() == R.id.btCalculaViagem) {
            calcularViagem();
        }
    }

    private void calcularViagem() {
        EditText etDist = findViewById(R.id.etDistancia);
        EditText etLitroComb = findViewById(R.id.etValorLitro);
        EditText etMediaKM = findViewById(R.id.etMediaKmLitro);

        double nDist = Double.parseDouble(etDist.getText().toString());
        double nLitro = Double.parseDouble(etLitroComb.getText().toString());
        double nMedia = Double.parseDouble(etMediaKM.getText().toString());

        double combustivelNecessario = 0;
        double custoTotal = 0;

            combustivelNecessario = nDist / nMedia;
            custoTotal = combustivelNecessario * nLitro;

        Toast.makeText(CalculaViagemActivity.this, String.format("O gasto total de combustível na viagem é de: R$ %.2f", custoTotal), Toast.LENGTH_LONG).show();
    }
}