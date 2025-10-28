package com.example.focustime;

import android.os.Bundle;
import android.os.CountDownTimer;
import android.view.View;
import android.widget.Button;
import android.widget.TextView;
import android.widget.Toast;
import androidx.appcompat.app.AppCompatActivity;

public class TimerActivity extends AppCompatActivity {

    private TextView tvBienvenida, tvDatosConfig, tvCronometro, tvEstado;
    private Button btnIniciarPausar, btnReiniciar, btnSalir;

    private String nombre, objetivo, categoria;
    private int tiempoTrabajo, tiempoDescanso;
    private boolean alarmaActivada, notificacionesActivadas;

    private CountDownTimer countDownTimer;
    private long tiempoRestante;
    private boolean timerEnEjecucion = false;
    private boolean esTiempoTrabajo = true;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_timer);

        // Referenciar componentes
        tvBienvenida = findViewById(R.id.tvBienvenida);
        tvDatosConfig = findViewById(R.id.tvDatosConfig);
        tvCronometro = findViewById(R.id.tvCronometro);
        tvEstado = findViewById(R.id.tvEstado);
        btnIniciarPausar = findViewById(R.id.btnIniciarPausar);
        btnReiniciar = findViewById(R.id.btnReiniciar);
        btnSalir = findViewById(R.id.btnSalir);

        // Recibir datos del Intent
        nombre = getIntent().getStringExtra("nombre");
        tiempoTrabajo = getIntent().getIntExtra("tiempoTrabajo", 25);
        tiempoDescanso = getIntent().getIntExtra("tiempoDescanso", 5);
        objetivo = getIntent().getStringExtra("objetivo");
        categoria = getIntent().getStringExtra("categoria");
        alarmaActivada = getIntent().getBooleanExtra("alarma", true);
        notificacionesActivadas = getIntent().getBooleanExtra("notificaciones", true);

        // Mostrar datos recibidos
        tvBienvenida.setText("¡Hola, " + nombre + "!");
        tvDatosConfig.setText("Objetivo: " + objetivo + "\n" +
                "Categoría: " + categoria + "\n" +
                "Trabajo: " + tiempoTrabajo + " min | Descanso: " + tiempoDescanso + " min\n" +
                "Alarma: " + (alarmaActivada ? "Activada" : "Desactivada") + "\n" +
                "Notificaciones: " + (notificacionesActivadas ? "Activadas" : "Desactivadas"));

        // Configurar tiempo inicial
        tiempoRestante = tiempoTrabajo * 60 * 1000; // Convertir a milisegundos
        actualizarCronometro();

        // Listeners de botones
        btnIniciarPausar.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                if (timerEnEjecucion) {
                    pausarTimer();
                } else {
                    iniciarTimer();
                }
            }
        });

        btnReiniciar.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                reiniciarTimer();
            }
        });

        btnSalir.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                finishAffinity();
                System.exit(0);
            }
        });
    }

    private void iniciarTimer() {
        countDownTimer = new CountDownTimer(tiempoRestante, 1000) {
            @Override
            public void onTick(long millisUntilFinished) {
                tiempoRestante = millisUntilFinished;
                actualizarCronometro();
            }

            @Override
            public void onFinish() {
                timerEnEjecucion = false;
                btnIniciarPausar.setText("Iniciar");

                if (esTiempoTrabajo) {
                    // Terminó el tiempo de trabajo
                    if (notificacionesActivadas) {
                        Toast.makeText(TimerActivity.this,
                                "¡Excelente trabajo, " + nombre + "! ¡Toma un descanso! 🎉",
                                Toast.LENGTH_LONG).show();
                    }
                    // Cambiar a tiempo de descanso
                    esTiempoTrabajo = false;
                    tiempoRestante = tiempoDescanso * 60 * 1000;
                    tvEstado.setText("Tiempo de Descanso");
                } else {
                    // Terminó el descanso
                    if (notificacionesActivadas) {
                        Toast.makeText(TimerActivity.this,
                                "¡Descanso terminado! ¡A seguir enfocado! 💪",
                                Toast.LENGTH_LONG).show();
                    }
                    // Volver a tiempo de trabajo
                    esTiempoTrabajo = true;
                    tiempoRestante = tiempoTrabajo * 60 * 1000;
                    tvEstado.setText("Tiempo de Trabajo");
                }

                actualizarCronometro();
            }
        }.start();

        timerEnEjecucion = true;
        btnIniciarPausar.setText("Pausar");
    }

    private void pausarTimer() {
        if (countDownTimer != null) {
            countDownTimer.cancel();
        }
        timerEnEjecucion = false;
        btnIniciarPausar.setText("Iniciar");
    }

    private void reiniciarTimer() {
        if (countDownTimer != null) {
            countDownTimer.cancel();
        }
        timerEnEjecucion = false;
        esTiempoTrabajo = true;
        tiempoRestante = tiempoTrabajo * 60 * 1000;
        tvEstado.setText("Tiempo de Trabajo");
        btnIniciarPausar.setText("Iniciar");
        actualizarCronometro();

        Toast.makeText(this, "Timer reiniciado", Toast.LENGTH_SHORT).show();
    }

    private void actualizarCronometro() {
        int minutos = (int) (tiempoRestante / 1000) / 60;
        int segundos = (int) (tiempoRestante / 1000) % 60;
        String tiempoFormateado = String.format("%02d:%02d", minutos, segundos);
        tvCronometro.setText(tiempoFormateado);
    }

    @Override
    protected void onDestroy() {
        super.onDestroy();
        if (countDownTimer != null) {
            countDownTimer.cancel();
        }
    }
}