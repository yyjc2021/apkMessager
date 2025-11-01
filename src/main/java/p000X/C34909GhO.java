package p000X;

import com.facebook.platform.server.protocol.GetAppNameMethod$Params;
import java.util.ArrayList;

/* renamed from: X.GhO */
/* loaded from: classes7.dex */
public final class C34909GhO implements InterfaceC93664a3 {
    public static final String __redex_internal_original_name = "GetAppNameMethod";

    @Override // p000X.InterfaceC93664a3
    public /* bridge */ /* synthetic */ C864740u BAG(Object obj) {
        GetAppNameMethod$Params getAppNameMethod$Params = (GetAppNameMethod$Params) obj;
        C24750yX.A0G(getAppNameMethod$Params, 0);
        String str = getAppNameMethod$Params.A00;
        if (str == null) {
            throw AnonymousClass001.A0O();
        }
        ArrayList arrayListA0t = AnonymousClass001.A0t();
        C864640t c864640t = new C864640t();
        c864640t.A0D = "getAppName";
        c864640t.A0E = "GET";
        return ECK.A0L(c864640t, str, arrayListA0t);
    }

    @Override // p000X.InterfaceC93664a3
    public /* bridge */ /* synthetic */ Object BAm(C867842a c867842a, Object obj) {
        C24750yX.A0G(c867842a, 1);
        AbstractC38141kx abstractC38141kxA0G = c867842a.A01().A0G("name");
        if (abstractC38141kxA0G == null) {
            throw AnonymousClass001.A0O();
        }
        String strA0L = abstractC38141kxA0G.A0L();
        C24750yX.A0C(strA0L);
        return strA0L;
    }
}
