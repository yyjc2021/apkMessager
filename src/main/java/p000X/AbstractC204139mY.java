package p000X;

/* renamed from: X.9mY, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes5.dex */
public abstract class AbstractC204139mY {
    public static String A00(Integer num) {
        switch (num.intValue()) {
            case 0:
                return "SENDER_P2P";
            case 1:
                return "SENDER_P2U";
            case 2:
                return "RECEIVER_P2P";
            default:
                return "RECEIVER_P2U";
        }
    }
}
