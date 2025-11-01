package p000X;

import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: X.9gF, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes5.dex */
public final class C201029gF {
    public int A00;
    public boolean A01;

    public String toString() throws JSONException {
        JSONObject jSONObjectA15 = AnonymousClass001.A15();
        try {
            jSONObjectA15.put("interactive", this.A01);
            jSONObjectA15.put("importance", this.A00);
        } catch (Exception unused) {
        }
        return C24750yX.A03(jSONObjectA15);
    }
}
