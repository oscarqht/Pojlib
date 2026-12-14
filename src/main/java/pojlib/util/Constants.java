package pojlib.util;

import android.app.Activity;

public class Constants {

    public static final String MOJANG_META_URL = "https://piston-meta.mojang.com";

    public static final String MOJANG_RESOURCES_URL = "https://resources.download.minecraft.net";

    public static final String FABRIC_META_URL = "https://meta.fabricmc.net/v2";

    public static final String QUILT_META_URL = "https://meta.quiltmc.org/v3";

    public static final String GIT_BRANCH = "QuestCraft-6.0.0";
    public static String USER_HOME;

    public static void initConstants(Activity activity) {
        USER_HOME = activity.getExternalFilesDir(null).getAbsolutePath();
    }
}