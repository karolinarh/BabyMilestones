package service;

import enums.Category;
import models.Milestones;

import java.util.ArrayList;
import java.util.List;

public class MileStoneService {

    private final List<Milestones> motorMilestones = new ArrayList<>();
    private final List<Milestones> socialMilestones = new ArrayList<>();

    public List<Milestones> createSocialMilestones() {
        List<Milestones> socialMilestones = new ArrayList<>();

        socialMilestones.add(new Milestones("Första Leendet", Category.SOCIAL));
        socialMilestones.add(new Milestones("Reagerar på ljud", Category.SOCIAL));
        socialMilestones.add(new Milestones("Tittar på ansikten", Category.SOCIAL));
        socialMilestones.add(new Milestones("Följer saker med blicken", Category.SOCIAL));
        socialMilestones.add(new Milestones("Jollrar med vokalljud", Category.SOCIAL));
        socialMilestones.add(new Milestones("Skrattar", Category.SOCIAL));
        socialMilestones.add(new Milestones("Säger stavelser som ba-ba, ma-ma", Category.SOCIAL));
        socialMilestones.add(new Milestones("Reagerar på sitt namn", Category.SOCIAL));
        socialMilestones.add(new Milestones("Letar efter gömda saker", Category.SOCIAL));
        socialMilestones.add(new Milestones("Vinkar hej/hejdå", Category.SOCIAL));
        socialMilestones.add(new Milestones("Förstår ordet nej", Category.SOCIAL));
        socialMilestones.add(new Milestones("Säger första ordet", Category.SOCIAL));
        socialMilestones.add(new Milestones("Pekar på det den vill ha", Category.SOCIAL));
        socialMilestones.add(new Milestones("Klappa händerna", Category.SOCIAL));
        return socialMilestones;
    }

    public List<Milestones> createMotorMilestones() {
            List<Milestones> motorMilestones = new ArrayList<>();
            motorMilestones.add(new Milestones("Griper om ett finger", Category.MOTORISK));
            motorMilestones.add(new Milestones("Lyfter huvudet kort på mage", Category.MOTORISK));
            motorMilestones.add(new Milestones("Upptäcker sina händer", Category.MOTORISK));
            motorMilestones.add(new Milestones("Stöder på underarmarna på mage", Category.MOTORISK));
            motorMilestones.add(new Milestones("Håller huvudet stadigt", Category.MOTORISK));
            motorMilestones.add(new Milestones("Håller i en leksak", Category.MOTORISK));
            motorMilestones.add(new Milestones("Sträcker sig efter saker", Category.MOTORISK));
            motorMilestones.add(new Milestones("Rullar från mage till rygg", Category.MOTORISK));
            motorMilestones.add(new Milestones("Rullar från rygg till mage", Category.MOTORISK));
            motorMilestones.add(new Milestones("Sitter med stöd", Category.MOTORISK));
            motorMilestones.add(new Milestones("Smakar på mat", Category.MOTORISK));
            motorMilestones.add(new Milestones("Sitter utan stöd", Category.MOTORISK));
            motorMilestones.add(new Milestones("Flyttar saker mellan händerna", Category.MOTORISK));
            motorMilestones.add(new Milestones("Tar sig fram genom att åla", Category.MOTORISK));
            motorMilestones.add(new Milestones("Tar sig fram genom att krypa", Category.MOTORISK));
            motorMilestones.add(new Milestones("Drar sig upp till stående", Category.MOTORISK));
            motorMilestones.add(new Milestones("Går längs möbler", Category.MOTORISK));
            motorMilestones.add(new Milestones("Tar saker med pincettgrepp", Category.MOTORISK));
            motorMilestones.add(new Milestones("Står själv en kort stund", Category.MOTORISK));
            motorMilestones.add(new Milestones("Lägger saker i en låda", Category.MOTORISK));
            motorMilestones.add(new Milestones("Tar första stegen", Category.MOTORISK));
            motorMilestones.add(new Milestones("Tar sig fram genom att åla eller krypa", Category.MOTORISK));
            motorMilestones.add(new Milestones("Roterar på mage", Category.MOTORISK));
            motorMilestones.add(new Milestones("Backar bakåt genom att åla eller krypa", Category.MOTORISK));
            motorMilestones.add(new Milestones("Försöker ställa sig upp", Category.MOTORISK));

            return motorMilestones;
        }
    }

