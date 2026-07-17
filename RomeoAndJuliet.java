import java.util.Scanner;

public class Main {

    // All choices for a question have to execute something when that choice is made,
    // and will have some displayed text to represent the choice
    private interface Choice {
        QuestionContext execute( QuestionContext qc );
    }

    private static class Question {
        final String prompt;
        final Choice[] choices;

        public Question(String prompt, Choice... choices) {
            this.prompt = prompt;
            this.choices = choices;
        }

        public QuestionContext output( QuestionContext qc ) {
            int ans, newLevel;
            Scanner sc = qc.getScanner();
            QuestionContext newQC;

            do {
                ans = 0;
                System.out.println(prompt);
                int i = 0;
                for (Choice c : choices) {
                    System.out.printf("%d. %s\n", ++i, c);
                }

                while (ans == 0) {
                    String line = sc.nextLine();
                    try {
                        ans = Integer.parseUnsignedInt( line.trim() );
                        if (ans < 1 || ans > i) {
                            System.out.printf("Invalid input. Please enter a number from 1 to %d.\n", i);
                            ans = 0;
                        }

                    } catch(NumberFormatException e) {
                        ans = 0;
                        System.out.println("Invalid input. Enter only a number.");
                    }

                }

                newQC = choices[ans - 1].execute(qc.clone( qc.getLevel() + 1) );

            } while( newQC.equals(qc) );

            return newQC;
        }

    }

    private static class QuestionContext {
        private final Scanner sc;
        private final int level;

        public QuestionContext(Scanner sc, int level) {
            this.sc = sc;
            this.level = level;
        }

        public Scanner getScanner() {
            return sc;
        }

        public int getLevel() {
            return level;
        }

        public QuestionContext clone(int newLevel) {
            QuestionContext qcNew = new QuestionContext(sc, newLevel);
            return qcNew;
        }

        public boolean equals(QuestionContext qc) {
            return this.level == qc.getLevel();
        }

    }

    // A regular choice is a type of choice that:
    // Has a prompt text that goes with the
    private static class StoryChoice implements Choice {
        protected final String prompt;
        protected final Question action;

        public StoryChoice(String prompt, Question action) {
            this.prompt = prompt;
            this.action = action;
        }

        public String toString() {
            return String.format(prompt);
        }

        public QuestionContext execute( QuestionContext qc) {
            return action.output( qc );
        }
    }

    private static class NavigationChoice extends StoryChoice {
        // levelDelta
        private final int levelChange;

        public NavigationChoice(String prompt, int levelChange) {
            super(prompt, null);
            this.levelChange = levelChange;
        }

        @Override
        public QuestionContext execute( QuestionContext qc ) {
            return qc.clone( levelChange > 0 ? qc.getLevel() - levelChange : levelChange );
        }
    }

    private static final Choice goBack = new NavigationChoice("Return to previous question", 2);
    private static final Choice goTop = new NavigationChoice("Return to top menu", 0);
    private static final Choice exitProgram = new NavigationChoice("Exit program", -1);


    private static class EndQuestion extends Question {
        public EndQuestion(String prompt) {
            super(prompt, goBack, goTop);
        }
    }

    private static class ExitQuestion extends Question {
        public ExitQuestion(String prompt) {
            super(prompt, goTop, exitProgram);
        }
    }

    // ------------------------------------------------------------------
    // --- STORY DEFINITIONS ---
    // ------------------------------------------------------------------


