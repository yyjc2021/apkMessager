package p000X;

/* renamed from: X.5m6, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes4.dex */
public abstract class AbstractC120495m6 {
    public static String A00(Integer num) {
        switch (num.intValue()) {
            case 1:
                return "NO_INTERNET";
            case 2:
                return "CONNECTED";
            case 3:
                return "WAITING_TO_CONNECT";
            case 4:
                return "CONNECTING";
            case 5:
                return "AIRPLANE_MODE";
            case 6:
                return "CAPTIVE_PORTAL";
            default:
                return "HIDDEN";
        }
    }
}
