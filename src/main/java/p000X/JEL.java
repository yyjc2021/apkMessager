package p000X;

/* loaded from: classes8.dex */
public abstract class JEL {
    public static String A00(Integer num) {
        switch (num.intValue()) {
            case 1:
                return "user_doodle";
            case 2:
                return "user_text";
            case 3:
                return "user_crop";
            case 4:
                return "user_color_adjust";
            case 5:
                return "user_video_trim";
            case 6:
                return "user_video_mute";
            default:
                return "art_asset";
        }
    }
}
