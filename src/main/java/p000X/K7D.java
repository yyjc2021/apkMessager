package p000X;

import redex.C$StoreFenceHelper;

/* loaded from: classes8.dex */
public final class K7D implements InterfaceC44236KtI {
    public final SY2 A00;

    public K7D(SY2 sy2, Integer num) {
        C18P.A1I(sy2, num);
        this.A00 = sy2;
    }

    @Override // p000X.InterfaceC44236KtI
    public C40121J1k AIA(C41681s6 c41681s6) {
        I1V i1v = new I1V(c41681s6);
        i1v.A00 = JIU.A00;
        i1v.A0s(this.A00);
        i1v.A0v(EnumC39865IwA.A02.iconColor);
        i1v.A0q();
        i1v.A0r();
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        C40121J1k c40121J1k = new C40121J1k();
        c40121J1k.A00 = i1v;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        return c40121J1k;
    }
}
