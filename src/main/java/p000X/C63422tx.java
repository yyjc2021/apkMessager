package p000X;

import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: X.2tx, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes2.dex */
public class C63422tx implements C4KT, InterfaceC881348r {
    public final C4KT A00;
    public final String A01;

    public C63422tx(C4KT c4kt, String str) {
        C24750yX.A0G(str, 1);
        this.A01 = str;
        this.A00 = c4kt;
    }

    public JSONObject DF8() throws JSONException {
        JSONObject jSONObjectDF8 = ((InterfaceC881348r) this.A00).DF8();
        String str = this.A01;
        if (str.length() != 0) {
            jSONObjectDF8.put("feature_name", str);
        }
        return jSONObjectDF8;
    }

    @Override // p000X.C4KT
    public String getIdentifier() {
        return this.A00.getIdentifier();
    }
}
