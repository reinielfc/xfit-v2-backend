package coach.xfitness.xfit.domain;

import lombok.*;

import javax.persistence.*;
import java.util.HashSet;
import java.util.Objects;
import java.util.Set;

import static javax.persistence.GenerationType.SEQUENCE;

@Entity(name = "Equipment")
@Table(
        name = "equipment",
        uniqueConstraints = @UniqueConstraint(
                name = "equipment_name_unique", columnNames = "name"
        )
)
@NoArgsConstructor @AllArgsConstructor
@ToString
@Getter @Setter
public class Equipment {

    @Id
    @SequenceGenerator(
            name = "equipment_sequence",
            sequenceName = "equipment_sequence",
            allocationSize = 1
    )
    @GeneratedValue(
            strategy = SEQUENCE,
            generator = "equipment_sequence"
    )
    @Column(
            name = "id",
            updatable = false
    )
    private Long id;

    @Column(name = "name", nullable = false)
    private String name;

    @ManyToMany(mappedBy = "equipment", fetch = FetchType.EAGER)
    @ToString.Exclude
    private Set<Exercise> exercises = new HashSet<>();

    public Equipment(String name) {
        this.name = name;
    }

    //#region equals() and hashCode()

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (!(o instanceof Equipment)) return false;

        Equipment equipment = (Equipment) o;

        if (!Objects.equals(id, equipment.id)) return false;
        return name.equals(equipment.name);
    }

    @Override
    public int hashCode() {
        int result = id != null ? id.hashCode() : 0;
        result = 31 * result + name.hashCode();
        return result;
    }

    //#endregion

    public void addExercise(@NonNull Exercise exercise) {
        this.exercises.add(exercise);
    }

    public void removeExercise(@NonNull Exercise exercise) {
        this.exercises.remove(exercise);
    }

}
