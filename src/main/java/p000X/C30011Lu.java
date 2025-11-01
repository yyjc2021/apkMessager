package p000X;

import org.json.JSONObject;
import redex.C$StoreFenceHelper;

/* renamed from: X.1Lu, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes2.dex */
public final class C30011Lu extends C4Ki {
    public C30021Lv A00;

    @Override // p000X.C4Ki
    public int A00() {
        return 10;
    }

    @Override // p000X.C4Ki
    public C48K A01(C1MI c1mi, int i) {
        C30021Lv c30021Lv = this.A00;
        if (c30021Lv == null) {
            C1L8 c1l8 = C1L8.A00;
            C24750yX.A0F(c1l8);
            return c1l8;
        }
        C34E c34e = new C34E(c1mi != null ? c1mi.A00 : 5000);
        c34e.A00 = c30021Lv;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        return c34e;
    }

    @Override // p000X.C4Ki
    public C1MI A02(JSONObject jSONObject, int i) {
        C24750yX.A0G(jSONObject, 1);
        int iOptInt = jSONObject.optInt("timeoutInMillis");
        C1MI c1mi = new C1MI();
        c1mi.A00 = iOptInt;
        return c1mi;
    }
}
