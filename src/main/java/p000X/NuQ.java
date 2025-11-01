package p000X;

import com.facebook.payments.checkout.configuration.model.CheckoutPayActionContent;
import redex.C$StoreFenceHelper;

/* loaded from: classes9.dex */
public final class NuQ implements OZM {
    @Override // p000X.OZM
    public /* bridge */ /* synthetic */ Object CgU(AbstractC38141kx abstractC38141kx, String str) {
        AbstractC44814L6t.A1N(abstractC38141kx, "terms_and_policies_url");
        String strA0J = C0FA.A0J(abstractC38141kx.A0G(ECE.A00(9)), null);
        String strA0q = AbstractC93744aC.A0q(abstractC38141kx, "custom_terms_and_policies_text", null);
        String strA0q2 = AbstractC93744aC.A0q(abstractC38141kx, "merchant_name", null);
        String strA0q3 = AbstractC93744aC.A0q(abstractC38141kx, "processor_name", null);
        String strA0q4 = AbstractC93744aC.A0q(abstractC38141kx, "terms_and_policies_url", null);
        CheckoutPayActionContent checkoutPayActionContent = new CheckoutPayActionContent();
        checkoutPayActionContent.A00 = strA0J;
        checkoutPayActionContent.A01 = strA0q;
        checkoutPayActionContent.A02 = strA0q2;
        checkoutPayActionContent.A03 = strA0q3;
        checkoutPayActionContent.A04 = strA0q4;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        return checkoutPayActionContent;
    }
}
