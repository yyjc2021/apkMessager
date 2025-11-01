package p000X;

import com.facebook.common.stringformat.StringFormatUtil;
import com.facebook.payments.p2p.service.model.moneypenny.MoneyPennyPlaceOrderParams;
import com.facebook.payments.p2p.service.model.moneypenny.MoneyPennyPlaceOrderResult;
import java.util.ArrayList;
import org.apache.http.message.BasicNameValuePair;

/* renamed from: X.Np8 */
/* loaded from: classes9.dex */
public final class C49487Np8 implements InterfaceC93664a3 {
    public static final String __redex_internal_original_name = "MoneyPennyPlaceOrderMethod";
    public final C30851Pw A00 = AbstractC44812L6r.A0P();

    @Override // p000X.InterfaceC93664a3
    public /* bridge */ /* synthetic */ C864740u BAG(Object obj) {
        MoneyPennyPlaceOrderParams moneyPennyPlaceOrderParams = (MoneyPennyPlaceOrderParams) obj;
        ArrayList arrayListA0t = AnonymousClass001.A0t();
        arrayListA0t.add(new BasicNameValuePair("amount", moneyPennyPlaceOrderParams.A02.A01.toString()));
        arrayListA0t.add(new BasicNameValuePair("user_credential", moneyPennyPlaceOrderParams.A05));
        arrayListA0t.add(new BasicNameValuePair("pin", moneyPennyPlaceOrderParams.A04));
        String str = moneyPennyPlaceOrderParams.A03;
        if (str != null) {
            arrayListA0t.add(new BasicNameValuePair("touchid_nonce", str));
            arrayListA0t.add(new BasicNameValuePair("device_id", AbstractC44810L6p.A0j(this.A00)));
        }
        arrayListA0t.add(new BasicNameValuePair("external_request_id", String.valueOf(moneyPennyPlaceOrderParams.A01)));
        C864640t c864640tA0M = ECK.A0M(new BasicNameValuePair(C18M.A00(466), String.valueOf(moneyPennyPlaceOrderParams.A00)), arrayListA0t);
        ECF.A1P(c864640tA0M, C18M.A00(1816));
        c864640tA0M.A0F = StringFormatUtil.formatStrLocaleSafe("/%s/%s", moneyPennyPlaceOrderParams.A06, "moneypenny_payments");
        return AbstractC44812L6r.A0V(c864640tA0M, arrayListA0t);
    }

    @Override // p000X.InterfaceC93664a3
    public /* bridge */ /* synthetic */ Object BAm(C867842a c867842a, Object obj) {
        return AbstractC44814L6t.A0e(c867842a).A1G(MoneyPennyPlaceOrderResult.class);
    }
}
