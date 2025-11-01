package p000X;

/* renamed from: X.N6i, reason: case insensitive filesystem */
/* loaded from: classes9.dex */
public abstract class AbstractC48468N6i {
    public static Integer A00(String str) {
        if (str.equals("AnimateResize")) {
            return C0RG.A00;
        }
        if (str.equals("ImmediateResize")) {
            return C0RG.A01;
        }
        if (str.equals("AdjustPan")) {
            return C0RG.A0C;
        }
        if (str.equals("None")) {
            return C0RG.A0N;
        }
        throw AnonymousClass001.A0L(str);
    }

    public static String A01(Integer num) {
        switch (num.intValue()) {
            case 1:
                return "ImmediateResize";
            case 2:
                return "AdjustPan";
            case 3:
                return "None";
            default:
                return "AnimateResize";
        }
    }
}
