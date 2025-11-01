package p000X;

/* loaded from: classes8.dex */
public abstract class JHP {
    public static String A00(Integer num) {
        switch (num.intValue()) {
            case 1:
                return "IN_PROGRESS";
            case 2:
                return "COMPLETED";
            case 3:
                return "STOPPED";
            default:
                return "PLANNED";
        }
    }
}
