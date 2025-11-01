package p000X;

import com.facebook.auth.usersession.FbUserSession;
import com.facebook.mig.scheme.interfaces.MigColorScheme;
import java.util.List;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import redex.C$StoreFenceHelper;

/* renamed from: X.BsI, reason: case insensitive filesystem */
/* loaded from: classes6.dex */
public final class C25206BsI extends C1H4 {
    public final C2ON A00;
    public final D8F A01;
    public final BQL A02;
    public final MigColorScheme A03;
    public final String A04;
    public final Function0 A05;
    public final Function0 A06;
    public final Function0 A07;
    public final boolean A08;
    public final FbUserSession A09;
    public final BTQ A0A;
    public final C45441zC A0B;
    public final AbstractC27651CzM A0C;
    public final C34781ei A0D;
    public final String A0E;
    public final String A0F;
    public final Function0 A0G;
    public final Function1 A0H;

    public C25206BsI(C2ON c2on, FbUserSession fbUserSession, BTQ btq, C45441zC c45441zC, AbstractC27651CzM abstractC27651CzM, D8F d8f, BQL bql, C34781ei c34781ei, MigColorScheme migColorScheme, String str, String str2, String str3, Function0 function0, Function0 function02, Function0 function03, Function0 function04, Function1 function1, boolean z) {
        AbstractC165637oT.A1P(fbUserSession, migColorScheme, c45441zC);
        C18O.A1Q(c34781ei, 5, d8f);
        this.A09 = fbUserSession;
        this.A03 = migColorScheme;
        this.A0E = str;
        this.A0B = c45441zC;
        this.A0D = c34781ei;
        this.A02 = bql;
        this.A0A = btq;
        this.A0C = abstractC27651CzM;
        this.A01 = d8f;
        this.A04 = str2;
        this.A00 = c2on;
        this.A0F = str3;
        this.A08 = z;
        this.A0G = function0;
        this.A0H = function1;
        this.A07 = function02;
        this.A06 = function03;
        this.A05 = function04;
    }

    private final C26T A05(InterfaceC881248q interfaceC881248q, String str, String str2) {
        C24985Boc c24985Boc;
        C41681s6 c41681s6AgU = interfaceC881248q.AgU();
        C2H4 c2h4A0V = AbstractC165627oS.A0V(c41681s6AgU);
        if (str != null) {
            MigColorScheme migColorScheme = this.A03;
            C29T c29t = C29T.A07;
            C29V c29v = C29V.A09;
            C29Y c29y = C29X.A02;
            c24985Boc = new C24985Boc(C61672qw.A00(AbstractC22362AkN.A0Q(C61682qx.A00(null, C0RG.A1O, 0, C18O.A05(EnumC45451zD.A04)), 24.0d, 0), C0RG.A0C, 0.0f, 1), c29v, c29t, migColorScheme, str);
        } else {
            c24985Boc = null;
        }
        c2h4A0V.A00(c24985Boc);
        MigColorScheme migColorScheme2 = this.A03;
        C29T c29t2 = C29T.A02;
        return AbstractC165617oR.A0H(new C24985Boc(C61672qw.A00(AbstractC22362AkN.A0X(null, AbstractC165607oQ.A0s(C0RG.A0G, 0, AbstractC22357AkI.A06()), 0, AbstractC165627oS.A0B()), C0RG.A0C, 0.0f, 1), C29V.A0B, c29t2, migColorScheme2, str2), c41681s6AgU, c2h4A0V);
    }

