package p000X;

import com.facebook.common.locale.Country;
import com.facebook.payments.paymentmethods.model.BillingAddress;
import com.facebook.payments.paymentmethods.model.CreditCard;
import com.facebook.payments.paymentmethods.model.FbPaymentCardType;
import com.facebook.payments.paymentmethods.model.PaymentMethod;
import com.facebook.payments.paymentmethods.model.VerifyField;
import com.facebookpay.offsite.models.message.ServerW3CShippingAddressConstants;
import com.google.common.collect.ImmutableList;
import java.util.Iterator;
import redex.C$StoreFenceHelper;

/* loaded from: classes9.dex */
public final class Nwd implements InterfaceC50518OWm {
    @Override // p000X.InterfaceC50518OWm
    public /* bridge */ /* synthetic */ PaymentMethod B4u(AbstractC38141kx abstractC38141kx) {
        BillingAddress billingAddress;
        AbstractC44814L6t.A1N(abstractC38141kx, "cc");
        AbstractC38141kx abstractC38141kxA0u = AbstractC93734aB.A0u(abstractC38141kx, "cc");
        boolean zA0L = C0FA.A0L(abstractC38141kxA0u.A0G("is_soft_disabled"), false);
        String strA0J = C0FA.A0J(abstractC38141kxA0u.A0G("id"), null);
        String strA0q = AbstractC93744aC.A0q(abstractC38141kxA0u, "expiry_month", null);
        String strA0q2 = AbstractC93744aC.A0q(abstractC38141kxA0u, "expiry_year", null);
        String strA0q3 = AbstractC93744aC.A0q(abstractC38141kxA0u, "last4", null);
        FbPaymentCardType fbPaymentCardTypeForValue = FbPaymentCardType.forValue(AbstractC93744aC.A0q(abstractC38141kxA0u, "card_type", null));
        ImmutableList.Builder builderA0x = AbstractC93734aB.A0x();
        boolean z = false;
        if (abstractC38141kx.A0d("verify_fields")) {
            Iterator it = C0FA.A09(abstractC38141kx, "verify_fields").iterator();
            loop0: while (true) {
                while (it.hasNext()) {
                    VerifyField verifyFieldForValue = VerifyField.forValue(C0FA.A0J(AbstractC44810L6p.A0V(it), null));
                    builderA0x.add((Object) verifyFieldForValue);
                    z = z || verifyFieldForValue == VerifyField.CSC;
                }
            }
        }
        if (zA0L && !z) {
            builderA0x.add((Object) VerifyField.CSC);
        }
        ImmutableList<VerifyField> immutableListBuild = builderA0x.build();
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        String strA0q4 = AbstractC93744aC.A0q(abstractC38141kxA0u, "credential_id", null);
        String strA0q5 = AbstractC93744aC.A0q(abstractC38141kxA0u, "card_association_image_url", null);
        if (abstractC38141kxA0u.A0d("billing_address")) {
            AbstractC38141kx abstractC38141kxA0G = abstractC38141kxA0u.A0G("billing_address");
            String strA0q6 = AbstractC93744aC.A0q(abstractC38141kxA0G, ServerW3CShippingAddressConstants.POSTAL_CODE, null);
            String strA0q7 = AbstractC93744aC.A0q(abstractC38141kxA0G, "country_code", null);
            Country countryA00 = strA0q7 != null ? Country.A00(null, strA0q7) : null;
            billingAddress = new BillingAddress();
            billingAddress.mZip = strA0q6;
            billingAddress.A00 = countryA00;
            billingAddress.A01 = null;
            billingAddress.A04 = null;
            billingAddress.A05 = null;
            billingAddress.A02 = null;
            billingAddress.A03 = null;
            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        } else {
            billingAddress = null;
        }
        boolean zA1T = AbstractC93744aC.A1T(abstractC38141kxA0u, "is_money_transfer_enabled", true);
        CreditCard creditCard = new CreditCard();
        creditCard.mId = strA0J;
        creditCard.mExpiryMonth = strA0q;
        creditCard.mExpiryYear = strA0q2;
        creditCard.mLastFour = strA0q3;
        creditCard.mCardholderName = null;
        creditCard.mFbPaymentCardType = fbPaymentCardTypeForValue;
        creditCard.mCardAssociationImageURL = strA0q5;
        creditCard.mAddress = billingAddress;
        creditCard.mIsSavedWithAuth = true;
        creditCard.mVerifyFields = immutableListBuild;
        creditCard.A01 = strA0q4;
        creditCard.A00 = null;
        creditCard.A05 = zA0L;
        creditCard.A03 = false;
        creditCard.A04 = zA1T;
        creditCard.A02 = false;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        return creditCard;
    }

    @Override // p000X.InterfaceC50518OWm
    public ML4 B4v() {
        return ML4.A03;
    }
}
