package p000X;

/* renamed from: X.0sB, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes.dex */
public final class C21750sB implements InterfaceC21720s7 {
    @Override // p000X.InterfaceC21720s7
    public void A7l(C20970qr c20970qr, Integer num) {
        C24750yX.A0G(c20970qr, 1);
    }

    @Override // p000X.InterfaceC21720s7
    public void A7m(C0r3 c0r3, C21710s6 c21710s6) {
        C24750yX.A0G(c0r3, 1);
        C20970qr c20970qr = new C20970qr(EnumC20980qs.A07);
        C20970qr.A02(c20970qr, 5);
        c20970qr.A02 = C0RG.A0C;
        InterfaceC20940qo c17z = AbstractC21320rS.A00;
        if (c17z == null) {
            c17z = new C17Z(6);
            AbstractC21320rS.A00 = c17z;
        }
        c20970qr.A05(EnumC20320pd.CRITICAL_REPORT, c17z);
        C20970qr.A03(c20970qr, c0r3);
    }
}
