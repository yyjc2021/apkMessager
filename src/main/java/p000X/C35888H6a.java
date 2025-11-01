package p000X;

import java.util.Map;

/* renamed from: X.H6a, reason: case insensitive filesystem */
/* loaded from: classes7.dex */
public final class C35888H6a implements InterfaceC36366HPr {
    public final /* synthetic */ C34446GSu A00;
    public final /* synthetic */ GRi A01;

    public C35888H6a(C34446GSu c34446GSu, GRi gRi) {
        this.A01 = gRi;
        this.A00 = c34446GSu;
    }

    @Override // p000X.InterfaceC36366HPr
    public void C4G() {
        this.A00.A0B(false);
    }

    @Override // p000X.InterfaceC36366HPr
    public void CCz(Map map) {
        C24750yX.A0G(map, 0);
        GRi gRi = this.A01;
        gRi.A0a = map;
        C34446GSu c34446GSu = this.A00;
        if (C34446GSu.A07(c34446GSu)) {
            C273418w.A0C(c34446GSu.A02).markerPoint(948048638, 0, "REFRESH_CONTACTS_LIST");
        }
        gRi.A05();
        c34446GSu.A0B(true);
    }
}
