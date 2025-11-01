package p000X;

import com.facebook.payments.checkout.configuration.model.CheckoutOption;
import com.google.common.collect.ImmutableList;
import redex.C$StoreFenceHelper;

/* loaded from: classes9.dex */
public final class NuC implements OZM {
    public MWE A00;

    @Override // p000X.OZM
    public /* bridge */ /* synthetic */ Object CgU(AbstractC38141kx abstractC38141kx, String str) {
        AbstractC44814L6t.A1N(abstractC38141kx, "option_id");
        AbstractC44814L6t.A1N(abstractC38141kx, "option_title");
        ImmutableList immutableList = abstractC38141kx.A0d("option_price_list") ? (ImmutableList) OZM.A00(this.A00.A01, abstractC38141kx, "option_price_list", str) : null;
        String strA0J = C0FA.A0J(abstractC38141kx.A0G("option_id"), null);
        String strA0q = AbstractC93744aC.A0q(abstractC38141kx, "option_title", null);
        CheckoutOption checkoutOption = new CheckoutOption();
        checkoutOption.A01 = strA0J;
        checkoutOption.A02 = strA0q;
        checkoutOption.A03 = false;
        checkoutOption.A00 = immutableList;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        return checkoutOption;
    }
}
