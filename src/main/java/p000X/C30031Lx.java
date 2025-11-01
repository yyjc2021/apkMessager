package p000X;

import org.json.JSONObject;

/* renamed from: X.1Lx, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes2.dex */
public final class C30031Lx extends C4Ki {
    @Override // p000X.C4Ki
    public int A00() {
        return 11;
    }

    @Override // p000X.C4Ki
    public C48K A01(C1MI c1mi, int i) {
        C1L8 c1l8 = C1L8.A00;
        C24750yX.A0C(c1l8);
        return c1l8;
    }

    @Override // p000X.C4Ki
    public C1MI A02(JSONObject jSONObject, int i) {
        C24750yX.A0G(jSONObject, 1);
        C1MI c1mi = new C1MI();
        c1mi.A00 = jSONObject.optInt("timeoutInMillis");
        c1mi.A02 = i;
        return c1mi;
    }
}
