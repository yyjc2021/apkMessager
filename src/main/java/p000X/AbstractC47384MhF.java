package p000X;

import java.util.Iterator;
import java.util.Map;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: X.MhF, reason: case insensitive filesystem */
/* loaded from: classes9.dex */
public abstract class AbstractC47384MhF {
    public static final JSONObject A00(Map map) throws JSONException {
        C24750yX.A0G(map, 0);
        JSONObject jSONObjectA15 = AnonymousClass001.A15();
        Iterator itA12 = AnonymousClass001.A12(map);
        while (itA12.hasNext()) {
            Map.Entry entryA13 = AnonymousClass001.A13(itA12);
            String strA0j = AnonymousClass001.A0j(entryA13);
            Map map2 = (Map) entryA13.getValue();
            JSONObject jSONObjectA152 = AnonymousClass001.A15();
            Iterator itA122 = AnonymousClass001.A12(map2);
            while (itA122.hasNext()) {
                Map.Entry entryA132 = AnonymousClass001.A13(itA122);
                jSONObjectA152.put(AnonymousClass001.A0j(entryA132), ((InterfaceC50483OUu) entryA132.getValue()).DF8());
            }
            jSONObjectA15.put(strA0j, jSONObjectA152);
        }
        return jSONObjectA15;
    }
}
