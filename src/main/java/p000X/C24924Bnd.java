package p000X;

import android.text.Layout;
import android.text.TextUtils;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.mig.scheme.interfaces.MigColorScheme;
import com.google.common.collect.ImmutableList;

/* renamed from: X.Bnd */
/* loaded from: classes6.dex */
public final class C24924Bnd extends C1H4 {
    public FbUserSession A00;
    public MigColorScheme A01;
    public C9AG A02;

    public static final EnumC34131dQ A05(Integer num) {
        if (num != null) {
            int iIntValue = num.intValue();
            if (iIntValue == 1) {
                return EnumC34131dQ.A5l;
            }
            if (iIntValue == 2) {
                return EnumC34131dQ.A3d;
            }
            if (iIntValue != 0) {
                if (iIntValue == 3) {
                    return EnumC34131dQ.A4j;
                }
                if (iIntValue == 4) {
                    return EnumC34131dQ.A6z;
                }
            }
        }
        return EnumC34131dQ.A4X;
    }

    @Override // p000X.C1H4
    public C1GB render(C479229a c479229a) {
        C25292Btt c25292BttA00;
        C5CD c5cdA00;
        C2H1 c2h1;
        C1GB c1gbA2N;
        COA coa;
        C41681s6 c41681s6A0N = AbstractC22352AkD.A0N(c479229a);
        C2H4 c2h4A0V = AbstractC165627oS.A0V(c41681s6A0N);
        FbUserSession fbUserSession = this.A00;
        C9AG c9ag = this.A02;
        BTI bti = c9ag.A03;
        C1GB c1gbA2N2 = null;
        if (bti != null) {
            if (c9ag.A04 != null) {
                C53362Zm c53362ZmA06 = C53352Zl.A06(c2h4A0V.A00);
                c53362ZmA06.A2P(fbUserSession);
                c53362ZmA06.A2R(ImmutableList.m411of((Object) c9ag.A04));
                C53292Zf c53292Zf = AbstractC53282Ze.A0B;
                C53352Zl c53352Zl = c53362ZmA06.A01;
                c53352Zl.A05 = c53292Zf;
                c53352Zl.A08 = EnumC53342Zk.A0G;
                c53352Zl.A00 = 0;
                c53362ZmA06.A2Q(this.A01);
                AbstractC93744aC.A1E(c53362ZmA06, EnumC45451zD.A03);
                c53362ZmA06.A0G();
                c1gbA2N2 = c53362ZmA06.A2N();
            } else if (bti.A01 == C0RG.A0C) {
                C49312Fh c49312FhA0V = AbstractC22353AkE.A0V(c2h4A0V, 0);
                HMI hmi = (HMI) bti.A00;
                C24750yX.A0K(hmi, "null cannot be cast to non-null type com.facebook.xapp.messaging.wellbeing.safetyinterventionplatform.data.SafetyInterventionStockImageName");
                FQ3 fq3 = (FQ3) hmi;
                MigColorScheme migColorScheme = this.A01;
                boolean zA0Q = C24750yX.A0Q(0, fq3, migColorScheme);
                D9f d9fA0T = AbstractC22359AkK.A0T();
                AbstractC33493FqW abstractC33493FqW = AbstractC33493FqW.$redex_init_class;
                int iOrdinal = fq3.ordinal();
                if (iOrdinal == 0) {
                    coa = COA.A0r;
                } else {
                    if (iOrdinal != zA0Q) {
                        throw C18N.A16();
                    }
                    coa = COA.A0t;
                }
                c49312FhA0V.A2R(d9fA0T.A03(coa, migColorScheme));
                AbstractC93744aC.A1E(c49312FhA0V, EnumC45451zD.A03);
                c49312FhA0V.A0p(174.0f);
                c49312FhA0V.A0a(127.8f);
                c49312FhA0V.A0G();
                c1gbA2N2 = c49312FhA0V.A2N();
            }
        }
        C41681s6 c41681s6A0M = AbstractC22352AkD.A0M(c1gbA2N2, c2h4A0V);
        C2HE c2heA05 = C2H9.A05(c41681s6A0M, 0);
        c2heA05.A2q(this.A02.A0F);
        c2heA05.A2a();
        c2heA05.A2D(true);
        c2heA05.A2U();
        c2heA05.A2Q();
        EnumC45451zD enumC45451zD = EnumC45451zD.A04;
        AbstractC93744aC.A1E(c2heA05, enumC45451zD);
        AnonymousClass277 anonymousClass277 = AnonymousClass277.HORIZONTAL;
        EnumC45451zD enumC45451zD2 = EnumC45451zD.A06;
        AbstractC165617oR.A1J(c2heA05, enumC45451zD2, anonymousClass277);
        C18O.A13(c2heA05, enumC45451zD2, anonymousClass277);
        c2heA05.A2s(true);
        AbstractC22358AkJ.A1H(c2h4A0V, this.A01, c2heA05);
        C2HE c2heA052 = C2H9.A05(c41681s6A0M, 0);
        c2heA052.A2q(this.A02.A0D);
        C29T c29t = C29T.A02;
        c2heA052.A2o(c29t);
        C29V c29v = C29V.A0B;
        c2heA052.A2n(c29v);
        AbstractC93744aC.A1E(c2heA052, AbstractC22356AkH.A0P(this.A01, c2heA052));
        EnumC45451zD enumC45451zD3 = EnumC45451zD.A03;
        AbstractC165617oR.A1G(c2heA052, enumC45451zD3);
        AbstractC165617oR.A1J(c2heA052, enumC45451zD2, anonymousClass277);
        C18O.A13(c2heA052, enumC45451zD2, anonymousClass277);
        c2heA052.A2s(true);
        AbstractC93744aC.A1H(c2h4A0V, c2heA052);
        C9AG c9ag2 = this.A02;
        String str = c9ag2.A09;
        if (str == null || str.length() == 0) {
            c25292BttA00 = null;
        } else {
            EnumC34131dQ enumC34131dQA05 = A05(c9ag2.A05);
            C24750yX.A0G(enumC34131dQA05, 0);
            EnumC45771zl enumC45771zl = EnumC45771zl.SIZE_32;
            EnumC45781zm enumC45781zm = EnumC45781zm.A0K;
            MigColorScheme migColorScheme2 = this.A01;
            C24750yX.A0G(migColorScheme2, 0);
            C57C c57c = new C57C(enumC34131dQA05, enumC45771zl, enumC45781zm, migColorScheme2, "", 0);
            DAl dAlA01 = DAl.A01();
            dAlA01.A03 = c57c;
            dAlA01.A08(String.valueOf(c9ag2.A09));
            c25292BttA00 = C1086558m.A00(this.A00, c41681s6A0M, DAl.A02(dAlA01, migColorScheme2));
        }
        c2h4A0V.A00(c25292BttA00);
        C9AG c9ag3 = this.A02;
        String str2 = c9ag3.A0A;
        if (str2 == null || str2.length() == 0) {
            c5cdA00 = null;
        } else {
            EnumC34131dQ enumC34131dQA052 = A05(c9ag3.A06);
            C24750yX.A0G(enumC34131dQA052, 0);
            EnumC45771zl enumC45771zl2 = EnumC45771zl.SIZE_32;
            EnumC45781zm enumC45781zm2 = EnumC45781zm.A0K;
            MigColorScheme migColorScheme3 = this.A01;
            C24750yX.A0G(migColorScheme3, 0);
            C57C c57c2 = new C57C(enumC34131dQA052, enumC45771zl2, enumC45781zm2, migColorScheme3, "", 0);
            C1083656w c1083656wA0c = AbstractC22352AkD.A0c();
            c1083656wA0c.A03 = c57c2;
            C5DG c5dgA01 = AbstractC113435Tt.A01(String.valueOf(c9ag3.A0A), 2);
            if (c5dgA01 == null) {
                throw AnonymousClass001.A0O();
            }
            c1083656wA0c.A03(c5dgA01);
            c1083656wA0c.A01();
            c1083656wA0c.A05(migColorScheme3);
            c5cdA00 = C1087858z.A00(this.A00, c41681s6A0M, AbstractC22362AkN.A0j(c1083656wA0c));
        }
        c2h4A0V.A00(c5cdA00);
        String str3 = this.A02.A08;
        if (str3.length() == 0) {
            c2h1 = null;
        } else {
            MigColorScheme migColorScheme4 = this.A01;
            C29W c29w = C29W.A02;
            C29Y c29y = C29X.A02;
            c2h1 = new C2H1(Layout.Alignment.ALIGN_NORMAL, TextUtils.TruncateAt.END, AbstractC43861wL.A03, null, AbstractC22362AkN.A0W(null, AbstractC165607oQ.A0r(0, AbstractC22359AkK.A08(enumC45451zD3)), 0, AbstractC22359AkK.A08(EnumC45451zD.A08)), c29w, EnumC49722Gy.A04, c29v, null, c29t, migColorScheme4, null, str3, null, null, 1.0f, Float.MAX_VALUE, Integer.MAX_VALUE, true, false, true, false, false, false, false);
        }
        c2h4A0V.A00(c2h1);
        C29Y c29y2 = C29X.A02;
        long jA08 = AbstractC22359AkK.A08(enumC45451zD3);
        long jA082 = AbstractC22359AkK.A08(enumC45451zD);
        Integer num = C0RG.A06;
        C29X c29xA00 = C61682qx.A00(null, num, 0, jA08);
        Integer num2 = C0RG.A07;
        C29X c29xA002 = C61682qx.A00(c29xA00, num2, 0, jA082);
        Integer num3 = C0RG.A00;
        C29X c29xA003 = C61672qw.A00(c29xA002, num3, 100.0f, 0);
        C2H4 c2h4A0V2 = AbstractC165627oS.A0V(c41681s6A0M);
        C22824AsI c22824AsIA05 = C22825AsJ.A05(c2h4A0V2.A00);
        C9AG c9ag4 = this.A02;
        c22824AsIA05.A2T(c9ag4.A0B);
        c22824AsIA05.A2R(this.A01);
        c22824AsIA05.A01.A03 = c9ag4.A01;
        c2h4A0V2.A00(c22824AsIA05.A2N());
        c2h4A0V.A00(C2H5.A0D(c41681s6A0M, c2h4A0V2, c29xA003));
        C29X c29xA0M = AbstractC22361AkM.A0M(C61682qx.A00(null, num, 0, AbstractC22359AkK.A08(enumC45451zD3)), AbstractC165607oQ.A0s(num2, 0, AbstractC22359AkK.A08(EnumC45451zD.A07)), num3, 100.0f, 0);
        C2H4 c2h4A0V3 = AbstractC165627oS.A0V(c41681s6A0M);
        C9AG c9ag5 = this.A02;
        if (c9ag5.A07 == C0RG.A01) {
            String str4 = c9ag5.A0C;
            c1gbA2N = new C25040BpV(AbstractC165607oQ.A0b(new C36872Heh(this, 14)), AbstractC22362AkN.A0G(null, AbstractC22352AkD.A00(enumC45451zD), 0), EnumC94054aj.A02, this.A01, str4, null, true);
        } else {
            C24068BZp c24068BZpA05 = C25458Bww.A05(c2h4A0V3.A00);
            c24068BZpA05.A2Q(this.A00);
            c24068BZpA05.A2T(c9ag5.A0C);
            c24068BZpA05.A2R(this.A01);
            c24068BZpA05.A01.A03 = c9ag5.A02;
            c1gbA2N = c24068BZpA05.A2N();
            C24750yX.A0C(c1gbA2N);
        }
        c2h4A0V3.A00(c1gbA2N);
        return AbstractC165617oR.A0H(C2H5.A0D(c41681s6A0M, c2h4A0V3, c29xA0M), c41681s6A0N, c2h4A0V);
    }
}
