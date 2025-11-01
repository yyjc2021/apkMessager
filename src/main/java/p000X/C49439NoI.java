package p000X;

import com.facebook.auth.viewercontext.ViewerContext;
import com.facebook.common.stringformat.StringFormatUtil;
import java.util.ArrayList;
import org.apache.http.message.BasicNameValuePair;

/* renamed from: X.NoI */
/* loaded from: classes9.dex */
public final class C49439NoI implements InterfaceC93664a3 {
    public static final String __redex_internal_original_name = "GetDblNonceMethod";
    public C0L4 A00;
    public InterfaceC12750aj A01;

    @Override // p000X.InterfaceC93664a3
    public /* bridge */ /* synthetic */ C864740u BAG(Object obj) {
        ArrayList arrayListA0t = AnonymousClass001.A0t();
        arrayListA0t.add(new BasicNameValuePair("format", "json"));
        arrayListA0t.add(new BasicNameValuePair("new_app_id", this.A00.AZO()));
        arrayListA0t.add(new BasicNameValuePair("machine_id", ((C46750MOe) obj).A00));
        arrayListA0t.add(new BasicNameValuePair("pin", ""));
        arrayListA0t.add(new BasicNameValuePair("nonce_to_keep", ""));
        return new C864740u(C0RG.A01, "new_dbl_set_nonce", "POST", StringFormatUtil.formatStrLocaleSafe("/%s/dblsetnonce", ((ViewerContext) this.A01.get()).mUserId), arrayListA0t);
    }

    @Override // p000X.InterfaceC93664a3
    public /* bridge */ /* synthetic */ Object BAm(C867842a c867842a, Object obj) {
        return AbstractC93754aD.A0r(ECG.A0h(c867842a), "nonce");
    }
}
