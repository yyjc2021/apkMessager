package p000X;

import android.os.Bundle;
import com.facebook.fury.context.ReqContext;
import com.facebook.messaging.business.common.calltoaction.CallToActionContextParams;
import com.facebook.messaging.business.common.calltoaction.model.CallToAction;

/* renamed from: X.6bK */
/* loaded from: classes4.dex */
public final class C136926bK {
    public final /* synthetic */ C136916bJ A00;

    public C136926bK(C136916bJ c136916bJ) {
        this.A00 = c136916bJ;
    }

    public void A00(CallToAction callToAction) {
        ReqContext reqContextA04 = C03H.A04("ComponentPlatformMenuController", 0);
        try {
            C136916bJ c136916bJ = this.A00;
            C1BN.A0G(AbstractC272018e.A09(c136916bJ.A03, 65552));
            if (c136916bJ.A05 != null) {
                Bundle bundleA0G = C18N.A0G();
                bundleA0G.putString("cta_text", callToAction.A0I);
                GJL gjl = new GJL();
                gjl.A01 = c136916bJ.A01;
                gjl.A06 = c136916bJ.A07;
                gjl.A03 = EnumC32459FLb.A0P;
                gjl.A00 = bundleA0G;
                CallToActionContextParams callToActionContextParams = new CallToActionContextParams(gjl);
                C7n9 c7n9 = c136916bJ.A05.A00.A0G;
                if (c7n9 != null) {
                    c7n9.BsO(callToActionContextParams, callToAction);
                }
                ((GLN) c136916bJ.A0D.get()).A02(callToActionContextParams, callToAction);
                if (callToAction.A07 == C3jX.A0N) {
                    C136916bJ.A02(c136916bJ, C0RG.A00);
                }
            }
            if (reqContextA04 != null) {
                reqContextA04.close();
            }
        } catch (Throwable th) {
            if (reqContextA04 != null) {
                try {
                    reqContextA04.close();
                    throw th;
                } catch (Throwable th2) {
                    Throwable.class.getDeclaredMethod("addSuppressed", Throwable.class).invoke(th, th2);
                    throw th;
                }
            }
            throw th;
        }
    }
}
