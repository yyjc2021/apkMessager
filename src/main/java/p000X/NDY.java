package p000X;

import android.app.Activity;
import com.facebook.auth.usersession.FbUserSession;

/* loaded from: classes9.dex */
public final class NDY {
    public C273418w A00;
    public C273418w A01;
    public C273418w A02;
    public C273418w A03;
    public C273418w A04;

    public static final void A00(final Activity activity, FbUserSession fbUserSession, NDY ndy, boolean z) {
        String strA00 = C18M.A00(2108);
        C1SJ c1sj = (C1SJ) C273418w.A0D(ndy.A02);
        if (!z) {
            c1sj.A08(null, fbUserSession, null, "webview", null, null);
            ((C35221fa) C273418w.A0D(ndy.A03)).A09("webview", strA00);
            return;
        }
        c1sj.A07(activity, fbUserSession);
        final C35221fa c35221fa = (C35221fa) C273418w.A0D(ndy.A03);
        if (ECF.A0M(c35221fa.A01).A0A()) {
            C35221fa.A01(activity, c35221fa);
        } else {
            AbstractC93734aB.A0I(c35221fa.A02).post(new Runnable() { // from class: X.O9z
                public static final String __redex_internal_original_name = "NavigationLoggerV2Api$$ExternalSyntheticLambda14";

                @Override // java.lang.Runnable
                public final void run() {
                    C35221fa.A01(activity, c35221fa);
                }
            });
        }
    }

    public static final boolean A01() {
        OY9 oy9 = AbstractC130926Dw.A00;
        if (oy9 == null) {
            oy9 = C130936Dx.A00;
        }
        return oy9.isEnabled() && C18N.A1X(C1CO.A08(), 36315314287814274L);
    }
}