    private static Question buildRomeoStory() {
        // Deepest level questions defined first to reduce nesting later

        // R_Q14: Ready to Drink Poison
        Question rQ14 = new Question("After fighting Paris, I take his body, and set it next to Juliet's. I take my bottle of poison out. Am I really ready to do this?",
                new StoryChoice("Yes", new ExitQuestion("I held the small vial in my hands. I gently uncorked it and downed it all in one gulp. As I fell to the floor, I felt happy, because I was going to see my love again.")),
                new StoryChoice("No", new ExitQuestion("I sit, just looking at the poison. Just sitting, watching, waiting. Perhaps hours passed, perhaps only seconds. Just as I was thinking that I ought to drink it now, I heard something stir. Juliet was awakening! I could hardly believe my eyes. She awoke, smiled, and kissed me."))
        );

        // R_Q13: Tomb Fight
        Question rQ13 = new Question("When I enter Juliet’s tomb, I see Paris. Should I:",
                new StoryChoice("Fight him", rQ14),
                new StoryChoice("Sympathise with him", new EndQuestion("I start to talk with Paris, and we share our pain. He was, at first, shocked to hear Juliet had a different husband, but we soon became allies, alike in pain."))
        );

        // R_Q12: Buy Poison / Talk to Friar
        Question rQ12 = new Question("I am so lost without Juliet, I need to be with her. Should I:",
                new StoryChoice("Buy poison to see Juliet in Heaven", rQ13),
                new StoryChoice("Talk to Friar Laurence, maybe think of something less destructive.", new EndQuestion("I talk with Friar Laurence, he tells me that I can see her again in a few hours because she isn't really dead."))
        );

        // R_Q11: Juliet Dead News
        Question rQ11 = new Question("My servant runs up to me with important news, ''Juliet is dead!'' he screams. What shall I do?",
                new StoryChoice("Make plans to join my wife", rQ12),
                new StoryChoice("Talk to Friar Laurence", new EndQuestion("I make plans to see Friar Laurence. He tells me that it is all part of a plan to smuggle Juliet out of Verona. The plan succeeds, and I get to live happily with her."))
        );

        // R_Q10: Banishment Reaction
        Question rQ10 = new Question("After the fight with Tybalt, Friar Laurence tells me that I am banished from Verona. Should I be...",
                new StoryChoice("Ungrateful, wishing that I was dead", rQ11),
                new StoryChoice("Extremely grateful to have avoided the death penalty.", new EndQuestion("Most people caught fighting are given the death sentence. All things considered, I am extremely lucky."))
        );

        // R_Q9: Fight Intervention
        Question rQ9 = new Question("A mere few hours after being married by Friar Laurence, I see a fight stirring between Mercutio and Tybalt. Do I:",
                new StoryChoice("Not react. They are always at each other's throats", new EndQuestion("\"Oh, they're always getting at one another about something or another\" I think. \"I'm sure that it'll sort itself out.\"")),
                new StoryChoice("Try to break up the fight.", rQ10)
        );

        // R_Q8: Proposal
        Question rQ8 = new Question("Her reaction to me being a Montague wasn’t too bad. I have a crazy idea that I'm not sure I should say out loud. I want to marry Juliet. Should I ask her?",
                new StoryChoice("Yes", rQ9),
                new StoryChoice("No", new EndQuestion("It would be crazy to propose to someone who you just met tonight, at a party. You never know what people may turn out to be."))
        );

        // R_Q7: Tell Identity
        Question rQ7 = new Question("Me and Juliet are now talking, with nobody around, face to face. Before anything can happen, I should tell her who I am and where I come from. Should I:",
                new StoryChoice("Tell her between kisses", rQ8),
                new StoryChoice("Run away in shame", new EndQuestion("Being around the girl of my dreams is just too much. I am a Montague, and therefore her enemy. I feel that I have no choice but to run away in shame."))
        );

        // R_Q6: Balcony View
        Question rQ6 = new Question("From a distance I hear Juliet’s wonderful voice that draws me to her like a siren. I see her on the balcony but I’m not sure if she sees me. ''Juliet!'' I yell out. ''It’s Romeo!'' Should I",
                new StoryChoice("Climb a tree to be able to speak to Juliet easier", rQ7),
                new StoryChoice("Stay on the ground", new EndQuestion("I stay on the ground, to not fall out of the tree. Unfortunately, Juliet has to yell to be heard. This yelling awakens Lord Capulet, who comes out hollering at me. I am scared, so I scale the wall as fast as I can to escape."))
        );

        // R_Q5: Seek Juliet
        Question rQ5 = new Question("As I hide in hopes to see Juliet again, I hear my friends trying rudely to call out for me and draw me out of my hiding spot. Should I:",
                new StoryChoice("Go to my friends", new EndQuestion("'' It's hopeless anyway,'' I think. She is a Capulet, and I am a Montague. Our families hate each other, so it never would have worked out anyway.")),
                new StoryChoice("Continue trying to find Juliet", rQ6)
        );

        // R_Q4: Leave Party
        Question rQ4 = new Question("Despite the party being over, I can’t find the will to leave Juliet. Do I:",
                new StoryChoice("Wait for the all of the guests to leave", new EndQuestion("I meet again with Juliet, but her cousin, Tybalt came up to me and attempted to fight. I backed off before anyone could get hurt.")),
                new StoryChoice("Leave myself and scale the wall of the Capulet's orchard", rQ5)
        );

        // R_Q3: Kiss Her
        Question rQ3 = new Question("We finally meet each other and begin to talk. By the end of the night I am officially in love with this mystery girl whose name is Juliet. I want to kiss her, although we have just met. Do I:",
                new StoryChoice("Go up and kiss her", rQ4),
                new StoryChoice("Leave the party", new EndQuestion("It isn't exactly polite to kiss strangers, is it? So, I control myself, and, not knowing when I will see this beautiful girl again, leave the party."))
        );

        // R_Q2: Meet Juliet
        Question rQ2 = new Question("As I enter the party, I make eye contact with a beautiful girl who I have not seen before. I am instantly wooed by her. I wonder if I should go up to her.",
                new StoryChoice("Introduce myself to her", rQ3),
                new StoryChoice("Stay with my friends", new EndQuestion("\"It is a good idea to stick with my friends\" I think as I see Capulets everywhere. I don't know her, so she might be a Capulet herself."))
        );

        // R_Q1: Crash Party (Top Level)
        return new Question("You are Romeo. There is a party at the Capulet's house, my friends are going, but for I am a Montague, our families are rivals, should I crash it?",
                new StoryChoice("Yes", rQ2),
                new StoryChoice("No", new EndQuestion("Since our families are rivals, it would be inadvisable to crash their parties. I continue to miss Rosaline until Mercutio bugs me into going to a different party."))
        );
    }

