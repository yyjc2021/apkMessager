package p000X;

/* renamed from: X.1Cf, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes2.dex */
public abstract class AbstractC28071Cf {
    public static Integer A00(String str) {
        if (str.equals("UNSET")) {
            return C0RG.A00;
        }
        if (str.equals("PUBLIC")) {
            return C0RG.A01;
        }
        if (str.equals("FRIENDS_AND_CONNECTIONS")) {
            return C0RG.A0C;
        }
        if (str.equals("FRIENDS")) {
            return C0RG.A0N;
        }
        if (str.equals("CUSTOM")) {
            return C0RG.A0Y;
        }
        throw new IllegalArgumentException(str);
    }

    public static String A01(Integer num) {
        switch (num.intValue()) {
            case 1:
                return "PUBLIC";
            case 2:
                return "FRIENDS_AND_CONNECTIONS";
            case 3:
                return "FRIENDS";
            case 4:
                return "CUSTOM";
            default:
                return "UNSET";
        }
    }
}
