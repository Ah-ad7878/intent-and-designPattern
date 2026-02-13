package pk.org.cas.calculator_two;

import android.annotation.SuppressLint;
import android.content.Intent;
import android.net.Uri;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;

import androidx.appcompat.app.AppCompatActivity;

public class MapActivity extends AppCompatActivity {

    EditText ed_location;
    Button btn_Search;


    @SuppressLint("MissingInflatedId")
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_map);

        ed_location = findViewById(R.id.ed_location);
        btn_Search = findViewById(R.id.btn_Search);

        btn_Search.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                String location = ed_location.getText().toString().trim();
                if (location.isEmpty()){
                    ed_location.setError("first enter location");
                } else {
                    Uri intentUri = Uri.parse("geo:0,0?q=" + Uri.encode(location));
                    Intent intent = new Intent(Intent.ACTION_VIEW, intentUri);
                    

                    if (intent.resolveActivity(getPackageManager()) != null) {
                        startActivity(intent);
                    } else {
                        Intent mapIntent = new Intent(Intent.ACTION_VIEW, intentUri);
                        startActivity(mapIntent);
                    }
                }
            }
        });
    }
}
