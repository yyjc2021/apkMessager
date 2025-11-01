package p000X;

import com.facebook.payments.checkout.configuration.model.CheckoutContentConfiguration;
import com.facebook.payments.checkout.configuration.model.CheckoutPayActionContent;
import com.google.common.collect.ImmutableList;
import redex.C$StoreFenceHelper;

/* loaded from: classes9.dex */
public final class NuM implements OZM {
    public MWE A00;

    @Override // p000X.OZM
    /* renamed from: A00, reason: merged with bridge method [inline-methods] */
    public CheckoutContentConfiguration CgU(AbstractC38141kx abstractC38141kx, String str) {
        MWE mwe = this.A00;
        ImmutableList immutableList = (ImmutableList) AbstractC44813L6s.A0K(mwe.A05).CgU(C0FA.A09(abstractC38141kx, "items"), str);
        ImmutableList immutableList2 = (ImmutableList) AbstractC44813L6s.A0K(mwe.A01).CgU(C0FA.A09(abstractC38141kx, "price_list"), str);
        ImmutableList immutableList3 = (ImmutableList) AbstractC44813L6s.A0K(!str.equals("1.1") ? !str.equals("1.1.1") ? mwe.A0M : mwe.A0G : mwe.A0B).CgU(C0FA.A09(abstractC38141kx, "purchase_info"), str);
        CheckoutPayActionContent checkoutPayActionContent = abstractC38141kx.A0d("pay_action_content") ? (CheckoutPayActionContent) OZM.A00(mwe.A09, abstractC38141kx, "pay_action_content", str) : null;
        CheckoutContentConfiguration checkoutContentConfiguration = new CheckoutContentConfiguration();
        checkoutContentConfiguration.A01 = null;
        checkoutContentConfiguration.A04 = immutableList;
        checkoutContentConfiguration.A03 = immutableList2;
        checkoutContentConfiguration.A05 = immutableList3;
        checkoutContentConfiguration.A02 = checkoutPayActionContent;
        checkoutContentConfiguration.A00 = null;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        return checkoutContentConfiguration;
    }
}
