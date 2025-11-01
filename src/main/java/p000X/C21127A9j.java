package p000X;

import org.json.JSONObject;

/* renamed from: X.A9j, reason: case insensitive filesystem */
/* loaded from: classes5.dex */
public final class C21127A9j implements InterfaceC55636Rlz {
    public final /* synthetic */ C207289sd A00;

    public C21127A9j(C207289sd c207289sd) {
        this.A00 = c207289sd;
    }

    @Override // p000X.InterfaceC55636Rlz
    public final void AOG(JSONObject jSONObject) {
        C207019rt c207019rt;
        A2B a2b;
        C8I7 c8i7;
        C8HY c8hy;
        for (C206009pv c206009pv : this.A00.A02) {
            C24750yX.A0F(jSONObject);
            C200229dk c200229dk = c206009pv.A00;
            if (jSONObject.has("readyToReceivePlatformEvent") && jSONObject.getBoolean("readyToReceivePlatformEvent") && (c207019rt = c200229dk.A01) != null && (c8i7 = (a2b = c207019rt.A01).A0B) != null) {
                if (c8i7.A0F()) {
                    C273418w.A0G(a2b.A03);
                    if (C123985sb.A00(c207019rt.A00) && (c8hy = a2b.A01) != null) {
                        c8hy.A03(AbstractC203009k3.A00(a2b.A08 == null));
                    }
                }
            }
        }
    }
}
