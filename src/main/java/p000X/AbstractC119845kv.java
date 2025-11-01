package p000X;

/* renamed from: X.5kv, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes4.dex */
public abstract class AbstractC119845kv {
    public static final void A00(Integer num) {
        String str;
        C24750yX.A0G(num, 1);
        C94424bR c94424bR = (C94424bR) AbstractC272018e.A05(82985);
        StringBuilder sb = new StringBuilder();
        sb.append(EnumC83273tb.A01);
        sb.append(':');
        switch (num.intValue()) {
            case 0:
                str = "NOTIFICATION_PERMISSION_DISABLED";
                break;
            case 1:
                str = "NUX_ALREADY_DISPLAYED";
                break;
            case 2:
                str = "SYSTEM_NOTIFICATIONS_DISABLED";
                break;
            case 3:
                str = "ONE_ACCOUNT_IN_ACCOUNT_SWITCHER";
                break;
            case 4:
                str = "LOGGED_IN_ADDITIONAL_PROFILE";
                break;
            default:
                str = "FEATURE_DISABLED";
                break;
        }
        sb.append(str);
        c94424bR.A04(null, null, "notif_suppressed", null, null, null, null, null, null, sb.toString());
    }
}
