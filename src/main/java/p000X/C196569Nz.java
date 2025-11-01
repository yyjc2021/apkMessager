package p000X;

/* renamed from: X.9Nz */
/* loaded from: classes5.dex */
public final class C196569Nz extends C1H4 {
    public final String A00;
    public static final long A02 = AbstractC165627oS.A0G();
    public static final long A01 = C8t6.A02(C0RG.A00);

    public C196569Nz(String str) {
        C24750yX.A0G(str, 1);
        this.A00 = str;
    }

    @Override // p000X.C1H4
    public C1GB render(C479229a c479229a) {
        C24750yX.A0G(c479229a, 0);
        EnumC49622Gn enumC49622Gn = EnumC49622Gn.SPACE_BETWEEN;
        C29Y c29y = C29X.A02;
        C29X c29xA00 = C61672qw.A00(AbstractC93754aD.A0S(C0RG.A00, 100.0f, 0), C0RG.A01, 100.0f, 0);
        C2GD c2gd = C2GD.ABSOLUTE;
        Integer num = C0RG.A0Y;
        C29X c29xA01 = C61692qy.A01(c29xA00, num, c2gd, 1);
        long jA04 = AbstractC165617oR.A04();
        C29X c29xA0L = AbstractC165637oT.A0L(C61682qx.A00(C61682qx.A00(c29xA01, num, 1, jA04), C0RG.A0j, 1, jA04), AbstractC165607oQ.A0r(0, A01), 0, A02);
        C41681s6 c41681s6 = c479229a.A06;
        C2H4 c2h4A0V = AbstractC165627oS.A0V(c41681s6);
        c2h4A0V.A00((C1GB) C2J4.A00(c479229a, new C188018sx(45, c2h4A0V, this), new Object[0]));
        c2h4A0V.A00((C1GB) C2J4.A00(c479229a, new C188018sx(46, c2h4A0V, this), new Object[0]));
        c2h4A0V.A00((C1GB) C187658sI.A01(c479229a, this, new Object[0], 8));
        return C2H5.A0N(c41681s6, c2h4A0V, c29xA0L, enumC49622Gn);
    }
}
