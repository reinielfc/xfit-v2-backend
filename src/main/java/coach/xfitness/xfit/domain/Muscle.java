package coach.xfitness.xfit.domain;

import lombok.*;

import javax.persistence.*;
import java.util.HashSet;
import java.util.Objects;
import java.util.Set;

import static javax.persistence.GenerationType.SEQUENCE;

@Entity(name = "Muscle")
@Table(
        name = "muscle",
        uniqueConstraints = @UniqueConstraint(name = "muscle_name_unique", columnNames = "name")
)
@NoArgsConstructor @AllArgsConstructor
@ToString
@Getter @Setter
public class Muscle {

    @Id
    @SequenceGenerator(
            name = "muscle_sequence",
            sequenceName = "muscle_sequence",
            allocationSize = 1
    )
    @GeneratedValue(
            strategy = SEQUENCE,
            generator = "muscle_sequence"
    )
    @Column(
            name = "id",
            updatable = false
    )
    private Long id;

    @Column(name = "name", nullable = false)
    private String name;

    @OneToMany(
            mappedBy = "muscle",
            orphanRemoval = true
    )
    @ToString.Exclude
    private Set<ExerciseMuscle> exerciseMuscles = new HashSet<>();

    public Muscle(String name) {
        this.name = name;
    }

    //#region equals() and hashCode()

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (!(o instanceof Muscle)) return false;

        Muscle muscle = (Muscle) o;

        if (!Objects.equals(id, muscle.id)) return false;
        return name.equals(muscle.name);
    }

    @Override
    public int hashCode() {
        int result = id != null ? id.hashCode() : 0;
        result = 31 * result + name.hashCode();
        return result;
    }

    //#endregion

    public void addExerciseMuscle(@NonNull ExerciseMuscle exerciseMuscle) {
        this.exerciseMuscles.add(exerciseMuscle);
    }
}
