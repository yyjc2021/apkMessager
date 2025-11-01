package p000X;

import dalvik.annotation.optimization.NeverInline;

/* renamed from: X.8rr */
/* loaded from: classes5.dex */
public final class C187478rr {
    public final C0M4 A00 = C271818c.A00(16518);
    public final C0M4 A01 = C271918d.A00(67833);

    @NeverInline
    public static String A00(C187478rr c187478rr, String str) {
        c187478rr.A01.get();
        C1BN.A0A();
        if (C18N.A1X(C1CO.A08(), 36313570531482982L)) {
            return null;
        }
        return str;
    }

    @NeverInline
    public static boolean A01(C187478rr c187478rr) {
        c187478rr.A01.get();
        C1BN.A0A();
        return C18N.A1X(C1CO.A08(), 36313570531220835L);
    }

    public void A02(String str, Integer num, String str2) {
        String str3;
        if (A01(this)) {
            C06D.A03(num, "NotificationInteraction is null");
            C62112rg c62112rgA0A = C18O.A0A(AbstractC93734aB.A0J(this.A00), "page_rtc_notification_interactions");
            if (c62112rgA0A.isSampled()) {
                if (str == null) {
                    str = "";
                }
                c62112rgA0A.A7f("page_id", str);
                c62112rgA0A.A7f("call_id", A00(this, str2));
                switch (num.intValue()) {
                    case 0:
                        str3 = "BODY_TAP";
                        break;
                    case 1:
                        str3 = "ACCEPT_TAP";
                        break;
                    default:
                        str3 = "DECLINE_TAP";
                        break;
                }
                c62112rgA0A.A7f("action", str3);
                c62112rgA0A.A6Z("extra_info", null);
                c62112rgA0A.Beo();
            }
        }
    }
}
