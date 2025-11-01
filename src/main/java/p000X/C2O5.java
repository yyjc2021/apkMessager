package p000X;

import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;
import org.json.JSONObject;

/* renamed from: X.2O5, reason: invalid class name */
/* loaded from: classes2.dex */
public final class C2O5 {
    public final InterfaceC76623fe A00;

    public C2O5(InterfaceC76623fe interfaceC76623fe) {
        this.A00 = interfaceC76623fe;
    }

    public HashMap A00() {
        HashMap mapA0w = AnonymousClass001.A0w();
        Iterator itA10 = AnonymousClass001.A10(this.A00.AYZ());
        while (itA10.hasNext()) {
            Map.Entry entryA13 = AnonymousClass001.A13(itA10);
            mapA0w.put(entryA13.getKey(), new JSONObject((Map) entryA13.getValue()));
        }
        return mapA0w;
    }

    public JSONObject A01(String str) {
        C24750yX.A0G(str, 0);
        C38191l2 c38191l2 = (C38191l2) this.A00;
        C38191l2.A00(c38191l2);
        HashMap map = new HashMap();
        HashMap map2 = c38191l2.A02;
        synchronized (map2) {
            Map map3 = (Map) map2.get(str);
            if (map3 != null) {
                map.putAll(map3);
            }
        }
        return new JSONObject(map);
    }

    public void A02(String str, JSONObject jSONObject) {
        C24750yX.A0G(str, 0);
        C24750yX.A0G(jSONObject, 1);
        this.A00.Cw4(str, jSONObject);
    }
}
