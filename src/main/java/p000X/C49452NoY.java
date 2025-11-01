package p000X;

import com.facebook.auth.component.ReauthResult;
import com.facebook.http.interfaces.RequestPriority;
import java.util.ArrayList;
import org.apache.http.message.BasicNameValuePair;

/* renamed from: X.NoY */
/* loaded from: classes9.dex */
public final class C49452NoY implements InterfaceC93664a3 {
    public static final String __redex_internal_original_name = "ReauthMethod";

    @Override // p000X.InterfaceC93664a3
    public /* bridge */ /* synthetic */ C864740u BAG(Object obj) {
        ArrayList arrayListA0t = AnonymousClass001.A0t();
        arrayListA0t.add(new BasicNameValuePair("password", (String) obj));
        return new C864740u(RequestPriority.INTERACTIVE, C0RG.A01, "reauth", "POST", "/auth/reauth", arrayListA0t);
    }

    @Override // p000X.InterfaceC93664a3
    public /* bridge */ /* synthetic */ Object BAm(C867842a c867842a, Object obj) {
        AbstractC38141kx abstractC38141kxA0h = ECG.A0h(c867842a);
        String strA0L = abstractC38141kxA0h.A0F("token").A0L();
        long jA0A = abstractC38141kxA0h.A0F("creation_time").A0A();
        long jA0A2 = abstractC38141kxA0h.A0F(ECE.A00(502)).A0A();
        ReauthResult reauthResult = new ReauthResult();
        reauthResult.A02 = strA0L;
        reauthResult.A00 = jA0A;
        reauthResult.A01 = jA0A2;
        return reauthResult;
    }
}
