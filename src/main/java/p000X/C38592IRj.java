package p000X;

import redex.C$StoreFenceHelper;

/* renamed from: X.IRj, reason: case insensitive filesystem */
/* loaded from: classes8.dex */
public final class C38592IRj extends C4DG {
    public InterfaceC44461Kx3 A01;
    public C36662HbB A02;
    public InterfaceC44335Kuv A03;
    public CharSequence A04;
    public C29X A00 = null;
    public boolean A05 = false;
    public boolean A06 = false;

    public C38592IRj(InterfaceC44461Kx3 interfaceC44461Kx3, C36662HbB c36662HbB, InterfaceC44335Kuv interfaceC44335Kuv, CharSequence charSequence) {
        this.A04 = charSequence;
        this.A02 = c36662HbB;
        this.A03 = interfaceC44335Kuv;
        this.A01 = interfaceC44461Kx3;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
    }

    @Override // p000X.C4DG
    public C2G1 A0A(C49352Fl c49352Fl) {
        C0K4 c0k4 = (C0K4) C2J4.A00(c49352Fl, new C36442HSy(c49352Fl, 36), AbstractC22352AkD.A1b(c49352Fl));
        long jA02 = c49352Fl.A02();
        CharSequence charSequence = this.A04;
        C36662HbB c36662HbB = this.A02;
        if (c36662HbB == null) {
            c36662HbB = (C36662HbB) c0k4.getValue();
        }
        InterfaceC44335Kuv interfaceC44335Kuv = this.A03;
        InterfaceC44461Kx3 interfaceC44461Kx3 = this.A01;
        boolean z = this.A05;
        boolean z2 = this.A06;
        C24750yX.A0H(charSequence, 1, c36662HbB);
        KGI kgi = new KGI();
        kgi.A01 = charSequence;
        kgi.A00 = c36662HbB;
        kgi.A02 = z;
        kgi.A03 = z2;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        return new C2G1(this.A00, new C2G2(kgi, new C49402Fq(AbstractC22353AkE.A0o(KG8.A00, 10, true), new C22477AmH(16, interfaceC44335Kuv, interfaceC44461Kx3), jA02)));
    }
}
