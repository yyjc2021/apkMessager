package p000X;

import android.os.Parcelable;
import com.facebook.payments.currency.CurrencyAmount;
import com.facebook.payments.paymentmethods.model.AltPayPaymentMethod;
import com.facebook.payments.paymentmethods.model.AltPayPricepoint;
import com.facebook.payments.paymentmethods.model.PaymentMethod;
import com.google.common.collect.ImmutableList;
import redex.C$StoreFenceHelper;

/* renamed from: X.Nwb */
/* loaded from: classes9.dex */
public final class C49741Nwb implements InterfaceC50518OWm {
    @Override // p000X.InterfaceC50518OWm
    public /* bridge */ /* synthetic */ PaymentMethod B4u(AbstractC38141kx abstractC38141kx) {
        AbstractC38141kx abstractC38141kxA0u = AbstractC93734aB.A0u(abstractC38141kx, "pricepoint");
        String strA0J = C0FA.A0J(AbstractC93734aB.A0u(abstractC38141kxA0u, "altpay_id"), null);
        String strA0i = AbstractC44815L6u.A0i(abstractC38141kxA0u, "pricepoint_id");
        String strA0i2 = AbstractC44815L6u.A0i(abstractC38141kxA0u, "title");
        String strA0i3 = AbstractC44815L6u.A0i(abstractC38141kxA0u, "description");
        String strA0q = AbstractC93744aC.A0q(abstractC38141kxA0u, "icon_url", null);
        ImmutableList immutableListA0E = C0FA.A0E(abstractC38141kxA0u, "logo_urls");
        String strA0i4 = AbstractC44815L6u.A0i(abstractC38141kxA0u, "payment_provider");
        AbstractC38141kx abstractC38141kxA0u2 = AbstractC93734aB.A0u(abstractC38141kxA0u, "fee");
        boolean zA0L = C0FA.A0L(AbstractC93734aB.A0u(abstractC38141kxA0u, "should_collect_msisdn"), false);
        ImmutableList immutableListA0E2 = C0FA.A0E(abstractC38141kxA0u, "supported_countries");
        Parcelable.Creator creator = CurrencyAmount.CREATOR;
        CurrencyAmount currencyAmountA0j = AbstractC44812L6r.A0j(AbstractC44815L6u.A0i(abstractC38141kxA0u2, "amount"), AbstractC44815L6u.A0i(abstractC38141kxA0u2, "currency"));
        ImmutableList.m410of();
        ImmutableList.m410of();
        C2N6.A07(strA0J, "altpayId");
        C2N6.A07(strA0i3, "description");
        C2N6.A07(immutableListA0E, "logoUrls");
        C2N6.A07(strA0i4, "paymentProvider");
        C2N6.A07(strA0i, "pricepointId");
        C2N6.A07(immutableListA0E2, "supportedCountries");
        C2N6.A07(strA0i2, "title");
        AltPayPricepoint altPayPricepoint = new AltPayPricepoint();
        C2N6.A07(strA0J, "altpayId");
        altPayPricepoint.A03 = strA0J;
        C2N6.A07(strA0i3, "description");
        altPayPricepoint.A04 = strA0i3;
        altPayPricepoint.A00 = currencyAmountA0j;
        altPayPricepoint.A05 = strA0q;
        C2N6.A07(immutableListA0E, "logoUrls");
        altPayPricepoint.A01 = immutableListA0E;
        C2N6.A07(strA0i4, "paymentProvider");
        altPayPricepoint.A06 = strA0i4;
        C2N6.A07(strA0i, "pricepointId");
        altPayPricepoint.A07 = strA0i;
        altPayPricepoint.A09 = zA0L;
        C2N6.A07(immutableListA0E2, "supportedCountries");
        altPayPricepoint.A02 = immutableListA0E2;
        C2N6.A07(strA0i2, "title");
        altPayPricepoint.A08 = strA0i2;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        AltPayPaymentMethod altPayPaymentMethod = new AltPayPaymentMethod();
        altPayPaymentMethod.A00 = altPayPricepoint;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        return altPayPaymentMethod;
    }

    @Override // p000X.InterfaceC50518OWm
    public ML4 B4v() {
        return ML4.A01;
    }
}
