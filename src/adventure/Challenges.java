package adventure;

/*
 * Each path contains two obstacles and two random events.
 * One obstacle and one event are selected for each game.
 * The answer positions change to prevent memorization.
 */
public final class Challenges {

    private static final String[][] RIDDLES = {

        // River Gorge

        {"I grow inside an oyster. What am I?", "pearl"},

        {"I have a bed and a mouth but never sleep or eat.", "river"},

        {"I fall over a cliff in a curtain of water.", "waterfall"},

        {"I get wetter as I dry you.", "towel"},

        {"I follow you in sunlight and vanish in darkness.", "shadow"},

        {"I am water frozen solid.", "ice"},

        {"I connect two riverbanks so people can walk across.", "bridge"},

        {"I am full of holes yet hold water.", "sponge"},

        {"The more earth you remove, the bigger I get.", "hole"},

        {"I repeat your voice across the gorge.", "echo"},


        // Cloud Ridge

        {"I fill a sail without being seen.", "wind"},

        {"I float overhead and carry rain.", "cloud"},

        {"I flash before thunder.", "lightning"},

        {"I rumble after lightning.", "thunder"},

        {"I form a coloured arc in sunlit rain.", "rainbow"},

        {"I am the closest star to Earth.", "sun"},

        {"I carry passengers on fixed wings between airports.", "airplane|aeroplane|plane"},

        {"I am a cloud resting on the ground.", "fog"},

        {"I fall in soft white flakes.", "snow"},

        {"I rise in a grey plume from burning wood.", "smoke"},


        // Whispering Forest

        {"I am a beetle that flashes light at night.", "firefly|lightning bug"},

        {"I have a trunk, branches and roots.", "tree"},

        {"I am a fungus with a cap and stalk.", "mushroom"},

        {"I am a bird that hoots at night.", "owl"},

        {"I spin webs with eight legs.", "spider"},

        {"I leave a chrysalis with colourful wings.", "butterfly"},

        {"I am a long, legless reptile.", "snake"},

        {"I anchor a tree in the ground and absorb water.", "root|roots"},

        {"I make honey from nectar.", "bee|honeybee|honey bee"},

        {"I am a flying mammal that hangs upside down.", "bat"}
    };

    /*
     * Each path has two obstacles and two unexpected events.
     * One obstacle and one event are selected per path.
     *
     * Each row contains the situation followed by three decisions.
     * The decisions are stored in order of their time costs.
     */

    private static final String[][] SCENES = {

        // River Gorge obstacles

        {
            "The bridge ropes are frayed. A stone arch stands upstream.",
            "Take the arch",
            "Repair the bridge",
            "Run across the bridge"
        },

        {
            "A waterfall hides the ledge. Moss marks the wet stones.",
            "Follow the dry edge",
            "Wait for less spray",
            "Step on the moss"
        },

        // River Gorge encounters

        {
            "A raft drifts towards a fork. Foam circles on the left.",
            "Keep right",
            "Pull ashore and walk",
            "Follow the foam"
        },

        {
            "A hatchling is stuck on a low branch above the river.",
            "Lower your rope",
            "Build a small raft",
            "Shake the branch"
        },

        // Cloud Ridge obstacles

        {
            "Birds glide below a violent crosswind.",
            "Follow the birds",
            "Wait in a cave",
            "Fly higher"
        },

        {
            "Lightning strikes the tallest peak. A sheltered pass lies below.",
            "Take the lower pass",
            "Wait inside a cave",
            "Climb the peak"
        },

        // Cloud Ridge encounters

        {
            "Fog hides the trail. Blue flags mark the village route.",
            "Follow blue flags",
            "Wait for clear skies",
            "Follow distant voices"
        },

        {
            "A gust carries your map towards a thorn bush.",
            "Catch it before it lands",
            "Walk around the bush",
            "Dive into the thorns"
        },

        // Whispering Forest obstacles

        {
            "Footprints vanish in a bog. Roots cross the mud.",
            "Walk on the roots",
            "Build a walkway",
            "Follow the footprints"
        },

        {
            "Vines close whenever they hear noise.",
            "Move silently",
            "Wait until they sleep",
            "Call for help"
        },

        // Whispering Forest encounters

        {
            "The Wind Charm points east. A voice calls from the west.",
            "Head east",
            "Check the map again",
            "Follow the voice"
        },

        {
            "A fox guards a narrow trail. It relaxes when you step back.",
            "Give it space",
            "Take the long trail",
            "Rush past it"
        }
    };

    /**
     * Returns the selected riddle.
     */
    public static String question(int index) {
        return RIDDLES[index][0];
    }

    /**
     * Checks the player's answer and accepts alternative spellings.
     */
    public static boolean correct(int index, String answer) {

        for (String word : RIDDLES[index][1].split("[|]")) {

            if (word.equalsIgnoreCase(answer.trim())) {
                return true;
            }
        }

        return false;
    }

    /**
     * Displays a challenge with different option positions.
     */
    public static void show(int scene, int shift) {

        System.out.println(SCENES[scene][0]);

        for (int i = 0; i < 3; i++) {

            int position = (i + shift) % 3;

            System.out.println((i + 1) + ". " + SCENES[scene][position + 1]);
        }
    }

    /**
     * Returns the time penalty for the selected decision.
     */
    public static int delay(int choice, int shift) {

        if (choice < 1 || choice > 3) {
            throw new IllegalArgumentException("Choose 1, 2 or 3.");
        }

        int[] costs = {0, 7, 15};

        return costs[(choice - 1 + shift) % 3];
    }
}