package p000X;

import java.util.concurrent.TimeUnit;

/* renamed from: X.Jqy, reason: case insensitive filesystem */
/* loaded from: classes8.dex */
public final class C41878Jqy {
    public static final C0M4 A02 = AbstractC36436HSr.A0b();
    public final C0M4 A00 = C271818c.A00(65752);
    public final C0M4 A01 = AbstractC93744aC.A0F();

    public static C28051Cd A00(String str) {
        C0K4 c0k4;
        AnonymousClass498 anonymousClass498 = (AnonymousClass498) AbstractC272018e.A05(69207);
        if (AbstractC57752iI.A00(str, "wifi_banner")) {
            c0k4 = anonymousClass498.A0B;
        } else {
            if (!AbstractC57752iI.A00(str, "autoflex_paid_mode_banner")) {
                return null;
            }
            c0k4 = anonymousClass498.A01;
        }
        return C18N.A0T(c0k4);
    }

    public boolean A01(String str) {
        C28051Cd c28051CdA00 = A00(str);
        if (c28051CdA00 == null) {
            return false;
        }
        this.A00.get();
        long jCurrentTimeMillis = System.currentTimeMillis();
        long jA06 = C18O.A06(C18N.A0Q(this.A01), c28051CdA00);
        TimeUnit timeUnit = TimeUnit.DAYS;
        long j = 30;
        if (!AbstractC57752iI.A00(str, "wifi_banner") && !AbstractC57752iI.A00(str, "autoflex_paid_mode_banner")) {
            j = 0;
        }
        return jA06 + timeUnit.toMillis(j) > jCurrentTimeMillis;
    }
}
