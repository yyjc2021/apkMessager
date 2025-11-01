package p000X;

import com.facebook.account.switcher.storage.DeviceBasedLoginSessionPersister;
import com.facebook.auth.usersession.FbUserSession;
import com.google.common.util.concurrent.SettableFuture;

/* renamed from: X.N0k */
/* loaded from: classes9.dex */
public final class C48367N0k {
    public final C273418w A01 = AbstractC93754aD.A0Q(99513);
    public final C273418w A05 = AbstractC165607oQ.A0K();
    public final C273418w A04 = C273518x.A00(65648);
    public final C273418w A03 = C18N.A0L();
    public final C273418w A02 = C273518x.A00(16684);
    public final C39511nr A06 = (C39511nr) C272118f.A01(67322);
    public final C273418w A00 = C273318u.A00(101383);

    public final void A00(FbUserSession fbUserSession, String str, String str2, String str3, boolean z) {
        boolean zA0Q = C24750yX.A0Q(0, fbUserSession, str);
        C1Ed c1Ed = this.A06.A00;
        if (!c1Ed.Ac4(18311940958936107L) || ((C24750yX.areEqual(str3, "caa_login_dbl_opt_in") && !c1Ed.Ac4(18311940959722549L)) || ((DeviceBasedLoginSessionPersister) C273418w.A0D(this.A02)).A07(str))) {
            if (str3 == null || !str3.equals("login_local_auth_refresh") || !c1Ed.Ac4(18311940958936107L)) {
                return;
            }
            if ((str3.equals("caa_login_dbl_opt_in") && !c1Ed.Ac4(18311940959722549L)) || !((DeviceBasedLoginSessionPersister) C273418w.A0D(this.A02)).A07(str)) {
                return;
            }
        }
        C34043G1n c34043G1n = (C34043G1n) C273418w.A0D(this.A01);
        SettableFuture settableFutureA00 = z ? C34043G1n.A00(c34043G1n, fbUserSession, zA0Q) : C34043G1n.A00(c34043G1n, fbUserSession, false);
        C24750yX.A0F(settableFutureA00);
        C273418w.A0J(this.A05, new C49935O4u(fbUserSession, this, str2, str, str3, 0), settableFutureA00);
    }
}
