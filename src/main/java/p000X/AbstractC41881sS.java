package p000X;

/* renamed from: X.1sS, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes2.dex */
public abstract class AbstractC41881sS {
    public static String A00(Integer num) {
        switch (num.intValue()) {
            case 1:
                return "TRANSIENT";
            case 2:
                return "AUTH_FAILURE";
            case 3:
                return "DEAUTH";
            case 4:
                return "SERVER_LOAD_SHEDDING";
            case 5:
                return "UNEXPECTED_CLOSURE";
            default:
                return "STREAM_GROUP_INIT_REJECTION";
        }
    }
}
