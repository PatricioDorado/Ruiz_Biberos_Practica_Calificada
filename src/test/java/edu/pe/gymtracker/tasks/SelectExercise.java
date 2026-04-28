package edu.pe.gymtracker.tasks;

import edu.pe.gymtracker.ui.ExerciseForm;
import net.serenitybdd.screenplay.Actor;
import net.serenitybdd.screenplay.Task;
import net.serenitybdd.screenplay.actions.Click;

public class SelectExercise implements Task {

    private final String nombre;

    public SelectExercise(String nombre) {
        this.nombre = nombre;
    }

    public static SelectExercise named(String nombre) {
        return new SelectExercise(nombre);
    }

    @Override
    public <T extends Actor> void performAs(T actor) {
        actor.attemptsTo(
                Click.on(ExerciseForm.exerciseInList(nombre))
        );
    }
}
