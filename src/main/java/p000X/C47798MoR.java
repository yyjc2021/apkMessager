package p000X;

import com.android.billingclient.api.PurchaseHistoryRecord;
import java.util.ArrayList;
import org.json.JSONArray;
import org.json.JSONObject;

/* renamed from: X.MoR, reason: case insensitive filesystem */
/* loaded from: classes9.dex */
public final class C47798MoR {
    public final String A00;

    public C47798MoR(PurchaseHistoryRecord purchaseHistoryRecord) {
        ArrayList arrayListA0t = AnonymousClass001.A0t();
        JSONObject jSONObject = purchaseHistoryRecord.A02;
        if (jSONObject.has("productIds")) {
            JSONArray jSONArrayOptJSONArray = jSONObject.optJSONArray("productIds");
            if (jSONArrayOptJSONArray != null) {
                for (int i = 0; i < jSONArrayOptJSONArray.length(); i++) {
                    arrayListA0t.add(jSONArrayOptJSONArray.optString(i));
                }
            }
        } else if (jSONObject.has("productId")) {
            arrayListA0t.add(jSONObject.optString("productId"));
        }
        Object obj = arrayListA0t.get(0);
        C24750yX.A0C(obj);
        this.A00 = (String) obj;
        C24750yX.A0C(purchaseHistoryRecord.A00);
        C24750yX.A0C(purchaseHistoryRecord.A01);
    }
}
