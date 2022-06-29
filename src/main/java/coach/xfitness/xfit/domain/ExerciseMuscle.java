package coach.xfitness.xfit.domain;

import lombok.*;

import javax.persistence.*;
import java.util.Objects;

import static javax.persistence.GenerationType.SEQUENCE;


@Entity(name = "ExerciseMuscle")
@Table(name = "exercise_muscle")
@NoArgsConstructor @AllArgsConstructor
@ToString
@Getter @Setter
public class ExerciseMuscle {

    @Id
    @SequenceGenerator(
            name = "exercise_muscle_sequence",
            sequenceName = "exercise_muscle_sequence",
            allocationSize = 1
    )
    @GeneratedValue(
            strategy = SEQUENCE,
            generator = "exercise_muscle_sequence"
    )
    @Column(
            name = "id",
            updatable = false
    )
    private Long id;

    @ManyToOne
    @JoinColumn(
            name = "exercise_id",
            foreignKey = @ForeignKey(
                    name = "exercise_muscle_exercise_id_fkey"
            )
    )
    @ToString.Exclude
    private Exercise exercise;

    @ManyToOne(cascade = CascadeType.PERSIST)
    @JoinColumn(
            name = "muscle_id",
            foreignKey = @ForeignKey(
                    name = "exercise_muscle_muscle_id_fkey"
            )
    )
    private Muscle muscle;

    @Column(
            name = "is_secondary",
            nullable = false
    )
    private boolean isSecondary = false;

    //#region constructors

    public ExerciseMuscle(Muscle muscle) {
        this.muscle = muscle;
        this.muscle.addExerciseMuscle(this);
    }

    public ExerciseMuscle(Muscle muscle, Boolean isSecondary) {
        this(muscle);
        this.isSecondary = isSecondary;
    }

    public ExerciseMuscle(Exercise exercise, Muscle muscle) {
        this.exercise = exercise;
        this.muscle = muscle;
        this.muscle.addExerciseMuscle(this);
    }

    public ExerciseMuscle(Exercise exercise, Muscle muscle, Boolean isSecondary) {
        this(exercise, muscle);
        this.isSecondary = isSecondary;
    }

    //#endregion

    //#region equals() and hashCode()

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (!(o instanceof ExerciseMuscle)) return false;

        ExerciseMuscle that = (ExerciseMuscle) o;

        if (isSecondary != that.isSecondary) return false;
        if (!Objects.equals(id, that.id)) return false;
        if (!Objects.equals(exercise, that.exercise)) return false;
        return muscle.equals(that.muscle);
    }

    @Override
    public int hashCode() {
        int result = id != null ? id.hashCode() : 0;
        result = 31 * result + (exercise != null ? exercise.hashCode() : 0);
        result = 31 * result + muscle.hashCode();
        result = 31 * result + (isSecondary ? 1 : 0);
        return result;
    }


    //#endregion

    public void setMuscle(Muscle muscle) {
        this.muscle = muscle;
        this.muscle.addExerciseMuscle(this);
    }
}
