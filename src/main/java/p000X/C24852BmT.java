package p000X;

import com.facebook.auth.usersession.FbUserSession;
import com.facebook.common.callercontext.CallerContext;
import com.facebook.mig.scheme.interfaces.MigColorScheme;
import java.util.List;
import redex.C$StoreFenceHelper;

/* renamed from: X.BmT */
/* loaded from: classes6.dex */
public final class C24852BmT extends C1H4 {
    public int A00;
    public int A01;
    public FbUserSession A02;
    public C1GB A03;
    public BOE A04;
    public C197359Ri A05;
    public CLC A06;
    public Integer A07;
    public Integer A08;
    public List A09;
    public boolean A0A;
    public boolean A0B;
    public boolean A0C;
    public boolean A0D;
    public boolean A0E;

    @Override // p000X.C1H4
    public C1GB render(C479229a c479229a) {
        C24724BkP c24724BkP;
        C26T c26tA0H;
        C26T c26tA0F;
        BOE boe;
        C24750yX.A0G(c479229a, 0);
        boolean z = this.A0E;
        if (z && (!this.A0A || this.A0C)) {
            C29Y c29y = C29X.A02;
            C29X c29xA0K = AbstractC165637oT.A0K(C61672qw.A00(C61672qw.A00(null, C0RG.A01, 100.0f, 0), C0RG.A00, 100.0f, 0), AbstractC165607oQ.A0r(0, AbstractC165617oR.A06()), 0, AbstractC22357AkI.A09());
            EnumC49622Gn enumC49622Gn = EnumC49622Gn.FLEX_START;
            C41681s6 c41681s6 = c479229a.A06;
            return AbstractC22354AkF.A0Z(this.A03, c41681s6, AbstractC165627oS.A0V(c41681s6), c29xA0K, enumC49622Gn);
        }
        C41681s6 c41681s62 = c479229a.A06;
        MigColorScheme migColorSchemeA0d = AbstractC22360AkL.A0d(c41681s62, 66204);
        FbUserSession fbUserSession = this.A02;
        C8IE c8ie = (C8IE) AbstractC29061Hl.A06(fbUserSession, 67894);
        if (this.A0B) {
            C29Y c29y2 = C29X.A02;
            C29X c29xA0d = AbstractC165607oQ.A0d(null, AbstractC165607oQ.A0q(C0RG.A01, 100.0f, 0));
            Integer num = C0RG.A00;
            if (!z) {
                C29X c29xA00 = C61682qx.A00(C61672qw.A00(c29xA0d, num, 100.0f, 0), C0RG.A03, 0, AbstractC22357AkI.A09());
                C2H4 c2h4A0V = AbstractC165627oS.A0V(c41681s62);
                c2h4A0V.A00(this.A03);
                C197359Ri c197359Ri = this.A05;
                C24750yX.A0H(c197359Ri, 1, fbUserSession);
                C24416BfR c24416BfR = new C24416BfR();
                c24416BfR.A01 = c197359Ri;
                c24416BfR.A00 = fbUserSession;
                c24416BfR.A02 = false;
                c24416BfR.A03 = false;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                return AbstractC165607oQ.A0a(c24416BfR, c41681s62, c2h4A0V, c29xA00);
            }
            C29X c29xA0K2 = AbstractC165637oT.A0K(C61672qw.A00(c29xA0d, num, 100.0f, 0), AbstractC165607oQ.A0r(0, AbstractC165617oR.A06()), 0, AbstractC22357AkI.A09());
            EnumC49622Gn enumC49622Gn2 = EnumC49622Gn.FLEX_START;
            C2H4 c2h4A0V2 = AbstractC165627oS.A0V(c41681s62);
            c2h4A0V2.A00(this.A03);
            String strA08 = AbstractC480029j.A08(c2h4A0V2, 2132032087);
            C24750yX.A0G(fbUserSession, 3);
            C24272Bd7 c24272Bd7 = new C24272Bd7();
            c24272Bd7.A01 = strA08;
            c24272Bd7.A02 = z;
            c24272Bd7.A00 = fbUserSession;
            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
            c2h4A0V2.A00(c24272Bd7);
            C197359Ri c197359Ri2 = this.A05;
            C24750yX.A0G(c197359Ri2, 1);
            C24416BfR c24416BfR2 = new C24416BfR();
            c24416BfR2.A01 = c197359Ri2;
            c24416BfR2.A00 = fbUserSession;
            c24416BfR2.A02 = true;
            c24416BfR2.A03 = true;
            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
            return AbstractC22354AkF.A0Z(new C22823AsH(c24416BfR2, null), c41681s62, c2h4A0V2, c29xA0K2, enumC49622Gn2);
        }
        if (this.A0C && c8ie.A0G) {
            C29Y c29y3 = C29X.A02;
            C29X c29xA002 = C61682qx.A00(C61672qw.A00(C61672qw.A00(null, C0RG.A01, 100.0f, 0), C0RG.A00, 100.0f, 0), C0RG.A03, 0, AbstractC22357AkI.A09());
            C2H4 c2h4A0V3 = AbstractC165627oS.A0V(c41681s62);
            c2h4A0V3.A00(this.A03);
            return AbstractC165607oQ.A0a(new C24888Bn3(fbUserSession, new EGH(this, 28)), c41681s62, c2h4A0V3, c29xA002);
        }
        boolean z2 = this.A0D;
        C29Y c29y4 = C29X.A02;
        if (z2) {
            return AbstractC165607oQ.A0a(new C24936Bnp(null, EnumC45781zm.A02, migColorSchemeA0d, null), c41681s62, AbstractC165627oS.A0V(c41681s62), C61672qw.A00(C61672qw.A00(null, C0RG.A01, 100.0f, 0), C0RG.A00, 100.0f, 0));
        }
        Integer num2 = C0RG.A01;
        C29X c29xA0O = AbstractC22361AkM.A0O(null, num2, 1);
        C28u c28u = C28u.STRETCH;
        C2H4 c2h4A0V4 = AbstractC165627oS.A0V(c41681s62);
        CLC clc = this.A06;
        if (clc != CLC.A05 || (boe = this.A04) == null) {
            c24724BkP = null;
        } else {
            int i = this.A01;
            int i2 = this.A00;
            List list = this.A09;
            Integer num3 = this.A07;
            Integer num4 = this.A08;
            C24750yX.A0G(fbUserSession, 1);
            c24724BkP = new C24724BkP();
            c24724BkP.A02 = fbUserSession;
            c24724BkP.A04 = boe;
            c24724BkP.A01 = i;
            c24724BkP.A00 = i2;
            c24724BkP.A07 = list;
            c24724BkP.A05 = num3;
            c24724BkP.A06 = num4;
            c24724BkP.A03 = CallerContext.A0B(AbstractC93734aB.A1G(C24724BkP.class).toString());
            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        }
        c2h4A0V4.A00(c24724BkP);
        if (clc == CLC.A04) {
            C41681s6 c41681s63 = c2h4A0V4.A00;
            C2H4 c2h4A0V5 = AbstractC165627oS.A0V(c41681s63);
            C41681s6 c41681s64 = c2h4A0V5.A00;
            C2H4 c2h4A0V6 = AbstractC165627oS.A0V(c41681s64);
            c2h4A0V6.A00(this.A03);
            String strA082 = AbstractC480029j.A08(c2h4A0V6, 2132032087);
            C24750yX.A0G(fbUserSession, 3);
            C24272Bd7 c24272Bd72 = new C24272Bd7();
            c24272Bd72.A01 = strA082;
            c24272Bd72.A02 = z;
            c24272Bd72.A00 = fbUserSession;
            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
            C26T c26tA0H2 = AbstractC165617oR.A0H(c24272Bd72, c41681s64, c2h4A0V6);
            C24127Bam c24127Bam = new C24127Bam();
            c24127Bam.A00 = fbUserSession;
            c24127Bam.A01 = c26tA0H2;
            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
            c26tA0H = AbstractC165617oR.A0H(c24127Bam, c41681s63, c2h4A0V5);
        } else {
            c26tA0H = null;
        }
        c2h4A0V4.A00(c26tA0H);
        if (clc == CLC.A03) {
            C29X c29xA0V = AbstractC22360AkL.A0V(AbstractC165627oS.A0Y(null, num2, new C29707Dx0(37, c2h4A0V4, this)), new C29707Dx0(38, c2h4A0V4, this));
            C41681s6 c41681s65 = c2h4A0V4.A00;
            C2H4 c2h4A0V7 = AbstractC165627oS.A0V(c41681s65);
            EnumC49622Gn enumC49622Gn3 = EnumC49622Gn.FLEX_START;
            C41681s6 c41681s66 = c2h4A0V7.A00;
            C2H4 c2h4A0V8 = AbstractC165627oS.A0V(c41681s66);
            C41681s6 c41681s67 = c2h4A0V8.A00;
            C2GG c2ggA05 = C2GF.A05(c41681s67);
            c2ggA05.A2T(((K4Z) C272118f.A01(115091)).A03(C41681s6.A00(c41681s67), SY2.A5N));
            c2ggA05.A2P(migColorSchemeA0d.BCJ());
            c2ggA05.A10(14.0f);
            c2ggA05.A0R();
            c2ggA05.A2E(true);
            AbstractC165617oR.A1L(c2ggA05, new C29707Dx0(39, c2h4A0V8, this));
            AbstractC165617oR.A17(c2ggA05, c2h4A0V8);
            BZC bzcA05 = C25466Bx4.A05(c41681s67);
            bzcA05.A2P(fbUserSession);
            bzcA05.A2Q(AbstractC480029j.A08(c2h4A0V8, 2132032080));
            bzcA05.A0G();
            c2h4A0V8.A00(bzcA05.A2N());
            c2h4A0V7.A00(C2H5.A0M(c41681s66, c2h4A0V8, null, enumC49622Gn3));
            C2HE c2heA0n = AbstractC165607oQ.A0n(c41681s66, migColorSchemeA0d, 0);
            AbstractC165607oQ.A1S(c2heA0n, c2h4A0V7, 2132032079);
            c2heA0n.A0y(14.0f);
            c2heA0n.A0x(4.0f);
            c2heA0n.A0P();
            c2heA0n.A2T();
            c2heA0n.A2c();
            C2H4 c2h4A0P = AbstractC22360AkL.A0P(c2heA0n.A2N(), c41681s66, c2h4A0V7);
            C41681s6 c41681s68 = c2h4A0P.A00;
            C2Sd c2SdA05 = C2SV.A05(c41681s68);
            AbstractC22358AkJ.A1L(new C2SW(), new C2SY(new C44241wy(null, null, null, EnumC44251wz.A03, null, null, 2.0f, 0, 0, 0, false, false, false, false, false), null, null, false, false), c2SdA05);
            c2SdA05.A2a(true);
            AbstractC22352AkD.A1I(c41681s68);
            C25598BzC c25598BzC = new C25598BzC();
            c25598BzC.A00 = fbUserSession;
            c25598BzC.A01 = this.A09;
            AbstractC22358AkJ.A1K(c25598BzC, c2SdA05, 0);
            AbstractC165627oS.A1G(c2SdA05.A2N(), c41681s66, c2h4A0P, c2h4A0V7);
            c26tA0F = C2H5.A0F(c41681s65, c2h4A0V7, c29xA0V);
        } else {
            c26tA0F = null;
        }
        c2h4A0V4.A00(c26tA0F);
        c2h4A0V4.A00(clc == null ? C2H5.A00(c2h4A0V4.A00) : null);
        return C2H5.A0J(c41681s62, c2h4A0V4, c29xA0O, c28u, c28u);
    }
}
