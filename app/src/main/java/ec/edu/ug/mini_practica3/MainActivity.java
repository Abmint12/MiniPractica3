package ec.edu.ug.mini_practica3;

import android.content.Intent;
import android.os.Bundle;
import android.widget.Button;
import android.widget.EditText;
import androidx.appcompat.app.AppCompatActivity;

public class MainActivity extends AppCompatActivity {

    private EditText etNombre;
    private static final String KEY_NOMBRE = "nombre_guardado";

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        etNombre = findViewById(R.id.etNombre);
        Button btnDetalle = findViewById(R.id.btnDetalle);

        btnDetalle.setOnClickListener(v -> {
            String nombre = etNombre.getText().toString().trim();
            if (!nombre.isEmpty()) {
                Intent intent = new Intent(MainActivity.this, DetailActivity.class);
                intent.putExtra("NOMBRE", nombre);
                startActivity(intent);
            } else {
                etNombre.setError("Por favor ingresa tu nombre");
            }
        });

        // Recuperar texto si la pantalla se rota
        if (savedInstanceState != null) {
            String nombreGuardado = savedInstanceState.getString(KEY_NOMBRE);
            etNombre.setText(nombreGuardado);
        }
    }

    // Paso 4: Guardar el texto al rotar la pantalla
    @Override
    protected void onSaveInstanceState(Bundle outState) {
        super.onSaveInstanceState(outState);
        outState.putString(KEY_NOMBRE, etNombre.getText().toString());
    }
}