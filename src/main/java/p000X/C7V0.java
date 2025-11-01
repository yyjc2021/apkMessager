package p000X;

/* renamed from: X.7V0, reason: invalid class name */
/* loaded from: classes4.dex */
public abstract class C7V0 {
    public static final String A00(Integer num) {
        String str;
        switch (num.intValue()) {
            case 0:
                str = "MESSAGE_SENT";
                break;
            case 1:
                str = "MESSAGE_RECEIVED";
                break;
            default:
                str = "THREAD_ACTIVITY";
                break;
        }
        return AbstractC10760Rg.A0Z("QuickPromotionUserEvent:", str);
    }
}
