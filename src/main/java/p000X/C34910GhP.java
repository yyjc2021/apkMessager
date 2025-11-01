package p000X;

import android.text.TextUtils;
import com.facebook.platform.server.handler.ParcelableString;
import com.facebook.platform.server.protocol.GetCanonicalProfileIdsMethod$Params;
import com.facebook.traffic.knob.InbandTelemetryBweEstimate;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;
import org.apache.http.message.BasicNameValuePair;

/* renamed from: X.GhP */
/* loaded from: classes7.dex */
public final class C34910GhP implements InterfaceC93664a3 {
    public static final String __redex_internal_original_name = "GetCanonicalProfileIdsMethod";

    @Override // p000X.InterfaceC93664a3
    public /* bridge */ /* synthetic */ C864740u BAG(Object obj) {
        GetCanonicalProfileIdsMethod$Params getCanonicalProfileIdsMethod$Params = (GetCanonicalProfileIdsMethod$Params) obj;
        C24750yX.A0G(getCanonicalProfileIdsMethod$Params, 0);
        ArrayList arrayList = getCanonicalProfileIdsMethod$Params.A00;
        if (arrayList == null) {
            throw AnonymousClass001.A0O();
        }
        ArrayList arrayListA0t = AnonymousClass001.A0t();
        arrayListA0t.add(new BasicNameValuePair("ids", TextUtils.join(InbandTelemetryBweEstimate.COMPACT_DEBUG_STR_DELIMITER_LEVEL_1, arrayList)));
        C864640t c864640tA0M = ECK.A0M(new BasicNameValuePair("fields", "canonical_id"), arrayListA0t);
        c864640tA0M.A0D = "getCanonicalProfileId";
        c864640tA0M.A0E = "GET";
        return ECK.A0L(c864640tA0M, "", arrayListA0t);
    }

    @Override // p000X.InterfaceC93664a3
    public /* bridge */ /* synthetic */ Object BAm(C867842a c867842a, Object obj) {
        C24750yX.A0G(c867842a, 1);
        AbstractC38141kx abstractC38141kxA01 = c867842a.A01();
        C24750yX.A0C(abstractC38141kxA01);
        HashMap mapA0w = AnonymousClass001.A0w();
        Iterator itA0Q = abstractC38141kxA01.A0Q();
        while (itA0Q.hasNext()) {
            Map.Entry entryA13 = AnonymousClass001.A13(itA0Q);
            C24750yX.A0F(entryA13);
            Object key = entryA13.getKey();
            AbstractC38141kx abstractC38141kxA0G = ((AbstractC38141kx) entryA13.getValue()).A0G("canonical_id");
            if (abstractC38141kxA0G != null) {
                String strA0L = abstractC38141kxA0G.A0L();
                C24750yX.A0C(strA0L);
                ParcelableString parcelableString = new ParcelableString();
                parcelableString.A00 = strA0L;
                mapA0w.put(key, parcelableString);
            }
        }
        return mapA0w;
    }
}
