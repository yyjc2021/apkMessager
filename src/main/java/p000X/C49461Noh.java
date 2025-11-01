package p000X;

import android.net.Uri;
import com.facebook.payments.p2p.service.model.cards.AddPaymentCardParams;
import com.facebook.payments.p2p.service.model.cards.AddPaymentCardResult;
import com.facebookpay.offsite.models.message.ServerW3CShippingAddressConstants;
import com.google.common.base.Preconditions;
import java.util.ArrayList;
import org.apache.http.message.BasicNameValuePair;

/* renamed from: X.Noh */
/* loaded from: classes9.dex */
public final class C49461Noh implements InterfaceC93664a3 {
    public static final String __redex_internal_original_name = "AddPaymentCardMethod";

    @Override // p000X.InterfaceC93664a3
    public /* bridge */ /* synthetic */ C864740u BAG(Object obj) {
        AddPaymentCardParams addPaymentCardParams = (AddPaymentCardParams) obj;
        String str = addPaymentCardParams.A07;
        Preconditions.checkNotNull(str, "null ptt when attempting to add a card");
        String str2 = addPaymentCardParams.A05;
        Preconditions.checkNotNull(str2, "null creditCardNumber_first6 when attempting to add a card");
        String str3 = addPaymentCardParams.A06;
        Preconditions.checkNotNull(str3, "null creditCardNumber_last4 when attempting to add a card");
        ArrayList arrayListA0t = AnonymousClass001.A0t();
        arrayListA0t.add(new BasicNameValuePair("creditCardNumber", addPaymentCardParams.A04));
        arrayListA0t.add(new BasicNameValuePair("month", String.valueOf(addPaymentCardParams.A00)));
        arrayListA0t.add(new BasicNameValuePair("year", String.valueOf(addPaymentCardParams.A01)));
        arrayListA0t.add(new BasicNameValuePair("csc", addPaymentCardParams.A0A));
        arrayListA0t.add(new BasicNameValuePair(ServerW3CShippingAddressConstants.POSTAL_CODE, addPaymentCardParams.A03));
        arrayListA0t.add(new BasicNameValuePair("country", addPaymentCardParams.A02));
        arrayListA0t.add(new BasicNameValuePair("product_type", addPaymentCardParams.A09));
        arrayListA0t.add(new BasicNameValuePair("platform_trust_token", str));
        arrayListA0t.add(new BasicNameValuePair("creditCardNumber_token", "$e2ee"));
        arrayListA0t.add(new BasicNameValuePair("csc_token", "$e2ee"));
        arrayListA0t.add(new BasicNameValuePair("creditCardNumber_first6", str2));
        arrayListA0t.add(new BasicNameValuePair("creditCardNumber_last4", str3));
        String str4 = addPaymentCardParams.A08;
        if (!AbstractC29281Ij.A0A(str4)) {
            arrayListA0t.add(new BasicNameValuePair("product_id", str4));
        }
        Uri.Builder builderA03 = AbstractC44811L6q.A03(AbstractC10760Rg.A0Z("/", addPaymentCardParams.A0B));
        builderA03.appendEncodedPath("p2p_credit_cards");
        C864640t c864640tA0G = AbstractC44810L6p.A0G();
        c864640tA0G.A0F = builderA03.toString();
        ECF.A1P(c864640tA0G, "p2p_credit_cards");
        return AbstractC44812L6r.A0V(c864640tA0G, arrayListA0t);
    }

    @Override // p000X.InterfaceC93664a3
    public /* bridge */ /* synthetic */ Object BAm(C867842a c867842a, Object obj) {
        return AbstractC44814L6t.A0e(c867842a).A1G(AddPaymentCardResult.class);
    }
}
