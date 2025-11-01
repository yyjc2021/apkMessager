package p000X;

/* renamed from: X.Mda, reason: case insensitive filesystem */
/* loaded from: classes9.dex */
public abstract class AbstractC47170Mda {
    public static String A00(Integer num) {
        switch (num.intValue()) {
            case 0:
                return "OFF";
            case 1:
                return "ON";
            case 2:
                return "WHILE_IN_USE";
            default:
                return "ALWAYS";
        }
    }
}
