package service;

import enums.Category;
import models.Milestones;

import java.util.ArrayList;
import java.util.List;

public class MilestoneService {

    private final List<Milestones> motorMilestones = new ArrayList<>();
    private final List<Milestones> socialMilestones = new ArrayList<>();

    public List<Milestones> createSocialMilestones() {
        List<Milestones> socialMilestones = new ArrayList<>();

        socialMilestones.add(new Milestones("First smile", Category.SOCIAL));
        socialMilestones.add(new Milestones("Reacts to sounds", Category.SOCIAL));
        socialMilestones.add(new Milestones("Looks at faces", Category.SOCIAL));
        socialMilestones.add(new Milestones("Follows things with their eyes", Category.SOCIAL));
        socialMilestones.add(new Milestones("Coos with vowel sounds", Category.SOCIAL));
        socialMilestones.add(new Milestones("First laugh", Category.SOCIAL));
        socialMilestones.add(new Milestones("Says syllables like ba-ba, ma-ma", Category.SOCIAL));
        socialMilestones.add(new Milestones("Responds to their name", Category.SOCIAL));
        socialMilestones.add(new Milestones("Looks for hidden objects", Category.SOCIAL));
        socialMilestones.add(new Milestones("Waves hello/goodbye", Category.SOCIAL));
        socialMilestones.add(new Milestones("Understands the word no", Category.SOCIAL));
        socialMilestones.add(new Milestones("Says first word", Category.SOCIAL));
        socialMilestones.add(new Milestones("Points at what they want", Category.SOCIAL));
        socialMilestones.add(new Milestones("Claps hands", Category.SOCIAL));
        socialMilestones.add(new Milestones("Makes eye contact", Category.SOCIAL));
        socialMilestones.add(new Milestones("Calms down when comforted", Category.SOCIAL));
        socialMilestones.add(new Milestones("Recognizes familiar people", Category.SOCIAL));
        socialMilestones.add(new Milestones("Squeals with joy", Category.SOCIAL));
        socialMilestones.add(new Milestones("Smiles at their reflection", Category.SOCIAL));
        socialMilestones.add(new Milestones("Is shy with strangers", Category.SOCIAL));
        socialMilestones.add(new Milestones("Reaches out to be picked up", Category.SOCIAL));
        socialMilestones.add(new Milestones("Enjoys playing peekaboo", Category.SOCIAL));
        socialMilestones.add(new Milestones("Imitates sounds", Category.SOCIAL));
        socialMilestones.add(new Milestones("Imitates gestures", Category.SOCIAL));
        socialMilestones.add(new Milestones("Gives a hug or kiss", Category.SOCIAL));
        socialMilestones.add(new Milestones("Hands over a toy", Category.SOCIAL));
        socialMilestones.add(new Milestones("Shakes head for no", Category.SOCIAL));
        socialMilestones.add(new Milestones("Follows a simple instruction", Category.SOCIAL));
        socialMilestones.add(new Milestones("Points at body parts", Category.SOCIAL));
        socialMilestones.add(new Milestones("Plays pretend", Category.SOCIAL));
        socialMilestones.add(new Milestones("Dances to music", Category.SOCIAL));
        socialMilestones.add(new Milestones("Says two words together", Category.SOCIAL));
        return socialMilestones;
    }

    public List<Milestones> createMotorMilestones() {
        List<Milestones> motorMilestones = new ArrayList<>();

        motorMilestones.add(new Milestones("Grasps a finger", Category.MOTOR));
        motorMilestones.add(new Milestones("Lifts head briefly during tummy time", Category.MOTOR));
        motorMilestones.add(new Milestones("Discovers their hands", Category.MOTOR));
        motorMilestones.add(new Milestones("Props up on forearms during tummy time", Category.MOTOR));
        motorMilestones.add(new Milestones("Holds head steady", Category.MOTOR));
        motorMilestones.add(new Milestones("Holds a toy", Category.MOTOR));
        motorMilestones.add(new Milestones("Reaches for things", Category.MOTOR));
        motorMilestones.add(new Milestones("Rolls from tummy to back", Category.MOTOR));
        motorMilestones.add(new Milestones("Rolls from back to tummy", Category.MOTOR));
        motorMilestones.add(new Milestones("Sits with support", Category.MOTOR));
        motorMilestones.add(new Milestones("Tastes food", Category.MOTOR));
        motorMilestones.add(new Milestones("Sits without support", Category.MOTOR));
        motorMilestones.add(new Milestones("Moves things from hand to hand", Category.MOTOR));
        motorMilestones.add(new Milestones("Crawls on their belly", Category.MOTOR));
        motorMilestones.add(new Milestones("Crawls on hands and knees", Category.MOTOR));
        motorMilestones.add(new Milestones("Pulls up to standing", Category.MOTOR));
        motorMilestones.add(new Milestones("Walks along furniture", Category.MOTOR));
        motorMilestones.add(new Milestones("Picks things up with a pincer grasp", Category.MOTOR));
        motorMilestones.add(new Milestones("Stands alone briefly", Category.MOTOR));
        motorMilestones.add(new Milestones("Puts things in a box", Category.MOTOR));
        motorMilestones.add(new Milestones("Takes first steps", Category.MOTOR));
        motorMilestones.add(new Milestones("Moves forward by crawling", Category.MOTOR));
        motorMilestones.add(new Milestones("Pivots on tummy", Category.MOTOR));
        motorMilestones.add(new Milestones("Crawls backwards", Category.MOTOR));
        motorMilestones.add(new Milestones("Tries to stand up", Category.MOTOR));
        motorMilestones.add(new Milestones("Sits up on their own", Category.MOTOR));
        motorMilestones.add(new Milestones("Brings hands to mouth", Category.MOTOR));
        motorMilestones.add(new Milestones("Kicks legs actively", Category.MOTOR));
        motorMilestones.add(new Milestones("Pushes up on straight arms", Category.MOTOR));
        motorMilestones.add(new Milestones("Grabs their own feet", Category.MOTOR));
        motorMilestones.add(new Milestones("Bears weight on legs with support", Category.MOTOR));
        motorMilestones.add(new Milestones("Rocks on hands and knees", Category.MOTOR));
        motorMilestones.add(new Milestones("Bangs two objects together", Category.MOTOR));
        motorMilestones.add(new Milestones("Eats finger food", Category.MOTOR));
        motorMilestones.add(new Milestones("Drops things on purpose", Category.MOTOR));
        motorMilestones.add(new Milestones("Walks steadily", Category.MOTOR));
        motorMilestones.add(new Milestones("Squats to pick something up", Category.MOTOR));
        motorMilestones.add(new Milestones("Stacks two blocks", Category.MOTOR));
        motorMilestones.add(new Milestones("Scribbles with a crayon", Category.MOTOR));
        motorMilestones.add(new Milestones("Drinks from a cup", Category.MOTOR));
        motorMilestones.add(new Milestones("Eats with a spoon", Category.MOTOR));
        motorMilestones.add(new Milestones("Climbs onto furniture", Category.MOTOR));
        motorMilestones.add(new Milestones("Kicks a ball", Category.MOTOR));
        motorMilestones.add(new Milestones("Runs", Category.MOTOR));
        motorMilestones.add(new Milestones("Walks up stairs with help", Category.MOTOR));

        return motorMilestones;
    }
}



