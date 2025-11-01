package p000X;

import java.util.Iterator;
import java.util.Map;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: X.StF, reason: case insensitive filesystem */
/* loaded from: classes11.dex */
public abstract class AbstractC57681StF {
    public static final TFM A00(JSONObject jSONObject) throws JSONException {
        TFM tfm = new TFM();
        tfm.A0E = jSONObject.getString("cache_name");
        tfm.A0F = jSONObject.getString(AnonymousClass000.A00(81));
        tfm.A0D = jSONObject.getString("cache_key");
        tfm.A04 = jSONObject.getLong("item_size_b");
        tfm.A00 = jSONObject.getLong("action_count");
        tfm.A01 = jSONObject.getLong("get_count");
        tfm.A03 = jSONObject.getLong("insert_count");
        tfm.A07 = jSONObject.getLong("remove_count");
        tfm.A02 = jSONObject.getLong("hit_count");
        tfm.A05 = jSONObject.getLong("refetch_count");
        tfm.A06 = jSONObject.getLong("refresh_count");
        tfm.A08 = jSONObject.getLong("remove_count_by_eviction");
        tfm.A09 = jSONObject.getLong("remove_count_by_staleness");
        tfm.A0B = jSONObject.getLong("remove_count_by_user");
        tfm.A0A = jSONObject.getLong("remove_count_by_unknown");
        Map map = tfm.A0G;
        map.clear();
        JSONObject jSONObject2 = jSONObject.getJSONObject("additional_metadata");
        Iterator<String> itKeys = jSONObject2.keys();
        while (itKeys.hasNext()) {
            String strA0h = AnonymousClass001.A0h(itKeys);
            map.put(strA0h, jSONObject2.getString(strA0h));
        }
        tfm.A0C = jSONObject.getLong("tracking_start_time_ms");
        tfm.A0J = jSONObject.getBoolean("last_known_existence");
        tfm.A0I = jSONObject.getBoolean("had_known_existence");
        Map map2 = tfm.A0H;
        map2.clear();
        JSONObject jSONObjectOptJSONObject = jSONObject.optJSONObject("origin_data");
        if (jSONObjectOptJSONObject != null) {
            Iterator<String> itKeys2 = jSONObjectOptJSONObject.keys();
            C24750yX.A0C(itKeys2);
            while (itKeys2.hasNext()) {
                String strA0h2 = AnonymousClass001.A0h(itKeys2);
                JSONObject jSONObject3 = jSONObjectOptJSONObject.getJSONObject(strA0h2);
                long j = jSONObject3.getLong("get_count");
                long j2 = jSONObject3.getLong("insert_count");
                long j3 = jSONObject3.getLong("remove_count");
                TCZ tcz = new TCZ();
                tcz.A00 = j;
                tcz.A01 = j2;
                tcz.A02 = j3;
                map2.put(strA0h2, tcz);
            }
        }
        return tfm;
    }
}
