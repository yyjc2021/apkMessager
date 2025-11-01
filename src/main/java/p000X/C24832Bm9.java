package p000X;

import com.facebook.auth.usersession.FbUserSession;
import com.facebook.mig.scheme.interfaces.MigColorScheme;
import redex.C$StoreFenceHelper;

/* renamed from: X.Bm9, reason: case insensitive filesystem */
/* loaded from: classes6.dex */
public final class C24832Bm9 extends C1H4 {
    public FbUserSession A00;
    public EBw A01;
    public MigColorScheme A02;
    public boolean A03;
    public boolean A04;
    public boolean A05;
    public boolean A06;
    public boolean A07;
    public boolean A08;
    public boolean A09;
    public boolean A0A;
    public boolean A0B;
    public boolean A0C;

    /* JADX WARN: Removed duplicated region for block: B:21:0x00b9  */
    /* JADX WARN: Removed duplicated region for block: B:26:0x00c5  */
    @Override // p000X.C1H4
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public C1GB render(C479229a c479229a) {
        C2H9 c2h9A2N;
        C24590BiF c24590BiF;
        boolean z;
        boolean z2;
        C2H9 c2h9A2N2;
        int i;
        String strA08;
        C24750yX.A0G(c479229a, 0);
        C2JG c2jgA0T = AbstractC22352AkD.A0T(c479229a, C22592AoB.A00(this, 27));
        C29X c29xA0Y = AbstractC165627oS.A0Y(null, C0RG.A00, C29964E3f.A00(this, 6));
        C41681s6 c41681s6 = c479229a.A06;
        C2H4 c2h4A0V = AbstractC165627oS.A0V(c41681s6);
        FbUserSession fbUserSession = this.A00;
        if (this.A0C) {
            C2HE c2heA0p = AbstractC165607oQ.A0p(c2h4A0V, 0);
            EnumC45451zD enumC45451zD = EnumC45451zD.A03;
            AbstractC93744aC.A1D(c2heA0p, enumC45451zD);
            AbstractC165617oR.A1D(c2heA0p, enumC45451zD);
            c2heA0p.A0x(AbstractC165607oQ.A02(EnumC45451zD.A06) + AbstractC165607oQ.A00());
            c2heA0p.A2p(this.A02);
            c2heA0p.A2v(false);
            c2heA0p.A2h(this.A07 ? 2132031671 : 2132031672);
            c2heA0p.A2b();
            c2heA0p.A2V();
            c2h9A2N = c2heA0p.A2N();
        } else {
            c2h9A2N = null;
        }
        c2h4A0V.A00(c2h9A2N);
        if (this.A0B) {
            MigColorScheme migColorScheme = this.A02;
            boolean zA1Y = AbstractC165627oS.A1Y(c2jgA0T);
            if (this.A06) {
                if (this.A04) {
                    i = 2132033211;
                    if (zA1Y) {
                        i = 2132033212;
                    }
                } else {
                    i = 2132033208;
                }
            } else if (zA1Y) {
                strA08 = null;
                boolean zA1Y2 = AbstractC165627oS.A1Y(c2jgA0T);
                boolean z3 = this.A04;
                C29969E3k c29969E3k = new C29969E3k(10, c2jgA0T, this);
                C22592AoB c22592AoBA00 = C22592AoB.A00(this, 26);
                C24750yX.A0G(migColorScheme, 1);
                c24590BiF = new C24590BiF();
                c24590BiF.A00 = migColorScheme;
                c24590BiF.A01 = strA08;
                c24590BiF.A05 = zA1Y2;
                c24590BiF.A04 = z3;
                c24590BiF.A03 = c29969E3k;
                c24590BiF.A02 = c22592AoBA00;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
            } else {
                i = 2132031675;
            }
            strA08 = AbstractC480029j.A08(c2h4A0V, i);
            boolean zA1Y22 = AbstractC165627oS.A1Y(c2jgA0T);
            boolean z32 = this.A04;
            C29969E3k c29969E3k2 = new C29969E3k(10, c2jgA0T, this);
            C22592AoB c22592AoBA002 = C22592AoB.A00(this, 26);
            C24750yX.A0G(migColorScheme, 1);
            c24590BiF = new C24590BiF();
            c24590BiF.A00 = migColorScheme;
            c24590BiF.A01 = strA08;
            c24590BiF.A05 = zA1Y22;
            c24590BiF.A04 = z32;
            c24590BiF.A03 = c29969E3k2;
            c24590BiF.A02 = c22592AoBA002;
            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        } else {
            c24590BiF = null;
        }
        c2h4A0V.A00(c24590BiF);
        MigColorScheme migColorScheme2 = this.A02;
        EBw eBw = this.A01;
        boolean z4 = this.A07;
        if (this.A0B) {
            z = AbstractC165627oS.A1Y(c2jgA0T);
        }
        if (AbstractC165627oS.A1Y(c2jgA0T)) {
            z2 = this.A0A;
        }
        boolean z5 = this.A08;
        boolean z6 = this.A06;
        boolean z7 = this.A05;
        C18Q.A0W(fbUserSession, migColorScheme2, eBw);
        C24758Bkx c24758Bkx = new C24758Bkx();
        c24758Bkx.A00 = fbUserSession;
        c24758Bkx.A02 = migColorScheme2;
        c24758Bkx.A01 = eBw;
        c24758Bkx.A05 = z4;
        c24758Bkx.A08 = z;
        c24758Bkx.A07 = z2;
        c24758Bkx.A06 = z5;
        c24758Bkx.A04 = z6;
        c24758Bkx.A03 = z7;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        c2h4A0V.A00(c24758Bkx);
        if (this.A09) {
            C41681s6 c41681s62 = c2h4A0V.A00;
            C2HE c2heA05 = C2H9.A05(c41681s62, 0);
            EnumC45451zD enumC45451zD2 = EnumC45451zD.A03;
            AbstractC93744aC.A1D(c2heA05, enumC45451zD2);
            AbstractC165617oR.A1D(c2heA05, enumC45451zD2);
            c2heA05.A0x(AbstractC165607oQ.A02(EnumC45451zD.A06) + AbstractC165607oQ.A00());
            c2heA05.A2p(this.A02);
            c2heA05.A2v(false);
            C0DK c0dkA0H = AbstractC165637oT.A0H(c41681s62.A0C);
            c0dkA0H.A05(this.A02, 18);
            AbstractC22354AkF.A1A(c0dkA0H, c2h4A0V, 2132031688);
            c0dkA0H.A01();
            c0dkA0H.A06(new C23028Avh(this, 2), "[[link]]", AbstractC480029j.A08(c2h4A0V, 2132031687), 18);
            c2heA05.A2q(c0dkA0H.A00());
            c2heA05.A2b();
            c2heA05.A2V();
            c2h9A2N2 = c2heA05.A2N();
        } else {
            c2h9A2N2 = null;
        }
        return AbstractC165607oQ.A0Y(c2h9A2N2, c41681s6, c2h4A0V, c29xA0Y);
    }
}
