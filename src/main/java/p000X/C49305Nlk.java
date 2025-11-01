package p000X;

import org.json.JSONObject;

/* renamed from: X.Nlk, reason: case insensitive filesystem */
/* loaded from: classes9.dex */
public final class C49305Nlk implements InterfaceC90424Jx {
    public C53457QId A00;
    public final C273418w A01 = C273518x.A00(67668);

    @Override // p000X.InterfaceC90424Jx
    public void AVq(C476527w c476527w) {
        C24750yX.A0G(c476527w, 0);
        c476527w.A00(2);
    }

    @Override // p000X.InterfaceC90424Jx
    public void AVr(C4GI c4gi) {
        if (c4gi != null) {
            int iAVp = c4gi.AVp();
            if (Integer.valueOf(iAVp) == null || iAVp != 2) {
                return;
            }
            C49301Nlg c49301Nlg = (C49301Nlg) c4gi;
            C24750yX.A0G(c49301Nlg, 0);
            C53457QId c53457QId = this.A00;
            if (c53457QId != null) {
                JSONObject jSONObject = c49301Nlg.A01;
                C24750yX.A0G(jSONObject, 0);
                c53457QId.A02.A01.A00(jSONObject);
            }
        }
    }
}
