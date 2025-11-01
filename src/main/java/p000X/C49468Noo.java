package p000X;

import com.facebook.common.stringformat.StringFormatUtil;
import com.facebook.payments.p2p.model.Address;
import com.facebook.payments.p2p.model.P2pCreditCard;
import com.facebook.payments.p2p.model.PaymentCard;
import com.facebook.payments.p2p.service.model.transactions.FetchTransactionPaymentCardParams;
import com.facebook.payments.paymentmethods.model.FbPaymentCardType;
import java.util.ArrayList;
import org.apache.http.message.BasicNameValuePair;

/* renamed from: X.Noo */
/* loaded from: classes9.dex */
public final class C49468Noo implements InterfaceC93664a3 {
    public static final String __redex_internal_original_name = "FetchTransactionPaymentCardMethod";

    @Override // p000X.InterfaceC93664a3
    public /* bridge */ /* synthetic */ C864740u BAG(Object obj) {
        String strLocaleSafe = StringFormatUtil.formatStrLocaleSafe("node(%s) { payment_method { credential_id, number, first_name, last_name, expire_month, expire_year, association, address { postal_code } } }", ((FetchTransactionPaymentCardParams) obj).A00);
        ArrayList arrayListA0t = AnonymousClass001.A0t();
        C864640t c864640tA0M = ECK.A0M(new BasicNameValuePair("q", strLocaleSafe), arrayListA0t);
        AbstractC44810L6p.A1F(c864640tA0M, "fetchTransactionPaymentCard");
        c864640tA0M.A0F = "graphql";
        return AbstractC44812L6r.A0V(c864640tA0M, arrayListA0t);
    }

    @Override // p000X.InterfaceC93664a3
    public /* bridge */ /* synthetic */ Object BAm(C867842a c867842a, Object obj) {
        AbstractC78133k5 abstractC78133k5A0e = AbstractC44814L6t.A0e(c867842a);
        do {
            abstractC78133k5A0e.A22();
            if (!abstractC78133k5A0e.A1U()) {
                return null;
            }
        } while (abstractC78133k5A0e.A1q() != AbstractC93724aA.A00(437));
        abstractC78133k5A0e.A22();
        P2pCreditCard p2pCreditCard = (P2pCreditCard) abstractC78133k5A0e.A1G(P2pCreditCard.class);
        if (p2pCreditCard == null) {
            return null;
        }
        Address address = p2pCreditCard.mAddress;
        String str = FbPaymentCardType.forValue(p2pCreditCard.mAssociation).mPaymentCardType.humanReadableName;
        String str2 = p2pCreditCard.mCredentialId;
        int i = p2pCreditCard.mExpirationMonth;
        return new PaymentCard(address, null, null, str, null, str2, p2pCreditCard.mLastFourDigits, i, i, false, false, false);
    }
}
