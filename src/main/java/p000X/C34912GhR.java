package p000X;

import com.facebook.platform.server.handler.ParcelableString;
import com.facebook.platform.server.protocol.ResolveTaggableProfileIdsMethod$Params;
import java.util.ArrayList;
import java.util.Collection;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import org.apache.http.message.BasicNameValuePair;
import org.json.JSONArray;

/* renamed from: X.GhR */
/* loaded from: classes7.dex */
public final class C34912GhR implements InterfaceC93664a3 {
    public static final String __redex_internal_original_name = "ResolveTaggableProfileIdsMethod";

    @Override // p000X.InterfaceC93664a3
    public /* bridge */ /* synthetic */ C864740u BAG(Object obj) {
        ResolveTaggableProfileIdsMethod$Params resolveTaggableProfileIdsMethod$Params = (ResolveTaggableProfileIdsMethod$Params) obj;
        C24750yX.A0G(resolveTaggableProfileIdsMethod$Params, 0);
        List list = resolveTaggableProfileIdsMethod$Params.A00;
        if (list == null) {
            throw AnonymousClass001.A0O();
        }
        JSONArray jSONArray = new JSONArray((Collection) list);
        ArrayList arrayListA0t = AnonymousClass001.A0t();
        arrayListA0t.add(new BasicNameValuePair("type", "resolvedtaggablefriend"));
        C864640t c864640tA0M = ECK.A0M(new BasicNameValuePair("taggable_ids", jSONArray.toString()), arrayListA0t);
        c864640tA0M.A0D = "resolveTaggableFriendIds";
        c864640tA0M.A0E = "GET";
        return ECK.A0L(c864640tA0M, "search", arrayListA0t);
    }

    @Override // p000X.InterfaceC93664a3
    public /* bridge */ /* synthetic */ Object BAm(C867842a c867842a, Object obj) {
        C24750yX.A0G(c867842a, 1);
        AbstractC38141kx abstractC38141kxA01 = c867842a.A01();
        C24750yX.A0C(abstractC38141kxA01);
        HashMap mapA0w = AnonymousClass001.A0w();
        AbstractC38141kx abstractC38141kxA0G = abstractC38141kxA01.A0G("data");
        if (abstractC38141kxA0G != null) {
            Iterator itA0O = abstractC38141kxA0G.A0O();
            while (itA0O.hasNext()) {
                AbstractC38141kx abstractC38141kx = (AbstractC38141kx) itA0O.next();
                AbstractC38141kx abstractC38141kxA0G2 = abstractC38141kx.A0G("id");
                AbstractC38141kx abstractC38141kxA0G3 = abstractC38141kx.A0G("taggable_id");
                if (abstractC38141kxA0G2 != null && abstractC38141kxA0G3 != null) {
                    String strA0L = abstractC38141kxA0G3.A0L();
                    String strA0L2 = abstractC38141kxA0G2.A0L();
                    C24750yX.A0C(strA0L2);
                    ParcelableString parcelableString = new ParcelableString();
                    parcelableString.A00 = strA0L2;
                    mapA0w.put(strA0L, parcelableString);
                }
            }
        }
        return mapA0w;
    }
}
