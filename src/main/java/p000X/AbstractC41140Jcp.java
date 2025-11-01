package p000X;

/* renamed from: X.Jcp, reason: case insensitive filesystem */
/* loaded from: classes8.dex */
public abstract class AbstractC41140Jcp {
    public static Integer A00(String str) {
        if (str.equals("V2V")) {
            return C0RG.A00;
        }
        if (str.equals("I2V_NO_AUDIO")) {
            return C0RG.A01;
        }
        if (str.equals("I2V_WITH_AUDIO")) {
            return C0RG.A0C;
        }
        if (str.equals("REMOVE_AUDIO")) {
            return C0RG.A0N;
        }
        if (str.equals("ADD_AUDIO")) {
            return C0RG.A0Y;
        }
        if (str.equals("REPLACE_AUDIO")) {
            return C0RG.A0j;
        }
        if (str.equals("EXTEND_VIDEO")) {
            return C0RG.A0u;
        }
        if (str.equals("V2V_WITH_VOICE_OVER")) {
            return C0RG.A15;
        }
        if (str.equals("ADD_TEXT_OVERLAY")) {
            return C0RG.A1G;
        }
        throw AnonymousClass001.A0L(str);
    }

    public static String A01(Integer num) {
        switch (num.intValue()) {
            case 0:
                return "V2V";
            case 1:
                return "I2V_NO_AUDIO";
            case 2:
                return "I2V_WITH_AUDIO";
            case 3:
                return "REMOVE_AUDIO";
            case 4:
                return "ADD_AUDIO";
            case 5:
                return "REPLACE_AUDIO";
            case 6:
                return "EXTEND_VIDEO";
            case 7:
                return "V2V_WITH_VOICE_OVER";
            default:
                return "ADD_TEXT_OVERLAY";
        }
    }
}
