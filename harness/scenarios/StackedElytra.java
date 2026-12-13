import dev.golem.harness.api.*;

// Three armor stands seen from behind: coast/gold only, both trims stacked, wild/lapis only. The middle elytra must
// show both patterns. Then the player wears the stacked elytra in third person.
public class StackedElytra implements Scenario {
    private static final String COAST = "{material:\"minecraft:gold\",pattern:\"minecraft:coast\"}";
    private static final String WILD = "{material:\"minecraft:lapis\",pattern:\"minecraft:wild\"}";

    private static String elytra(String vanilla, String stacked) {
        String components = "\"minecraft:trim\":" + vanilla;
        if (stacked != null) components += ",\"stackabletrims:stackabletrims\":[" + stacked + "]";
        return "{id:\"minecraft:elytra\",count:1,components:{" + components + "}}";
    }

    public void run(Client c) throws Exception {
        c.waitInWorld(180_000);
        c.markLog();
        Fixtures.platform(c, 0, 100, 0, 8);
        c.cmd("gamerule show_death_messages false");

        String[] stands = {elytra(COAST, null), elytra(COAST, COAST + "," + WILD), elytra(WILD, null)};
        for (int i = 0; i < 3; i++) {
            c.cmd("summon minecraft:armor_stand " + (1.5 - 1.5 * i) + " 101 3.5 {Rotation:[0f,0f],NoGravity:1b,"
                    + "equipment:{chest:" + stands[i] + "}}");
        }
        c.waitTicks(20);
        c.look(0, 15);
        c.waitTicks(10);
        c.screenshot("stands-coast-stacked-wild");
        c.cmd("tp @s 0 101 2.2");
        c.look(0, 25);
        c.waitTicks(10);
        c.screenshot("stands-close");

        c.cmd("kill @e[type=minecraft:armor_stand]");
        c.cmd("tp @s 0.5 101 0.5");
        c.cmd("item replace entity @s armor.chest with minecraft:elytra[minecraft:trim=" + COAST
                + ",stackabletrims:stackabletrims=[" + COAST + "," + WILD + "]]");
        c.look(180, 10);
        c.key("key.togglePerspective");
        c.waitTicks(20);
        c.screenshot("player-third-person");
        c.key("key.togglePerspective");
        c.key("key.togglePerspective");
        c.waitTicks(5);

        Expect.logCleanSinceMark(c, "/(ERROR|FATAL)[]]");
    }
}
