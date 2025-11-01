package p000X;

import org.json.JSONObject;

/* loaded from: classes8.dex */
public final class K4F implements InterfaceC55636Rlz {
    public JPC A00;
    public final C0K4 A01;
    public final C0K4 A02;

    public K4F() {
        Integer num = C0RG.A0C;
        this.A02 = AnonymousClass016.A00(num, C43423KfE.A00);
        this.A01 = AnonymousClass016.A00(num, new C55321RfK(this, 21));
    }

    @Override // p000X.InterfaceC55636Rlz
    public void AOG(JSONObject jSONObject) {
        JPC jpc = this.A00;
        if (jpc != null) {
            jpc.A00.invoke(jSONObject);
        }
    }
}
