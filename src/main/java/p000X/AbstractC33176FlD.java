package p000X;

/* renamed from: X.FlD, reason: case insensitive filesystem */
/* loaded from: classes7.dex */
public abstract class AbstractC33176FlD {
    public static String A00(Integer num) {
        switch (num.intValue()) {
            case 0:
                return "media_loaded";
            case 1:
                return "media_load_error";
            case 2:
                return "media_load_cancel";
            case 3:
                return "thread_transition";
            case 4:
                return "bucket_transition";
            default:
                return "story_playback_finished";
        }
    }
}
