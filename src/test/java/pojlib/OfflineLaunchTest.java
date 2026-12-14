package pojlib;

import org.junit.Test;

import java.util.Arrays;
import java.util.List;

import pojlib.util.json.MinecraftInstances;

import static org.junit.Assert.assertEquals;
import static org.junit.Assert.assertFalse;
import static org.junit.Assert.assertNotEquals;
import static org.junit.Assert.assertThrows;

public class OfflineLaunchTest {
    private static MinecraftInstances.Instance instance() {
        MinecraftInstances.Instance instance = new MinecraftInstances.Instance();
        instance.classpath = "client.jar:loader.jar";
        instance.mainClass = "net.minecraft.client.main.Main";
        instance.versionName = "1.20.1";
        instance.gameDir = "/games/My World";
        instance.assetsDir = "/games/assets";
        instance.assetIndex = "5";
        return instance;
    }

    @Test
    public void buildsLocalLaunchWithoutCredentialsOrDemoMode() {
        List<String> args = instance().generateLaunchArgs("Local_Player");
        assertFalse(args.contains("--demo"));
        assertEquals(Arrays.asList("-cp", "client.jar:loader.jar", "net.minecraft.client.main.Main",
                "--username", "Local_Player", "--version", "1.20.1", "--gameDir", "/games/My World",
                "--assetsDir", "/games/assets", "--assetIndex", "5",
                "--uuid", "52dd442042e2382a99a81bfae693856f", "--accessToken", "",
                "--userType", "legacy", "--versionType", "release"), args);
    }

    private static String offlineUuid(String name) {
        List<String> args = instance().generateLaunchArgs(name);
        return args.get(args.indexOf("--uuid") + 1);
    }

    @Test
    public void offlineUuidIsStableAcrossInstancesAndCaseSensitive() {
        String uuid = offlineUuid("Steve");
        assertEquals("5627dd98e6be3c21b8a8e92344183641", uuid);
        assertEquals(uuid, offlineUuid("Steve"));
        assertNotEquals(uuid, offlineUuid("steve"));
        assertNotEquals(uuid, offlineUuid("Alex"));
    }

    @Test
    public void preservesValidNamesAtBothLengthLimits() {
        for (String name : Arrays.asList("A", "Player_123456789")) {
            List<String> args = instance().generateLaunchArgs(name);
            assertEquals(name, args.get(args.indexOf("--username") + 1));
        }
    }

    @Test
    public void rejectsInvalidNamesBeforeStartingNativeRuntime() {
        for (String name : Arrays.asList(null, "", " ", "a b", "Player_1234567890", "--demo", "Alex\n")) {
            assertThrows(IllegalArgumentException.class, () -> API.launchInstance(null, name, instance()));
        }
    }
}
