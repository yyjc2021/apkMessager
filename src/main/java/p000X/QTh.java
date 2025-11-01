package p000X;

/* loaded from: classes10.dex */
public abstract class QTh {
    public static Integer A00(String str) {
        if (str.equals("LINEAR")) {
            return C0RG.A00;
        }
        if (str.equals("EASE_IN")) {
            return C0RG.A01;
        }
        if (str.equals("EASE_OUT")) {
            return C0RG.A0C;
        }
        if (str.equals("EASE_IN_OUT")) {
            return C0RG.A0N;
        }
        if (str.equals("CUBIC_EASE_IN")) {
            return C0RG.A0Y;
        }
        if (str.equals("CUBIC_EASE_OUT")) {
            return C0RG.A0j;
        }
        if (str.equals("CUBIC_EASE_IN_OUT")) {
            return C0RG.A0u;
        }
        if (str.equals("QUAD_EASE_IN")) {
            return C0RG.A15;
        }
        if (str.equals("QUAD_EASE_OUT")) {
            return C0RG.A1G;
        }
        if (str.equals("QUAD_EASE_IN_OUT")) {
            return C0RG.A1O;
        }
        if (str.equals("BOUNCE_EASE_IN")) {
            return C0RG.A02;
        }
        if (str.equals("BOUNCE_EASE_OUT")) {
            return C0RG.A03;
        }
        if (str.equals("BOUNCE_EASE_IN_OUT")) {
            return C0RG.A04;
        }
        throw AnonymousClass001.A0L(str);
    }

    public static String A01(Integer num) {
        switch (num.intValue()) {
            case 0:
                return "LINEAR";
            case 1:
                return "EASE_IN";
            case 2:
                return "EASE_OUT";
            case 3:
                return "EASE_IN_OUT";
            case 4:
                return "CUBIC_EASE_IN";
            case 5:
                return "CUBIC_EASE_OUT";
            case 6:
                return "CUBIC_EASE_IN_OUT";
            case 7:
                return "QUAD_EASE_IN";
            case 8:
                return "QUAD_EASE_OUT";
            case 9:
                return "QUAD_EASE_IN_OUT";
            case 10:
                return "BOUNCE_EASE_IN";
            case 11:
                return "BOUNCE_EASE_OUT";
            default:
                return "BOUNCE_EASE_IN_OUT";
        }
    }
}
