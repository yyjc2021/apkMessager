package p000X;

import java.util.ArrayList;
import org.apache.http.message.BasicNameValuePair;

/* renamed from: X.Nop */
/* loaded from: classes9.dex */
public final class C49469Nop implements InterfaceC93664a3 {
    public static final String __redex_internal_original_name = "FetchPrimaryEmailAddressMethod";

    @Override // p000X.InterfaceC93664a3
    public /* bridge */ /* synthetic */ C864740u BAG(Object obj) {
        ArrayList arrayListA0t = AnonymousClass001.A0t();
        C864640t c864640tA0M = ECK.A0M(new BasicNameValuePair("q", "viewer() {primary_email}"), arrayListA0t);
        AbstractC44810L6p.A1F(c864640tA0M, "fetchPrimaryEmailAddress");
        ECH.A1H(c864640tA0M, "graphql", arrayListA0t);
        return c864640tA0M.A01();
    }

    @Override // p000X.InterfaceC93664a3
    public /* bridge */ /* synthetic */ Object BAm(C867842a c867842a, Object obj) {
        AbstractC38141kx abstractC38141kxA0G = ECG.A0h(c867842a).A0G("viewer");
        return abstractC38141kxA0G == null ? "" : AbstractC93744aC.A0q(abstractC38141kxA0G, "primary_email", "");
    }
}
