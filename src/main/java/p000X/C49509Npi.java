package p000X;

import com.facebook.common.stringformat.StringFormatUtil;
import com.facebook.endtoend.EndToEnd;
import com.facebook.payments.p2p.model.P2pCreditCard;
import com.facebook.payments.p2p.model.P2pCreditCardWrapper;
import com.facebook.payments.p2p.model.PaymentCard;
import com.facebook.payments.p2p.service.model.cards.FetchPaymentCardsResult;
import com.facebook.payments.paymentmethods.model.FbPaymentCardType;
import com.google.common.collect.ImmutableCollection;
import com.google.common.collect.ImmutableList;
import java.util.ArrayList;
import java.util.Collection;
import org.apache.http.message.BasicNameValuePair;
import redex.C$StoreFenceHelper;

/* renamed from: X.Npi, reason: case insensitive filesystem */
/* loaded from: classes9.dex */
public final class C49509Npi implements InterfaceC93664a3 {
    public static final String A00 = StringFormatUtil.formatStrLocaleSafe("id, mobile_csc_verified, zip_verified, web_csc_verified, method_category, commerce_payment_eligible, personal_transfer_eligible, is_default_receiving, %s", "credit_card { credential_id, number, first_name, last_name, expire_month, expire_year, association, address { postal_code }}");
    public static final String __redex_internal_original_name = "FetchPaymentCardsMethod";

    @Override // p000X.InterfaceC93664a3
    public /* bridge */ /* synthetic */ C864740u BAG(Object obj) {
        ArrayList arrayListA0t = AnonymousClass001.A0t();
        arrayListA0t.add(new BasicNameValuePair("q", StringFormatUtil.formatStrLocaleSafe("viewer() { peer_to_peer_payments { peer_to_peer_payment_methods { %s } } }", A00)));
        if (EndToEnd.isRunningEndToEndTest()) {
            arrayListA0t.add(new BasicNameValuePair("payment_dev_cycle", "test"));
        }
        C864640t c864640tA0G = AbstractC44810L6p.A0G();
        AbstractC44810L6p.A1F(c864640tA0G, "fetchPaymentCards");
        c864640tA0G.A0F = "graphql";
        return AbstractC44812L6r.A0V(c864640tA0G, arrayListA0t);
    }

    @Override // p000X.InterfaceC93664a3
    public /* bridge */ /* synthetic */ Object BAm(C867842a c867842a, Object obj) {
        MHE mhe;
        AbstractC78133k5 abstractC78133k5A00 = c867842a.A00();
        while (abstractC78133k5A00.A19() != EnumC39391nP.A05) {
            abstractC78133k5A00.A22();
        }
        ImmutableCollection immutableCollection = (ImmutableCollection) abstractC78133k5A00.A1F(new M3D(this));
        ImmutableList.Builder builderA0x = AbstractC93734aB.A0x();
        C4GG it = immutableCollection.iterator();
        PaymentCard paymentCard = null;
        while (it.hasNext()) {
            P2pCreditCardWrapper p2pCreditCardWrapper = (P2pCreditCardWrapper) it.next();
            P2pCreditCard p2pCreditCard = p2pCreditCardWrapper.mP2pCreditCard;
            if (p2pCreditCard != null) {
                PaymentCard paymentCard2 = new PaymentCard();
                paymentCard2.A07 = p2pCreditCard.mCredentialId;
                paymentCard2.A08 = p2pCreditCard.mLastFourDigits;
                paymentCard2.A00 = p2pCreditCard.mExpirationMonth;
                paymentCard2.A01 = p2pCreditCard.mExpirationYear;
                paymentCard2.A02 = p2pCreditCard.mAddress;
                paymentCard2.A05 = FbPaymentCardType.forValue(p2pCreditCard.mAssociation).mPaymentCardType.humanReadableName;
                paymentCard2.A06 = "NONE";
                paymentCard2.A0C = p2pCreditCardWrapper.mIsZipVerified;
                String str = p2pCreditCardWrapper.mMethodCategory;
                MHE[] mheArrValues = MHE.values();
                int length = mheArrValues.length;
                int i = 0;
                while (true) {
                    if (i >= length) {
                        mhe = MHE.A03;
                        break;
                    }
                    mhe = mheArrValues[i];
                    if (mhe.name().equalsIgnoreCase(str)) {
                        break;
                    }
                    i++;
                }
                paymentCard2.A03 = mhe;
                paymentCard2.A09 = p2pCreditCardWrapper.mCommercePaymentEligible;
                paymentCard2.A0D = p2pCreditCardWrapper.mPersonalTransferEligible;
                paymentCard2.A0A = p2pCreditCardWrapper.mIsDefaultReceiving;
                paymentCard2.A04 = ImmutableList.m410of();
                paymentCard2.A0B = false;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                builderA0x.add((Object) paymentCard2);
                if (paymentCard2.A0A) {
                    paymentCard = paymentCard2;
                }
            }
        }
        ImmutableList immutableListBuild = builderA0x.build();
        FetchPaymentCardsResult fetchPaymentCardsResult = new FetchPaymentCardsResult();
        fetchPaymentCardsResult.A00 = paymentCard;
        fetchPaymentCardsResult.A01 = ImmutableList.copyOf((Collection) immutableListBuild);
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        return fetchPaymentCardsResult;
    }
}
