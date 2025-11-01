package p000X;

import android.content.Intent;
import android.os.Bundle;
import com.facebook.auth.component.AccountSwitchingAuthenticationResult;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.common.callercontext.CallerContext;
import com.facebook.fbservice.service.ServiceException;

/* renamed from: X.EYz */
/* loaded from: classes7.dex */
public final class C30640EYz extends AbstractC45222La6 {

    /* renamed from: $t */
    public final int f1721$t;
    public final Object A00;
    public final Object A01;

    public C30640EYz(Object obj, Object obj2, int i) {
        this.f1721$t = i;
        this.A01 = obj2;
        this.A00 = obj;
    }

    @Override // p000X.C45I
    public /* bridge */ /* synthetic */ void A02(Object obj) {
        switch (this.f1721$t) {
            case 0:
                AccountSwitchingAuthenticationResult accountSwitchingAuthenticationResult = (AccountSwitchingAuthenticationResult) ECH.A0B(obj).A09();
                Intent intentA08 = AnonymousClass001.A08("com.facebook.messaging.accountswitch.SWITH_OPERATION_COMPLETE");
                Bundle bundleA0G = C18N.A0G();
                bundleA0G.putParcelable("account_switch_result", accountSwitchingAuthenticationResult);
                bundleA0G.putString("operation_type", AbstractC44809L6o.A00(27));
                intentA08.putExtras(bundleA0G);
                F4O f4o = (F4O) this.A01;
                CallerContext callerContext = F4O.A14;
                f4o.A0I = true;
                C34425GQr c34425GQr = f4o.A0B;
                if (c34425GQr != null) {
                    FbUserSession fbUserSession = f4o.A03;
                    if (fbUserSession == null) {
                        throw AnonymousClass001.A0O();
                    }
                    c34425GQr.A04(f4o.getActivity(), intentA08, fbUserSession);
                }
                DialogC37896Hzm dialogC37896Hzm = f4o.A05;
                if (dialogC37896Hzm != null) {
                    dialogC37896Hzm.dismiss();
                    return;
                }
                return;
            case 1:
                AbstractC22352AkD.A1R(this.A01);
                return;
            case 2:
                ((C4LW) this.A01).onSuccess(obj);
                return;
            default:
                return;
        }
    }

    @Override // p000X.AbstractC30612EWe
    public void A05(ServiceException serviceException) {
        switch (this.f1721$t) {
            case 0:
                C24750yX.A0G(serviceException, 0);
                F4O f4o = (F4O) this.A01;
                CallerContext callerContext = F4O.A14;
                DialogC37896Hzm dialogC37896Hzm = f4o.A05;
                if (dialogC37896Hzm != null) {
                    dialogC37896Hzm.dismiss();
                }
                AbstractC165617oR.A1T(ECH.A0e(f4o.A0p), 2132023187);
                ((C2OL) C273418w.A0D(f4o.A0U)).A01(serviceException.getMessage());
                break;
            case 1:
                AbstractC22352AkD.A1R(this.A00);
                break;
            case 2:
                ((C4LW) this.A01).onFailure(serviceException);
                break;
            default:
                C18N.A0I(((GKU) this.A00).A04).softReport("MessageTextLinkHandler", "Could not save message", serviceException);
                ECH.A1T((C133746Pz) this.A01, 2132022332);
                break;
        }
    }
}
