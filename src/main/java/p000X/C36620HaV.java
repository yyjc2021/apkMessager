package p000X;

import java.util.HashMap;
import java.util.Map;

/* renamed from: X.HaV */
/* loaded from: classes8.dex */
public final class C36620HaV implements InterfaceC44485KxR {
    public final C36621HaW A00;

    public C36620HaV(C36621HaW c36621HaW) {
        this.A00 = c36621HaW;
    }

    @Override // p000X.InterfaceC44485KxR
    public C36619HaU BEX(HYP hyp) {
        C36619HaU c36619HaU;
        C36621HaW c36621HaW = this.A00;
        synchronized (c36621HaW) {
            C36622HaX c36622HaXA00 = C36621HaW.A00(hyp, c36621HaW);
            c36619HaU = new C36619HaU(c36622HaXA00.A00, c36621HaW.A00);
        }
        return c36619HaU;
    }

    @Override // p000X.InterfaceC44485KxR
    public /* bridge */ /* synthetic */ C36691Hbe D73(C36624HaZ c36624HaZ, Object obj, Map map) {
        Object objA00;
        Map map2 = (Map) obj;
        String str = (String) map.get("key");
        if (str == null) {
            throw AnonymousClass001.A0P("Key not defined in data manifest");
        }
        Object obj2 = map.get("mode");
        if (map2 != null) {
            objA00 = map2.get(str);
        } else {
            C36621HaW c36621HaW = this.A00;
            synchronized (c36621HaW) {
                objA00 = c36621HaW.A00.get(str);
            }
        }
        boolean zEquals = MDo.__redex_internal_original_name.equals(obj2);
        Map map3 = map2;
        if (zEquals || objA00 == null) {
            objA00 = AbstractC36690Hbd.A00(c36624HaZ, map);
            HashMap map4 = map2 != null ? new HashMap(map2) : new HashMap();
            map4.put(str, objA00);
            map3 = map4;
        }
        return new C36691Hbe(new C36808Hdc(this.A00, objA00, str, (Map) map.get("debug_metadata"), zEquals), map3);
    }
}
