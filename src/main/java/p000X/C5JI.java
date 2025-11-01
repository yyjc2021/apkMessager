package p000X;

/* renamed from: X.5JI, reason: invalid class name */
/* loaded from: classes4.dex */
public abstract class C5JI {
    public static String A00(Integer num) {
        switch (num.intValue()) {
            case 0:
                return "CURRENT";
            case 1:
                return "WRONG_TYPE";
            case 2:
                return "EXPIRED";
            case 3:
                return "UPGRADED";
            default:
                return "NONE";
        }
    }
}
