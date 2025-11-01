package p000X;

import com.google.common.collect.ImmutableList;
import com.google.common.collect.ImmutableMap;
import java.util.Collection;
import java.util.Iterator;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: X.1td */
/* loaded from: classes2.dex */
public final class C42391td {
    public static C41781sG A00(String str) throws JSONException {
        ImmutableMap.Builder builder = new ImmutableMap.Builder(4);
        if (!str.isEmpty()) {
            try {
                JSONObject jSONObject = new JSONObject(str);
                Iterator<String> itKeys = jSONObject.keys();
                while (itKeys.hasNext()) {
                    String next = itKeys.next();
                    JSONObject jSONObject2 = jSONObject.getJSONObject(next);
                    if (jSONObject2 != null) {
                        JSONArray jSONArray = jSONObject2.getJSONArray("gk_list");
                        JSONArray jSONArray2 = jSONObject2.getJSONArray("qe_list");
                        ImmutableList.Builder builder2 = ImmutableList.builder();
                        if (jSONArray != null) {
                            for (int i = 0; i < jSONArray.length(); i++) {
                                builder2.add((Object) jSONArray.getString(i));
                            }
                        }
                        ImmutableList.Builder builder3 = ImmutableList.builder();
                        if (jSONArray2 != null) {
                            for (int i2 = 0; i2 < jSONArray2.length(); i2++) {
                                builder3.add((Object) jSONArray2.getString(i2));
                            }
                        }
                        ImmutableList immutableListBuild = builder2.build();
                        ImmutableList immutableListBuild2 = builder3.build();
                        if (!immutableListBuild.isEmpty() || !immutableListBuild2.isEmpty()) {
                            builder.put(next, new C42421tg(immutableListBuild, immutableListBuild2));
                        }
                    }
                }
            } catch (JSONException e) {
                C18960nH.A05(C42391td.class, "Error de-serializing experiments for features", e);
            }
        }
        return new C41781sG(builder.build());
    }

    public static String A01(C41781sG c41781sG) {
        JSONObject jSONObjectA15 = AnonymousClass001.A15();
        try {
            ImmutableMap immutableMap = c41781sG.A00;
            C4GG it = immutableMap.keySet().iterator();
            while (it.hasNext()) {
                String strA0h = AnonymousClass001.A0h(it);
                C42421tg c42421tg = (C42421tg) immutableMap.get(strA0h);
                if (c42421tg != null) {
                    JSONObject jSONObjectA152 = AnonymousClass001.A15();
                    try {
                        jSONObjectA152.put("gk_list", new JSONArray((Collection) c42421tg.A00));
                        jSONObjectA152.put("qe_list", new JSONArray((Collection) c42421tg.A01));
                    } catch (JSONException e) {
                        C18960nH.A05(C42421tg.class, "Error serializing features with experiments params", e);
                    }
                    jSONObjectA15.put(strA0h, jSONObjectA152);
                }
            }
        } catch (JSONException e2) {
            C18960nH.A05(C42391td.class, "Error serializing features with experiments params", e2);
        }
        return jSONObjectA15.toString();
    }
}
