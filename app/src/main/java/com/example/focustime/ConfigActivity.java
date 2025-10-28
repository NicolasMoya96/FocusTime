package com.example.focustime;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.CheckBox;
import android.widget.EditText;
import android.widget.RadioButton;
import android.widget.RadioGroup;
import android.widget.Toast;
import androidx.appcompat.app.AppCompatActivity;

public class ConfigActivity extends AppCompatActivity {

    private EditText etNombre, etTiempoTrabajo, etTiempoDescanso, etObjetivo;
    private RadioGroup rgCategoria;
    private CheckBox cbAlarma, cbNotificaciones;
    private Button btnIniciarTimer;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_config);

        // Referenciar componentes
        etNombre = findViewById(R.id.etNombre);
        etTiempoTrabajo = findViewById(R.id.etTiempoTrabajo);
        etTiempoDescanso = findViewById(R.id.etTiempoDescanso);
        etObjetivo = findViewById(R.id.etObjetivo);
        rgCategoria = findViewById(R.id.rgCategoria);
        cbAlarma = findViewById(R.id.cbAlarma);
        cbNotificaciones = findViewById(R.id.cbNotificaciones);
        btnIniciarTimer = findViewById(R.id.btnIniciarTimer);

        // Listener del botón
        btnIniciarTimer.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                // Validar que los campos no estén vacíos
                String nombre = etNombre.getText().toString().trim();
                String tiempoTrabajo = etTiempoTrabajo.getText().toString().trim();
                String tiempoDescanso = etTiempoDescanso.getText().toString().trim();
                String objetivo = etObjetivo.getText().toString().trim();

                if (nombre.isEmpty() || tiempoTrabajo.isEmpty() ||
                        tiempoDescanso.isEmpty() || objetivo.isEmpty()) {
                    Toast.makeText(ConfigActivity.this,
                            "Por favor completa todos los campos",
                            Toast.LENGTH_SHORT).show();
                    return;
                }

                // Obtener categoría seleccionada
                int selectedId = rgCategoria.getCheckedRadioButtonId();
                RadioButton radioButton = findViewById(selectedId);
                String categoria = radioButton.getText().toString();

                // Obtener estado de los checkboxes
                boolean alarmaActivada = cbAlarma.isChecked();
                boolean notificacionesActivadas = cbNotificaciones.isChecked();

                // Pasar datos a la siguiente actividad
                Intent intent = new Intent(ConfigActivity.this, TimerActivity.class);
                intent.putExtra("nombre", nombre);
                intent.putExtra("tiempoTrabajo", Integer.parseInt(tiempoTrabajo));
                intent.putExtra("tiempoDescanso", Integer.parseInt(tiempoDescanso));
                intent.putExtra("objetivo", objetivo);
                intent.putExtra("categoria", categoria);
                intent.putExtra("alarma", alarmaActivada);
                intent.putExtra("notificaciones", notificacionesActivadas);

                startActivity(intent);
            }
        });
    }
}