package edu.pe.gymtracker.tasks;

import edu.pe.gymtracker.ui.ExerciseForm;
import net.serenitybdd.screenplay.Actor;
import net.serenitybdd.screenplay.Task;
import net.serenitybdd.screenplay.actions.Clear;
import net.serenitybdd.screenplay.actions.Enter;

public class EditExercise implements Task {

    private final String nuevoNombre;

    public EditExercise(String nuevoNombre) {
        this.nuevoNombre = nuevoNombre;
    }

    public static EditExercise to(String nombre) {
        return new EditExercise(nombre);
    }

    @Override
    public <T extends Actor> void performAs(T actor) {
        actor.attemptsTo(
                Clear.field(ExerciseForm.NOMBRE_INPUT),
                Enter.theValue(nuevoNombre).into(ExerciseForm.NOMBRE_INPUT)
        );
    }
}
