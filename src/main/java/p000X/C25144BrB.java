package p000X;

import com.facebook.auth.usersession.FbUserSession;
import com.facebook.mig.scheme.interfaces.MigColorScheme;
import com.facebook.xapp.messaging.commmunitymessaging.category.model.CommunityCategory;
import com.google.common.collect.ImmutableList;
import kotlin.jvm.functions.Function0;
import redex.C$StoreFenceHelper;

/* renamed from: X.BrB, reason: case insensitive filesystem */
/* loaded from: classes6.dex */
public final class C25144BrB extends C1H4 {
    public FbUserSession A00;
    public C41681s6 A01;
    public C26784CjV A02;
    public E6N A03;
    public MigColorScheme A04;
    public EnumC34121dP A05;
    public InterfaceC36401HRb A06;
    public CommunityCategory A07;
    public ImmutableList A08;
    public Boolean A09;
    public Long A0A;
    public String A0B;
    public String A0C;
    public String A0D;
    public boolean A0E;
    public boolean A0F;
    public boolean A0G;
    public boolean A0H;
    public boolean A0I;
    public boolean A0J;
    public boolean A0K;

    private final AnonymousClass271 A05(InterfaceC881248q interfaceC881248q, Function0 function0, int i, boolean z) {
        C29Y c29y = C29X.A02;
        EnumC45451zD enumC45451zD = EnumC45451zD.A04;
        C29X c29xA00 = C61682qx.A00(null, C0RG.A0I, 0, C18O.A05(enumC45451zD));
        C41681s6 c41681s6AgU = interfaceC881248q.AgU();
        C2H4 c2h4A0V = AbstractC165627oS.A0V(c41681s6AgU);
        C41681s6 c41681s6 = this.A01;
        C24055BZc c24055BZcA05 = C25417BwH.A05(c41681s6);
        c24055BZcA05.A2P(this.A00);
        MigColorScheme migColorScheme = this.A04;
        c24055BZcA05.A2Q(migColorScheme);
        c24055BZcA05.A2R(z);
        c24055BZcA05.A01.A00 = DFG.A00(function0, 44);
        C2HE c2heA0e = AbstractC22353AkE.A0e(c24055BZcA05.A2N(), c41681s6, c2h4A0V, 0);
        c2heA0e.A2h(i);
        c2heA0e.A2p(migColorScheme);
        c2heA0e.A2c();
        c2heA0e.A2U();
        AbstractC165617oR.A1I(c2heA0e, enumC45451zD);
        AbstractC22361AkM.A1H(c2h4A0V, c2heA0e, C29961E3c.A00(function0, 29));
        return C2H5.A0W(c41681s6AgU, c2h4A0V, c29xA00);
    }

