package p000X;

import com.facebook.payments.checkout.configuration.model.CheckoutConfigPrice;
import com.facebook.payments.currency.CurrencyAmount;
import com.google.common.collect.ImmutableList;
import redex.C$StoreFenceHelper;

/* loaded from: classes9.dex */
public final class Nu8 implements OZM {
    public MWE A00;

    @Override // p000X.OZM
    public /* bridge */ /* synthetic */ Object CgU(AbstractC38141kx abstractC38141kx, String str) {
        AbstractC44814L6t.A1N(abstractC38141kx, "label");
        String strA0J = C0FA.A0J(abstractC38141kx.A0G("label"), null);
        ImmutableList immutableList = abstractC38141kx.A0d("price_list") ? (ImmutableList) OZM.A00(this.A00.A01, abstractC38141kx, "price_list", str) : null;
        String strA00 = AbstractC93724aA.A00(13);
        CurrencyAmount currencyAmount = abstractC38141kx.A0d(strA00) ? (CurrencyAmount) OZM.A00(this.A00.A03, abstractC38141kx, strA00, str) : null;
        String strA0q = AbstractC93744aC.A0q(abstractC38141kx, "user_facing_reason", null);
        if (immutableList != null) {
            CheckoutConfigPrice checkoutConfigPrice = new CheckoutConfigPrice();
            checkoutConfigPrice.A03 = strA0J;
            checkoutConfigPrice.A02 = immutableList;
            checkoutConfigPrice.A01 = null;
            checkoutConfigPrice.A04 = null;
            checkoutConfigPrice.A00 = null;
            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
            return checkoutConfigPrice;
        }
        if (currencyAmount != null) {
            CheckoutConfigPrice checkoutConfigPrice2 = new CheckoutConfigPrice();
            checkoutConfigPrice2.A03 = strA0J;
            checkoutConfigPrice2.A02 = null;
            checkoutConfigPrice2.A01 = currencyAmount;
            checkoutConfigPrice2.A04 = null;
            checkoutConfigPrice2.A00 = null;
            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
            return checkoutConfigPrice2;
        }
        if (strA0q == null) {
            throw C18O.A0W("Invalid price price provided: ", strA0J);
        }
        CheckoutConfigPrice checkoutConfigPrice3 = new CheckoutConfigPrice();
        checkoutConfigPrice3.A03 = strA0J;
        checkoutConfigPrice3.A02 = null;
        checkoutConfigPrice3.A01 = null;
        checkoutConfigPrice3.A04 = strA0q;
        checkoutConfigPrice3.A00 = null;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        return checkoutConfigPrice3;
    }
}
