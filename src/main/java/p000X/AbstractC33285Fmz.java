package p000X;

import com.google.common.collect.ImmutableList;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: X.Fmz, reason: case insensitive filesystem */
/* loaded from: classes7.dex */
public abstract class AbstractC33285Fmz {
    public static String A00(ImmutableList immutableList) throws JSONException {
        JSONArray jSONArray = new JSONArray();
        C4GG it = immutableList.iterator();
        while (it.hasNext()) {
            C34181GBe c34181GBe = (C34181GBe) it.next();
            JSONObject jSONObjectA15 = AnonymousClass001.A15();
            jSONObjectA15.put("fbid", c34181GBe.A0D);
            jSONObjectA15.put("display_name", c34181GBe.A0C);
            Integer num = c34181GBe.A08.dbValue;
            int i = -1;
            jSONObjectA15.put("restriction_type", num != null ? num.intValue() : -1);
            C2MG c2mg = c34181GBe.A06;
            if (c2mg != null) {
                i = c2mg.dbValue;
            }
            jSONObjectA15.put("admin_type", Integer.valueOf(i));
            jSONArray.put(jSONObjectA15);
        }
        return jSONArray.toString();
    }
}
