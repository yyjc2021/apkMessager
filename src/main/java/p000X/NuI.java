package p000X;

import com.facebook.payments.checkout.configuration.model.CheckoutEntity;
import com.facebook.payments.checkout.configuration.model.PaymentParticipant;
import redex.C$StoreFenceHelper;

/* loaded from: classes9.dex */
public final class NuI implements OZM {
    public MWE A00;

    @Override // p000X.OZM
    public /* bridge */ /* synthetic */ Object CgU(AbstractC38141kx abstractC38141kx, String str) {
        PaymentParticipant paymentParticipant = (PaymentParticipant) AbstractC44813L6s.A0K(this.A00.A0O).CgU(abstractC38141kx.A0G(AbstractC93724aA.A00(195)), str);
        String strA0r = AbstractC93754aD.A0r(abstractC38141kx, "description");
        CheckoutEntity checkoutEntity = new CheckoutEntity();
        checkoutEntity.A00 = paymentParticipant;
        checkoutEntity.A01 = strA0r;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        return checkoutEntity;
    }
}
