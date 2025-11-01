package p000X;

import com.facebook.payments.p2p.awareness.PaymentAwarenessActivity;

/* renamed from: X.Nvb */
/* loaded from: classes9.dex */
public final class C49717Nvb implements InterfaceC44457Kwz {
    public final /* synthetic */ PaymentAwarenessActivity A00;

    public C49717Nvb(PaymentAwarenessActivity paymentAwarenessActivity) {
        this.A00 = paymentAwarenessActivity;
    }

    @Override // p000X.InterfaceC44457Kwz
    public void CDg() {
        PaymentAwarenessActivity paymentAwarenessActivity = this.A00;
        AbstractC44815L6u.A1D(paymentAwarenessActivity, MFP.MAIN);
        if (paymentAwarenessActivity.A00 != null) {
            AbstractC44812L6r.A0o(paymentAwarenessActivity.A0A).A0B(paymentAwarenessActivity, paymentAwarenessActivity.A00);
        }
    }

    @Override // p000X.InterfaceC44457Kwz
    public void CSR() {
        AbstractC44815L6u.A1D(this.A00, MFP.SECONDARY);
    }
}