    @Override // p000X.C1H4
    public C1GB render(C479229a c479229a) {
        C2H9 c2h9A2N;
        CharSequence charSequenceA0K;
        C24750yX.A0G(c479229a, 0);
        AbstractC272018e.A05(82397);
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        C29Y c29y = C29X.A02;
        MigColorScheme migColorScheme = this.A04;
        int iBHB = migColorScheme.BHB();
        Integer num = C0RG.A00;
        C29X c29xA0d = AbstractC165607oQ.A0d(null, AbstractC165607oQ.A0t(num, AbstractC165607oQ.A0f(iBHB), 2));
        C41681s6 c41681s6 = c479229a.A06;
        C2H4 c2h4A0V = AbstractC165627oS.A0V(c41681s6);
        FbUserSession fbUserSession = this.A00;
        String strA08 = AbstractC480029j.A08(c2h4A0V, 2132021181);
        C93934aX c93934aXA0X = AbstractC22355AkG.A0X(this.A01, false);
        c93934aXA0X.A2T(this.A04);
        c93934aXA0X.A2U(this.A05);
        int i = AbstractC93944aY.A00;
        DBA dba = new DBA("");
        dba.A0C(strA08);
        dba.A0B(this.A04);
        dba.A05 = this.A0I;
        c93934aXA0X.A2Y(C24750yX.A07(DBA.A03(dba, this, 34)));
        c93934aXA0X.A2V(this.A06);
        c93934aXA0X.A2a(false);
        if (!C24750yX.areEqual(this.A09, true)) {
            c93934aXA0X.A2S(2132019856);
        }
        AbstractC22355AkG.A1L(c2h4A0V, c93934aXA0X);
        C41681s6 c41681s62 = this.A01;
        C22826AsK c22826AsKA05 = C22827AsL.A05(c41681s62);
        C41681s6 c41681s63 = c2h4A0V.A00;
        C2H4 c2h4A0V2 = AbstractC165627oS.A0V(c41681s63);
        Boolean bool = this.A09;
        if (C24750yX.areEqual(bool, true)) {
            C2HE c2heA05 = C2H9.A05(this.A01, 0);
            c2heA05.A2h(2132021122);
            EnumC45451zD enumC45451zD = EnumC45451zD.A04;
            AbstractC93744aC.A1E(c2heA05, enumC45451zD);
            c2heA05.A2Q();
            c2heA05.A2p(this.A04);
            c2heA05.A2U();
            c2heA05.A2a();
            c2heA05.A2D(true);
            AbstractC93744aC.A1H(c2h4A0V2, c2heA05);
            C2HE c2heA052 = C2H9.A05(this.A01, 0);
            c2heA052.A2Q();
            c2heA052.A2p(this.A04);
            EnumC45451zD enumC45451zD2 = EnumC45451zD.A08;
            AbstractC165617oR.A1H(c2heA052, enumC45451zD2);
            AbstractC22362AkN.A1N(c2heA052, enumC45451zD, enumC45451zD2);
            c2heA052.A2h(2132021120);
            c2heA052.A2V();
            c2heA052.A2Z();
            AbstractC93744aC.A1H(c2h4A0V2, c2heA052);
        }
        if (this.A0G) {
            c2h4A0V2.A00(AbstractC26306CbF.A00(fbUserSession, c41681s62, this.A03, migColorScheme, this.A08, this.A0B));
            C22978Aup c22978AupA05 = C22977Auo.A05(c41681s62);
            c22978AupA05.A2Q(migColorScheme);
            c22978AupA05.A2L("");
            c22978AupA05.A2S(AbstractC165607oQ.A09(c41681s62).getString(2132019866));
            c22978AupA05.A01.A00 = DFG.A00(this, 43);
            c22978AupA05.A0G();
            EnumC45451zD enumC45451zD3 = EnumC45451zD.A06;
            AbstractC93744aC.A1E(c22978AupA05, enumC45451zD3);
            AbstractC165617oR.A1G(c22978AupA05, enumC45451zD3);
            c2h4A0V2.A00(c22978AupA05.A2N());
        }
        C49332Fj c49332FjA0b = AbstractC165607oQ.A0b(C29961E3c.A00(this, 28));
        String strA082 = AbstractC480029j.A08(c2h4A0V2, 2132020013);
        String str = this.A0D;
        String strA083 = C24750yX.areEqual(bool, true) ? AbstractC480029j.A08(c2h4A0V2, 2132021121) : null;
        C24750yX.A0G(fbUserSession, 1);
        C24750yX.A0G(c41681s62, 2);
        C25065Bpu c25065Bpu = new C25065Bpu();
        c25065Bpu.A01 = fbUserSession;
        c25065Bpu.A02 = c41681s62;
        c25065Bpu.A04 = migColorScheme;
        c25065Bpu.A03 = c49332FjA0b;
        c25065Bpu.A07 = strA082;
        c25065Bpu.A06 = str;
        c25065Bpu.A00 = 0;
        c25065Bpu.A05 = strA083;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        c2h4A0V2.A00(c25065Bpu);
        if (this.A0F) {
            CommunityCategory communityCategory = this.A07;
            C29X c29xA0M = AbstractC22363AkO.A0M(AbstractC22360AkL.A0W(null, C29961E3c.A00(this, 27), 2), EnumC45451zD.A04, 0);
            C41681s6 c41681s64 = c2h4A0V2.A00;
            C2H4 c2h4A0V3 = AbstractC165627oS.A0V(c41681s64);
            C41681s6 c41681s65 = this.A01;
            C2HE c2heA053 = C2H9.A05(c41681s65, 0);
            MigColorScheme migColorScheme2 = this.A04;
            c2heA053.A2p(migColorScheme2);
            EnumC45451zD enumC45451zD4 = EnumC45451zD.A03;
            AbstractC165617oR.A1H(c2heA053, enumC45451zD4);
            AbstractC22356AkH.A1O(c2heA053, 2132020119);
            C2HE c2heA0Y = AbstractC22361AkM.A0Y(c41681s65, c2h4A0V3, migColorScheme2, c2heA053, 0);
            AbstractC165617oR.A1H(c2heA0Y, enumC45451zD4);
            if (communityCategory == null || (charSequenceA0K = communityCategory.A01) == null) {
                charSequenceA0K = c41681s65.A0K(2132020121);
            }
            AbstractC22358AkJ.A1P(c2heA0Y, charSequenceA0K);
            AbstractC22361AkM.A1E(c41681s64, c2h4A0V3, c2h4A0V2, c29xA0M, c2heA0Y);
        }
        if (this.A0E) {
            C29X c29xA0M2 = AbstractC22363AkO.A0M(null, EnumC45451zD.A04, 0);
            C41681s6 c41681s66 = c2h4A0V2.A00;
            C2H4 c2h4A0V4 = AbstractC165627oS.A0V(c41681s66);
            C2HE c2heA054 = C2H9.A05(this.A01, 0);
            c2heA054.A2p(this.A04);
            EnumC45451zD enumC45451zD5 = EnumC45451zD.A03;
            AbstractC165617oR.A1H(c2heA054, enumC45451zD5);
            AbstractC22356AkH.A1O(c2heA054, 2132018587);
            AbstractC22361AkM.A1E(c41681s66, c2h4A0V4, c2h4A0V2, c29xA0M2, c2heA054);
            C29X c29xA0Y = AbstractC165627oS.A0Y(AbstractC22362AkN.A0Y(null, AbstractC22353AkE.A0n(0, C18O.A05(enumC45451zD5)), 0, C18O.A05(enumC45451zD5)), num, C29961E3c.A00(this, 26));
            C2H4 c2h4A0V5 = AbstractC165627oS.A0V(c41681s66);
            boolean z = this.A0J;
            C26784CjV c26784CjV = this.A02;
            c2h4A0V5.A00(A05(c2h4A0V5, AbstractC22352AkD.A0w(c26784CjV, 79), 2132018590, !z));
            AbstractC165627oS.A1I(A05(c2h4A0V5, AbstractC22352AkD.A0w(c26784CjV, 80), 2132018588, z), c41681s66, c2h4A0V5, c2h4A0V2, c29xA0Y);
            if (this.A0J) {
                C2HE c2heA055 = C2H9.A05(this.A01, 0);
                c2heA055.A2p(this.A04);
                AbstractC165617oR.A1H(c2heA055, enumC45451zD5);
                AbstractC22356AkH.A1N(c2heA055, 2132018589);
                c2h9A2N = c2heA055.A2N();
            } else {
                c2h9A2N = null;
            }
            c2h4A0V2.A00(c2h9A2N);
        }
        if (this.A0H) {
            C58H c58hA05 = C58G.A05(this.A01);
            C1083656w c1083656wA0c = AbstractC22352AkD.A0c();
            c1083656wA0c.A00 = -592895677L;
            AbstractC22354AkF.A1U(c1083656wA0c, c2h4A0V2, 2132031681);
            boolean z2 = this.A0K;
            AbstractC22743Aqr.A02(c1083656wA0c, AbstractC480029j.A08(c2h4A0V2, z2 ? 2132031678 : 2132031677));
            MigColorScheme migColorScheme3 = this.A04;
            AbstractC22355AkG.A1S(c1083656wA0c, D12.A00(migColorScheme3, "RequestToJoinToggleId", "", z2));
            c1083656wA0c.A05(migColorScheme3);
            DRS.A02(c1083656wA0c, this, 37);
            AbstractC22359AkK.A1L(c2h4A0V2, c1083656wA0c.A00(), c58hA05);
        }
        C22826AsK.A07(C2H5.A03(c41681s63, c2h4A0V2), c2h4A0V, c22826AsKA05);
        return C2H5.A0F(c41681s6, c2h4A0V, c29xA0d);
    }
}
