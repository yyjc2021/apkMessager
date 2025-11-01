package p000X;

import android.content.Context;
import android.graphics.Color;
import android.text.InputFilter;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.auth.usersession.manager.FbUserSessionImpl;
import com.facebook.common.dextricks.Constants;
import com.facebook.mig.scheme.interfaces.MigColorScheme;
import com.facebook.orca.R$dimen.C01882;
import com.facebook.orca.R$drawable.C01903;
import com.google.common.collect.ImmutableList;
import java.util.BitSet;
import java.util.Iterator;
import java.util.Map;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import redex.C$StoreFenceHelper;

/* renamed from: X.Bsr */
/* loaded from: classes6.dex */
public final class C25239Bsr extends C1H4 {
    public final int A00;
    public final int A01;
    public final int A02;
    public final C2ON A03;
    public final FbUserSession A04;
    public final C45441zC A05;
    public final C22456Alw A06;
    public final BSa A07;
    public final C23960BSx A08;
    public final EnumC25885CIf A09;
    public final AbstractC27651CzM A0A;
    public final MigColorScheme A0B;
    public final String A0C;
    public final String A0D;
    public final Function0 A0E;
    public final boolean A0F;
    public final boolean A0G;
    public final boolean A0H;
    public final boolean A0I;
    public final boolean A0J;
    public final boolean A0K;
    public final boolean A0L;
    public final boolean A0M;
    public static final int[] A0O = AbstractC22363AkO.A1b();
    public static final int[] A0N = {Color.parseColor("#02165E"), Color.parseColor("#350152"), Color.parseColor("#410036")};

    public C25239Bsr(C2ON c2on, FbUserSession fbUserSession, C45441zC c45441zC, C22456Alw c22456Alw, BSa bSa, C23960BSx c23960BSx, EnumC25885CIf enumC25885CIf, AbstractC27651CzM abstractC27651CzM, MigColorScheme migColorScheme, String str, String str2, Function0 function0, int i, int i2, int i3, boolean z, boolean z2, boolean z3, boolean z4, boolean z5, boolean z6, boolean z7, boolean z8) {
        C18P.A1I(fbUserSession, migColorScheme);
        AbstractC165617oR.A1W(enumC25885CIf, 7, c45441zC);
        this.A04 = fbUserSession;
        this.A0B = migColorScheme;
        this.A0A = abstractC27651CzM;
        this.A06 = c22456Alw;
        this.A07 = bSa;
        this.A08 = c23960BSx;
        this.A09 = enumC25885CIf;
        this.A0L = z;
        this.A00 = i;
        this.A01 = i2;
        this.A02 = i3;
        this.A05 = c45441zC;
        this.A0C = str;
        this.A0G = z2;
        this.A0M = z3;
        this.A0J = z4;
        this.A0K = z5;
        this.A0E = function0;
        this.A0F = z6;
        this.A0H = z7;
        this.A0I = z8;
        this.A03 = c2on;
        this.A0D = str2;
    }

