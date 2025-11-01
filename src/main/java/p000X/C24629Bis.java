package p000X;

import com.facebook.auth.usersession.FbUserSession;
import com.facebook.mig.scheme.interfaces.MigColorScheme;
import redex.C$StoreFenceHelper;

/* renamed from: X.Bis, reason: case insensitive filesystem */
/* loaded from: classes6.dex */
public final class C24629Bis extends C1H4 {
    public FbUserSession A00;
    public BTJ A01;
    public C120855mo A02;
    public B5M A03;
    public MigColorScheme A04;
    public boolean A05;

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:6:0x0056  */
    @Override // p000X.C1H4
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public C1GB render(C479229a c479229a) {
        boolean z;
        C1GB c1gbA0b;
        C24262Bcx c24262Bcx;
        boolean zA1b = AbstractC93734aB.A1b(c479229a);
        Integer num = C0RG.A00;
        C29X c29xA0d = AbstractC165607oQ.A0d(null, AbstractC165607oQ.A0q(num, 100.0f, zA1b ? 1 : 0));
        Integer num2 = C0RG.A01;
        C29X c29xA00 = C61672qw.A00(c29xA0d, num2, 100.0f, zA1b ? 1 : 0);
        MigColorScheme migColorScheme = this.A04;
        C29X c29xA0Y = AbstractC165627oS.A0Y(AbstractC165637oT.A0R(C61692qy.A01(c29xA00, num, AbstractC22357AkI.A0M(migColorScheme), 2), num2, 2, true), num, C22404Al4.A0B(this, 43));
        C41681s6 c41681s6 = c479229a.A06;
        C2H4 c2h4A0V = AbstractC165627oS.A0V(c41681s6);
        FbUserSession fbUserSession = this.A00;
        BTJ btj = this.A01;
        String str = ((BSl) btj.A01).A01;
        if (btj.A02) {
            z = this.A05;
        }
        B5M b5m = this.A03;
        C24750yX.A0G(fbUserSession, 1);
        C18O.A1N(str, 3, b5m);
        C24527BhE c24527BhE = new C24527BhE();
        c24527BhE.A00 = fbUserSession;
        c24527BhE.A02 = migColorScheme;
        c24527BhE.A03 = str;
        c24527BhE.A04 = z;
        c24527BhE.A01 = b5m;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        c2h4A0V.A00(c24527BhE);
        C120855mo c120855mo = this.A02;
        BTJ btj2 = this.A01;
        BTJ btj3 = (BTJ) btj2.A00;
        int iA01 = AnonymousClass001.A01(btj3.A00);
        if (iA01 != zA1b) {
            if (iA01 == 2) {
                N41 n41 = (N41) btj3.A01;
                if (n41.list.isEmpty()) {
                    boolean z2 = btj2.A02;
                    long j = ((BSl) btj2.A01).A00;
                    MigColorScheme migColorScheme2 = this.A04;
                    C24750yX.A0G(migColorScheme2, 3);
                    C24262Bcx c24262Bcx2 = new C24262Bcx();
                    c24262Bcx2.A02 = z2;
                    c24262Bcx2.A00 = j;
                    c24262Bcx2.A01 = migColorScheme2;
                    c24262Bcx = c24262Bcx2;
                } else {
                    C29X c29xA002 = C61672qw.A00(null, num2, 100.0f, zA1b ? 1 : 0);
                    C27096Con c27096Con = new C27096Con(new C22490AmU(33, this, c2h4A0V), 1);
                    EnumC45451zD enumC45451zD = EnumC45451zD.A03;
                    C23198Ayq c23198AyqA00 = Ca6.A00(c2h4A0V, null, AbstractC22352AkD.A0f(AbstractC22359AkK.A08(enumC45451zD)), null, AbstractC22352AkD.A0f(AbstractC22359AkK.A08(enumC45451zD)));
                    long jA04 = AbstractC165617oR.A04();
                    C4FK c4fk = C120885mr.A0S;
                    C41681s6 c41681s62 = c2h4A0V.A00;
                    AnonymousClass050 anonymousClass050 = c41681s62.A03.A01;
                    C77983jn c77983jn = anonymousClass050.A02;
                    boolean z3 = anonymousClass050.A0Y;
                    AnonymousClass655 anonymousClass655A0Y = AbstractC22352AkD.A0Y(c41681s62);
                    C41681s6 c41681s63 = anonymousClass655A0Y.A00;
                    C2HE c2heA0o = AbstractC165607oQ.A0o(c41681s63, zA1b);
                    c2heA0o.A2q(D4E.A01.A00(C41681s6.A00(c41681s63), ((BSl) btj2.A01).A00));
                    c2heA0o.A2p(this.A04);
                    c2heA0o.A2o(C29T.A0A);
                    c2heA0o.A2S();
                    c2heA0o.A2V();
                    AbstractC165617oR.A1G(c2heA0o, enumC45451zD);
                    AnonymousClass655.A00(c2heA0o.A2N(), anonymousClass655A0Y, null, zA1b);
                    AnonymousClass655.A02(anonymousClass655A0Y, n41.list, C29900E0t.A00, new C22449Alp(2, fbUserSession, this));
                    if (n41.hasNextPage) {
                        C1287364s c1287364sA05 = C1287264r.A05(c41681s63);
                        c1287364sA05.A0D();
                        AnonymousClass655.A00(c1287364sA05.A01, anonymousClass655A0Y, null, zA1b);
                    }
                    c1gbA0b = new C120995n2(c4fk, c23198AyqA00, null, null, null, c29xA002, null, AnonymousClass657.A06(c41681s62, c77983jn, AbstractC165617oR.A02(c2h4A0V, jA04), z3), anonymousClass655A0Y.A01, c120855mo, c27096Con, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, true, true, true, true, true, zA1b, zA1b);
                }
            } else {
                if (iA01 != 1) {
                    throw C18N.A16();
                }
                MigColorScheme migColorScheme3 = this.A04;
                C24750yX.A0G(migColorScheme3, 1);
                C24086Ba7 c24086Ba7 = new C24086Ba7();
                c24086Ba7.A00 = migColorScheme3;
                c24262Bcx = c24086Ba7;
            }
            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
            c1gbA0b = c24262Bcx;
        } else {
            C29X c29xA0Q = AbstractC165647oU.A0Q(null, num, num2, 100.0f, zA1b ? 1 : 0);
            C41681s6 c41681s64 = c2h4A0V.A00;
            C2H4 c2h4A0V2 = AbstractC165627oS.A0V(c41681s64);
            C1287364s c1287364sA052 = C1287264r.A05(c2h4A0V2.A00);
            c1287364sA052.A0D();
            c1gbA0b = AbstractC22354AkF.A0b(c1287364sA052.A01, c41681s64, c2h4A0V2, c29xA0Q);
        }
        c2h4A0V.A00(c1gbA0b);
        C29X c29xA0I = AbstractC165637oT.A0I(AbstractC22362AkN.A0N(AbstractC22361AkM.A0M(null, AbstractC22357AkI.A0c(), num, 100.0f, zA1b ? 1 : 0), 8.0d, zA1b ? 1 : 0), 24.0d, 1);
        C41681s6 c41681s65 = c2h4A0V.A00;
        C2H4 c2h4A0V3 = AbstractC165627oS.A0V(c41681s65);
        AbstractC165627oS.A1H(((BTJ) btj.A00).A02 ? new C25098BqR(null, C29V.A0B, DSI.A01(this, 78), EnumC94054aj.A02, migColorScheme, AbstractC480029j.A08(c2h4A0V3, 2132018003), null, null, null, true) : null, c41681s65, c2h4A0V3, c2h4A0V, c29xA0I);
        return C2H5.A0E(c41681s6, c2h4A0V, c29xA0Y);
    }
}
