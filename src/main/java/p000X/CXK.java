package p000X;

import android.content.Context;
import com.mapbox.mapboxsdk.style.layers.Property;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/* loaded from: classes6.dex */
public final class CXK {
    public Context A00;
    public C0M4 A01;
    public C0M4 A02;
    public C0M4 A03;
    public C0M4 A04;
    public C0M4 A05;

    public void A00(SUU suu, String str, String str2, String str3, long j) {
        C1OD c1od = C1OD.A02;
        C0M4 c0m4 = this.A03;
        C58522TKt c58522TKt = (C58522TKt) c0m4.get();
        List list = C58522TKt.A01;
        if (list.contains(suu)) {
            if (suu.equals(C18N.A0p(list))) {
                c58522TKt.A00.clear();
            }
            Map map = c58522TKt.A00;
            if (map.containsKey(suu)) {
                C18960nH.A0P("CloudGamingLoadingEventRecorder", "Event %s already happened", suu);
            } else {
                AnonymousClass001.A1B(suu, j, map);
            }
        }
        C62112rg c62112rgA00 = C1NF.A00((C1NF) ((InterfaceC12540aG) this.A04.get()), c1od, "cloud_gaming_events");
        if (c62112rgA00.isSampled()) {
            c62112rgA00.A6X("app_id", C18O.A0c(str));
            c62112rgA00.A6X("cloud_game_id_override", str2 != null ? C18O.A0c(str2) : null);
            AbstractC22352AkD.A1D(c62112rgA00, suu.name());
            AbstractC93734aB.A1L(c62112rgA00, str3);
            c62112rgA00.A7f(Property.SYMBOL_Z_ORDER_SOURCE, "FB4A");
            c62112rgA00.A6X("event_occur_time_ms", Long.valueOf(j));
            C0M4 c0m42 = this.A02;
            c62112rgA00.A7f("client_app_version", ((C48140MuS) c0m42.get()).A00);
            c0m42.get();
            c62112rgA00.A6X("client_app_id", C18O.A0c("256002347743983"));
            HashMap mapA0w = AnonymousClass001.A0w();
            mapA0w.putAll(((C3JU) this.A05.get()).A00());
            C58522TKt c58522TKt2 = (C58522TKt) c0m4.get();
            HashMap mapA0w2 = AnonymousClass001.A0w();
            if (list.contains(suu)) {
                Map map2 = c58522TKt2.A00;
                long jA07 = AnonymousClass001.A07(map2.get(suu));
                for (Object obj : map2.keySet()) {
                    if (!obj.equals(suu)) {
                        mapA0w2.put(AnonymousClass001.A0Z(obj, "since_", AnonymousClass001.A0k()), String.valueOf(jA07 - AnonymousClass001.A07(map2.get(obj))));
                    }
                }
            }
            mapA0w.putAll(mapA0w2);
            AbstractC22352AkD.A1E(c62112rgA00, mapA0w);
            c62112rgA00.Beo();
        }
    }
}
