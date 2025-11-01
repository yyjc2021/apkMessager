package p000X;

import com.facebook.auth.usersession.FbUserSession;
import com.facebook.mig.scheme.interfaces.MigColorScheme;
import redex.C$StoreFenceHelper;

/* renamed from: X.Bp2, reason: case insensitive filesystem */
/* loaded from: classes6.dex */
public final class C25011Bp2 extends C1H4 {
    public long A00;
    public FbUserSession A01;
    public MigColorScheme A02;
    public String A03;
    public String A04;
    public static final long A06 = AbstractC165627oS.A0E();
    public static final long A05 = Double.doubleToRawLongBits(240.0d);

    @Override // p000X.C1H4
    public C1GB render(C479229a c479229a) {
        boolean zA1b = AbstractC93734aB.A1b(c479229a);
        C29X c29xA00 = C61682qx.A00(null, C0RG.A07, zA1b ? 1 : 0, A06);
        MigColorScheme migColorScheme = this.A02;
        int iBCk = migColorScheme.BCk();
        long jA04 = AbstractC165617oR.A04();
        C41681s6 c41681s6 = c479229a.A06;
        C6G4 c6g4A0O = AbstractC22355AkG.A0O(c41681s6, zA1b);
        AbstractC22361AkM.A1L(c479229a, c6g4A0O, iBCk, jA04);
        AbstractC165647oU.A15(c479229a, c6g4A0O, jA04, zA1b);
        C29X c29xA002 = C61682qx.A00(null, C0RG.A0C, zA1b ? 1 : 0, A05);
        C2H4 c2h4A0V = AbstractC165627oS.A0V(c41681s6);
        FbUserSession fbUserSession = this.A01;
        String str = this.A04;
        String str2 = this.A03;
        long j = this.A00;
        AbstractC93764aE.A0k(1, fbUserSession, str, str2);
        C24514Bh1 c24514Bh1 = new C24514Bh1();
        c24514Bh1.A01 = fbUserSession;
        c24514Bh1.A02 = migColorScheme;
        c24514Bh1.A04 = str;
        c24514Bh1.A03 = str2;
        c24514Bh1.A00 = j;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        return AbstractC22359AkK.A0Q(AbstractC22354AkF.A0b(c24514Bh1, c41681s6, c2h4A0V, c29xA002), c29xA00, c6g4A0O);
    }
}
