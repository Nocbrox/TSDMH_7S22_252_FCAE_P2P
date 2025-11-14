package mx.edu.tesoem.isc.tsdmh_7s22_252_fcae_p2p;

import android.content.Intent;
import android.graphics.Color;
import android.os.Bundle;
import android.widget.ArrayAdapter;
import android.widget.Button;
import android.widget.Spinner;
import android.widget.Toast;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

import java.util.ArrayList;
import java.util.HashMap;

public class PrincipalActivity extends AppCompatActivity {

    Spinner spnColores;
    Button btnAplicar, btnAgregar;
    ArrayList<String> listaColores;
    HashMap<String, String> mapaColores;
    ArrayAdapter<String> adaptador;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_principal);

        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            v.setPadding(
                    insets.getInsets(WindowInsetsCompat.Type.systemBars()).left,
                    insets.getInsets(WindowInsetsCompat.Type.systemBars()).top,
                    insets.getInsets(WindowInsetsCompat.Type.systemBars()).right,
                    insets.getInsets(WindowInsetsCompat.Type.systemBars()).bottom);
            return insets;
        });

        spnColores = findViewById(R.id.spnColores);
        btnAplicar = findViewById(R.id.btnAplicar);
        btnAgregar = findViewById(R.id.btnAgregar);

        listaColores = new ArrayList<>();
        mapaColores = new HashMap<>();


        listaColores.add("Rojo");
        listaColores.add("Verde");
        listaColores.add("Azul");

        mapaColores.put("Rojo", "#FF0000");
        mapaColores.put("Verde", "#00FF00");
        mapaColores.put("Azul", "#0000FF");

        adaptador = new ArrayAdapter<>(this, android.R.layout.simple_spinner_dropdown_item, listaColores);
        spnColores.setAdapter(adaptador);

        btnAplicar.setOnClickListener(v -> {
            String seleccionado = spnColores.getSelectedItem().toString();
            String hex = mapaColores.get(seleccionado);
            try {
                findViewById(R.id.main).setBackgroundColor(Color.parseColor(hex));
            } catch (Exception e) {
                Toast.makeText(this, "Color inválido", Toast.LENGTH_SHORT).show();
            }
        });

        btnAgregar.setOnClickListener(v -> {
            Intent intent = new Intent(this, ColorActivity.class);
            startActivity(intent);
        });
    }

    @Override
    protected void onResume() {
        super.onResume();
        if (getIntent().hasExtra("nuevoColor") && getIntent().hasExtra("nuevoHex")) {
            String nuevoColor = getIntent().getStringExtra("nuevoColor");
            String nuevoHex = getIntent().getStringExtra("nuevoHex");
            if (nuevoColor != null && nuevoHex != null) {
                listaColores.add(nuevoColor);
                mapaColores.put(nuevoColor, nuevoHex);
                adaptador.notifyDataSetChanged();
                getIntent().removeExtra("nuevoColor");
                getIntent().removeExtra("nuevoHex");
            }
        }
    }
}
