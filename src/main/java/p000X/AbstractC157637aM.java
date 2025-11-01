package p000X;

/* renamed from: X.7aM, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes4.dex */
public abstract class AbstractC157637aM {
    public static Integer A00(String str) {
        if (str.equals("OVERLAP")) {
            return C0RG.A00;
        }
        if (str.equals("SMALL")) {
            return C0RG.A01;
        }
        if (str.equals("MEDIUM")) {
            return C0RG.A0C;
        }
        if (str.equals("LARGE")) {
            return C0RG.A0N;
        }
        throw AnonymousClass001.A0L(str);
    }

    public static String A01(Integer num) {
        switch (num.intValue()) {
            case 1:
                return "SMALL";
            case 2:
                return "MEDIUM";
            case 3:
                return "LARGE";
            default:
                return "OVERLAP";
        }
    }
}
