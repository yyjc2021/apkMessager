package p000X;

import com.facebook.auth.usersession.FbUserSession;
import com.facebook.orca.R$dimen.C01882;

/* renamed from: X.Ba4, reason: case insensitive filesystem */
/* loaded from: classes6.dex */
public final class C24083Ba4 extends C1H4 {
    public FbUserSession A00;

    @Override // p000X.C1H4
    public C1GB render(C479229a c479229a) {
        C24750yX.A0G(c479229a, 0);
        HTD htd = (HTD) C272118f.A01(67301);
        int iA07 = htd.A07() / 3;
        int iA05 = htd.A05();
        C41681s6 c41681s6 = c479229a.A06;
        int dimensionPixelSize = ((iA05 - AbstractC165607oQ.A09(c41681s6).getDimensionPixelSize(C01882._name_removed__res_0x7f190029)) / iA07) + 1;
        C29Y c29y = C29X.A02;
        Integer num = C0RG.A00;
        C29X c29xA0S = AbstractC22362AkN.A0S(null, AbstractC165607oQ.A0q(num, 100.0f, 0), 100.0f, 0);
        C2H4 c2h4A0V = AbstractC165627oS.A0V(c41681s6);
        int i = dimensionPixelSize - 1;
        for (int i2 = 0; i2 < i; i2++) {
            int i3 = i2 * 3;
            C29X c29xA00 = C61682qx.A00(C61672qw.A00(null, num, 100.0f, 0), C0RG.A0C, 0, AbstractC165617oR.A07(iA07));
            C2H4 c2h4A0V2 = AbstractC165627oS.A0V(c41681s6);
            int i4 = 0;
            do {
                BZJ bzjA05 = C25379Bvf.A05(c2h4A0V2.A00);
                bzjA05.A2R(EnumC25909CJh.A04);
                bzjA05.A2Q(D50.A04.A01(i3 + i4));
                bzjA05.A0L();
                int i5 = iA07 - 2;
                bzjA05.A1J(i5);
                bzjA05.A19(i5);
                bzjA05.A1s(AnonymousClass277.ALL, 1.0f);
                bzjA05.A0G();
                c2h4A0V2.A00(bzjA05.A2N());
                i4++;
            } while (i4 < 3);
            AbstractC22353AkE.A1J(c41681s6, c2h4A0V2, c2h4A0V, c29xA00);
        }
        return C2H5.A0F(c41681s6, c2h4A0V, c29xA0S);
    }
}
