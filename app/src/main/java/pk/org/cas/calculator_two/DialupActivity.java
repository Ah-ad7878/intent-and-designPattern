package pk.org.cas.calculator_two;

import android.content.Intent;
import android.net.Uri;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

public class DialupActivity extends AppCompatActivity {

    EditText ed_number;
    Button btn_dialup;


    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_dialup);

        ed_number = findViewById(R.id.ed_number);
        btn_dialup = findViewById(R.id.btn_dialup);



        btn_dialup.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                String number = ed_number.getText().toString().trim();
                if (number.isEmpty()){
                    ed_number.setError("Enter Number first");
                } else {
                    Intent intent = new Intent(Intent.ACTION_DIAL);
                    intent.setData(Uri.parse("tel:" + number));
                    startActivity(intent);
                }
            }
        });


    }
}
