package p000X;

/* renamed from: X.3Lj, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes2.dex */
public abstract class AbstractC70523Lj {
    public static Integer A00(String str) {
        if (str == null) {
            return C0RG.A00;
        }
        try {
            return A01(str);
        } catch (IllegalArgumentException e) {
            AbstractC19000nL.A04("User", "Failed to parse ContactRelationshipStatus from db value", e);
            return C0RG.A00;
        }
    }

    public static Integer A01(String str) {
        if (str.equals("UNSET")) {
            return C0RG.A00;
        }
        if (str.equals("CONTACT")) {
            return C0RG.A01;
        }
        if (str.equals("SOFT_CONTACT")) {
            return C0RG.A0C;
        }
        if (str.equals("NON_CONTACT")) {
            return C0RG.A0N;
        }
        throw AnonymousClass001.A0L(str);
    }

    public static String A02(Integer num) {
        switch (num.intValue()) {
            case 1:
                return "CONTACT";
            case 2:
                return "SOFT_CONTACT";
            case 3:
                return "NON_CONTACT";
            default:
                return "UNSET";
        }
    }
}
