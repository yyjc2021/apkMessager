package p000X;

/* renamed from: X.3DH, reason: invalid class name */
/* loaded from: classes2.dex */
public abstract class C3DH {
    public static String A00(Integer num) {
        switch (num.intValue()) {
            case 1:
                return "carrier_notification_near_expiry";
            case 2:
                return "carrier_notification_sim_topup";
            default:
                return "carrier_notification_low_balance";
        }
    }
}
