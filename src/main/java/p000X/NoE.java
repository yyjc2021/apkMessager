package p000X;

import com.facebook.common.stringformat.StringFormatUtil;
import com.facebook.payments.p2p.service.model.request.DeclinePaymentRequestParams;
import com.facebook.proxygen.TraceFieldType;
import java.util.ArrayList;
import org.apache.http.message.BasicNameValuePair;

/* loaded from: classes9.dex */
public final class NoE implements InterfaceC93664a3 {
    public static final String __redex_internal_original_name = "DeclinePaymentRequestMethod";
    public InterfaceC12750aj A00;

    @Override // p000X.InterfaceC93664a3
    public /* bridge */ /* synthetic */ C864740u BAG(Object obj) {
        DeclinePaymentRequestParams declinePaymentRequestParams = (DeclinePaymentRequestParams) obj;
        InterfaceC12750aj interfaceC12750aj = this.A00;
        if (interfaceC12750aj.get() == null) {
            throw AbstractC44812L6r.A0z(declinePaymentRequestParams.A00, "null ViewerContextUser found when declining payment request id %s");
        }
        ArrayList arrayListA0t = AnonymousClass001.A0t();
        arrayListA0t.add(new BasicNameValuePair(TraceFieldType.RequestID, declinePaymentRequestParams.A00));
        C864640t c864640tA0M = ECK.A0M(new BasicNameValuePair("format", "json"), arrayListA0t);
        ECF.A1P(c864640tA0M, C18M.A00(395));
        ECH.A1H(c864640tA0M, StringFormatUtil.formatStrLocaleSafe("/%s/p2p_declined_payment_requests", AbstractC44811L6q.A0k(interfaceC12750aj)), arrayListA0t);
        return c864640tA0M.A01();
    }

    @Override // p000X.InterfaceC93664a3
    public /* bridge */ /* synthetic */ Object BAm(C867842a c867842a, Object obj) {
        return AbstractC44815L6u.A0b(c867842a);
    }
}
