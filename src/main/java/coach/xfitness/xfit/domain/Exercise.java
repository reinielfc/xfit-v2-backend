package coach.xfitness.xfit.domain;

import lombok.*;

import javax.persistence.*;
import java.util.HashSet;
import java.util.Objects;
import java.util.Set;
import java.util.stream.Collectors;

import static javax.persistence.GenerationType.SEQUENCE;

@Entity(name = "Exercise")
@Table(
        name = "exercise",
        uniqueConstraints = @UniqueConstraint(name = "exercise_name_unique", columnNames = "name")
)
@NoArgsConstructor @AllArgsConstructor @Builder
@ToString(onlyExplicitlyIncluded = true)
@Getter @Setter
public class Exercise {

    @Id
    @SequenceGenerator(
            name = "exercise_sequence",
            sequenceName = "exercise_sequence",
            allocationSize = 1
    )
    @GeneratedValue(
            strategy = SEQUENCE,
            generator = "exercise_sequence"
    )
    @Column(
            name = "id",
            updatable = false
    )
    @ToString.Include
    private Long id;

    @Column(
            name = "name",
            nullable = false
    )
    @ToString.Include
    private String name;

    @Column(name = "title")
    private String title;
    @Column(name = "primer")
    private String primer;
    @Column(name = "type")
    private String type;

    @Column(name = "steps", columnDefinition = "TEXT")
    private String steps;

    @Column(name = "tips", columnDefinition = "TEXT")
    private String tips;

    @Column(name = "links", columnDefinition = "TEXT")
    private String references;

    @OneToMany(
            mappedBy = "exercise",
            cascade = CascadeType.PERSIST,
            fetch = FetchType.EAGER,
            orphanRemoval = true
    )
    @Builder.Default
    @ToString.Include
    private Set<ExerciseMuscle> exerciseMuscles = new HashSet<>();

    @ManyToMany(
            cascade = {CascadeType.PERSIST, CascadeType.MERGE},
            fetch = FetchType.EAGER
    )
    @JoinTable(
            name = "exercise_equipment",
            joinColumns = @JoinColumn(
                    name = "exercise_id",
                    foreignKey = @ForeignKey(name = "exercise_equipment_exercise_id_fk")
            ),
            inverseJoinColumns = @JoinColumn(
                    name = "equipment_id",
                    foreignKey = @ForeignKey(name = "exercise_equipment_equipment_id_fk")
            )
    )
    @Builder.Default
    @ToString.Include
    private Set<Equipment> equipment = new HashSet<>();

    //#region equals() and hashCode()

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (!(o instanceof Exercise)) return false;

        Exercise exercise = (Exercise) o;

        if (!Objects.equals(id, exercise.id)) return false;
        return name.equals(exercise.name);
    }

    @Override
    public int hashCode() {
        int result = id != null ? id.hashCode() : 0;
        result = 31 * result + name.hashCode();
        return result;
    }

    //#endregion

    public String toMultilineString() {
        return String.join("\n",
                "Exercise(",
                "\t" + String.join(",\n\t",
                        "id=" + id,
                        "name=" + name,
                        "title=" + title,
                        "primer=" + primer,
                        "type=" + type,
                        exerciseMuscles.stream()
                                .map(ExerciseMuscle::toString)
                                .collect(Collectors.joining(
                                        ",\n\t\t",
                                        "exerciseMuscles=[\n\t\t",
                                        "\n\t]"
                                )),
                        equipment.stream()
                                .map(Equipment::toString)
                                .collect(Collectors.joining(
                                        ",\n\t\t",
                                        "equipment=[\n\t\t",
                                        "\n\t]"
                                ))),
                ")");
    }

    //#region setters/adders

    public void setEquipment(@NonNull Set<Equipment> equipment) {
        this.equipment = equipment;
        this.equipment.forEach(e -> e.addExercise(this));
    }

    public void addEquipment(@NonNull Equipment equipment) {
        this.equipment.add(equipment);
        equipment.addExercise(this);
    }

    public void setExerciseMuscles(@NonNull Set<ExerciseMuscle> exerciseMuscles) {
        this.exerciseMuscles = exerciseMuscles;
        this.exerciseMuscles.forEach(exerciseMuscle ->
                exerciseMuscle.setExercise(this));
    }

    public void addExerciseMuscle(@NonNull Muscle muscle) {
        ExerciseMuscle exerciseMuscle = new ExerciseMuscle(this, muscle);
        this.exerciseMuscles.add(exerciseMuscle);
    }

    public void addExerciseMuscle(@NonNull Muscle muscle, boolean isSecondary) {
        ExerciseMuscle exerciseMuscle = new ExerciseMuscle(this, muscle, isSecondary);
        this.exerciseMuscles.add(exerciseMuscle);
    }

    public void addExerciseMuscle(@NonNull ExerciseMuscle exerciseMuscle) {
        this.exerciseMuscles.add(exerciseMuscle);
        exerciseMuscle.setExercise(this);
    }

    //#endregion
}
