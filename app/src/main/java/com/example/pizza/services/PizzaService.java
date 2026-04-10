package com.example.pizza.services;
import com.example.pizza.Pizza;
import com.example.pizza.dao.IDaopizza;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public class PizzaService implements IDaopizza<Pizza> {
    private static PizzaService INSTANCE;
    private final List<Pizza> data = new ArrayList<>();
    private PizzaService() {
        seed();
    }
    public static PizzaService getInstance() {
        if (INSTANCE == null) INSTANCE = new PizzaService();
        return INSTANCE;
    }
    private void seed(){
        data.add(new Pizza(1L,"MARGHERITA CLASSICA", 3.0,
                com.example.pizza.R.mipmap.pizza_margherita, "20 min",
                "- Pâte à pizza fraîche\n- Sauce tomate San Marzano\n- Mozzarella di bufala\n- Basilic frais\n- Huile d'olive extra vierge",
                "La reine des pizzas italiennes, simple et authentique.",
                "Etape 1: Étaler la sauce et la mozzarella.\nEtape 2: Cuire à haute température.\nEtape 3: Ajouter le basilic frais à la sortie du four."));

        data.add(new Pizza(2L,"REGINA (ROYALE)", 3.5,
                com.example.pizza.R.mipmap.pizza_regina, "25 min",
                "- Jambon cuit\n- Champignons de Paris frais\n- Mozzarella\n- Olives noires\n- Sauce tomate",
                "Un classique indémodable aux saveurs équilibrées.",
                "Etape 1: Disposer les champignons et le jambon sur la base tomate.\nEtape 2: Enfourner 10-12 minutes."));

        data.add(new Pizza(3L,"QUATRE FROMAGES", 4.0,
                com.example.pizza.R.mipmap.pizza_4fromages, "25 min",
                "- Mozzarella\n- Gorgonzola\n- Parmesan (Grana Padano)\n- Chèvre ou Fontina",
                "Une pizza riche et onctueuse pour les amateurs de fromage.",
                "Etape 1: Répartir les quatre types de fromage de manière homogène.\nEtape 2: Cuire jusqu'à ce que le mélange soit bien doré."));

        data.add(new Pizza(4L,"PEPPERONI FEAST", 3.5,
                com.example.pizza.R.mipmap.pizza_pepperoni, "20 min",
                "- Tranches de pepperoni épicé\n- Mozzarella abondante\n- Origan séché\n- Sauce tomate",
                "La pizza préférée des fans de saveurs relevées.",
                "Etape 1: Couvrir la base de mozzarella.\nEtape 2: Ajouter une généreuse couche de pepperoni.\nEtape 3: Saupoudrer d'origan avant de cuire."));

        data.add(new Pizza(5L,"VEGETARIENNE", 3.0,
                com.example.pizza.R.mipmap.pizza_vege, "30 min",
                "- Poivrons grillés\n- Courgettes\n- Aubergines\n- Tomates cerises\n- Oignons rouges",
                "Un festival de légumes croquants et colorés.",
                "Etape 1: Pré-griller légèrement les légumes.\nEtape 2: Disposer sur la pâte et cuire."));

        data.add(new Pizza(6L,"HAWAÏENNE", 3.5,
                com.example.pizza.R.mipmap.pizza_hawaii, "25 min",
                "- Jambon blanc\n- Morceaux d'ananas frais\n- Mozzarella\n- Sauce tomate",
                "Le fameux mélange sucré-salé qui divise mais régale.",
                "Etape 1: Garnir avec le jambon.\nEtape 2: Ajouter les dés d'ananas avant la cuisson."));

        data.add(new Pizza(7L,"FRUTTI DI MARE", 4.5,
                com.example.pizza.R.mipmap.pizza_ocean, "35 min",
                "- Crevettes\n- Moules décoquillées\n- Calamars\n- Ail et persillade\n- Citron",
                "Le goût iodé de la mer sur une pâte croustillante.",
                "Etape 1: Sauter rapidement les fruits de mer à l'ail.\nEtape 2: Garnir la pizza et enfourner."));

        data.add(new Pizza(8L,"QUATTRO STAGIONI", 4.0,
                com.example.pizza.R.mipmap.pizza_4saisons, "40 min",
                "- Artichauts\n- Olives\n- Jambon\n- Champignons\n- Sauce tomate et mozzarella",
                "Quatre sections distinctes pour représenter les saisons.",
                "Etape 1: Diviser visuellement la pizza en 4.\nEtape 2: Placer un ingrédient différent dans chaque zone."));

        data.add(new Pizza(9L,"PIZZA FERMIÈRE", 3.5,
                com.example.pizza.R.mipmap.pizza_ferme, "30 min",
                "- Crème fraîche (base blanche)\n- Lardons fumés\n- Pommes de terre en rondelles\n- Oignons",
                "Une pizza généreuse façon tartiflette.",
                "Etape 1: Étaler la crème fraîche.\nEtape 2: Ajouter les patates cuites et les lardons.\nEtape 3: Cuire jusqu'au gratinage."));

        data.add(new Pizza(10L,"BUFFALO SPICY", 3.5,
                com.example.pizza.R.mipmap.pizza_buffalo, "30 min",
                "- Viande hachée\n- Sauce Buffalo piquante\n- Piments Jalapeños\n- Maïs d'inde",
                "Une explosion de chaleur inspirée de la cuisine tex-mex.",
                "Etape 1: Cuire la viande avec les épices.\nEtape 2: Ajouter les piments avant de mettre au four."));
        data.add(new Pizza(11L,"PIZZA AUX TRUFFES", 5.0,
                com.example.pizza.R.mipmap.pizza_truffe, "30 min",
                "- Crème de truffe noire\n- Champignons de Paris\n- Mozzarella fior di latte\n- Roquette fraîche\n- Huile de truffe",
                "Une pizza raffinée aux arômes boisés intenses.",
                "Etape 1: Étaler la crème de truffe.\nEtape 2: Ajouter les champignons et cuire.\nEtape 3: Garnir de roquette et d'huile à la sortie."));

        data.add(new Pizza(12L,"NORVÉGIENNE", 4.5,
                com.example.pizza.R.mipmap.pizza_saumon, "25 min",
                "- Saumon fumé\n- Crème fraîche épaisse\n- Aneth fraîche\n- Baies roses\n- Citron",
                "La fraîcheur de l'océan sur une base onctueuse.",
                "Etape 1: Cuire la pâte avec la crème.\nEtape 2: Déposer les tranches de saumon après cuisson pour garder leur fondant.\nEtape 3: Saupoudrer d'aneth."));

        data.add(new Pizza(13L,"MEXICAINE CALIENTE", 3.5,
                com.example.pizza.R.mipmap.pizza_mexique, "35 min",
                "- Bœuf haché épicé\n- Maïs\n- Haricots rouges\n- Poivrons rouges\n- Piment oiseau",
                "Une pizza généreuse et relevée aux saveurs du Mexique.",
                "Etape 1: Faire revenir le bœuf avec les épices.\nEtape 2: Répartir tous les ingrédients sur la sauce tomate.\nEtape 3: Enfourner 15 min."));

        data.add(new Pizza(14L,"PIZZA AU CHÈVRE ET MIEL", 3.0,
                com.example.pizza.R.mipmap.pizza_miel, "20 min",
                "- Fromage de chèvre (bûche)\n- Miel liquide\n- Noix concassées\n- Mozzarella\n- Base crème ou tomate",
                "Le mariage parfait entre la douceur du miel et le caractère du chèvre.",
                "Etape 1: Disposer les rondelles de chèvre.\nEtape 2: Cuire jusqu'à coloration.\nEtape 3: Verser un filet de miel et ajouter les noix avant de servir."));
    }
    @Override
    public Pizza createpi(Pizza pi) {
        data.add(pi);
        return pi;
    }
    @Override
    public Pizza updatepi(Pizza pi) {
        for (int i = 0; i < data.size(); i++) {
            if (data.get(i).getId() == pi.getId()) {
                data.set(i, pi);
                return pi;
            }
        }
        return null;
    }
    @Override
    public boolean deletepi(long pi_id) {
        return data.removeIf(x -> x.getId() == pi_id);
    }
    @Override
    public Pizza findById(long pi_id) {
        for (Pizza p : data) if (p.getId() == pi_id) return p;
        return null;
    }
    @Override
    public List<Pizza> findAll() {
        return Collections.unmodifiableList(data);
    }
}
