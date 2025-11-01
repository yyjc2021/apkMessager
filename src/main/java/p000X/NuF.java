package p000X;

import com.facebook.payments.checkout.configuration.model.CheckoutCustomOption;
import com.google.common.collect.ImmutableList;
import redex.C$StoreFenceHelper;

/* loaded from: classes9.dex */
public final class NuF implements OZM {
    public MWE A00;

    @Override // p000X.OZM
    public /* bridge */ /* synthetic */ Object CgU(AbstractC38141kx abstractC38141kx, String str) {
        AbstractC44814L6t.A1N(abstractC38141kx, "title");
        AbstractC44814L6t.A1N(abstractC38141kx, "actionable_title");
        AbstractC44814L6t.A1N(abstractC38141kx, "form_definition");
        AbstractC44814L6t.A1N(abstractC38141kx, "disclaimer");
        String strA0J = C0FA.A0J(abstractC38141kx.A0G("title"), null);
        String strA0q = AbstractC93744aC.A0q(abstractC38141kx, "actionable_title", null);
        ImmutableList immutableList = (ImmutableList) OZM.A00(this.A00.A0I, abstractC38141kx, "form_definition", str);
        String strA0q2 = AbstractC93744aC.A0q(abstractC38141kx, "disclaimer", null);
        CheckoutCustomOption checkoutCustomOption = new CheckoutCustomOption();
        checkoutCustomOption.A03 = strA0J;
        checkoutCustomOption.A01 = strA0q;
        checkoutCustomOption.A00 = immutableList;
        checkoutCustomOption.A02 = strA0q2;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        return checkoutCustomOption;
    }
}
