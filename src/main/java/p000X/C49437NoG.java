package p000X;

import com.facebook.common.stringformat.StringFormatUtil;
import com.facebook.payments.p2p.service.model.transactions.MutatePaymentPlatformContextParams;
import java.util.ArrayList;
import org.apache.http.message.BasicNameValuePair;

/* renamed from: X.NoG */
/* loaded from: classes9.dex */
public final class C49437NoG implements InterfaceC93664a3 {
    public static final String __redex_internal_original_name = "MutatePaymentPlatformContextMethod";
    public InterfaceC12750aj A00;

    @Override // p000X.InterfaceC93664a3
    public /* bridge */ /* synthetic */ C864740u BAG(Object obj) {
        MutatePaymentPlatformContextParams mutatePaymentPlatformContextParams = (MutatePaymentPlatformContextParams) obj;
        InterfaceC12750aj interfaceC12750aj = this.A00;
        if (interfaceC12750aj.get() == null) {
            throw AnonymousClass001.A0P("Logged in user found to be null.");
        }
        ArrayList arrayListA0t = AnonymousClass001.A0t();
        arrayListA0t.add(new BasicNameValuePair("platform_context_id", mutatePaymentPlatformContextParams.A01));
        String strLocaleSafe = StringFormatUtil.formatStrLocaleSafe("%s/%s", AbstractC44811L6q.A0k(interfaceC12750aj), mutatePaymentPlatformContextParams.A00.mutation);
        C864640t c864640tA0G = AbstractC44810L6p.A0G();
        ECF.A1P(c864640tA0G, C18M.A00(1885));
        ECH.A1H(c864640tA0G, strLocaleSafe, arrayListA0t);
        return c864640tA0G.A01();
    }

    @Override // p000X.InterfaceC93664a3
    public /* bridge */ /* synthetic */ Object BAm(C867842a c867842a, Object obj) {
        return AbstractC44815L6u.A0b(c867842a);
    }
}
