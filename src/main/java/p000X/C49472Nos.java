package p000X;

import java.util.HashMap;
import java.util.Iterator;

/* renamed from: X.Nos, reason: case insensitive filesystem */
/* loaded from: classes9.dex */
public final class C49472Nos implements InterfaceC93664a3 {
    public static final String __redex_internal_original_name = "AuthenticityModelDownloadsMethod";

    @Override // p000X.InterfaceC93664a3
    public /* bridge */ /* synthetic */ C864740u BAG(Object obj) {
        C864640t c864640tA0G = AbstractC44810L6p.A0G();
        c864640tA0G.A0D = C18M.A00(973);
        c864640tA0G.A02();
        c864640tA0G.A0F = "authenticity_model_downloads";
        c864640tA0G.A07(C05A.A0E());
        c864640tA0G.A06 = C0RG.A01;
        c864640tA0G.A0E = "POST";
        return c864640tA0G.A01();
    }

    @Override // p000X.InterfaceC93664a3
    public /* bridge */ /* synthetic */ Object BAm(C867842a c867842a, Object obj) {
        AbstractC44814L6t.A1D(c867842a);
        HashMap mapA0w = AnonymousClass001.A0w();
        AbstractC38141kx abstractC38141kxA01 = c867842a.A01();
        C24750yX.A0C(abstractC38141kxA01);
        AbstractC38141kx abstractC38141kxA0G = abstractC38141kxA01.A0G("models");
        if (abstractC38141kxA0G != null) {
            Iterator it = abstractC38141kxA0G.iterator();
            while (it.hasNext()) {
                AbstractC38141kx abstractC38141kxA0V = AbstractC44810L6p.A0V(it);
                AbstractC38141kx abstractC38141kxA0G2 = abstractC38141kxA0V.A0G("name");
                AbstractC38141kx abstractC38141kxA0G3 = abstractC38141kxA0V.A0G("download_uri");
                if (abstractC38141kxA0G2 != null && abstractC38141kxA0G3 != null) {
                    mapA0w.put(abstractC38141kxA0G2.A0L(), abstractC38141kxA0G3.A0L());
                }
            }
        }
        return mapA0w;
    }
}