    private final C26T A05(C57162hE c57162hE, InterfaceC881248q interfaceC881248q, String str, String str2, Function1 function1, int i, int i2) {
        C26T c26tA0I;
        String str3 = str2;
        C41681s6 c41681s6AgU = interfaceC881248q.AgU();
        C24073BZu c24073BZuA05 = C25502Bxe.A05(c41681s6AgU);
        c24073BZuA05.A2U(this.A04);
        c24073BZuA05.A01.A02 = Constants.LOAD_RESULT_DEX2OAT_CLASSPATH_SET;
        c24073BZuA05.A2W(EnumC25925CJx.A02);
        c24073BZuA05.A2b(true);
        C24073BZu.A0B(c24073BZuA05, C29967E3i.A00(function1, 8));
        c24073BZuA05.A2Z(str);
        if (str2 == null) {
            str3 = "";
        }
        c24073BZuA05.A2Y(str3);
        C22456Alw c22456Alw = this.A06;
        c24073BZuA05.A01.A0P = (c22456Alw == null || c22456Alw.A0T) ? false : true;
        c24073BZuA05.A2X(this.A0B);
        c24073BZuA05.A2P(i);
        c24073BZuA05.A1m(c57162hE);
        c24073BZuA05.A2S(new InputFilter.LengthFilter(i));
        c24073BZuA05.A2R(i2);
        C25502Bxe c25502BxeA2N = c24073BZuA05.A2N();
        C24750yX.A0C(c25502BxeA2N);
        if (c22456Alw == null || c22456Alw.A0T) {
            C29Y c29y = C29X.A02;
            C29X c29xA01 = C61692qy.A01(null, C0RG.A0Y, C2GD.ABSOLUTE, 1);
            long jA04 = AbstractC22352AkD.A04(AbstractC165607oQ.A02(EnumC45451zD.A06) + 11.0f);
            Integer num = C0RG.A0j;
            C29X c29xA00 = C61682qx.A00(c29xA01, num, 1, jA04);
            C28u c28u = C28u.CENTER;
            Integer num2 = C0RG.A00;
            c26tA0I = AbstractC22355AkG.A0I(A07(this.A05), c41681s6AgU, AbstractC165627oS.A0V(c41681s6AgU), AbstractC165637oT.A0J(AbstractC165637oT.A0O(AbstractC22363AkO.A0J(AbstractC22362AkN.A0a(c29xA00, AbstractC165607oQ.A0t(num2, c28u, 1), num2, 0), EnumC45451zD.A03, 0), num, 296.0d, 0), 11.0d, 0));
        } else {
            c26tA0I = null;
        }
        C29Y c29y2 = C29X.A02;
        return AbstractC165607oQ.A0Y(c26tA0I, c41681s6AgU, AbstractC22360AkL.A0O(c25502BxeA2N, c41681s6AgU), C61672qw.A00(AbstractC22362AkN.A0Y(C61682qx.A00(null, C0RG.A0G, 0, AbstractC22359AkK.A07()), AbstractC22353AkE.A0m(0, C18O.A05(EnumC45451zD.A07)), 0, C18O.A05(EnumC45451zD.A04)), C0RG.A01, 0.3f, 1));
    }

