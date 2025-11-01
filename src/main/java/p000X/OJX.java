package p000X;

import com.facebook.proxygen.TraceFieldType;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes9.dex */
public final class OJX implements OXO {
    public final /* synthetic */ C46882MUg A00;

    public OJX(C46882MUg c46882MUg) {
        this.A00 = c46882MUg;
    }

    @Override // p000X.OXO
    public void C4d(String str, Throwable th) {
        C24750yX.A0G(str, 0);
        NCW ncw = this.A00.A04;
        if (ncw != null) {
            NCW.A01(NCW.A00("report_adid_failure", str, th, null), "error", ncw);
        }
    }

    @Override // p000X.OXO
    public void onSuccess() throws JSONException {
        NCW ncw = this.A00.A04;
        if (ncw != null) {
            JSONObject jSONObjectA15 = AnonymousClass001.A15();
            jSONObjectA15.put(TraceFieldType.AdhocEventName, "report_adid_success");
            NCW.A01(C24750yX.A03(jSONObjectA15), "info", ncw);
        }
    }
}
