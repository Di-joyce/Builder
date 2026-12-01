public class Directeur {
    public Pizza construirePizzaPiquante() {
        MonteurPizza pizzap = new MonteurPizzaPiquante();
        return pizzap.getPizza();
    }

    public Pizza construirePizzaReine() {
        MonteurPizza pizzaReine = new MonteurPizzaReine();
        return pizzaReine.getPizza();
    }

    // NOUVELLE METHODE
    public Pizza construirePizzaVegetarienne() {
        MonteurPizza pizzaVegetarienne = new MonteurPizzaVegetarienne();
        return pizzaVegetarienne.getPizza();
    }
}