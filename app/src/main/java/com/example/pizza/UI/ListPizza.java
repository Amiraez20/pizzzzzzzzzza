package com.example.pizza.UI;
import android.content.Intent;
import android.os.Bundle;
import android.widget.*;
import androidx.appcompat.app.AppCompatActivity;
import com.example.pizza.R;
import com.example.pizza.Adapter.Adapterforpizza;
import com.example.pizza.Pizza;
import com.example.pizza.services.PizzaService;
import java.util.List;
public class ListPizza extends AppCompatActivity{
    @Override
    protected void onCreate(Bundle b) {
        super.onCreate(b);
        setContentView(R.layout.activitylist);

        ListView lv = findViewById(R.id.lesPizzas);
        List<Pizza> pizzas = PizzaService.getInstance().findAll();

        lv.setAdapter(new Adapterforpizza(this, pizzas));

        lv.setOnItemClickListener((parent, view, pos, id) -> {
            Intent it = new Intent(this, Details.class);
            it.putExtra("pizza_position", pos); // ✅ position fiable
            startActivity(it);
        });
    }
}
