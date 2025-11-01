package p000X;

import android.app.Activity;
import android.os.Bundle;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.iabeventlogging.model.IABEvent;
import com.facebook.messaging.browser.MessengerBrowserLiteCallbackService;
import com.facebook.privacy.zone.api.ZonedValue;
import com.facebook.privacy.zone.policy.ZonePolicy;

/* loaded from: classes9.dex */
public final class NyD implements InterfaceC162707jE {

    /* renamed from: $t */
    public final int f2954$t;
    public final Object A00;
    public final Object A01;
    public final Object A02;

    public NyD(int i, Object obj, Object obj2, Object obj3) {
        this.f2954$t = i;
        this.A02 = obj3;
        this.A01 = obj2;
        this.A00 = obj;
    }

    @Override // p000X.InterfaceC162707jE
    public /* bridge */ /* synthetic */ Object get() {
        try {
            switch (this.f2954$t) {
                case 0:
                    IABEvent iABEvent = (IABEvent) this.A00;
                    Bundle bundle = (Bundle) this.A01;
                    C24750yX.A0C(bundle);
                    MessengerBrowserLiteCallbackService.BrowserLiteCallbackImpl.A04(bundle, iABEvent, (MessengerBrowserLiteCallbackService.BrowserLiteCallbackImpl) this.A02);
                    return C0Es.A00;
                case 1:
                    return AbstractC130916Dv.A00(new NyD(0, this.A00, this.A01, this.A02), ZonePolicy.A04);
                case 2:
                    ZonedValue zonedValue = (ZonedValue) this.A01;
                    OY9 oy9 = AbstractC130926Dw.A00;
                    if (oy9 == null) {
                        oy9 = C130936Dx.A00;
                    }
                    String str = (String) AbstractC44834L7r.A00(oy9.DHJ(zonedValue));
                    NDY ndy = (NDY) this.A02;
                    ((C34184GBi) C273418w.A0D(ndy.A01)).A01((FbUserSession) this.A00, str, "browser");
                    break;
                default:
                    NDY ndy2 = (NDY) this.A02;
                    FbUserSession fbUserSession = (FbUserSession) this.A01;
                    ((C1SJ) C273418w.A0D(ndy2.A02)).A06((Activity) this.A00, fbUserSession);
                    return C0Es.A00;
            }
        } catch (C79413mX unused) {
        }
        return C0Es.A00;
    }
}
