package p000X;

import com.facebook.payments.paymentmethods.model.NewPayPalOption;
import com.facebook.payments.paymentmethods.model.NewPaymentOption;

/* loaded from: classes9.dex */
public final class NwW implements InterfaceC50516OWk {
    @Override // p000X.InterfaceC50516OWk
    public /* bridge */ /* synthetic */ NewPaymentOption B1n(AbstractC38141kx abstractC38141kx) {
        return new NewPayPalOption();
    }

    @Override // p000X.InterfaceC50516OWk
    public ML8 B1o() {
        return ML8.NEW_PAYPAL;
    }
}
