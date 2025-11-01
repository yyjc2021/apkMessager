package p000X;

import com.facebook.auth.usersession.FbUserSession;
import com.facebook.mig.scheme.interfaces.MigColorScheme;
import redex.C$StoreFenceHelper;

/* renamed from: X.Bjl, reason: case insensitive filesystem */
/* loaded from: classes6.dex */
public final class C24684Bjl extends C1H4 {
    public float A00;
    public FbUserSession A01;
    public BTR A02;
    public BSY A03;
    public C25687C4h A04;
    public MigColorScheme A05;
    public boolean A06;

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:14:0x00b4 A[PHI: r0 r1
      0x00b4: PHI (r0v33 java.lang.Integer) = (r0v11 java.lang.Integer), (r0v34 java.lang.Integer) binds: [B:40:0x013e, B:13:0x00b2] A[DONT_GENERATE, DONT_INLINE]
      0x00b4: PHI (r1v9 boolean) = (r1v4 boolean), (r1v10 boolean) binds: [B:40:0x013e, B:13:0x00b2] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:22:0x0104  */
    /* JADX WARN: Removed duplicated region for block: B:38:0x013b  */
    @Override // p000X.C1H4
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public C1GB render(C479229a c479229a) {
        boolean z;
        Integer num;
        int i;
        String strA08;
        C24390Bf1 c24390Bf1;
        C24750yX.A0G(c479229a, 0);
        C29674DwT c29674DwT = new C29674DwT(this, 24);
        BSY bsy = this.A03;
        EnumC25921CJt enumC25921CJt = bsy.A01;
        C29Y c29y = C29X.A02;
        Integer num2 = C0RG.A00;
        C29X c29xA0f = AbstractC22362AkN.A0f(AbstractC22362AkN.A0S(null, AbstractC165607oQ.A0q(num2, 100.0f, 0), 100.0f, 0), num2, AbstractC22353AkE.A03(AbstractC480329m.A00(c479229a), EnumC41571rt.A04));
        C41681s6 c41681s6 = c479229a.A06;
        C2H4 c2h4A0V = AbstractC165627oS.A0V(c41681s6);
        FbUserSession fbUserSession = this.A01;
        BTR btr = this.A02;
        float f = this.A00;
        BTS bts = bsy.A00;
        boolean z2 = bsy.A06;
        C25687C4h c25687C4h = this.A04;
        MigColorScheme migColorScheme = this.A05;
        C24750yX.A0G(fbUserSession, 1);
        AbstractC22360AkL.A1P(c25687C4h, migColorScheme);
        C25057Bpm c25057Bpm = new C25057Bpm();
        c25057Bpm.A01 = fbUserSession;
        c25057Bpm.A03 = btr;
        c25057Bpm.A00 = f;
        c25057Bpm.A02 = bts;
        c25057Bpm.A06 = z2;
        c25057Bpm.A04 = c25687C4h;
        c25057Bpm.A05 = migColorScheme;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        c2h4A0V.A00(c25057Bpm);
        c2h4A0V.A00(z2 ? new C25262BtI() : null);
        C29674DwT c29674DwT2 = new C29674DwT(this, 23);
        boolean z3 = bsy.A07;
        if (!z3) {
            z = false;
            if (z2) {
                z = true;
            } else {
                if (!AbstractC12100Xa.A15(AbstractC16250gj.A1H(EnumC25921CJt.A03, EnumC25921CJt.A02, EnumC25921CJt.A04), bsy.A01)) {
                    num = 2132034606;
                }
                if (AbstractC12100Xa.A15(AbstractC16250gj.A1H(EnumC25921CJt.A03, EnumC25921CJt.A02, EnumC25921CJt.A04), bsy.A01)) {
                    c29674DwT = null;
                }
            }
            num = null;
            if (!z) {
                if (AbstractC12100Xa.A15(AbstractC16250gj.A1H(EnumC25921CJt.A03, EnumC25921CJt.A02, EnumC25921CJt.A04), bsy.A01)) {
                }
            }
        }
        c2h4A0V.A00(new C24946Bnz(num, c29674DwT2, c29674DwT));
        if (enumC25921CJt != null) {
            EnumC25921CJt enumC25921CJt2 = EnumC25921CJt.A03;
            EnumC25921CJt enumC25921CJt3 = EnumC25921CJt.A02;
            EnumC25921CJt enumC25921CJt4 = EnumC25921CJt.A04;
            if (AbstractC12100Xa.A15(AbstractC16250gj.A1H(enumC25921CJt2, enumC25921CJt3, enumC25921CJt4), bsy.A01)) {
                boolean zA15 = AbstractC12100Xa.A15(AbstractC16250gj.A1H(enumC25921CJt2, enumC25921CJt4), bsy.A01);
                boolean z4 = bsy.A05;
                boolean z5 = bsy.A04;
                C24683Bjk c24683Bjk = new C24683Bjk();
                c24683Bjk.A00 = fbUserSession;
                c24683Bjk.A03 = migColorScheme;
                c24683Bjk.A02 = c25687C4h;
                c24683Bjk.A06 = zA15;
                c24683Bjk.A01 = enumC25921CJt;
                c24683Bjk.A05 = z4;
                c24683Bjk.A04 = z5;
                c24390Bf1 = c24683Bjk;
            } else {
                if ((this.A06 && z2) || z3) {
                    i = 2132032769;
                } else if (bsy.A01 == EnumC25921CJt.A05) {
                    i = 2132032770;
                } else if (z2) {
                    i = 2132032768;
                } else if (bsy.A08) {
                    strA08 = null;
                    C24390Bf1 c24390Bf12 = new C24390Bf1();
                    c24390Bf12.A00 = fbUserSession;
                    c24390Bf12.A02 = strA08;
                    c24390Bf12.A01 = migColorScheme;
                    c24390Bf12.A03 = z;
                    c24390Bf1 = c24390Bf12;
                } else {
                    i = 2132032771;
                }
                strA08 = AbstractC480029j.A08(c2h4A0V, i);
                C24390Bf1 c24390Bf122 = new C24390Bf1();
                c24390Bf122.A00 = fbUserSession;
                c24390Bf122.A02 = strA08;
                c24390Bf122.A01 = migColorScheme;
                c24390Bf122.A03 = z;
                c24390Bf1 = c24390Bf122;
            }
        }
        return AbstractC22358AkJ.A0S(c24390Bf1, c41681s6, c2h4A0V, c29xA0f);
    }
}
