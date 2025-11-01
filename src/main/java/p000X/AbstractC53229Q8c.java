package p000X;

/* renamed from: X.Q8c, reason: case insensitive filesystem */
/* loaded from: classes10.dex */
public abstract class AbstractC53229Q8c {
    public static String A00(Integer num) {
        switch (num.intValue()) {
            case 1:
                return "TRIMMING";
            case 2:
                return "JUMP";
            case 3:
                return "FRAME_RETRIEVER";
            case 4:
                return "DEBUG_ONE_STEP_SEEK";
            case 5:
                return "SET_PLAY_TIME_RANGE";
            case 6:
                return "PREPARE";
            case 7:
                return "LOOP";
            case 8:
                return "STOP";
            default:
                return "SCRUBBING";
        }
    }
}
