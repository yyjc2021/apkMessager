package p000X;

import android.content.Intent;
import android.os.Bundle;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.payments.auth.pin.model.PaymentPin;
import redex.C$StoreFenceHelper;

/* renamed from: X.Lxi */
/* loaded from: classes9.dex */
public final class C46352Lxi extends AbstractC35721Gzp {
    public FbUserSession A00;
    public C48271MyO A01;
    public N1Z A02;

    @Override // p000X.AbstractC35721Gzp
    public Bundle A00(C34199GCc c34199GCc) {
        PaymentPin paymentPin;
        Long l = ((C59214TkI) C56615SLq.A00((C56615SLq) c34199GCc.A02, 6)).pinFbId;
        if (l == null) {
            paymentPin = PaymentPin.A00;
        } else {
            paymentPin = new PaymentPin();
            paymentPin.mPinId = l;
            paymentPin.mFBPayPinStatus = "ACTIVE";
            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        }
        this.A01.A00(C18O.A0C().A02(), paymentPin);
        N1Z n1z = this.A02;
        Intent intentA03 = AbstractC76803hP.A03();
        intentA03.setAction("com.facebook.payments.auth.ACTION_PIN_UPDATED");
        n1z.A00.Cur(intentA03);
        Bundle bundleA0G = C18N.A0G();
        bundleA0G.putParcelable("newPaymentsResult", null);
        return bundleA0G;
    }

    @Override // p000X.InterfaceC36357HPi
    public void BQA(Bundle bundle, C34199GCc c34199GCc) {
    }
}
