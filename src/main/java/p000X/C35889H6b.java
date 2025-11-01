package p000X;

import java.util.Map;

/* renamed from: X.H6b, reason: case insensitive filesystem */
/* loaded from: classes7.dex */
public final class C35889H6b implements InterfaceC36366HPr {
    public final /* synthetic */ C34446GSu A00;
    public final /* synthetic */ F2m A01;

    public C35889H6b(C34446GSu c34446GSu, F2m f2m) {
        this.A01 = f2m;
        this.A00 = c34446GSu;
    }

    @Override // p000X.InterfaceC36366HPr
    public void C4G() {
        this.A00.A0B(false);
    }

    @Override // p000X.InterfaceC36366HPr
    public void CCz(Map map) {
        F2m f2m = this.A01;
        f2m.A0W = map;
        C34446GSu c34446GSu = this.A00;
        if (C34446GSu.A07(c34446GSu)) {
            C273418w.A0C(c34446GSu.A02).markerPoint(948048638, 0, "REFRESH_CONTACTS_LIST");
        }
        F2m.A0I(f2m);
        c34446GSu.A0B(true);
    }
}
