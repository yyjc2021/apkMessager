package p000X;

import java.util.HashMap;
import java.util.Iterator;
import org.json.JSONException;
import org.json.JSONObject;
import org.json.JSONTokener;

/* renamed from: X.Mej, reason: case insensitive filesystem */
/* loaded from: classes9.dex */
public abstract class AbstractC47236Mej {
    /* JADX WARN: Removed duplicated region for block: B:11:0x0031  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final HashMap A00(InterfaceC50566OZa interfaceC50566OZa) throws JSONException {
        String str;
        JSONObject jSONObject;
        HashMap mapA0w = AnonymousClass001.A0w();
        try {
            try {
                Object objNextValue = new JSONTokener(C37991kY.A00().A0T(interfaceC50566OZa)).nextValue();
                C24750yX.A0K(objNextValue, C18M.A00(518));
                jSONObject = (JSONObject) objNextValue;
            } catch (JSONException e) {
                e = e;
                str = "Failed to parse serialized MessengerIXTTriggerInputType as JSONObject";
                AbstractC19000nL.A05("MessengerIXTTriggerInputType.Transformer", e, str);
                jSONObject = null;
                if (jSONObject != null) {
                }
                return mapA0w;
            }
        } catch (AbstractC79203mA e2) {
            e = e2;
            str = "Failed to serialize MessengerIXTTriggerInputType to JSON";
        }
        if (jSONObject != null) {
            Iterator<String> itKeys = jSONObject.keys();
            while (itKeys.hasNext()) {
                String strA0h = AnonymousClass001.A0h(itKeys);
                try {
                    mapA0w.put(strA0h, jSONObject.getString(strA0h));
                } catch (JSONException e3) {
                    C18960nH.A0J("MessengerIXTTriggerInputType.Transformer", "Unexpected error while reading key", e3);
                }
            }
        }
        return mapA0w;
    }
}
