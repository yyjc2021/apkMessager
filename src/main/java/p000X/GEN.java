package p000X;

/* loaded from: classes7.dex */
public abstract class GEN {
    public static Integer A00(String str) {
        if (str.equals("SOCIAL_CHANNEL")) {
            return C0RG.A00;
        }
        if (str.equals("SOCIAL_CHANNEL_UNJOINED")) {
            return C0RG.A01;
        }
        if (str.equals("BROADCAST_CHANNEL")) {
            return C0RG.A0C;
        }
        if (str.equals("BROADCAST_CHANNEL_UNJOINED")) {
            return C0RG.A0N;
        }
        throw AnonymousClass001.A0L(str);
    }

    public static String A01(Integer num) {
        switch (num.intValue()) {
            case 1:
                return "SOCIAL_CHANNEL_UNJOINED";
            case 2:
                return "BROADCAST_CHANNEL";
            case 3:
                return "BROADCAST_CHANNEL_UNJOINED";
            default:
                return "SOCIAL_CHANNEL";
        }
    }
}
