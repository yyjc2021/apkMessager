package p000X;

import com.facebook.auth.viewercontext.ViewerContext;
import com.facebook.payments.invoice.protocol.InvoiceConfigParams;
import com.google.common.base.Preconditions;
import java.util.ArrayList;
import org.apache.http.message.BasicNameValuePair;

/* loaded from: classes9.dex */
public final class LxB extends LxC {
    public static final String __redex_internal_original_name = "InvoiceConfigMethod";
    public ViewerContext A00;
    public MPD A01;

    @Override // p000X.AbstractC864840v
    public String A01() {
        return C18M.A00(1364);
    }

    @Override // p000X.InterfaceC93664a3
    public /* bridge */ /* synthetic */ C864740u BAG(Object obj) {
        InvoiceConfigParams invoiceConfigParams = (InvoiceConfigParams) obj;
        ViewerContext viewerContext = this.A00;
        Preconditions.checkArgument(viewerContext.mIsPageContext);
        ArrayList arrayListA0t = AnonymousClass001.A0t();
        arrayListA0t.add(new BasicNameValuePair("buyer_id", String.valueOf(invoiceConfigParams.A00)));
        arrayListA0t.add(new BasicNameValuePair("seller_id", viewerContext.mUserId));
        arrayListA0t.add(new BasicNameValuePair("client", invoiceConfigParams.A01.toString()));
        C864640t c864640tA0M = ECK.A0M(new BasicNameValuePair("product_id", invoiceConfigParams.A02), arrayListA0t);
        AbstractC44810L6p.A1F(c864640tA0M, __redex_internal_original_name);
        ECH.A1H(c864640tA0M, "payments/invoice_configs", arrayListA0t);
        return c864640tA0M.A01();
    }
}
