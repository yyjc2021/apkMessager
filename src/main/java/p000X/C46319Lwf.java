package p000X;

import com.facebook.auth.usersession.FbUserSession;
import com.facebook.fbservice.service.ServiceException;
import com.facebook.payments.auth.pin.model.PaymentPin;

/* renamed from: X.Lwf */
/* loaded from: classes9.dex */
public final class C46319Lwf extends AbstractC45223La7 {
    public final /* synthetic */ LTX A00;

    public C46319Lwf(LTX ltx) {
        this.A00 = ltx;
    }

    @Override // p000X.C45I
    public /* bridge */ /* synthetic */ void A02(Object obj) {
        LTX ltx = this.A00;
        ltx.A03.setVisibility(8);
        LTX.A02((PaymentPin) obj, ltx);
    }

    @Override // p000X.AbstractC30612EWe
    public void A05(ServiceException serviceException) {
        LTX ltx = this.A00;
        ltx.A03.setVisibility(8);
        FbUserSession fbUserSession = ltx.A04;
        AnonymousClass066.A00(fbUserSession);
        AbstractC48732NOf.A00(ltx.A01, fbUserSession, serviceException, new C46344Lxa(this, 0));
    }
}
