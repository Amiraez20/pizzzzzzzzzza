package com.example.pizza.UI;
import android.os.Bundle;
import android.widget.*;
import androidx.appcompat.app.AppCompatActivity;
import com.example.pizza.R;
import com.example.pizza.Pizza;
import com.example.pizza.services.PizzaService;
public class Details extends AppCompatActivity {
    @Override
    protected void onCreate(Bundle p) {
        super.onCreate(p);
        setContentView(R.layout.activitydetails);

        int pos = getIntent().getIntExtra("pizza_position", -1);
        Pizza pi = (pos >= 0) ? PizzaService.getInstance().findAll().get(pos) : null;
        Button btn_rtr = findViewById(R.id.boutonrtr);
        ImageView img = findViewById(R.id.pic);
        TextView title = findViewById(R.id.name);
        TextView meta = findViewById(R.id.metatv);
        TextView ingredients = findViewById(R.id.ingred);
        TextView desc = findViewById(R.id.descp);
        TextView steps = findViewById(R.id.stepspi);

        if (pi != null) {
            img.setImageResource(pi.getImageRes());
            title.setText(pi.getNom());
            meta.setText(pi.getDuree() + " - " + pi.getPrix() + " $");
            ingredients.setText(pi.getIngredients());
            desc.setText(pi.getDescription());
            steps.setText(pi.getEtapes());
        } else {
            title.setText("Oooops Pizza est introuvable !");
        }
        btn_rtr.setOnClickListener(view -> finish());
    }
}
