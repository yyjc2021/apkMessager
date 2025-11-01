package p000X;

/* renamed from: X.BdE, reason: case insensitive filesystem */
/* loaded from: classes6.dex */
public final class C24279BdE extends C1H4 {
    public C1GB A00;
    public C1GB A01;
    public C1GB A02;

    @Override // p000X.C1H4
    public C1GB render(C479229a c479229a) {
        boolean zA1b = AbstractC93734aB.A1b(c479229a);
        long jA06 = AbstractC22356AkH.A06();
        Integer num = C0RG.A0C;
        C29X c29xA00 = C61682qx.A00(null, num, zA1b ? 1 : 0, jA06);
        Integer num2 = C0RG.A00;
        C29X c29xA002 = C61672qw.A00(c29xA00, num2, 100.0f, zA1b ? 1 : 0);
        C41681s6 c41681s6 = c479229a.A06;
        C2H4 c2h4A0V = AbstractC165627oS.A0V(c41681s6);
        C1GB c1gb = this.A02;
        C29X c29xA003 = C61672qw.A00(null, num2, 100.0f, zA1b ? 1 : 0);
        Integer num3 = C0RG.A01;
        C29X c29xA004 = C61672qw.A00(AbstractC22361AkM.A0O(AbstractC22362AkN.A0I(C61692qy.A01(C61672qw.A00(c29xA003, num3, 100.0f, zA1b ? 1 : 0), C0RG.A0Y, C2GD.ABSOLUTE, 1), 48.0d, zA1b ? 1 : 0), num3, 1), num, 0.0f, 1);
        C41681s6 c41681s62 = c2h4A0V.A00;
        c2h4A0V.A00(C2H5.A0W(c41681s62, AbstractC22360AkL.A0O(c1gb, c41681s62), c29xA004));
        C1GB c1gb2 = this.A01;
        C1GB c1gb3 = this.A00;
        C29X c29xA0M = AbstractC22361AkM.A0M(AbstractC165647oU.A0Q(null, num2, num3, 100.0f, zA1b ? 1 : 0), AbstractC22355AkG.A0d(num3), num, 0.0f, 1);
        C2H4 c2h4A0O = AbstractC22360AkL.A0O(c1gb2, c41681s62);
        c2h4A0O.A00(c1gb3);
        return AbstractC22354AkF.A0b(C2H5.A0X(c41681s62, c2h4A0O, c29xA0M), c41681s6, c2h4A0V, c29xA002);
    }
}
