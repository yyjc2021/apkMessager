package p000X;

import com.facebook.payments.paymentmethods.model.PayPalBillingAgreement;
import com.facebook.payments.paymentmethods.model.PaymentMethod;
import redex.C$StoreFenceHelper;

/* renamed from: X.Nwe */
/* loaded from: classes9.dex */
public final class C49742Nwe implements InterfaceC50518OWm {
    @Override // p000X.InterfaceC50518OWm
    public /* bridge */ /* synthetic */ PaymentMethod B4u(AbstractC38141kx abstractC38141kx) {
        AbstractC44814L6t.A1N(abstractC38141kx, "paypal_ba");
        AbstractC38141kx abstractC38141kxA0u = AbstractC93734aB.A0u(abstractC38141kx, "paypal_ba");
        String strA0J = C0FA.A0J(abstractC38141kxA0u.A0G("id"), null);
        String strA0q = AbstractC93744aC.A0q(abstractC38141kxA0u, "email", null);
        PayPalBillingAgreement.Type typeForValue = PayPalBillingAgreement.Type.forValue(AbstractC93744aC.A0q(abstractC38141kxA0u, "ba_type", null));
        String strA0q2 = AbstractC93744aC.A0q(abstractC38141kxA0u, "credential_id", null);
        boolean zA0L = C0FA.A0L(abstractC38141kxA0u.A0G("is_soft_disabled"), false);
        boolean zA1T = AbstractC93744aC.A1T(abstractC38141kx, "cib_conversion_needed", false);
        String strA0q3 = AbstractC93744aC.A0q(abstractC38141kx, "cib_consent_text", null);
        String strA0q4 = AbstractC93744aC.A0q(abstractC38141kx, "cib_terms_url", null);
        String strA0q5 = AbstractC93744aC.A0q(abstractC38141kx, "connect_with_paypal_url", null);
        PayPalBillingAgreement payPalBillingAgreement = new PayPalBillingAgreement();
        payPalBillingAgreement.f3805id = strA0J;
        payPalBillingAgreement.emailId = strA0q;
        payPalBillingAgreement.baType = typeForValue;
        payPalBillingAgreement.cibConsentText = strA0q3;
        payPalBillingAgreement.cibTermsUrl = strA0q4;
        payPalBillingAgreement.isCibConversionNeeded = zA1T;
        payPalBillingAgreement.A01 = strA0q2;
        payPalBillingAgreement.A03 = null;
        payPalBillingAgreement.A04 = false;
        payPalBillingAgreement.A00 = null;
        payPalBillingAgreement.A05 = zA0L;
        payPalBillingAgreement.A02 = strA0q5;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        return payPalBillingAgreement;
    }

    @Override // p000X.InterfaceC50518OWm
    public ML4 B4v() {
        return ML4.A05;
    }
}
