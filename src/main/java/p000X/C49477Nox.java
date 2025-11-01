package p000X;

import com.facebook.zero.sdk.fb4a.statusupdate.notifyserver.NotifyServerUserAckedParams;
import java.util.ArrayList;
import org.apache.http.message.BasicNameValuePair;

/* renamed from: X.Nox */
/* loaded from: classes9.dex */
public final class C49477Nox implements InterfaceC93664a3 {
    public static final String __redex_internal_original_name = "NotifyServerUserAckedMethod";

    @Override // p000X.InterfaceC93664a3
    public /* bridge */ /* synthetic */ C864740u BAG(Object obj) {
        ArrayList arrayListA0t = AnonymousClass001.A0t();
        C864640t c864640tA0M = ECK.A0M(new BasicNameValuePair("key", ((NotifyServerUserAckedParams) obj).A00), arrayListA0t);
        ECF.A1P(c864640tA0M, __redex_internal_original_name);
        return AbstractC44813L6s.A0E(c864640tA0M, "zero/new_res_expiration_ack", arrayListA0t);
    }

    @Override // p000X.InterfaceC93664a3
    public /* bridge */ /* synthetic */ Object BAm(C867842a c867842a, Object obj) {
        return ECG.A0h(c867842a).toString();
    }
}
