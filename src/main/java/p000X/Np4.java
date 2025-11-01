package p000X;

import com.facebook.common.stringformat.StringFormatUtil;
import java.util.ArrayList;
import org.apache.http.message.BasicNameValuePair;

/* loaded from: classes9.dex */
public final class Np4 implements InterfaceC93664a3 {
    public static final String __redex_internal_original_name = "RemoveDblNonceMethod";
    public final C0L4 A00 = AbstractC44811L6q.A05();

    @Override // p000X.InterfaceC93664a3
    public /* bridge */ /* synthetic */ C864740u BAG(Object obj) {
        MS8 ms8 = (MS8) obj;
        ArrayList arrayListA0t = AnonymousClass001.A0t();
        arrayListA0t.add(new BasicNameValuePair("format", "json"));
        arrayListA0t.add(new BasicNameValuePair("app_id", this.A00.AZO()));
        arrayListA0t.add(new BasicNameValuePair("machine_id", ms8.A01));
        String str = ms8.A00;
        arrayListA0t.add(new BasicNameValuePair("account_id", str));
        arrayListA0t.add(new BasicNameValuePair("nonce", ms8.A02));
        return new C864740u(C0RG.A01, "new_dbl_remove_nonce", "POST", StringFormatUtil.formatStrLocaleSafe("/%s/dblremovenonce", str), arrayListA0t);
    }

    @Override // p000X.InterfaceC93664a3
    public /* bridge */ /* synthetic */ Object BAm(C867842a c867842a, Object obj) {
        return Boolean.valueOf(C0FA.A0L(ECG.A0h(c867842a), false));
    }
}
