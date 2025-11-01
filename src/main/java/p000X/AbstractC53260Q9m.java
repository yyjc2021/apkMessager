package p000X;

/* renamed from: X.Q9m, reason: case insensitive filesystem */
/* loaded from: classes10.dex */
public abstract class AbstractC53260Q9m {
    public static String A00(Integer num) {
        switch (num.intValue()) {
            case 0:
                return "detection_attempt";
            case 1:
                return "detection_canceled";
            case 2:
                return "zero_balance_detection_finished";
            case 3:
                return "external_zero_balance_detection_finished";
            default:
                return "special_pricing_evaluation";
        }
    }
}
