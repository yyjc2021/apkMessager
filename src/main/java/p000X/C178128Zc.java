package p000X;

import android.net.Uri;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: X.8Zc, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes5.dex */
public final class C178128Zc implements InterfaceC93664a3 {
    public static final String __redex_internal_original_name = "FetchPlatformAppLogoUrlMethod";

    @Override // p000X.InterfaceC93664a3
    public /* bridge */ /* synthetic */ C864740u BAG(Object obj) {
        String str = (String) obj;
        C24750yX.A0G(str, 0);
        C864640t c864640t = new C864640t();
        c864640t.A0D = "platform app";
        c864640t.A0E = "GET";
        c864640t.A0F = AbstractC10760Rg.A0N(str, '/');
        c864640t.A02();
        c864640t.A06 = C0RG.A01;
        return c864640t.A01();
    }

    @Override // p000X.InterfaceC93664a3
    public /* bridge */ /* synthetic */ Object BAm(C867842a c867842a, Object obj) {
        C24750yX.A0G(c867842a, 1);
        try {
            String strA02 = c867842a.A02();
            C24750yX.A0C(strA02);
            JSONObject jSONObjectA18 = C18N.A18(strA02);
            if (jSONObjectA18.has("logo_url")) {
                return Uri.parse(jSONObjectA18.getString("logo_url"));
            }
            return null;
        } catch (JSONException unused) {
            return null;
        }
    }
}
