package p000X;

import com.facebook.mobileconfig.factory.MobileConfigUnsafeContext;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Map;
import org.json.JSONObject;

/* renamed from: X.55M */
/* loaded from: classes4.dex */
public final class C55M {
    public Map A00;

    public C55M() {
        try {
            JSONObject jSONObject = new JSONObject(((MobileConfigUnsafeContext) ((InterfaceC88924Cq) C273518x.A00(131090).A00.get())).BGE(18859768332681521L, ""));
            LinkedHashMap linkedHashMap = new LinkedHashMap();
            Iterator<String> itKeys = jSONObject.keys();
            while (itKeys.hasNext()) {
                String next = itKeys.next();
                linkedHashMap.put(next, Integer.valueOf(jSONObject.getInt(next)));
            }
            this.A00 = linkedHashMap;
        } catch (Exception unused) {
            this.A00 = AnonymousClass001.A0w();
        }
    }
}
