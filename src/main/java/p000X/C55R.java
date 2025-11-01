package p000X;

import android.content.Context;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.zero.zerobalance.ping.ZeroBalancePingController;

/* renamed from: X.55R, reason: invalid class name */
/* loaded from: classes4.dex */
public final class C55R implements C45K {
    public final C0M4 A06 = C271818c.A00(16676);
    public final C0M4 A07 = C271818c.A00(16825);
    public final C0M4 A04 = C271918d.A00(16396);
    public final C0M4 A01 = C271818c.A00(98397);
    public final C0M4 A03 = C271818c.A00(16691);
    public final C0M4 A00 = AbstractC93744aC.A0H();
    public final C0M4 A05 = C271818c.A00(115155);
    public final C0M4 A02 = AbstractC93744aC.A0F();

    @Override // p000X.C45K
    public void onDetectionFinished(EnumC57432hl enumC57432hl, String str, Context context) {
        boolean zEquals = enumC57432hl.equals(EnumC57432hl.FULL_BALANCE);
        FbUserSession fbUserSessionA0N = AbstractC93754aD.A0N(context);
        String str2 = zEquals ? "paid_balance" : "free_balance";
        C48c c48cA0V = C18P.A0V(this.A02);
        c48cA0V.CkF(C18N.A0T(C18O.A0N().A0L), str2);
        c48cA0V.commit();
        if (C18N.A1X(C1CO.A08(), 36314244840497329L)) {
            C0M4 c0m4 = this.A01;
            if (AbstractC93754aD.A0C(c0m4) == null || !((ZeroBalancePingController) this.A07.get()).A08(fbUserSessionA0N) || AbstractC93734aB.A0S(c0m4).A0R() || zEquals) {
                return;
            }
            AbstractC93734aB.A0I(this.A04).post(new KVX(fbUserSessionA0N, this));
        }
    }
}
