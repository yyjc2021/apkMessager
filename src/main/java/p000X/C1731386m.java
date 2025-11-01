package p000X;

import java.util.ArrayList;
import java.util.List;

/* renamed from: X.86m, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes5.dex */
public final class C1731386m extends C1H4 {
    public final InterfaceC22052Aeo A00;
    public final InterfaceC164647mX A01;
    public final List A02;
    public final C1GB A03;

    public C1731386m(C1GB c1gb, InterfaceC22052Aeo interfaceC22052Aeo, InterfaceC164647mX interfaceC164647mX, List list) {
        C24750yX.A0G(interfaceC164647mX, 2);
        C24750yX.A0G(interfaceC22052Aeo, 4);
        this.A02 = list;
        this.A01 = interfaceC164647mX;
        this.A03 = c1gb;
        this.A00 = interfaceC22052Aeo;
    }

    @Override // p000X.C1H4
    public C1GB render(C479229a c479229a) {
        C24750yX.A0G(c479229a, 0);
        C29Y c29y = C29X.A02;
        C29X c29x = new C29X(null, new C61692qy(C0RG.A1G, new C186678qR(2, c479229a, this), 2));
        C41681s6 c41681s6 = c479229a.A06;
        C2H4 c2h4 = new C2H4(c41681s6, new ArrayList());
        c2h4.A00(this.A03);
        return C2H5.A0H(c41681s6, c2h4, c29x, null, null, null, null, null, false);
    }
}
