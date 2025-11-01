package p000X;

import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: X.1S7 */
/* loaded from: classes2.dex */
public final class C1S7 implements C4KT, InterfaceC881348r {
    public final long A00;
    public final boolean A01;

    public C1S7(long j, boolean z) {
        this.A00 = j;
        this.A01 = z;
    }

    @Override // p000X.InterfaceC881348r
    public JSONObject DF8() throws JSONException {
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("stale_age_s", this.A00);
        jSONObject.put("is_itemized", this.A01);
        return jSONObject;
    }

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj != null && C24750yX.A0T(this, obj)) {
                C1S7 c1s7 = (C1S7) obj;
                if (this.A00 != c1s7.A00 || this.A01 != c1s7.A01) {
                }
            }
            return false;
        }
        return true;
    }

    @Override // p000X.C4KT
    public String getIdentifier() {
        return "stale_removal";
    }

    public int hashCode() {
        return (C18O.A00(this.A00) * 31) + (this.A01 ? 1 : 0);
    }
}
