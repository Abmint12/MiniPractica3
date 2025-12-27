package ec.edu.ug.mini_practica3;

import android.os.Bundle;
import android.widget.TextView;
import androidx.appcompat.app.AppCompatActivity;

public class DetailActivity extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_detail);

        TextView tvSaludo = findViewById(R.id.tvSaludo);

        // Recibir el nombre enviado
        String nombre = getIntent().getStringExtra("NOMBRE");

        if (nombre != null && !nombre.isEmpty()) {
            tvSaludo.setText("¡Hola " + nombre + "!");
        } else {
            tvSaludo.setText("¡Hola desconocido!");
        }
    }
}