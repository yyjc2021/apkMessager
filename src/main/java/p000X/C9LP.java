package p000X;

import com.facebook.auth.usersession.FbUserSession;

/* renamed from: X.9LP, reason: invalid class name */
/* loaded from: classes5.dex */
public final class C9LP extends C1H4 {
    public FbUserSession A00;
    public InterfaceC187048r6 A01;
    public InterfaceC141096ir A02;
    public C181488gO A03;
    public boolean A04;

    @Override // p000X.C1H4
    public C1GB render(C479229a c479229a) {
        C29X c29xA0S;
        long jDoubleToRawLongBits;
        Integer num;
        boolean zA1b = AbstractC93734aB.A1b(c479229a);
        C29X c29xA00 = C61682qx.A00(null, C0RG.A0A, zA1b ? 1 : 0, AbstractC165617oR.A03());
        if (this.A04) {
            c29xA0S = AbstractC165637oT.A0S(c29xA00, C0RG.A00, C28u.FLEX_END);
            jDoubleToRawLongBits = AbstractC165617oR.A06();
            num = C0RG.A0B;
        } else {
            c29xA0S = AbstractC165637oT.A0S(c29xA00, C0RG.A00, C28u.FLEX_START);
            jDoubleToRawLongBits = Double.doubleToRawLongBits(54.0d);
            num = C0RG.A09;
        }
        C29X c29xA002 = C61682qx.A00(c29xA0S, num, zA1b ? 1 : 0, jDoubleToRawLongBits);
        C41681s6 c41681s6 = c479229a.A06;
        C2H4 c2h4A0V = AbstractC165627oS.A0V(c41681s6);
        C41681s6 c41681s62 = c2h4A0V.A00;
        C2HE c2heA05 = C2H9.A05(c41681s62, zA1b ? 1 : 0);
        c2heA05.A2h(2132022062);
        c2heA05.A2W();
        c2heA05.A2V();
        c2heA05.A0t(4.0f);
        InterfaceC187048r6 interfaceC187048r6 = this.A01;
        InterfaceC187048r6.A00(interfaceC187048r6, c2heA05);
        AbstractC93744aC.A1H(c2h4A0V, c2heA05);
        C2HE c2heA052 = C2H9.A05(c41681s62, zA1b ? 1 : 0);
        c2heA052.A2h(2132022063);
        c2heA052.A2o(C29T.A05);
        c2heA052.A2n(C29V.A07);
        InterfaceC187048r6.A00(interfaceC187048r6, c2heA052);
        AbstractC165617oR.A1S(c2heA052, new C22439Ald(this, 23));
        AbstractC93744aC.A1H(c2h4A0V, c2heA052);
        return C2H5.A0Y(c41681s6, c2h4A0V, c29xA002);
    }
}
