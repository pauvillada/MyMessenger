package co.edu.unipiloto.mymessenger;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.EditText;
import android.widget.TextView;

import androidx.appcompat.app.AppCompatActivity;

public class ReceiveMessageActivity extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_receive_message);
    }

    @Override
    protected void onResume() {
        super.onResume();
        mostrarHistorial();
    }

    public void onSendMessage(View view) {
        EditText campoMensaje = findViewById(R.id.message);
        String texto = campoMensaje.getText().toString();

        if (texto.equals("")) {
            // No hace nada si el campo está vacío
        } else {
            ChatRepository.agregarMensaje("Docente", texto);
            campoMensaje.setText("");
            mostrarHistorial();
        }
    }

    public void onGoToStudent(View view) {
        Intent intent = new Intent(this, MainActivity.class);
        startActivity(intent);
    }

    private void mostrarHistorial() {
        TextView vistaHistorial = findViewById(R.id.history);
        String textoCompleto = ChatRepository.obtenerHistorial();
        vistaHistorial.setText(textoCompleto);
    }
}