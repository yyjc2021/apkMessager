package p000X;

import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.memories.model.MemoryViewModel;
import com.facebook.mig.scheme.interfaces.MigColorScheme;

/* renamed from: X.Beu, reason: case insensitive filesystem */
/* loaded from: classes6.dex */
public final class C24383Beu extends C1H4 {
    public FbUserSession A00;
    public MemoryViewModel A01;
    public D9D A02;
    public MigColorScheme A03;

    @Override // p000X.C1H4
    public C1GB render(C479229a c479229a) {
        C1GB c1gbA0P;
        C45761zk c45761zkA0K = AbstractC22360AkL.A0K(c479229a, 0);
        C36341hb c36341hbA0g = AbstractC22358AkJ.A0g();
        C29Y c29y = C29X.A02;
        Integer num = C0RG.A00;
        C29X c29xA01 = C61692qy.A01(AbstractC165637oT.A0K(AbstractC165607oQ.A0d(null, AbstractC165607oQ.A0q(num, 100.0f, 0)), AbstractC22353AkE.A0l(0, Double.doubleToRawLongBits(30.0d)), 0, AbstractC165627oS.A0D()), num, C29680DwZ.A00(c479229a, this, new Object[0], 39), 2);
        C41681s6 c41681s6 = c479229a.A06;
        C2H4 c2h4A0V = AbstractC165627oS.A0V(c41681s6);
        C41681s6 c41681s62 = c2h4A0V.A00;
        C49312Fh c49312FhA05 = C49302Fg.A05(c41681s62, 0);
        EnumC34131dQ enumC34131dQ = EnumC34131dQ.A19;
        EnumC45771zl enumC45771zl = EnumC45771zl.SIZE_32;
        c49312FhA05.A2S(c45761zkA0K.A09(enumC34131dQ));
        c49312FhA05.A0a(36.0f);
        c49312FhA05.A0w(16.0f);
        c49312FhA05.A0s(16.0f);
        c49312FhA05.A0k(1.5f);
        AbstractC165607oQ.A1Q(c2h4A0V, c49312FhA05);
        Integer num2 = C0RG.A01;
        C29X c29xA00 = C61672qw.A00(AbstractC165647oU.A0Q(null, num2, num, 100.0f, 0), num2, 1.0f, 1);
        long jA06 = AbstractC165617oR.A06();
        C29X c29xA002 = C61682qx.A00(c29xA00, C0RG.A09, 0, jA06);
        Integer num3 = C0RG.A0A;
        C29X c29xA003 = C61682qx.A00(c29xA002, num3, 0, jA06);
        EnumC49622Gn enumC49622Gn = EnumC49622Gn.FLEX_START;
        C2H4 c2h4A0V2 = AbstractC165627oS.A0V(c41681s62);
        C41681s6 c41681s63 = c2h4A0V2.A00;
        C2HE c2heA05 = C2H9.A05(c41681s63, 0);
        c2heA05.A0q(100.0f);
        AbstractC165607oQ.A1S(c2heA05, c2h4A0V2, 2132025550);
        c2heA05.A2g(1);
        c2heA05.A2b();
        c2heA05.A2U();
        AbstractC22358AkJ.A1H(c2h4A0V2, this.A03, c2heA05);
        C2HE c2heA052 = C2H9.A05(c41681s63, 0);
        c2heA052.A0q(100.0f);
        AbstractC165607oQ.A1S(c2heA052, c2h4A0V2, 2132025547);
        c2heA052.A2g(1);
        c2heA052.A2Z();
        c2heA052.A2U();
        AbstractC22358AkJ.A1H(c2h4A0V2, this.A03, c2heA052);
        c2h4A0V.A00(C2H5.A0O(c41681s62, c2h4A0V2, c29xA003, enumC49622Gn));
        FbUserSession fbUserSession = this.A00;
        C29X c29xA0M = AbstractC22361AkM.A0M(null, AbstractC165607oQ.A0q(num2, 100.0f, 0), num2, 1.0f, 1);
        Integer num4 = C0RG.A0C;
        C29X c29xA0M2 = AbstractC165637oT.A0M(C61672qw.A00(c29xA0M, num4, 0.0f, 1), AbstractC165607oQ.A0s(num3, 0, jA06), 0, jA06);
        EnumC49622Gn enumC49622Gn2 = EnumC49622Gn.FLEX_END;
        C2H4 c2h4A0V3 = AbstractC165627oS.A0V(c41681s62);
        if (AbstractC26443Cda.A00(fbUserSession, c36341hbA0g, this.A01)) {
            String strA0C = AbstractC480329m.A01(c2h4A0V3).A0C(EnumC34121dP.A05.contentDescriptionResId);
            C94034ah c94034ahA05 = C94024ag.A05(c2h4A0V3.A00);
            MigColorScheme migColorScheme = this.A03;
            c94034ahA05.A2T(migColorScheme);
            AbstractC165607oQ.A1M(c94034ahA05);
            AbstractC22359AkK.A1P(migColorScheme, c94034ahA05, 48.0f);
            c94034ahA05.A2Q(c45761zkA0K.A05(EnumC34131dQ.A2l, enumC45771zl));
            c94034ahA05.A2L(strA0C);
            c94034ahA05.A01.A09 = true;
            c94034ahA05.A27("options-button");
            c94034ahA05.A0Z(0.0f);
            c94034ahA05.A2S(new DS7(10, c2h4A0V3, fbUserSession, this));
            c1gbA0P = c94034ahA05.A2N();
        } else {
            c1gbA0P = AbstractC22352AkD.A0P();
        }
        c2h4A0V3.A00(c1gbA0P);
        String strA0C2 = AbstractC480329m.A01(c2h4A0V3).A0C(EnumC34121dP.A03.contentDescriptionResId);
        MigColorScheme migColorScheme2 = this.A03;
        c2h4A0V3.A00(new C9NO(AbstractC165607oQ.A0b(C29965E3g.A00(this, 7)), AbstractC22361AkM.A0M(C61692qy.A01(C61692qy.A01(AbstractC165607oQ.A0d(null, AbstractC165607oQ.A0t(num, null, 2)), num2, "android.widget.Button", 0), C0RG.A0D, "close-button", 2), AbstractC165607oQ.A0q(C0RG.A0Y, 1.5f, 2), num4, 0.0f, 1), C9YR.A04, migColorScheme2, strA0C2, true));
        return AbstractC22354AkF.A0b(C2H5.A0n(c41681s62, c2h4A0V3, c29xA0M2, enumC49622Gn2), c41681s6, c2h4A0V, c29xA01);
    }
}