    private static Question buildJulietStory() {
        // Deepest level questions defined first to reduce nesting later

        // J_Q14: Final Choice
        Question jQ14 = new Question("When I finally fully process what Friar Laurence was yelling about, I look down and see a bloodied Paris and a dead Romeo. Friar Laurence left the tomb. Do I:",
                new StoryChoice("Join Romeo", new ExitQuestion("I see Romeo's dagger, still in its sheathe. I take it and stab myself with it multiple times. Lying on the ground, my last thought was how much I missed Romeo, and how I would be spending eternity with him. Despite everything that happened, I was still happy, in my final moments.")),
                new StoryChoice("Alert the townspeople to what had happened", new ExitQuestion("The townspeople are terrified, for they thought that I had died. Everybody followed me to the tomb, where Friar Laurence told them the story that happened."))
        );

        // J_Q13: Waking in the Tomb
        Question jQ13 = new Question("After I awake from my potion induced sleep, I am met with Friar Laurence yelling to me and shouting that we have to leave the tomb. I don’t understand what is happening. Do I:",
                new StoryChoice("Leave the tomb with Friar Laurence", new EndQuestion("In my confusion, I see Romeo and Paris lying dead on the floor. I stumble after Friar Laurence, following him out of Verona. I am left in a nunnery. By the time I am fully able to comprehend what just happened, I am nowhere near anything that could allow me to go to my Romeo, now on his journey to heaven.")),
                new StoryChoice("Stay in the tomb alone", jQ14)
        );

        // J_Q12: Potion Doubts
        Question jQ12 = new Question("''what if the potion actually kills me, or worse, does nothing'' I think to myself. Should I still take it?",
                new StoryChoice("Yes", jQ13),
                new StoryChoice("No", new EndQuestion("I chose not to drink it at the last second. I was lucky, as Friar Laurence was the one marrying me and Paris this time. He snuck me out of the Church, and got me all the way out o"))
        );

        // J_Q11: Lying to Father
        Question jQ11 = new Question("I have to go along with this plan if I want to be with Romeo, and in order to increase the odds of the plan actually working, I need to agree to marry Paris. Do I:",
                new StoryChoice("Lie to my dad by saying that I will marry Paris", jQ12),
                new StoryChoice("Attempt to run away from my marriage", new EndQuestion("I attempt to escape out my balcony the night before my wedding. I am caught halfway down to the ground and am forced to marry Paris against my will."))
        );

        // J_Q10: The Potion Plan
        Question jQ10 = new Question("I speak to Friar Laurence, and he advises that I take a mysterious potion that will all but kill me, then I will wake up after 42 hours. Do I go with his plan?",
                new StoryChoice("Yes", jQ11),
                new StoryChoice("No", new EndQuestion("I think that there are too many things that could go wrong with this plan. I accept the potion, but secretly start forming my own plans."))
        );

        // J_Q9: Paris Marriage
        Question jQ9 = new Question("I guess in an act to try and cheer me up, my dad set up a marriage for me and Paris, but I’m already married to Romeo. Do I:",
                new StoryChoice("Marry Paris despite my pre-existing marriage", new EndQuestion("I have the marriage a few days after Romeo is banished. Everything about it feels so wrong. I hadn't even spent more than two nights with my true love, yet now I was being shipped off with Paris.")),
                new StoryChoice("talk to Friar Laurence", jQ10)
        );

        // J_Q8: Forgive Romeo
        Question jQ8 = new Question("The night after getting married to Romeo, I hear about Tybalt's death and that my husband killed him. Romeo has been banished from Verona for his actions. Should I forgive Romeo?",
                new StoryChoice("Yes", jQ9),
                new StoryChoice("No", new EndQuestion("I choose not to forgive Romeo. He is banished, and good riddence to him. Pretty faces with evil hearts have no place in my life!"))
        );

        // J_Q7: Marriage Proposal
        Question jQ7 = new Question("''Will you marry me?'' Romeo asks. If we get married our family's differences couldn’t pull us apart. Do I:",
                new StoryChoice("Agree to marry", jQ8),
                new StoryChoice("Run away screaming", new EndQuestion("This is all happening so fast! I feel so overwhelmed that I just can't cope! I run to my dad screaming incoherently. He wakes up with a start, and after I explain the situation to him, he sets up a meeting with Lord Montague. After the meeting, I was allowed to see Romeo more often."))
        );

        // J_Q6: The Kiss and Identity
        Question jQ6 = new Question("After getting confirmation that the voice was Romeo, I tell him to climb up to the balcony. The first thing he does is tell me that he is a Montague, and the second thing he does is pull me in and kiss me. Do I:",
                new StoryChoice("Kiss him back", jQ7),
                new StoryChoice("Slap him across the face", new EndQuestion("I hit him so hard that he falls over backwards off the balcony. It was his own fault, the nasty Montague, for having kissed me."))
        );

        // J_Q5: Hearing Romeo
        Question jQ5 = new Question("Before I begin talking again, I wait to see if the noise was really only a squirrel. In this silence, I hear a sweet familiar voice calling my name. How should I respond? Do I:",
                new StoryChoice("Call my dad to have this pervert thrown out", new EndQuestion("I call to my dad and he searches the garden. He finds Romeo hiding there. Despite my best efforts, Romeo is banished for tresspassing.")),
                new StoryChoice("Ask if this person is Romeo", jQ6)
        );

        // J_Q4: Balcony Noise
        Question jQ4 = new Question("Now that I have left the party and am back in my room, I can’t get Romeo’s face out of my head. With sleep being a long gone dream, I sit outside on the balcony talking to the night. But in the midst of me talking about Romeo only to the moon, I think I hear a noise in the orchard below me. Do I:",
                new StoryChoice("Have the my father check the garden", new EndQuestion("I have my dad look around the orchard, and he finds none other than Romeo himself! Despite my best efforts, Romeo is banished by the Prince for tresspassing.")),
                new StoryChoice("Continue talking under the assumption that it was nothing more than a small animal that couldn't understand me anyway", jQ5)
        );

        // J_Q3: Father's Question
        Question jQ3 = new Question("As I head back to my room after the party, my dad asks me about how things went with Paris. Do I:",
                new StoryChoice("Tell him about Romeo", new EndQuestion("I tell my dad about Romeo. To my surprise, he starts to smile. He sends a page to the Montagues, asking for a meeting. He comes back from the meeting and tells me that I will be able to see Romeo.")),
                new StoryChoice("Lie and say that I couldn't find Paris", jQ4)
        );

        // J_Q2: Meet Romeo
        Question jQ2 = new Question("We finally properly meet face to face. Romeo is his name. As the night rolls on, I catch myself falling into a deeper and deeper love with him. Do I:",
                new StoryChoice("Go find Paris to try to find out who looks better", new EndQuestion("I find Paris, and we talk at the party. I cannot find Romeo again, he presumably saw me talking with Paris. I get married two months later, to Paris.")),
                new StoryChoice("Kiss Romeo", jQ3)
        );

        // J_Q1: The Party Start (Top Level)
        return new Question("I am Juliet. Since I am turning 14, the Nurse has told me I have to start looking for a groom. So tonight, family is throwing a party as an opportunity for this guy named Paris to “woo” me. I’m trying to be open to the idea, so I will head down to the party and try to have a little fun. As I enter the party, I look around to try and find something to do. But as I glance around the room, I lock eyes with a boy who I have never met or even seen before. I am immediately interested in him. Should I:",
                new StoryChoice("Go up to him", jQ2),
                new StoryChoice("Wait to find Paris", new EndQuestion("I wait to find Paris, but the handsome stranger leaves the party unnoticed. I marry Paris and live a life of duty, but often think of the boy I only saw once."))
        );
    }


    public static void main(String[] args) {

        Question main = new Question("Pick your character:",
                new StoryChoice("Romeo", buildRomeoStory() ),
                new StoryChoice("Juliet", buildJulietStory() ),
                exitProgram );

        try (Scanner sc = new Scanner(System.in)) {
            QuestionContext qc = new QuestionContext(sc, 0);
            main.output(qc);
        }
    }
}
