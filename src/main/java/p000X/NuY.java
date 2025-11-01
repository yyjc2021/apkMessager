package p000X;

import com.facebook.payments.checkout.configuration.model.PriceAmountInputCheckoutPurchaseInfoExtension;
import com.facebook.payments.currency.CurrencyAmount;
import com.facebook.payments.form.model.AmountFormData;
import com.facebook.payments.form.model.FormFieldAttributes;
import com.facebook.payments.model.FormFieldProperty;
import com.google.common.base.Preconditions;
import java.math.BigDecimal;
import redex.C$StoreFenceHelper;

/* loaded from: classes9.dex */
public final class NuY implements OZM {
    @Override // p000X.OZM
    public /* bridge */ /* synthetic */ Object CgU(AbstractC38141kx abstractC38141kx, String str) {
        Preconditions.checkArgument(C18O.A1W(MLD.A00(C0FA.A0J(abstractC38141kx.A0G("identifier"), null)), MLD.A0D));
        String strA0q = AbstractC93744aC.A0q(abstractC38141kx, "default_currency", null);
        BigDecimal bigDecimal = new BigDecimal(AbstractC93744aC.A0q(abstractC38141kx.A0G("min_amount"), "amount", null));
        BigDecimal bigDecimal2 = new BigDecimal(AbstractC93744aC.A0q(abstractC38141kx.A0G("max_amount"), "amount", null));
        String strA0q2 = AbstractC93744aC.A0q(abstractC38141kx, "placeholder_text", null);
        FormFieldAttributes formFieldAttributes = new FormFieldAttributes(ML6.PRICE, ML7.PRICE, FormFieldProperty.REQUIRED, null, strA0q2, null, null, null, 0);
        C2N6.A07(strA0q, "currency");
        CurrencyAmount currencyAmount = new CurrencyAmount(strA0q, bigDecimal);
        CurrencyAmount currencyAmount2 = new CurrencyAmount(strA0q, bigDecimal2);
        AmountFormData amountFormData = new AmountFormData();
        C2N6.A07(strA0q, "currency");
        amountFormData.A03 = strA0q;
        amountFormData.A02 = formFieldAttributes;
        amountFormData.A04 = null;
        amountFormData.A07 = false;
        amountFormData.A00 = currencyAmount2;
        amountFormData.A01 = currencyAmount;
        amountFormData.A05 = null;
        amountFormData.A08 = false;
        amountFormData.A09 = false;
        amountFormData.A06 = null;
        Preconditions.checkArgument(strA0q.equals(currencyAmount.A00));
        Preconditions.checkArgument(strA0q.equals(currencyAmount2.A00));
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        PriceAmountInputCheckoutPurchaseInfoExtension priceAmountInputCheckoutPurchaseInfoExtension = new PriceAmountInputCheckoutPurchaseInfoExtension();
        priceAmountInputCheckoutPurchaseInfoExtension.A00 = amountFormData;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        return priceAmountInputCheckoutPurchaseInfoExtension;
    }
}