    /* JADX WARN: Removed duplicated region for block: B:40:0x011a  */
    /* JADX WARN: Removed duplicated region for block: B:80:0x0334 A[PHI: r9 r19
      0x0334: PHI (r9v1 java.util.List) = (r9v0 java.util.List), (r9v3 java.util.List) binds: [B:77:0x0327, B:79:0x0332] A[DONT_GENERATE, DONT_INLINE]
      0x0334: PHI (r19v1 java.util.List) = (r19v0 java.util.List), (r19v3 java.util.List) binds: [B:77:0x0327, B:79:0x0332] A[DONT_GENERATE, DONT_INLINE]] */
    @Override // p000X.C1H4
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public C1GB render(C479229a c479229a) {
        boolean z;
        String str;
        String str2;
        C1GB c1gbA2N;
        C22456Alw c22456Alw;
        BSa bSa;
        String str3;
        C24750yX.A0G(c479229a, 0);
        BQL bql = this.A02;
        List list = null;
        C23960BSx c23960BSx = null;
        C2JI.A00(c479229a, C29683Dwc.A01(this, 40), new Object[]{bql != null ? Boolean.valueOf(bql.A07) : null});
        int iA05 = C18O.A08(AbstractC480329m.A00(c479229a)).widthPixels - AbstractC165637oT.A05(c479229a, 48.0d);
        C2JG c2jgA00 = C2JB.A00(c479229a, C29202Don.A00);
        C2JG c2jgA002 = C2JB.A00(c479229a, C29203Doo.A00);
        long jA07 = AnonymousClass001.A07(c2jgA002.A00());
        C2JG c2jgA003 = C2JB.A00(c479229a, C29201Dom.A00);
        C2JG c2jgA004 = C2JB.A00(c479229a, C29204Dop.A00);
        CJH cjh = bql != null ? bql.A00 : null;
        CJH cjh2 = CJH.A03;
        if (cjh == cjh2 && AnonymousClass001.A07(c2jgA002.A00()) == 0) {
            c2jgA002.A05(C29771DyE.A00);
            c2jgA003.A05(C29772DyF.A00);
        } else if ((bql == null || bql.A00 != cjh2) && (AnonymousClass001.A07(c2jgA002.A00()) > 0 || AbstractC22358AkJ.A02(c2jgA00) > 0.0f)) {
            c2jgA002.A05(C29773DyG.A00);
            c2jgA00.A05(C29774DyH.A00);
            c2jgA003.A05(C29775DyI.A00);
        }
        AbstractC51102Nw.A00(c479229a, new C43330KdX(c2jgA00, null, 7, jA07), C18N.A1a(jA07));
        if (AbstractC22358AkJ.A02(c2jgA00) > 0.5f && c2jgA003.A00() == EnumC25911CJj.A03) {
            c2jgA003.A05(C29776DyJ.A00);
        } else if (AbstractC22358AkJ.A02(c2jgA00) > 0.25f && c2jgA003.A00() == EnumC25911CJj.A02) {
            c2jgA003.A05(C29777DyK.A00);
        }
        int iOrdinal = ((EnumC25911CJj) c2jgA003.A00()).ordinal();
        String strA09 = iOrdinal != 1 ? iOrdinal != 2 ? iOrdinal != 3 ? (bql == null || (str3 = bql.A02) == null) ? null : AbstractC480029j.A09(c479229a, str3, 2132018405) : AbstractC480029j.A08(c479229a, 2132018399) : AbstractC480029j.A08(c479229a, 2132018398) : AbstractC480029j.A08(c479229a, 2132018397);
        String strA08 = ((EnumC25911CJj) c2jgA003.A00()).ordinal() == 0 ? AbstractC480029j.A08(c479229a, 2132018404) : AbstractC480029j.A08(c479229a, 2132018396);
        C29Y c29y = C29X.A02;
        MigColorScheme migColorScheme = this.A03;
        int iBHB = migColorScheme.BHB();
        Integer num = C0RG.A00;
        C29X c29xA00 = C61672qw.A00(AbstractC165637oT.A0Q(null, num, iBHB, 2), num, 100.0f, 0);
        Integer num2 = C0RG.A01;
        C29X c29xA002 = C61672qw.A00(c29xA00, num2, 100.0f, 0);
        C41681s6 c41681s6 = c479229a.A06;
        CJH cjh3 = null;
        C2H4 c2h4A0V = AbstractC165627oS.A0V(c41681s6);
        String strA082 = AbstractC480029j.A08(c2h4A0V, 2132034310);
        CJH cjh4 = bql != null ? bql.A00 : null;
        CJH cjh5 = CJH.A04;
        EnumC34121dP enumC34121dP = cjh4 != cjh5 ? EnumC34121dP.A03 : EnumC34121dP.A02;
        C28261DSh c28261DShA00 = C28261DSh.A00(this, 25);
        if (bql != null) {
            z = bql.A00 == cjh5;
        }
        List list2 = null;
        c2h4A0V.A00(new C25126Bqt(null, migColorScheme, EnumC93924aW.A02, enumC34121dP, c28261DShA00, null, strA082, null, 0, true, z, false, true));
        if (bql != null) {
            cjh3 = bql.A00;
        }
        if (cjh3 == CJH.A02) {
            D8F d8f = this.A01;
            long jA0A = AbstractC22360AkL.A0A(this.A04);
            C2ON c2on = this.A00;
            String str4 = this.A0F;
            C62112rg c62112rgA0A = C18O.A0A(C273418w.A03(d8f.A00), "gen_ai_studio_msgr_creation_client_event");
            if (c62112rgA0A.isSampled()) {
                AbstractC22361AkM.A15(c2on, c62112rgA0A, "edit_ai_details_screen_shown", str4);
                AbstractC22362AkN.A1J(c62112rgA0A, "remixed_from_persona_id", String.valueOf(jA0A), C18N.A17("flow_type", "remix"));
                AbstractC22359AkK.A1G(c62112rgA0A);
            }
            int[] iArr = C25239Bsr.A0O;
            FbUserSession fbUserSession = this.A09;
            AbstractC27651CzM abstractC27651CzM = this.A0C;
            if (abstractC27651CzM == null) {
                throw AnonymousClass001.A0O();
            }
            BTQ btq = this.A0A;
            if (btq != null) {
                c22456Alw = (C22456Alw) btq.A00;
                bSa = (BSa) btq.A01;
                c23960BSx = (C23960BSx) btq.A02;
            } else {
                c22456Alw = null;
                bSa = null;
            }
            EnumC25885CIf enumC25885CIf = EnumC25885CIf.A02;
            C34781ei c34781ei = this.A0D;
            c1gbA2N = new C25239Bsr(c2on, fbUserSession, this.A0B, c22456Alw, bSa, c23960BSx, enumC25885CIf, abstractC27651CzM, migColorScheme, "CUSTOM_AI", str4, C29200Dol.A00, C18N.A08(C34781ei.A03(c34781ei, fbUserSession), 72623125266957585L), C18N.A08(C34781ei.A03(c34781ei, fbUserSession), 72623125267088659L), C18N.A08(C34781ei.A03(c34781ei, fbUserSession), 72623125267023122L), true, false, this.A08, false, false, C18N.A1X(AbstractC22359AkK.A0k(c34781ei, fbUserSession), 72341650291826076L), true, C18N.A1X(C1CO.A05(fbUserSession), 72340890083334277L));
        } else {
            if ((bql != null ? bql.A00 : null) == cjh2) {
                float fA02 = AbstractC22358AkJ.A02(c2jgA00);
                IP4 ip4 = null;
                if (bql != null && bql.A00 == cjh2) {
                    ip4 = new IP4(this.A08 ? EnumC39938IxL.A02 : EnumC39938IxL.A04, new C45441zC(Float.valueOf(fA02)), C0RG.A0C, AbstractC480029j.A08(c2h4A0V, 2132018400));
                }
                c2h4A0V.A00(ip4);
                c2h4A0V.A00(A05(c2h4A0V, strA09, strA08));
                C45441zC c45441zC = this.A0B;
                boolean z2 = this.A08;
                EnumC25911CJj enumC25911CJj = (EnumC25911CJj) c2jgA003.A00();
                String str5 = this.A0E;
                String str6 = bql.A02;
                String str7 = bql.A01;
                String str8 = bql.A03;
                C29X c29xA0K = AbstractC22363AkO.A0K(C61692qy.A01(AbstractC22361AkM.A0M(null, AbstractC165607oQ.A0s(num, 0, iA05 | 9221401712017801216L), num2, 100.0f, 0), num, C28u.CENTER, 1), EnumC45451zD.A08, 0);
                C18O.A1N(c45441zC, 2, enumC25911CJj);
                C25192Brx c25192Brx = new C25192Brx();
                c25192Brx.A03 = migColorScheme;
                c25192Brx.A00 = c45441zC;
                c25192Brx.A08 = z2;
                c25192Brx.A09 = true;
                c25192Brx.A02 = enumC25911CJj;
                c25192Brx.A04 = str5;
                c25192Brx.A06 = str6;
                c25192Brx.A05 = str7;
                c25192Brx.A07 = str8;
                c25192Brx.A01 = c29xA0K;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                c1gbA2N = c25192Brx;
            } else {
                C41681s6 c41681s62 = c2h4A0V.A00;
                C22826AsK c22826AsKA05 = C22827AsL.A05(c41681s62);
                C29X c29xA0Q = AbstractC165647oU.A0Q(AbstractC165637oT.A0Q(null, num, migColorScheme.BHB(), 2), num, num2, 100.0f, 0);
                String str9 = null;
                C2H4 c2h4A0V2 = AbstractC165627oS.A0V(c41681s62);
                c2h4A0V2.A00(A05(c2h4A0V2, strA09, strA08));
                C45441zC c45441zC2 = this.A0B;
                boolean z3 = this.A08;
                EnumC25911CJj enumC25911CJj2 = (EnumC25911CJj) c2jgA003.A00();
                String str10 = this.A0E;
                if (bql != null) {
                    str = bql.A02;
                    str2 = bql.A01;
                    str9 = bql.A03;
                } else {
                    str = null;
                    str2 = null;
                }
                C29X c29xA0I = AbstractC22363AkO.A0I(C61692qy.A01(AbstractC22361AkM.A0M(null, AbstractC165607oQ.A0s(num, 0, iA05 | 9221401712017801216L), num2, 100.0f, 0), num, C28u.CENTER, 1), EnumC45451zD.A08, 0);
                C18O.A1N(c45441zC2, 2, enumC25911CJj2);
                C25192Brx c25192Brx2 = new C25192Brx();
                c25192Brx2.A03 = migColorScheme;
                c25192Brx2.A00 = c45441zC2;
                c25192Brx2.A08 = z3;
                c25192Brx2.A09 = false;
                c25192Brx2.A02 = enumC25911CJj2;
                c25192Brx2.A04 = str10;
                c25192Brx2.A06 = str;
                c25192Brx2.A05 = str2;
                c25192Brx2.A07 = str9;
                c25192Brx2.A01 = c29xA0I;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                c2h4A0V2.A00(c25192Brx2);
                int[] iArr2 = Bs6.A0D;
                FbUserSession fbUserSession2 = this.A09;
                if (bql != null) {
                    list = bql.A05;
                    list2 = bql.A04;
                    boolean z4 = bql.A06;
                    D8F d8f2 = this.A01;
                    String str11 = this.A04;
                    C2ON c2on2 = this.A00;
                    Function0 function0 = this.A0G;
                    C22403Al3 c22403Al3A02 = C22403Al3.A02(c2h4A0V2, c2jgA004, 36);
                    C24750yX.A0G(fbUserSession2, 1);
                    AbstractC165617oR.A1V(d8f2, 8, function0);
                    Bs6 bs6 = new Bs6();
                    bs6.A01 = fbUserSession2;
                    bs6.A04 = migColorScheme;
                    bs6.A02 = c45441zC2;
                    bs6.A0B = z3;
                    bs6.A07 = list;
                    bs6.A06 = list2;
                    bs6.A0A = z4;
                    bs6.A03 = d8f2;
                    bs6.A05 = str11;
                    bs6.A00 = c2on2;
                    bs6.A08 = function0;
                    bs6.A09 = c22403Al3A02;
                    C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                    c2h4A0V2.A00(bs6);
                    C57162hE c57162hE = (C57162hE) c2jgA004.A00();
                    Function1 function1 = this.A0H;
                    AbstractC93754aD.A1M(c57162hE, function1);
                    C24578Bi3 c24578Bi3 = new C24578Bi3();
                    c24578Bi3.A03 = migColorScheme;
                    c24578Bi3.A02 = d8f2;
                    c24578Bi3.A04 = str11;
                    c24578Bi3.A00 = c2on2;
                    c24578Bi3.A01 = c57162hE;
                    c24578Bi3.A05 = function1;
                    c22826AsKA05.A2R(AbstractC22358AkJ.A0S(c24578Bi3, c41681s62, c2h4A0V2, c29xA0Q));
                    c22826AsKA05.A01.A09 = true;
                    c22826AsKA05.A1B(0);
                    c1gbA2N = c22826AsKA05.A2N();
                }
            }
        }
        return AbstractC165607oQ.A0Y(c1gbA2N, c41681s6, c2h4A0V, c29xA002);
    }
}
