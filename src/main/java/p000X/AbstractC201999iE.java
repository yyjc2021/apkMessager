package p000X;

/* renamed from: X.9iE, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes5.dex */
public abstract class AbstractC201999iE {
    public static String A00(Integer num) {
        switch (num.intValue()) {
            case 2:
                return "USER_DECLINED";
            case 3:
                return "REQUEST_TIMED_OUT";
            case 4:
                return "NO_CAMERA_CORE";
            case 5:
                return "VIDEO_OFF";
            case 6:
                return C18M.A00(806);
            default:
                return "AVAILABLE_NOT_DOWNLOADED";
        }
    }
}
