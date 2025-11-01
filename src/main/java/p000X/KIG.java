package p000X;

import com.facebook.auth.usersession.FbUserSession;
import com.facebook.zero.common.ZeroToken;
import com.facebook.zero.zerobalance.ping.ZeroBalancePingController;
import com.google.common.util.concurrent.SettableFuture;

/* loaded from: classes8.dex */
public final class KIG implements InterfaceC879347t {
    public final /* synthetic */ ZeroBalancePingController A00;

    public KIG(ZeroBalancePingController zeroBalancePingController) {
        this.A00 = zeroBalancePingController;
    }

    @Override // p000X.InterfaceC879347t
    public void C5X(FbUserSession fbUserSession, C1O2 c1o2, String str, Throwable th) {
    }

    @Override // p000X.InterfaceC879347t
    public void C5Y(FbUserSession fbUserSession, ZeroToken zeroToken, C1O2 c1o2, String str, String str2) {
        ZeroBalancePingController zeroBalancePingController = this.A00;
        if (zeroBalancePingController.A08(fbUserSession) && c1o2 == C1O2.NORMAL) {
            C0M4 c0m4 = zeroBalancePingController.A0F;
            JSF jsf = (JSF) c0m4.get();
            jsf.A02.add(new C40703JOv(zeroBalancePingController));
            JSF jsf2 = (JSF) c0m4.get();
            SettableFuture settableFutureA06 = ((C1OB) C1C7.A04(fbUserSession, 16586)).A06(C18O.A0F(AbstractC93734aB.A0U(), new C84783ws(I7K.class, null, "FetchZeroBalanceUrlConfigsQuery", null, "fbandroid", null, -1245964249, 0, 3369354569L, 3369354569L, false, true)));
            C1E6.A0C(jsf2.A00, new S1W(jsf2, 17), settableFutureA06);
        }
    }
}
