package p000X;

/* renamed from: X.Mgl, reason: case insensitive filesystem */
/* loaded from: classes9.dex */
public abstract class AbstractC47356Mgl {
    public static String A00(Integer num) {
        switch (num.intValue()) {
            case 0:
                return "instant_game_player_ig";
            case 1:
                return "instant_game_player_cg_webview";
            case 2:
                return "instant_game_player_cg_native";
            case 3:
                return "instant_game_player_cg";
            default:
                return "instant_game_player_unknown";
        }
    }
}
