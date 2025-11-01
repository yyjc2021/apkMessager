package p000X;

import com.facebook.proxygen.TraceFieldType;
import java.util.List;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes9.dex */
public final class NCW {
    public InterfaceC12540aG A00;

    public static final String A00(String str, String str2, Throwable th, List list) throws JSONException {
        JSONObject jSONObjectA15 = AnonymousClass001.A15();
        jSONObjectA15.put(TraceFieldType.AdhocEventName, str);
        if (str2 != null) {
            jSONObjectA15.put("message", str2);
        }
        if (list != null) {
            jSONObjectA15.put("event_types", list);
        }
        if (th != null) {
            AbstractC44814L6t.A1R(th, "exception", jSONObjectA15);
        }
        return C24750yX.A03(jSONObjectA15);
    }

    public static final void A01(String str, String str2, NCW ncw) {
        C62112rg c62112rgA0A = C18O.A0A(ncw.A00, "attribution_sdk_debug");
        if (c62112rgA0A.isSampled()) {
            c62112rgA0A.A7f("log_level", str2);
            c62112rgA0A.A7f("message", str);
            c62112rgA0A.Beo();
        }
    }
}
