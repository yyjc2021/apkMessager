package p000X;

/* renamed from: X.Q7u, reason: case insensitive filesystem */
/* loaded from: classes10.dex */
public abstract class AbstractC53221Q7u {
    public static String A00(Integer num) {
        switch (num.intValue()) {
            case 0:
                return "REQUEST_PLAYING";
            case 1:
                return "START_PLAYING";
            case 2:
                return "CANCEL_START";
            case 3:
                return "PAUSE";
            case 4:
                return "FINISHED";
            case 5:
                return "REPRESENTATION_ENDED";
            case 6:
                return "STALL_STARTED";
            case 7:
                return "STALL_ENDED";
            case 8:
                return "SURFACE_AVAILABLE";
            case 9:
                return "SURFACE_UNAVAILABLE";
            case 10:
                return "AUDIO_ENABLED";
            case 11:
                return "AUDIO_DISABLED";
            case 12:
                return "PLAYER_INFO";
            case 13:
                return "PLAYER_WARNING";
            case 14:
                return "PLAYER_ERROR";
            case 15:
                return "SEEK";
            case 16:
                return "DISPLAY";
            case 17:
                return "RENDERED";
            case 18:
                return "CLICKED_TO_PLAY";
            case 19:
                return "VIDEO_PLAYBACK_FALLBACK";
            default:
                return "ERROR_RECOVERY_ATTEMPT";
        }
    }
}
