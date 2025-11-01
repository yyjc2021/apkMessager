package p000X;

import android.content.Context;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: X.Ic9, reason: case insensitive filesystem */
/* loaded from: classes8.dex */
public final class C38903Ic9 extends AbstractC41993JtO {
    public Context A00;
    public NP2 A01;
    public C48382N1l A02;
    public NH0 A03;
    public C41911Jra A04;
    public L02 A05;

    public static final L02 A00(C38903Ic9 c38903Ic9, L02 l02, String str) throws JSONException {
        if (l02 != null && l02.BGX() == 50595 && str != null) {
            String string = l02.getString(38);
            InterfaceC44369KvX interfaceC44369KvXACq = l02.ACq();
            JSONObject jSONObjectA15 = AnonymousClass001.A15();
            if (string != null) {
                try {
                    jSONObjectA15 = C18N.A18(string);
                    jSONObjectA15.put("contextID", str);
                } catch (JSONException e) {
                    NP2 np2 = c38903Ic9.A01;
                    if (np2 != null) {
                        np2.A0L("json_exception", "Error injecting contextTokenId in NT Context Create Action", e);
                        return l02;
                    }
                }
            }
            interfaceC44369KvXACq.put(38, jSONObjectA15.toString());
            return (C42731KJe) interfaceC44369KvXACq;
        }
        return l02;
    }

    public static final void A01(C38903Ic9 c38903Ic9, L02 l02, C118825ig c118825ig) {
        if (l02 != null) {
            C36597Ha8.A0A(l02, c118825ig);
            return;
        }
        NP2 np2 = c38903Ic9.A01;
        if (np2 != null) {
            np2.A0J("context_create_error", "Error firing onSuccess or onFailure action in NT Context Create Action");
        }
    }
}
