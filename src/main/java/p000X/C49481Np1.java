package p000X;

import java.util.ArrayList;
import org.apache.http.message.BasicNameValuePair;

/* renamed from: X.Np1 */
/* loaded from: classes9.dex */
public final class C49481Np1 implements InterfaceC93664a3 {
    public static final String __redex_internal_original_name = "AuthExpireSessionMethod";
    public final C0M4 A00 = AbstractC44811L6q.A0F();

    @Override // p000X.InterfaceC93664a3
    public /* bridge */ /* synthetic */ C864740u BAG(Object obj) {
        C46790MPw c46790MPw = (C46790MPw) obj;
        ArrayList arrayListA0u = AnonymousClass001.A0u(1);
        String str = c46790MPw.A00;
        if (str != null) {
            arrayListA0u.add(new BasicNameValuePair("reason", str));
            arrayListA0u.add(new BasicNameValuePair("device_id", AbstractC44812L6r.A12(this.A00)));
            arrayListA0u.add(new BasicNameValuePair("logout_source", "Unknown"));
        }
        arrayListA0u.add(new BasicNameValuePair("device_id", AbstractC44812L6r.A12(this.A00)));
        C864640t c864640tA0M = ECK.A0M(new BasicNameValuePair("retain_for_dbl", Boolean.toString(c46790MPw.A01)), arrayListA0u);
        ECF.A1P(c864640tA0M, "logout");
        c864640tA0M.A0F = "auth/expire_session";
        c864640tA0M.A0J = arrayListA0u;
        return AbstractC44812L6r.A0U(c864640tA0M, C0RG.A00);
    }

    @Override // p000X.InterfaceC93664a3
    public /* bridge */ /* synthetic */ Object BAm(C867842a c867842a, Object obj) {
        return null;
    }
}