    /* JADX WARN: Removed duplicated region for block: B:43:0x0060  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private final AnonymousClass271 A06(InterfaceC881248q interfaceC881248q, boolean z) {
        String strA08;
        C22456Alw c22456Alw = this.A06;
        boolean zA1W = C18O.A1W(this.A09, EnumC25885CIf.A02);
        C29Y c29y = C29X.A02;
        C29X c29xA0Y = AbstractC165627oS.A0Y(null, C0RG.A0Y, new C22409Al9(0, this, zA1W));
        C41681s6 c41681s6AgU = interfaceC881248q.AgU();
        C2H4 c2h4A0V = AbstractC165627oS.A0V(c41681s6AgU);
        int i = zA1W ? 2132031084 : 2132031083;
        EnumC34131dQ enumC34131dQ = EnumC34131dQ.A0E;
        UBW drb = new DRB(this, zA1W, z);
        if (c22456Alw == null) {
            strA08 = AbstractC480029j.A08(c2h4A0V, 2132022474);
        } else if (c22456Alw.A0M && c22456Alw.A0K) {
            strA08 = AbstractC480029j.A08(c2h4A0V, 2132022475);
        } else {
            C194979Hm c194979Hm = c22456Alw.A00;
            if (c194979Hm != null && c194979Hm.A01 && zA1W) {
                strA08 = AbstractC480029j.A08(c2h4A0V, 2132022475);
            }
        }
        return AbstractC165617oR.A0J(A08(enumC34131dQ, c2h4A0V, drb, strA08, null, i, false), c41681s6AgU, c2h4A0V, c29xA0Y);
    }

    private final C25276Btd A07(C45441zC c45441zC) {
        return new C25276Btd(c45441zC, this.A0B, this.A0M ? A0N : A0O, 11.0f);
    }

    private final C5EL A08(EnumC34131dQ enumC34131dQ, InterfaceC881248q interfaceC881248q, UBW ubw, String str, String str2, int i, boolean z) {
        MigColorScheme migColorScheme = this.A0B;
        C1083656w c1083656wA00 = AbstractC27822D5y.A00(enumC34131dQ, migColorScheme, "");
        AbstractC22354AkF.A1U(c1083656wA00, interfaceC881248q, i);
        c1083656wA00.A07(str2);
        c1083656wA00.A06(A09(migColorScheme, str, AbstractC480029j.A08(interfaceC881248q, i), AbstractC49292Ff.A00(AbstractC22356AkH.A08(interfaceC881248q)), z));
        c1083656wA00.A05(migColorScheme);
        AnonymousClass574 anonymousClass574A0j = AbstractC22362AkN.A0j(c1083656wA00);
        FbUserSession fbUserSession = this.A04;
        return C5E0.A00(fbUserSession, C1087858z.A00(fbUserSession, interfaceC881248q.AgU(), anonymousClass574A0j), AbstractC22364AkP.A0V(ubw, migColorScheme));
    }

    /* JADX WARN: Removed duplicated region for block: B:32:0x0023  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private final ImmutableList A09(MigColorScheme migColorScheme, String str, String str2, boolean z, boolean z2) {
        Object objA00;
        ImmutableList.Builder builder = ImmutableList.builder();
        if (str != null) {
            builder.add((Object) new C5BU(C29V.A0B, C29T.A09, migColorScheme, str, C01882._name_removed__res_0x7f19009c));
        }
        if (z2) {
            C22456Alw c22456Alw = this.A06;
            if (c22456Alw != null) {
                boolean z3 = c22456Alw.A0R;
                if (str2 == null) {
                    throw C18N.A0j();
                }
                objA00 = D12.A00(migColorScheme, str2, "", z3);
            }
        } else {
            objA00 = AbstractC22601AoK.A00(z ? EnumC34131dQ.A1t : EnumC34131dQ.A1u, EnumC45771zl.SIZE_32, EnumC45781zm.A0K, migColorScheme, "");
        }
        return AbstractC22358AkJ.A0r(builder, objA00);
    }

    private final boolean A0A() {
        C22381Akh c22381Akh;
        Object next;
        C22456Alw c22456Alw = this.A06;
        if (c22456Alw == null || (c22381Akh = c22456Alw.A03) == null) {
            return false;
        }
        Object obj = c22381Akh.A06;
        Iterator itA12 = AnonymousClass001.A12((Map) c22381Akh.A01);
        while (true) {
            if (!itA12.hasNext()) {
                next = null;
                break;
            }
            next = itA12.next();
            if (((Map.Entry) next).getValue() == obj) {
                break;
            }
        }
        Map.Entry entry = (Map.Entry) next;
        return "PUBLIC".equalsIgnoreCase(entry != null ? (String) entry.getKey() : null);
    }

    public static final boolean A0B(C25239Bsr c25239Bsr) {
        String str = c25239Bsr.A0C;
        return (str != null && C24750yX.A0W("CUSTOM_AI", 1, str)) || C24750yX.areEqual(str, "REMIXED_AI");
    }

    private final boolean A0C(C22456Alw c22456Alw) {
        if (c22456Alw == null || !c22456Alw.A0L) {
            return false;
        }
        AbstractC18840mw abstractC18840mw = (AbstractC18840mw) C272118f.A01(16709);
        if (abstractC18840mw.A01("com.facebook.katana", 0) == null && abstractC18840mw.A01(AnonymousClass000.A00(28), 0) == null) {
            return false;
        }
        return ((C34162G9z) C272118f.A01(101211)).A00(((FbUserSessionImpl) this.A04).A02).A05 && A0A() && this.A09 == EnumC25885CIf.A03;
    }

    /* JADX WARN: Removed duplicated region for block: B:221:0x011c  */
    /* JADX WARN: Removed duplicated region for block: B:258:0x02e7  */
    /* JADX WARN: Removed duplicated region for block: B:263:0x02fa  */
    /* JADX WARN: Removed duplicated region for block: B:275:0x0332  */
    /* JADX WARN: Removed duplicated region for block: B:301:0x0426  */
    /* JADX WARN: Removed duplicated region for block: B:306:0x0439  */
    /* JADX WARN: Removed duplicated region for block: B:335:0x04e3  */
    @Override // p000X.C1H4
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public C1GB render(C479229a c479229a) throws NumberFormatException {
        boolean z;
        float f;
        int i;
        boolean z2;
        C26T c26tA03;
        C22766ArI c22766ArIA2N;
        String str;
        String str2;
        String str3;
        C194979Hm c194979Hm;
        C22454Alu c22454Alu;
        BTM btm;
        C93954aZ c93954aZA09;
        DBA dbaA02;
        String str4;
        C57162hE c57162hE = (C57162hE) C2J4.A00(c479229a, C29152Dnz.A00, AbstractC22352AkD.A1b(c479229a));
        C57162hE c57162hE2 = (C57162hE) C2J4.A00(c479229a, C29153Do0.A00, new Object[0]);
        C57162hE c57162hE3 = (C57162hE) C2J4.A00(c479229a, C29151Dny.A00, new Object[0]);
        C34781ei c34781eiA0U = AbstractC22359AkK.A0U();
        C34801ek c34801ek = (C34801ek) C272118f.A01(66034);
        D8F d8f = (D8F) AbstractC272018e.A05(82352);
        C22456Alw c22456Alw = this.A06;
        if (c22456Alw != null) {
            String str5 = c22456Alw.A0E;
            if (str5 != null) {
                C2JI.A00(c479229a, new C43376KeO(c57162hE, c479229a, str5, 5), new Object[]{str5});
            }
            String str6 = c22456Alw.A0F;
            if (str6 != null) {
                C2JI.A00(c479229a, new C43376KeO(c57162hE2, c479229a, str6, 6), new Object[]{str6});
            }
            BTM btm2 = c22456Alw.A06;
            if (btm2 != null && (str4 = btm2.A03) != null) {
                C2JI.A00(c479229a, new C43376KeO(c57162hE3, c479229a, str4, 7), new Object[]{str4});
            }
        }
        C29Y c29y = C29X.A02;
        Integer num = C0RG.A01;
        C25098BqR c25098BqR = null;
        C29X c29xA0d = AbstractC165607oQ.A0d(null, AbstractC22355AkG.A0f(num, 0));
        MigColorScheme migColorScheme = this.A0B;
        int iBHB = migColorScheme.BHB();
        Integer num2 = C0RG.A00;
        C29X c29xA01 = C61692qy.A01(c29xA0d, num2, AbstractC165607oQ.A0f(iBHB), 2);
        C41681s6 c41681s6 = c479229a.A06;
        C2H4 c2h4A0V = AbstractC165627oS.A0V(c41681s6);
        C29X c29xA0O = AbstractC22361AkM.A0O(null, num, 1);
        EnumC25885CIf enumC25885CIf = this.A09;
        EnumC25885CIf enumC25885CIf2 = EnumC25885CIf.A02;
        C29X c29xA0G = AbstractC22362AkN.A0G(c29xA0O, enumC25885CIf == enumC25885CIf2 ? 60.0d : 0.0d, 0);
        long jA04 = AbstractC165617oR.A04();
        C29X c29xA00 = C61672qw.A00(null, num2, 100.0f, 0);
        C41681s6 c41681s62 = c2h4A0V.A00;
        C2H4 c2h4A0V2 = AbstractC165627oS.A0V(c41681s62);
        boolean z3 = this.A0H;
        if (!z3) {
            if (enumC25885CIf == EnumC25885CIf.A03) {
                int i2 = AbstractC93944aY.A00;
                dbaA02 = DBA.A01(c2h4A0V2, 2132018423);
                dbaA02.A02 = migColorScheme;
                DBA.A07(dbaA02, this, 4);
                dbaA02.A05 = this.A0A.A0M();
            } else if (this.A0J) {
                int i3 = AbstractC93944aY.A00;
                dbaA02 = DBA.A02(c2h4A0V2, 2132018412);
                DBA.A06(dbaA02, c2h4A0V2, 2132018413);
                dbaA02.A02 = migColorScheme;
                DBA.A07(dbaA02, this, 5);
            } else {
                c93954aZA09 = null;
                C93934aX c93934aXA0f = AbstractC22360AkL.A0f(c2h4A0V2.A00, migColorScheme, false);
                c93934aXA0f.A2b(this.A0K);
                AbstractC22354AkF.A1W(c93934aXA0f, c2h4A0V2, enumC25885CIf == enumC25885CIf2 ? 2132018425 : 2132018364);
                C28261DSh.A03(c93934aXA0f, this, 5);
                AbstractC22359AkK.A1M(c2h4A0V2, c93934aXA0f, c93954aZA09);
            }
            c93954aZA09 = dbaA02.A09();
            C93934aX c93934aXA0f2 = AbstractC22360AkL.A0f(c2h4A0V2.A00, migColorScheme, false);
            c93934aXA0f2.A2b(this.A0K);
            AbstractC22354AkF.A1W(c93934aXA0f2, c2h4A0V2, enumC25885CIf == enumC25885CIf2 ? 2132018425 : 2132018364);
            C28261DSh.A03(c93934aXA0f2, this, 5);
            AbstractC22359AkK.A1M(c2h4A0V2, c93934aXA0f2, c93954aZA09);
        }
        C41681s6 c41681s63 = c2h4A0V2.A00;
        Context contextA08 = AbstractC22353AkE.A08(c41681s63.A0C);
        FbUserSession fbUserSession = this.A04;
        AbstractC27651CzM abstractC27651CzM = this.A0A;
        BSa bSa = this.A07;
        C45441zC c45441zC = this.A05;
        boolean zA0B = A0B(this);
        boolean zA1E = enumC25885CIf == enumC25885CIf2 ? c34781eiA0U.A1E(fbUserSession) : C18N.A1X(AbstractC22359AkK.A0k(c34781eiA0U, fbUserSession), 72341650291367317L);
        C18O.A1M(fbUserSession, 2, abstractC27651CzM);
        AbstractC22360AkL.A1P(c45441zC, c34801ek);
        C24750yX.A0G(enumC25885CIf, 10);
        C25197Bs2 c25197Bs2 = new C25197Bs2();
        c25197Bs2.A00 = contextA08;
        c25197Bs2.A01 = fbUserSession;
        c25197Bs2.A07 = migColorScheme;
        c25197Bs2.A05 = abstractC27651CzM;
        c25197Bs2.A03 = bSa;
        c25197Bs2.A02 = c45441zC;
        c25197Bs2.A06 = c34801ek;
        c25197Bs2.A08 = zA0B;
        c25197Bs2.A09 = zA1E;
        c25197Bs2.A04 = enumC25885CIf;
        c25197Bs2.A0A = z3;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        c2h4A0V2.A00(c25197Bs2);
        if (A0B(this)) {
            boolean zA1E2 = enumC25885CIf == enumC25885CIf2 ? c34781eiA0U.A1E(fbUserSession) : C18N.A1X(AbstractC22353AkE.A0i(c34781eiA0U), 72341650291367317L);
            if (C18N.A1X(AbstractC22353AkE.A0i(c34781eiA0U), 72341650292219296L) && !zA1E2) {
                C22934Au6 c22934Au6A05 = C22933Au5.A05(c41681s63);
                c22934Au6A05.A2R(migColorScheme);
                C22934Au6.A08(c22934Au6A05, c2h4A0V2, 2132018475);
                c22934Au6A05.A2Q(DFG.A00(this, 7));
                c22934Au6A05.A0G();
                AbstractC93744aC.A1D(c22934Au6A05, EnumC45451zD.A03);
                AbstractC165617oR.A1C(c22934Au6A05, EnumC45451zD.A05);
                c2h4A0V2.A00(c22934Au6A05.A2N());
            }
        }
        if (C18N.A1X(C1CO.A03(), 72341650291105169L) && A0C(c22456Alw)) {
            C29X c29xA0Y = AbstractC165627oS.A0Y(null, C0RG.A0Y, C29967E3i.A00(this, 9));
            C2H4 c2h4A0V3 = AbstractC165627oS.A0V(c41681s63);
            C41681s6 c41681s64 = c2h4A0V3.A00;
            BYM bymA05 = C25424BwO.A05(c41681s64);
            C25424BwO c25424BwO = bymA05.A01;
            c25424BwO.A00 = fbUserSession;
            BitSet bitSet = bymA05.A02;
            bitSet.set(1);
            c25424BwO.A04 = migColorScheme;
            bitSet.set(0);
            bymA05.A01.A0A = AbstractC480029j.A08(c2h4A0V3, 2132026130);
            bymA05.A01.A06 = AbstractC480029j.A08(c2h4A0V3, 2132026129);
            bymA05.A01.A09 = AbstractC480029j.A08(c2h4A0V3, 2132026128);
            C49312Fh c49312FhA05 = C49302Fg.A05(c41681s64, 0);
            c49312FhA05.A2R(C01903.pb_j_qps_msgr_ai_profile_qp);
            c49312FhA05.A2Q();
            AbstractC165617oR.A1E(c49312FhA05, EnumC45451zD.A04);
            bymA05.A01.A01 = c49312FhA05.A2N().makeShallowCopy();
            C25424BwO c25424BwO2 = bymA05.A01;
            c25424BwO2.A0B = false;
            c25424BwO2.A0C = true;
            c25424BwO2.A03 = new DSP(this, 0);
            AbstractC88894Cm.A00(bymA05.A02, bymA05.A03);
            bymA05.A0D();
            AbstractC165627oS.A1I(bymA05.A01, c41681s63, c2h4A0V3, c2h4A0V2, c29xA0Y);
        }
        c2h4A0V2.A00(A05(c57162hE, c2h4A0V2, AbstractC480029j.A08(c2h4A0V2, 2132018341), c22456Alw != null ? c22456Alw.A0B : null, AbstractC22352AkD.A0v(abstractC27651CzM, 3), this.A02, 1));
        boolean z4 = this.A0F;
        if (!z4) {
            c2h4A0V2.A00(A05(c57162hE2, c2h4A0V2, AbstractC480029j.A08(c2h4A0V2, 2132018430), c22456Alw != null ? c22456Alw.A0J : null, AbstractC22352AkD.A0v(abstractC27651CzM, 4), this.A01, 1));
        }
        c2h4A0V2.A00(A05(c57162hE3, c2h4A0V2, AbstractC480029j.A08(c2h4A0V2, 2132018476), (c22456Alw == null || (btm = c22456Alw.A05) == null) ? null : btm.A03, AbstractC22352AkD.A0v(abstractC27651CzM, 5), this.A00, 4));
        EnumC45451zD enumC45451zD = EnumC45451zD.A05;
        long jA05 = C18O.A05(enumC45451zD);
        Integer num3 = C0RG.A07;
        C29X c29xA002 = C61682qx.A00(null, num3, 0, jA05);
        if (c22456Alw != null) {
            z = c22456Alw.A0T ? false : true;
        }
        Integer num4 = C0RG.A0F;
        C29X c29xA0R = AbstractC165637oT.A0R(c29xA002, num4, 2, z);
        if (c22456Alw != null) {
            f = c22456Alw.A0T ? 0.5f : 1.0f;
        }
        C29X c29xA003 = AbstractC120875mq.A00(c29xA0R, f);
        C2H4 c2h4A0V4 = AbstractC165627oS.A0V(c41681s63);
        String str7 = (c22456Alw == null || (c22454Alu = c22456Alw.A04) == null) ? null : c22454Alu.A06;
        C1083656w c1083656wA00 = AbstractC27822D5y.A00(EnumC34131dQ.A30, migColorScheme, "");
        if (A0B(this) && enumC25885CIf == enumC25885CIf2) {
            i = 2132018762;
            if (!C18N.A1X(AbstractC93734aB.A0o(fbUserSession, 0), 72341650292153759L)) {
            }
        } else {
            i = 2132018766;
        }
        AbstractC22354AkF.A1U(c1083656wA00, c2h4A0V4, i);
        c1083656wA00.A05(migColorScheme);
        C41681s6 c41681s65 = c2h4A0V4.A00;
        Context context = c41681s65.A0C;
        C24750yX.A0C(context);
        c1083656wA00.A06(A09(migColorScheme, str7, null, AbstractC49292Ff.A00(context), false));
        InterfaceC163557ke interfaceC163557keA00 = c1083656wA00.A00();
        C24750yX.A0K(interfaceC163557keA00, "null cannot be cast to non-null type com.facebook.mig.listitem.medium.MigMediumListItem");
        AbstractC272018e.A05(82137);
        C5CD c5cdA00 = C1087858z.A00(fbUserSession, c41681s65, (AnonymousClass574) interfaceC163557keA00);
        C57A c57aA01 = C5Z0.A01(DRS.A00(abstractC27651CzM, 11), migColorScheme);
        C272118f.A01(82138);
        c2h4A0V4.A00(C5E0.A00(fbUserSession, c5cdA00, c57aA01));
        if (c22456Alw != null && c22456Alw.A0M && C18N.A1X(C1CO.A03(), 72341650292940202L)) {
            C29X c29xA0c = AbstractC22362AkN.A0c(null, enumC45451zD, num3, 0);
            C2H4 c2h4A0V5 = AbstractC165627oS.A0V(c41681s65);
            ImmutableList immutableListA09 = A09(migColorScheme, null, null, AbstractC49292Ff.A00(AbstractC22353AkE.A09(c2h4A0V5)), false);
            C24319Bds c24319Bds = new C24319Bds();
            c24319Bds.A00 = fbUserSession;
            c24319Bds.A02 = migColorScheme;
            c24319Bds.A03 = immutableListA09;
            c24319Bds.A01 = abstractC27651CzM;
            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
            AbstractC165627oS.A1I(c24319Bds, c41681s65, c2h4A0V5, c2h4A0V4, c29xA0c);
        }
        if (A0B(this) && enumC25885CIf == enumC25885CIf2 && C18N.A1X(AbstractC93734aB.A0o(fbUserSession, 0), 72341650292153759L) && c22456Alw != null && (c194979Hm = c22456Alw.A00) != null && c194979Hm.A00) {
            c2h4A0V4.A00(A06(c2h4A0V4, false));
            String strA08 = AbstractC480029j.A08(c2h4A0V4, 2132031092);
            C2HE c2heA0n = AbstractC165607oQ.A0n(c41681s65, migColorScheme, 0);
            AbstractC165627oS.A1O(c2heA0n, strA08);
            AbstractC93744aC.A1D(c2heA0n, EnumC45451zD.A03);
            AbstractC165617oR.A1C(c2heA0n, enumC45451zD);
            c2heA0n.A2S();
            AbstractC93744aC.A1H(c2h4A0V4, c2heA0n);
        }
        if (C18N.A1X(C1CO.A03(), 72340890081761394L)) {
            C23960BSx c23960BSx = this.A08;
            if (c23960BSx != null) {
                boolean z5 = c23960BSx.A0A ? false : true;
                C29X c29xA0R2 = AbstractC165637oT.A0R(null, num4, 2, z5);
                if (c23960BSx != null) {
                    float f2 = c23960BSx.A0A ? 0.5f : 1.0f;
                    C29X c29xA004 = AbstractC120875mq.A00(c29xA0R2, f2);
                    BSQ bsq = null;
                    C2H4 c2h4A0V6 = AbstractC165627oS.A0V(c41681s65);
                    if (c23960BSx != null) {
                        bsq = c23960BSx.A01;
                    }
                    C1083656w c1083656wA002 = AbstractC27822D5y.A00(EnumC34131dQ.A0p, migColorScheme, "");
                    AbstractC22354AkF.A1U(c1083656wA002, c2h4A0V6, 2132035339);
                    c1083656wA002.A05(migColorScheme);
                    if (bsq == null || (str3 = bsq.A04) == null) {
                        str3 = "";
                    }
                    C41681s6 c41681s66 = c2h4A0V6.A00;
                    c1083656wA002.A06(A09(migColorScheme, str3, null, AbstractC22357AkI.A1X(c41681s66), false));
                    InterfaceC163557ke interfaceC163557keA002 = c1083656wA002.A00();
                    C24750yX.A0K(interfaceC163557keA002, "null cannot be cast to non-null type com.facebook.mig.listitem.medium.MigMediumListItem");
                    AbstractC272018e.A05(82137);
                    C5CD c5cdA002 = C1087858z.A00(fbUserSession, c41681s66, (AnonymousClass574) interfaceC163557keA002);
                    C57A c57aA012 = C5Z0.A01(new DRR(abstractC27651CzM, this, 1), migColorScheme);
                    C272118f.A01(82138);
                    AbstractC165627oS.A1I(C5E0.A00(fbUserSession, c5cdA002, c57aA012), c41681s65, c2h4A0V6, c2h4A0V4, c29xA004);
                }
            }
        }
        boolean z6 = false;
        boolean z7 = C18N.A1X(AbstractC93734aB.A0o(fbUserSession, 0), 72341650292612517L) || (c22456Alw != null && c22456Alw.A0M);
        if (C18N.A1X(C1CO.A03(), 72341650291039632L) && (A0C(c22456Alw) || z7)) {
            z6 = true;
        }
        if (c22456Alw != null && c22456Alw.A0M && C18N.A1X(C1CO.A03(), 72341650291236243L)) {
            z2 = true;
            if (!A0A()) {
            }
        } else {
            z2 = false;
        }
        boolean zA1X = C18N.A1X(C1CO.A03(), 72341650292350370L);
        if (enumC25885CIf != enumC25885CIf2 || z3) {
            C2H4 c2h4A0V7 = AbstractC165627oS.A0V(c41681s65);
            if (z6) {
                c2h4A0V7.A00(A06(c2h4A0V7, zA1X));
            }
            if (z2) {
                c2h4A0V7.A00(A08(EnumC34131dQ.A5k, c2h4A0V7, DRS.A00(this, 6), null, null, 2132020794, false));
            }
            if (!z4) {
                c2h4A0V7.A00(A08(EnumC34131dQ.A2k, c2h4A0V7, DRS.A00(this, 7), null, null, 2132024576, false));
                c2h4A0V7.A00(A08(EnumC34131dQ.A7a, c2h4A0V7, DRS.A00(this, 8), null, null, 2132020951, false));
                c2h4A0V7.A00(A08(EnumC34131dQ.A6v, c2h4A0V7, DRS.A00(this, 9), null, null, 2132019786, false));
            }
            c26tA03 = C2H5.A03(c41681s65, c2h4A0V7);
        } else {
            c26tA03 = null;
        }
        c2h4A0V4.A00(c26tA03);
        if (z4) {
            C1083656w c1083656wA003 = AbstractC27822D5y.A00(EnumC34131dQ.A6h, migColorScheme, "advanced settings");
            AbstractC22354AkF.A1U(c1083656wA003, c2h4A0V4, 2132018147);
            c1083656wA003.A05(migColorScheme);
            C24750yX.A0C(context);
            c1083656wA003.A06(A09(migColorScheme, "", null, AbstractC49292Ff.A00(context), false));
            InterfaceC163557ke interfaceC163557keA003 = c1083656wA003.A00();
            C24750yX.A0K(interfaceC163557keA003, "null cannot be cast to non-null type com.facebook.mig.listitem.medium.MigMediumListItem");
            AbstractC272018e.A05(82137);
            C5CD c5cdA003 = C1087858z.A00(fbUserSession, c41681s65, (AnonymousClass574) interfaceC163557keA003);
            C57A c57aA013 = C5Z0.A01(DRS.A00(abstractC27651CzM, 10), migColorScheme);
            C272118f.A01(82138);
            c2h4A0V4.A00(C5E0.A00(fbUserSession, c5cdA003, c57aA013));
        }
        if (this.A0I) {
            long j = 0;
            if (z3) {
                if (c22456Alw != null && (str2 = c22456Alw.A0G) != null) {
                    j = Long.parseLong(str2);
                }
                C2ON c2on = this.A03;
                C62112rg c62112rgA0A = C18O.A0A(C273418w.A03(d8f.A00), "gen_ai_studio_msgr_creation_client_event");
                if (c62112rgA0A.isSampled()) {
                    AbstractC22356AkH.A17(c2on, c62112rgA0A, "event", "edit_ai_details_remix_toggle_shown");
                    AbstractC22363AkO.A1G(c62112rgA0A, "remixed_from_persona_id", String.valueOf(j));
                }
            } else if (c22456Alw != null && (str = c22456Alw.A0G) != null) {
                long j2 = Long.parseLong(str);
                String str8 = this.A0D;
                C56332fO c56332fOA01 = D8F.A01(d8f);
                if (C0JZ.A00(c56332fOA01)) {
                    AbstractC22352AkD.A1B(c56332fOA01, "settings_main_screen_remix_toggle_shown");
                    c56332fOA01.A0B("persona_id", Long.valueOf(j2));
                    c56332fOA01.A0C("session_id", str8);
                    c56332fOA01.Beo();
                }
            }
            c2h4A0V4.A00(A08(EnumC34131dQ.A6G, c2h4A0V4, DRS.A00(this, 12), null, AbstractC480029j.A08(c2h4A0V4, 2132024497), 2132024498, true));
        }
        AbstractC22354AkF.A1J(c41681s63, c2h4A0V4, c2h4A0V2, c29xA003);
        if (enumC25885CIf == enumC25885CIf2) {
            c22766ArIA2N = null;
        } else {
            C22765ArH c22765ArHA05 = C22766ArI.A05(c41681s63);
            c22765ArHA05.A2T(AbstractC480029j.A08(c2h4A0V2, 2132018406));
            AbstractC165617oR.A1L(c22765ArHA05, C29967E3i.A00(this, 7));
            AbstractC165617oR.A1F(c22765ArHA05, enumC45451zD);
            AbstractC165617oR.A1H(c22765ArHA05, EnumC45451zD.A03);
            c22765ArHA05.A01.A04 = EnumC112645Ps.A02;
            c22765ArHA05.A0K();
            c22765ArHA05.A2R(migColorScheme);
            c22766ArIA2N = c22765ArHA05.A2N();
        }
        c2h4A0V.A00(new C22828AsM(AbstractC165607oQ.A0Y(c22766ArIA2N, c41681s62, c2h4A0V2, c29xA00), c29xA0G, null, null, null, null, jA04, jA04, false, false, false, false, true, true));
        C29X c29xA005 = C61682qx.A00(AbstractC22362AkN.A0R(null, AbstractC165607oQ.A0q(num2, 100.0f, 0)), C0RG.A0j, 1, jA04);
        C2H4 c2h4A0V8 = AbstractC165627oS.A0V(c41681s62);
        if (enumC25885CIf != EnumC25885CIf.A03) {
            boolean z8 = this.A0L;
            c25098BqR = new C25098BqR(AbstractC22360AkL.A0U(AbstractC165637oT.A0R(null, num4, 2, z8), num, 1), C29V.A0B, DSI.A01(this, 3), EnumC94054aj.A02, migColorScheme, AbstractC480029j.A08(c2h4A0V8, 2132018343), null, null, null, z8);
        }
        AbstractC165627oS.A1I(c25098BqR, c41681s62, c2h4A0V8, c2h4A0V, c29xA005);
        return C2H5.A0F(c41681s6, c2h4A0V, c29xA01);
    }
}
