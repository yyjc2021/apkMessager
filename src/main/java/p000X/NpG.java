package p000X;

import com.facebook.common.stringformat.StringFormatUtil;
import java.util.ArrayList;
import org.apache.http.message.BasicNameValuePair;

/* loaded from: classes9.dex */
public final class NpG implements InterfaceC93664a3 {
    public static final String __redex_internal_original_name = "DetermineUserTypeMethod";
    public final C0M4 A01 = AbstractC44811L6q.A0F();
    public final C0L4 A00 = AbstractC44811L6q.A05();

    @Override // p000X.InterfaceC93664a3
    public /* bridge */ /* synthetic */ C864740u BAG(Object obj) {
        C46793MPz c46793MPz = (C46793MPz) obj;
        ArrayList arrayListA0t = AnonymousClass001.A0t();
        arrayListA0t.add(new BasicNameValuePair("format", "json"));
        C0L4 c0l4 = this.A00;
        arrayListA0t.add(new BasicNameValuePair("app_id", c0l4.AZO()));
        arrayListA0t.add(new BasicNameValuePair("device_id", AbstractC44812L6r.A12(this.A01)));
        arrayListA0t.add(new BasicNameValuePair("ig_access_token", c46793MPz.A01));
        String str = c46793MPz.A00;
        if (str != null) {
            arrayListA0t.add(new BasicNameValuePair("fb_user_id", str));
        }
        String strLocaleSafe = StringFormatUtil.formatStrLocaleSafe("%s/instagram_user_linked_accounts", c0l4.AZO());
        C864640t c864640tA0G = AbstractC44810L6p.A0G();
        ECF.A1P(c864640tA0G, "determine_user_type");
        return AbstractC44813L6s.A0E(c864640tA0G, strLocaleSafe, arrayListA0t);
    }

    @Override // p000X.InterfaceC93664a3
    public /* bridge */ /* synthetic */ Object BAm(C867842a c867842a, Object obj) {
        return MaX.A00(ECG.A0h(c867842a));
    }
}
