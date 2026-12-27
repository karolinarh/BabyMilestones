package service;

import enums.Category;
import models.Milestones;
import models.Taste;

import java.util.ArrayList;
import java.util.List;

public class TasteService {

    public List<Taste> createTastes() {
        List<Taste> tasteExperience = new ArrayList<>();

        tasteExperience.add(new Taste("Apple"));
        tasteExperience.add(new Taste("Banana"));

        return tasteExperience;
    }

}
