package p000X;

import com.facebook.payments.checkout.configuration.model.PaymentMethodCheckoutPurchaseInfoExtension;
import com.google.common.base.Preconditions;
import redex.C$StoreFenceHelper;

/* loaded from: classes9.dex */
public final class NuT implements OZM {
    @Override // p000X.OZM
    public /* bridge */ /* synthetic */ Object CgU(AbstractC38141kx abstractC38141kx, String str) {
        Preconditions.checkArgument(C18O.A1W(MLD.A00(AbstractC93754aD.A0r(abstractC38141kx, "identifier")), MLD.A0B));
        boolean zA1X = AbstractC44812L6r.A1X(abstractC38141kx, "allow_change_billing_country");
        PaymentMethodCheckoutPurchaseInfoExtension paymentMethodCheckoutPurchaseInfoExtension = new PaymentMethodCheckoutPurchaseInfoExtension();
        paymentMethodCheckoutPurchaseInfoExtension.A00 = zA1X;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        return paymentMethodCheckoutPurchaseInfoExtension;
    }
}
