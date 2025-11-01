package p000X;

import redex.C$StoreFenceHelper;

/* renamed from: X.9Wl, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes5.dex */
public final class C197999Wl extends C4HG {
    public final InterfaceC22062Aey A00;

    public C197999Wl(InterfaceC22062Aey interfaceC22062Aey) {
        this.A00 = interfaceC22062Aey;
    }

    @Override // p000X.C4HG
    public /* bridge */ /* synthetic */ C1GB A00(C41681s6 c41681s6, C3d3 c3d3, Object obj) {
        C53022Yc c53022Yc = (C53022Yc) obj;
        C18P.A1I(c53022Yc, c3d3);
        String str = c53022Yc.A00;
        String strAgI = this.A00.AgI(c3d3);
        C9K8 c9k8 = new C9K8();
        c9k8.A01 = str;
        c9k8.A00 = strAgI;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        return c9k8;
    }

    public C197999Wl() {
        this.A00 = new C3UU();
    }
}
