package p000X;

import com.google.common.collect.ImmutableList;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;
import redex.C$StoreFenceHelper;

/* loaded from: classes11.dex */
public abstract class TIL {
    public static ImmutableList A00(String str) throws JSONException {
        ImmutableList.Builder builder = new ImmutableList.Builder();
        try {
            JSONArray jSONArray = new JSONArray(str);
            for (int i = 0; i < jSONArray.length(); i++) {
                JSONObject jSONObject = jSONArray.getJSONObject(i);
                String string = jSONObject.getString("key");
                String string2 = jSONObject.getString("text");
                String string3 = jSONObject.getString("subtext");
                String string4 = jSONObject.getString("type");
                long j = jSONObject.getLong("cooldown_in_sec");
                String string5 = jSONObject.getString("logo_url");
                TG0 tg0 = new TG0();
                tg0.A05 = string2;
                tg0.A04 = string3;
                tg0.A01 = string4;
                tg0.A02 = string;
                tg0.A00 = j;
                tg0.A03 = string5;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                builder.add((Object) tg0);
            }
        } catch (JSONException e) {
            C18960nH.A0H(AbstractC93724aA.A00(284), "Error de-serializing status update content string", e);
        }
        return builder.build();
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static String A01(ImmutableList immutableList) {
        JSONArray jSONArray = new JSONArray();
        for (int i = 0; i < immutableList.size(); i++) {
            try {
                JSONObject jSONObjectA15 = AnonymousClass001.A15();
                jSONObjectA15.put("text", ((TG0) immutableList.get(i)).A05);
                jSONObjectA15.put("subtext", ((TG0) immutableList.get(i)).A04);
                jSONObjectA15.put("key", ((TG0) immutableList.get(i)).A02);
                jSONObjectA15.put("type", ((TG0) immutableList.get(i)).A01);
                jSONObjectA15.put("cooldown_in_sec", ((TG0) immutableList.get(i)).A00);
                jSONObjectA15.put("logo_url", ((TG0) immutableList.get(i)).A03);
                jSONArray.put(jSONObjectA15);
            } catch (JSONException e) {
                C18960nH.A0H(AbstractC93724aA.A00(284), "Error serializing status update content json node", e);
            }
        }
        return jSONArray.toString();
    }
}
