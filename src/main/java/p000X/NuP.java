package p000X;

import com.facebook.payments.checkout.configuration.model.CheckoutItem;
import redex.C$StoreFenceHelper;

/* loaded from: classes9.dex */
public final class NuP implements OZM {
    @Override // p000X.OZM
    public /* bridge */ /* synthetic */ Object CgU(AbstractC38141kx abstractC38141kx, String str) {
        AbstractC44814L6t.A1N(abstractC38141kx, "title");
        String strA0J = C0FA.A0J(abstractC38141kx.A0G("title"), null);
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        String strA0q = AbstractC93744aC.A0q(abstractC38141kx, "subtitle", null);
        String strA0q2 = AbstractC93744aC.A0q(abstractC38141kx, "subsubtitle", null);
        String strA0q3 = AbstractC93744aC.A0q(abstractC38141kx, "merchant_name", null);
        String strA0q4 = AbstractC93744aC.A0q(abstractC38141kx, "item_image_url", null);
        CheckoutItem checkoutItem = new CheckoutItem();
        checkoutItem.A04 = strA0J;
        checkoutItem.A03 = strA0q;
        checkoutItem.A02 = strA0q2;
        checkoutItem.A01 = strA0q3;
        checkoutItem.A00 = strA0q4;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        return checkoutItem;
    }
}
