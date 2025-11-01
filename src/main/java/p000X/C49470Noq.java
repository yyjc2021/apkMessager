package p000X;

import com.facebook.platform.server.protocol.GetAppPermissionsMethod$Params;
import com.facebook.platform.server.protocol.GetAppPermissionsMethod$Result;
import java.util.ArrayList;
import java.util.Iterator;
import org.apache.http.message.BasicNameValuePair;
import redex.C$StoreFenceHelper;

/* renamed from: X.Noq */
/* loaded from: classes9.dex */
public final class C49470Noq implements InterfaceC93664a3 {
    public static final String __redex_internal_original_name = "GetAppPermissionsMethod";

    @Override // p000X.InterfaceC93664a3
    public /* bridge */ /* synthetic */ C864740u BAG(Object obj) {
        GetAppPermissionsMethod$Params getAppPermissionsMethod$Params = (GetAppPermissionsMethod$Params) obj;
        ArrayList arrayListA19 = AbstractC44812L6r.A19(getAppPermissionsMethod$Params);
        arrayListA19.add(new BasicNameValuePair("third_party_app_id", getAppPermissionsMethod$Params.A00));
        arrayListA19.add(new BasicNameValuePair(AbstractC93724aA.A00(124), AbstractC165597oP.A00(684)));
        arrayListA19.add(new BasicNameValuePair("format", "json"));
        return new C864740u(C0RG.A01, "get_app_permissions_method", "GET", "me/permissions", arrayListA19);
    }

    @Override // p000X.InterfaceC93664a3
    public /* bridge */ /* synthetic */ Object BAm(C867842a c867842a, Object obj) {
        AbstractC38141kx abstractC38141kxA0E;
        C24750yX.A0G(c867842a, 1);
        AbstractC38141kx abstractC38141kxA0h = ECG.A0h(c867842a);
        ArrayList arrayListA0t = AnonymousClass001.A0t();
        if (abstractC38141kxA0h != null) {
            abstractC38141kxA0h = abstractC38141kxA0h.A0G("data");
        }
        boolean z = false;
        if (abstractC38141kxA0h != null && (abstractC38141kxA0E = abstractC38141kxA0h.A0E(0)) != null) {
            Iterator itA0P = abstractC38141kxA0E.A0P();
            while (itA0P.hasNext()) {
                Object next = itA0P.next();
                if ("installed".equals(next)) {
                    z = true;
                } else {
                    C24750yX.A0F(next);
                    arrayListA0t.add(next);
                }
            }
        }
        GetAppPermissionsMethod$Result getAppPermissionsMethod$Result = new GetAppPermissionsMethod$Result();
        getAppPermissionsMethod$Result.A01 = z;
        getAppPermissionsMethod$Result.A00 = arrayListA0t;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        return getAppPermissionsMethod$Result;
    }
}
