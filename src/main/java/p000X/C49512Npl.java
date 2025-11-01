package p000X;

import com.facebook.securedaction.protocol.SecuredActionAssetUriFetchMethod$Result;
import java.util.Map;

/* renamed from: X.Npl */
/* loaded from: classes9.dex */
public final class C49512Npl implements InterfaceC93664a3 {
    public static final String __redex_internal_original_name = "SecuredActionAssetUriFetchMethod";
    public final C47P A00 = AbstractC44812L6r.A0r();

    public static final C49512Npl A00() {
        return new C49512Npl();
    }

    @Override // p000X.InterfaceC93664a3
    public /* bridge */ /* synthetic */ C864740u BAG(Object obj) {
        C864640t c864640tA0G = AbstractC44810L6p.A0G();
        AbstractC44810L6p.A1F(c864640tA0G, "secured_action_asset_uri_fetch");
        c864640tA0G.A0J = AnonymousClass001.A0t();
        StringBuilder sbA0k = AnonymousClass001.A0k();
        sbA0k.append("secured_action?fields=asset_uri.version(");
        sbA0k.append(obj);
        c864640tA0G.A0F = AnonymousClass001.A0e(")", sbA0k);
        return AbstractC44811L6q.A0B(c864640tA0G);
    }

    @Override // p000X.InterfaceC93664a3
    public /* bridge */ /* synthetic */ Object BAm(C867842a c867842a, Object obj) {
        AbstractC38141kx abstractC38141kxA0h = ECG.A0h(c867842a);
        if (abstractC38141kxA0h.A0G("asset_uri") == null) {
            return null;
        }
        C47P c47p = this.A00;
        Map map = (Map) c47p.A0Q(Map.class, c47p.A0F(ECG.A11(abstractC38141kxA0h, "asset_uri")));
        SecuredActionAssetUriFetchMethod$Result securedActionAssetUriFetchMethod$Result = new SecuredActionAssetUriFetchMethod$Result();
        securedActionAssetUriFetchMethod$Result.A00 = map;
        return securedActionAssetUriFetchMethod$Result;
    }
}
