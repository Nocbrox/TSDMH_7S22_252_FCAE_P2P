package mx.edu.tesoem.isc.tsdmh_7s22_252_fcae_p2p;

import android.content.Intent;
import android.os.Bundle;
import android.widget.Button;
import android.widget.EditText;
import android.widget.Toast;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

public class ColorActivity extends AppCompatActivity {

    EditText etNombreColor, etHexColor;
    Button btnGuardar, btnCancelar;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_color);

        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            v.setPadding(
                    insets.getInsets(WindowInsetsCompat.Type.systemBars()).left,
                    insets.getInsets(WindowInsetsCompat.Type.systemBars()).top,
                    insets.getInsets(WindowInsetsCompat.Type.systemBars()).right,
                    insets.getInsets(WindowInsetsCompat.Type.systemBars()).bottom);
            return insets;
        });

        etNombreColor = findViewById(R.id.etNombreColor);
        etHexColor = findViewById(R.id.etHexColor);
        btnGuardar = findViewById(R.id.btnGuardarColor);
        btnCancelar = findViewById(R.id.btnCancelar);

        btnGuardar.setOnClickListener(v -> {
            String nombre = etNombreColor.getText().toString().trim();
            String hex = etHexColor.getText().toString().trim();

            if (nombre.isEmpty() || hex.isEmpty()) {
                Toast.makeText(this, getString(R.string.msg_campos_vacios), Toast.LENGTH_SHORT).show();
                return;
            }

            Intent intent = new Intent(this, PrincipalActivity.class);
            intent.putExtra("nuevoColor", nombre);
            intent.putExtra("nuevoHex", hex);
            startActivity(intent);
            finish();
        });

        btnCancelar.setOnClickListener(v -> {
            Intent intent = new Intent(this, PrincipalActivity.class);
            startActivity(intent);
            finish();
        });
    }
}
