package p000X;

import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: X.1S6 */
/* loaded from: classes2.dex */
public final class C1S6 implements C4KT, InterfaceC881348r {
    public static final C70053Iz A05 = new C70053Iz();
    public final long A00;
    public final long A01;
    public final long A02;
    public final boolean A03;
    public final boolean A04;

    public C1S6(long j, long j2, long j3, boolean z, boolean z2) {
        this.A00 = j;
        this.A01 = j2;
        this.A02 = j3;
        this.A03 = z;
        this.A04 = z2;
    }

    @Override // p000X.InterfaceC881348r
    public JSONObject DF8() throws JSONException {
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("max_size", this.A00);
        jSONObject.put("max_size_low_space_bytes", this.A01);
        jSONObject.put("max_size_very_low_space_bytes", this.A02);
        jSONObject.put("delete_only_on_init", this.A03);
        jSONObject.put("is_itemized", this.A04);
        return jSONObject;
    }

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj != null && C24750yX.A0T(this, obj)) {
                C1S6 c1s6 = (C1S6) obj;
                if (this.A00 != c1s6.A00 || this.A01 != c1s6.A01 || this.A02 != c1s6.A02 || this.A03 != c1s6.A03 || this.A04 != c1s6.A04) {
                }
            }
            return false;
        }
        return true;
    }

    @Override // p000X.C4KT
    public String getIdentifier() {
        return "max_size";
    }

    public int hashCode() {
        long j = this.A00;
        return ((AnonymousClass002.A01(this.A02, AnonymousClass002.A01(this.A01, ((int) (j ^ (j >>> 32))) * 31)) + (this.A03 ? 1 : 0)) * 31) + (this.A04 ? 1 : 0);
    }
}
