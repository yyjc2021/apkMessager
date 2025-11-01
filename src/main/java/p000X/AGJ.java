package p000X;

import dalvik.annotation.optimization.NeverInline;
import java.util.Iterator;
import java.util.Map;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes5.dex */
public final class AGJ implements InterfaceC22022AeK {
    public final String A00;
    public final Map A01;

    @NeverInline
    public AGJ(Map map, String str) {
        this.A01 = map;
        this.A00 = str;
    }

    @Override // p000X.InterfaceC22022AeK
    public String AXF() throws JSONException {
        JSONObject jSONObjectA15 = AnonymousClass001.A15();
        try {
            Map map = this.A01;
            if (map != null) {
                Iterator itA12 = AnonymousClass001.A12(map);
                while (itA12.hasNext()) {
                    Map.Entry entryA13 = AnonymousClass001.A13(itA12);
                    jSONObjectA15.put(AnonymousClass001.A0j(entryA13), entryA13.getValue());
                }
            }
        } catch (JSONException e) {
            C18960nH.A0K("RtcInCallActionLogger", "There was a problem setting the params for %s_ACTION", e, this.A00);
        }
        return C24750yX.A03(jSONObjectA15);
    }
}
