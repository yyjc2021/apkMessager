package p000X;

import com.facebook.quicklog.QuickPerformanceLogger;

/* renamed from: X.2rm */
/* loaded from: classes2.dex */
public final class C62162rm {
    public final C273418w A00 = C273518x.A00(16494);
    public final C273418w A01 = C273318u.A00(66216);

    public static long A00(G9P g9p, C45611zV c45611zV, Integer num, String str) {
        g9p.A00("DeepLinkLauncher", str);
        long jA02 = C45611zV.A03(c45611zV).A02(num);
        C45611zV.A02(c45611zV).A09(c45611zV.A0H(), num);
        return jA02;
    }

    public static G9P A01(C45611zV c45611zV, Integer num) {
        C45611zV.A02(c45611zV).A07(num);
        return C45611zV.A01(c45611zV);
    }

    public static final QuickPerformanceLogger A02(C62162rm c62162rm) {
        return C273418w.A0C(c62162rm.A00);
    }

    public static String A03(C62162rm c62162rm, C45611zV c45611zV, Integer num, boolean z, boolean z2) {
        c62162rm.A0B(z, num);
        C45611zV.A02(c45611zV).A0A(z2, num);
        return C45611zV.A0A(c45611zV) ? "com.facebook.wakizashi" : "com.facebook.katana";
    }

    public static final void A04(C62162rm c62162rm, Integer num, boolean z) {
        if (!z) {
            A05(c62162rm, "intent_failed");
        } else {
            C273418w.A0C(c62162rm.A00).markerAnnotate(263198927, "deep_link_destination", num.intValue() != 0 ? "IAB" : "NATIVE_APP");
            C273418w.A0C(c62162rm.A00).markerEnd(263198927, (short) 2);
        }
    }

    public static final void A05(C62162rm c62162rm, String str) {
        C273418w.A0C(c62162rm.A00).markerAnnotate(263198927, "failure_reason", str);
        C273418w.A0C(c62162rm.A00).markerEnd(263198927, (short) 3);
    }

    public static void A06(C45611zV c45611zV, Integer num, long j) {
        C45611zV.A02(c45611zV).A08(num);
        C62172rn.A01(C45611zV.A03(c45611zV)).flowAnnotate(j, "other_user_logged_in", 1);
    }

    private final void A07(Integer num) {
        if (num == C0RG.A0Y) {
            C273418w.A0C(this.A00).markerAnnotate(263198927, "launch_after_finding_logged_in_user_status_from_account_manager", true);
        }
    }

    private final void A08(Integer num) {
        if (num == C0RG.A0Y) {
            C273418w.A0C(this.A00).markerAnnotate(263198927, "is_other_user_logged_in_account_manager", true);
        }
    }

    private final void A09(boolean z, Integer num) {
        if (num == C0RG.A0Y) {
            C273418w.A0C(this.A00).markerAnnotate(263198927, "is_fb_installed", z);
        }
    }

    private final void A0A(boolean z, Integer num) {
        if (num == C0RG.A0Y) {
            C273418w.A0C(this.A00).markerAnnotate(263198927, "is_intent_resolvable_to_launch_native_app_for_user_logged_in_account_manager", z);
        }
    }

    private final void A0B(boolean z, Integer num) {
        if (num == C0RG.A0Y) {
            C273418w.A0C(this.A00).markerAnnotate(263198927, "is_user_logged_in_account_manager", z);
        }
    }
}
