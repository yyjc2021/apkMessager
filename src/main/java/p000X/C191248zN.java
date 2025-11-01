package p000X;

import com.facebook.profilo.provider.qpl.QplEventsProvider;
import dalvik.annotation.optimization.NeverInline;
import java.util.Iterator;
import java.util.Map;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: X.8zN, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes5.dex */
public final class C191248zN implements InterfaceC22022AeK {

    /* renamed from: $t */
    public final int f597$t;
    public final Object A00;

    @NeverInline
    public C191248zN(Object obj, int i) {
        this.f597$t = i;
        this.A00 = obj;
    }

    @Override // p000X.InterfaceC22022AeK
    public final String AXF() throws JSONException {
        JSONObject jSONObjectA15;
        String str;
        String strA03;
        switch (this.f597$t) {
            case 0:
                C8Pz c8Pz = (C8Pz) this.A00;
                strA03 = "";
                if (c8Pz.A00 != -1) {
                    try {
                        JSONObject jSONObjectA152 = AnonymousClass001.A15();
                        jSONObjectA152.put("screen_sharing_duration", C273418w.A01(c8Pz.A06) - c8Pz.A00);
                        strA03 = C24750yX.A03(jSONObjectA152);
                        break;
                    } catch (JSONException e) {
                        C18960nH.A05(C8Pz.class, "Error serializing action params as string: %s", e);
                        return strA03;
                    }
                }
                break;
            case 1:
                jSONObjectA15 = AnonymousClass001.A15();
                try {
                    jSONObjectA15.put("event_type", "change_state");
                    Map map = (Map) this.A00;
                    if (map != null) {
                        Iterator itA12 = AnonymousClass001.A12(map);
                        while (itA12.hasNext()) {
                            Map.Entry entry = (Map.Entry) itA12.next();
                            jSONObjectA15.put((String) entry.getKey(), entry.getValue());
                        }
                    }
                } catch (JSONException e2) {
                    e = e2;
                    str = "There was a problem setting the params for logging a state change";
                    C18960nH.A0Q("RtcInCallActionLogger", e, str);
                    return C24750yX.A03(jSONObjectA15);
                }
            default:
                jSONObjectA15 = AnonymousClass001.A15();
                JSONArray jSONArray = new JSONArray();
                try {
                    String[] strArr = (String[]) this.A00;
                    for (char c = 0; c < 1; c = 1) {
                        jSONArray.put(strArr[c]);
                    }
                    jSONObjectA15.put(QplEventsProvider.TAG_IDENTIFIER, jSONArray);
                } catch (JSONException e3) {
                    e = e3;
                    str = "There was a problem setting the params for logging a tag";
                    C18960nH.A0Q("RtcInCallActionLogger", e, str);
                    return C24750yX.A03(jSONObjectA15);
                }
        }
        return strA03;
    }
}
