package p000X;

import com.google.common.collect.ImmutableMap;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: X.Msc, reason: case insensitive filesystem */
/* loaded from: classes9.dex */
public final class C48042Msc {
    public C273418w A00;
    public ImmutableMap A01;
    public Object A02;

    public static final void A00(C48042Msc c48042Msc) {
        String strA0k = C18O.A0k(AbstractC93744aC.A0L(c48042Msc.A00), 36883972252239345L);
        ImmutableMap.Builder builderA0O = C18O.A0O();
        try {
            JSONObject jSONObjectA18 = C18N.A18(strA0k);
            JSONArray jSONArrayNames = jSONObjectA18.names();
            int length = jSONArrayNames.length();
            for (int i = 0; i < length; i++) {
                String string = jSONArrayNames.get(i).toString();
                builderA0O.put(string, Integer.valueOf(jSONObjectA18.getInt(string)));
            }
        } catch (JSONException e) {
            C18960nH.A0K("FalcoEventVersionProvider", "Exception when deserializing falco event versions: %s", e, strA0k);
        }
        synchronized (c48042Msc.A02) {
            c48042Msc.A01 = builderA0O.build();
        }
    }
}
