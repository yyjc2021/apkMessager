package p000X;

import android.app.Activity;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.dialtone.carrierinsights.CarrierInsightsDialog;
import com.facebook.zero.cms.ZeroCmsUtil;
import com.facebook.zero.common.ZeroToken;
import com.facebook.zero.messenger.semi.ZeroMessengerNuxManager;

/* renamed from: X.HVx, reason: case insensitive filesystem */
/* loaded from: classes8.dex */
public final class C36503HVx implements InterfaceC879347t {

    /* renamed from: $t */
    public final int f2139$t;
    public final Object A00;

    public C36503HVx(Object obj, int i) {
        this.f2139$t = i;
        this.A00 = obj;
    }

    @Override // p000X.InterfaceC879347t
    public void C5X(FbUserSession fbUserSession, C1O2 c1o2, String str, Throwable th) {
    }

    @Override // p000X.InterfaceC879347t
    public void C5Y(FbUserSession fbUserSession, ZeroToken zeroToken, C1O2 c1o2, String str, String str2) {
        Integer numA00;
        String str3;
        switch (this.f2139$t) {
            case 0:
                AbstractC93754aD.A1K(fbUserSession, c1o2);
                CarrierInsightsDialog carrierInsightsDialog = (CarrierInsightsDialog) this.A00;
                if (((C40691qE) C273418w.A0D(carrierInsightsDialog.A05)).A04(fbUserSession, "carrier_notification") && c1o2 == C1O2.NORMAL) {
                    C0M4 c0m4 = carrierInsightsDialog.A02.A00;
                    Activity activityA0B = ((AbstractC90794Lp) c0m4.get()).A0B();
                    if (activityA0B != null && !((AbstractC90794Lp) c0m4.get()).A0R() && (numA00 = ((JX9) C273418w.A0D(carrierInsightsDialog.A01)).A00(C0RG.A01)) != null) {
                        try {
                            AbstractC93754aD.A0I(carrierInsightsDialog.A04).post(new KXM(activityA0B, carrierInsightsDialog, new K9F(), numA00));
                            break;
                        } catch (Exception e) {
                            C18960nH.A05(CarrierInsightsDialog.class, "Got Exception: %s", e);
                            return;
                        }
                    }
                }
                break;
            case 1:
                if (zeroToken != null && (str3 = zeroToken.A0A) != null) {
                    ZeroCmsUtil zeroCmsUtil = (ZeroCmsUtil) this.A00;
                    if (!str3.equals(zeroCmsUtil.A01)) {
                        zeroCmsUtil.A02(fbUserSession, false);
                        break;
                    }
                }
                break;
            default:
                C24750yX.A0G(fbUserSession, 0);
                ZeroMessengerNuxManager.A03(fbUserSession, (ZeroMessengerNuxManager) this.A00, C0RG.A00);
                break;
        }
    }
}
