package p000X;

import redex.C$StoreFenceHelper;

/* loaded from: classes8.dex */
public final class K7F implements InterfaceC44238KtK {
    public final SY2 A00;
    public final EnumC40081Izv A01;
    public final EnumC39853Ivy A02;

    public K7F(SY2 sy2, EnumC40081Izv enumC40081Izv, EnumC39853Ivy enumC39853Ivy) {
        this.A00 = sy2;
        this.A01 = enumC40081Izv;
        this.A02 = enumC39853Ivy;
    }

    @Override // p000X.InterfaceC44238KtK
    public C40601JKs Bdh(C41681s6 c41681s6, boolean z) {
        I1U i1u = new I1U(c41681s6);
        i1u.A00 = true;
        i1u.A0s(this.A00);
        i1u.A0u(this.A01);
        EnumC39859Iw4 enumC39859Iw4 = this.A02.color;
        C24750yX.A0G(enumC39859Iw4, 0);
        i1u.A0v(enumC39859Iw4.color);
        i1u.A00 = z;
        if (((I13) i1u).A03 == null) {
            i1u.A0r();
        }
        if (((I13) i1u).A04 == null) {
            i1u.A0v(EnumC39859Iw4.A03.color);
        }
        if (!i1u.A00) {
            i1u.A0v(EnumC41571rt.A0c);
        }
        i1u.A0q();
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        return new C40601JKs(i1u);
    }
}
