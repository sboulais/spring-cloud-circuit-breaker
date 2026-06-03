package com.example.bookstore;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import reactor.core.publisher.Mono;

import java.util.Arrays;
import java.util.List;
import java.util.Random;

@RestController
public class BookController {

    @Autowired
    private BookService bookService;

    private static final List<String> BOOKS = Arrays.asList(
            "La Métamorphose (Franz Kafka)",
            "Le Procès (Franz Kafka)",
            "L'Étranger (Albert Camus)",
            "La Peste (Albert Camus)",
            "La Rébellion (Albert Camus)",
            "Voyage au bout de la nuit (Louis-Ferdinand Céline)",
            "Le Mal (Louis-Ferdinand Céline)",
            "Nausée (Jean-Paul Sartre)",
            "L'Être et le Néant (Jean-Paul Sartre)",
            "Les Mouches (Jean-Paul Sartre)",
            "Huis Clos (Jean-Paul Sartre)",
            "La Condition Humaine (André Malraux)",
            "Le Temps du Mépris (André Malraux)",
            "L'Espoir (André Malraux)",
            "La Promesse de l'Aube (Romain Gary)",
            "Émile Ajar (Romain Gary)",
            "La Vie devant soi (Émile Ajar)",
            "Le Deuxième Sexe (Simone de Beauvoir)",
            "Les Mandarins (Simone de Beauvoir)",
            "L'Invitée (Simone de Beauvoir)",
            "À la Recherche du Temps Perdu (Marcel Proust)",
            "Swann's Way (Marcel Proust)",
            "Le Côté de Guermantes (Marcel Proust)",
            "Sodome et Gomorrhe (Marcel Proust)",
            "Moby Dick (Herman Melville)",
            "Crime et Châtiment (Fiodor Dostoïevski)",
            "Les Frères Karamazov (Fiodor Dostoïevski)",
            "L'Idiot (Fiodor Dostoïevski)",
            "Les Possédés (Fiodor Dostoïevski)",
            "Guerre et Paix (Léon Tolstoï)",
            "Anna Karénine (Léon Tolstoï)",
            "Résurrection (Léon Tolstoï)",
            "Le Pere Goriot (Honoré de Balzac)",
            "Les Illusions Perdues (Honoré de Balzac)",
            "Splendeurs et Misères des Courtisanes (Honoré de Balzac)",
            "Les Misérables (Victor Hugo)",
            "Notre-Dame de Paris (Victor Hugo)",
            "Quatre-vingt-treize (Victor Hugo)",
            "Le Seigneur des Anneaux (J.R.R. Tolkien)",
            "Le Hobbit (J.R.R. Tolkien)",
            "Le Cœur des Ténèbres (Joseph Conrad)",
            "Voyage au centre de la terre (Jules Verne)",
            "Vingt Mille Lieues sous les Mers (Jules Verne)",
            "De la terre à la lune (Jules Verne)",
            "L'île Mystérieuse (Jules Verne)",
            "Le Comte de Monte-Cristo (Alexandre Dumas)",
            "Les Trois Mousquetaires (Alexandre Dumas)",
            "La Reine Margot (Alexandre Dumas)",
            "Le Vicomte de Bragelonne (Alexandre Dumas)",
            "Jane Eyre (Charlotte Brontë)"
    );

    private static final Random random = new Random();

    // Ce controlleur recommande des livres
    @RequestMapping(value = "/recommandations")
    public Mono<String> recommandations() {
        String book = BOOKS.get(random.nextInt(BOOKS.size()));
        return Mono.just(book);
    }

    @RequestMapping(value = "/trouverUnLivreALire")
    public Mono<String> trouverUnLivreALire() {
        return bookService.getRecommendedBooks();
    }
}
