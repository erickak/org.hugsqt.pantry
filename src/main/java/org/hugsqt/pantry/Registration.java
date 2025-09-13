package org.hugsqt.pantry;

import java.util.List;

import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import lombok.Data;

@Data
@Entity
public class Registration {
    @Id
    private String name;

    private List<Protein> acceptableProteins;
    private List<Protein> preferredProteins;

    public static enum Protein { Beef, Chicken, Tofu, HotDogs, Legumes}
}
