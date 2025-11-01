package p000X;

import java.util.Map;

/* renamed from: X.NfU, reason: case insensitive filesystem */
/* loaded from: classes9.dex */
public final class C49038NfU implements InterfaceC50508OVz {
    public final /* synthetic */ Mm3 A00;
    public final /* synthetic */ Map A01;

    public C49038NfU(Mm3 mm3, Map map) {
        this.A00 = mm3;
        this.A01 = map;
    }

    @Override // p000X.InterfaceC50508OVz
    public void C4R() {
    }

    @Override // p000X.InterfaceC50508OVz
    public void CQQ(String str) {
        if (str != null) {
            this.A01.put("image_urls", str);
        }
        Mm3 mm3 = this.A00;
        Map map = this.A01;
        C49082NgD c49082NgD = mm3.A00;
        c49082NgD.A01.A07(c49082NgD.A00, map);
    }
}
