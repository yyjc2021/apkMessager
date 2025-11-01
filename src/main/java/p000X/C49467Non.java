package p000X;

import com.facebook.common.stringformat.StringFormatUtil;
import com.facebook.payments.p2p.service.model.transactions.DeclinePaymentParams;
import java.util.ArrayList;
import org.apache.http.message.BasicNameValuePair;

/* renamed from: X.Non */
/* loaded from: classes9.dex */
public final class C49467Non implements InterfaceC93664a3 {
    public static final String __redex_internal_original_name = "DeclinePaymentMethod";

    @Override // p000X.InterfaceC93664a3
    public /* bridge */ /* synthetic */ C864740u BAG(Object obj) {
        DeclinePaymentParams declinePaymentParams = (DeclinePaymentParams) obj;
        ArrayList arrayListA0t = AnonymousClass001.A0t();
        arrayListA0t.add(new BasicNameValuePair("transfer_id", declinePaymentParams.A00));
        C864640t c864640tA0M = ECK.A0M(new BasicNameValuePair("format", "json"), arrayListA0t);
        ECF.A1P(c864640tA0M, "decline_payment");
        ECH.A1H(c864640tA0M, StringFormatUtil.formatStrLocaleSafe("%s/p2p_declined_transfers", declinePaymentParams.A01), arrayListA0t);
        return c864640tA0M.A01();
    }

    @Override // p000X.InterfaceC93664a3
    public /* bridge */ /* synthetic */ Object BAm(C867842a c867842a, Object obj) {
        return AbstractC44815L6u.A0b(c867842a);
    }
}
