package TP3State;

import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;
import java.util.Optional;
import java.util.Set;
import java.util.function.Predicate;

public class EtatTransitionManager {

    /** Une regle : "de tel etat, vers tel etat, si la condition est vraie". */
    private record Transition(Class<? extends EtatCompte> source,
                              Class<? extends EtatCompte> cible,
                              Predicate<Compte> condition) {
    }

    private final List<Transition> transitions;

    private EtatTransitionManager(List<Transition> transitions) {
        this.transitions = List.copyOf(transitions);
    }

    /** Applique les regles en chaine (ex. : Normal -> Decouvert -> Bloque). */
    public EtatCompte prochainEtat(Compte compte, EtatCompte etat) {
        Set<Class<?>> visites = new HashSet<>(); // evite une boucle infinie
        EtatCompte courant = etat;
        Optional<Transition> regle = chercher(compte, courant);
        while (regle.filter(t -> visites.add(t.cible())).isPresent()) {
            courant = creer(regle.get().cible());
            regle = chercher(compte, courant);
        }
        return courant;
    }

    private Optional<Transition> chercher(Compte compte, EtatCompte etat) {
        return transitions.stream()
                .filter(t -> t.source() == etat.getClass())
                .filter(t -> t.condition().test(compte))
                .findFirst();
    }

    private EtatCompte creer(Class<? extends EtatCompte> type) {
        try {
            return type.getDeclaredConstructor().newInstance();
        } catch (ReflectiveOperationException e) {
            throw new IllegalStateException("Etat impossible a creer : " + type, e);
        }
    }

    public static class Builder {
        private final List<Transition> transitions = new ArrayList<>();

        public Builder addTransition(Class<? extends EtatCompte> source,
                                     Class<? extends EtatCompte> cible,
                                     Predicate<Compte> condition) {
            transitions.add(new Transition(source, cible, condition));
            return this;
        }

        public EtatTransitionManager build() {
            return new EtatTransitionManager(transitions);
        }
    }
}
