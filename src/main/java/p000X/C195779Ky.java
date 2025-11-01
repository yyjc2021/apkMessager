package p000X;

import com.facebook.auth.usersession.FbUserSession;
import com.facebook.orca.R$dimen.C01882;

/* renamed from: X.9Ky */
/* loaded from: classes5.dex */
public final class C195779Ky extends C1H4 {
    public FbUserSession A00;
    public InterfaceC187048r6 A01;
    public C9wM A02;
    public boolean A03;

    @Override // p000X.C1H4
    public C1GB render(C479229a c479229a) {
        Integer num;
        C29X c29xA0S;
        long jA05;
        Integer num2;
        C24750yX.A0G(c479229a, 0);
        C41681s6 c41681s6 = c479229a.A06;
        C2HE c2heA05 = C2H9.A05(c41681s6, 0);
        AbstractC165607oQ.A1S(c2heA05, c479229a, 2132033157);
        c2heA05.A2V();
        c2heA05.A2W();
        InterfaceC187048r6.A00(this.A01, c2heA05);
        C2H9 c2h9A2N = c2heA05.A2N();
        C29Y c29y = C29X.A02;
        C29X c29xA00 = C61682qx.A00(null, C0RG.A0A, 0, AbstractC165617oR.A03());
        if (this.A03) {
            C28u c28u = C28u.FLEX_END;
            num = C0RG.A00;
            c29xA0S = AbstractC165637oT.A0S(c29xA00, num, c28u);
            jA05 = AbstractC480029j.A05(c479229a, C01882._name_removed__res_0x7f190009);
            num2 = C0RG.A0B;
        } else {
            C28u c28u2 = C28u.FLEX_START;
            num = C0RG.A00;
            c29xA0S = AbstractC165637oT.A0S(c29xA00, num, c28u2);
            jA05 = AbstractC480029j.A05(c479229a, C01882._name_removed__res_0x7f190043);
            num2 = C0RG.A09;
        }
        return AbstractC165647oU.A0O(c2h9A2N, c41681s6, C61682qx.A00(c29xA0S, num2, 0, jA05), new C50192Ix(num, new C22439Ald(this, 28)));
    }
}
