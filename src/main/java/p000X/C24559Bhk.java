package p000X;

import com.facebook.auth.usersession.FbUserSession;
import com.facebook.mig.scheme.interfaces.MigColorScheme;
import com.facebook.user.model.User;

/* renamed from: X.Bhk, reason: case insensitive filesystem */
/* loaded from: classes6.dex */
public final class C24559Bhk extends C1H4 {
    public FbUserSession A00;
    public MigColorScheme A01;
    public BS3 A02;
    public EB2 A03;
    public Long A04;

    @Override // p000X.C1H4
    public C1GB render(C479229a c479229a) {
        boolean zA1Z = AbstractC22360AkL.A1Z(c479229a);
        FbUserSession fbUserSession = this.A00;
        boolean zA1X = C18N.A1X(C1CO.A0A(fbUserSession), 36320077410877438L);
        C45441zC c45441zCA0J = AbstractC22355AkG.A0J(c479229a, zA1X ? 0.0f : 1.0f);
        C1075453g c1075453gA00 = C5EN.A00(c479229a, Du7.A00);
        User user = this.A02.A07;
        C2JI.A00(c479229a, new C36642Har(3, c1075453gA00, c45441zCA0J, this, zA1X), new Object[]{user.A0n});
        C29Y c29y = C29X.A02;
        Integer num = C0RG.A0C;
        C29X c29xA0d = AbstractC165607oQ.A0d(null, AbstractC165607oQ.A0q(num, 0.0f, 1));
        long jA06 = AbstractC165617oR.A06();
        C29X c29xA0X = AbstractC22362AkN.A0X(c29xA0d, AbstractC22353AkE.A0n(zA1Z ? 1 : 0, jA06), zA1Z ? 1 : 0, jA06);
        C28u c28u = C28u.FLEX_START;
        C41681s6 c41681s6 = c479229a.A06;
        C2H4 c2h4A0V = AbstractC165627oS.A0V(c41681s6);
        C41681s6 c41681s62 = c2h4A0V.A00;
        C53402Zq c53402ZqA0g = AbstractC22354AkF.A0g(fbUserSession, c41681s62);
        c53402ZqA0g.A2S(user.A0n);
        c53402ZqA0g.A2R(this.A01);
        c53402ZqA0g.A2Q(AbstractC53282Ze.A06);
        BS3 bs3 = this.A02;
        EnumC53342Zk enumC53342ZkA01 = bs3.A01();
        C53382Zo c53382Zo = c53402ZqA0g.A01;
        c53382Zo.A07 = enumC53342ZkA01;
        c53402ZqA0g.A2L(AbstractC480029j.A09(c2h4A0V, AbstractC22358AkJ.A0y(bs3.A07), 2132029291));
        c53382Zo.A03 = AbstractC165607oQ.A0b(C22663ApP.A01(this, 11));
        Integer num2 = C0RG.A00;
        AbstractC49322Fi.A00(c53402ZqA0g, AbstractC22359AkK.A0O(c45441zCA0J, null, num2));
        C28u c28u2 = C28u.CENTER;
        c53402ZqA0g.A1o(c28u2);
        AbstractC22354AkF.A1N(c2h4A0V, c53402ZqA0g);
        float f = (((((r1.widthPixels / AbstractC22358AkJ.A0J(c41681s62).density) - 32.0f) - 72.0f) - 6.0f) - 6.0f) - 36.0f;
        EnumC49622Gn enumC49622Gn = EnumC49622Gn.FLEX_START;
        C29X c29xA0O = AbstractC22359AkK.A0O(c45441zCA0J, AbstractC165637oT.A0N(C61672qw.A00(null, C0RG.A01, 1.0f, 1), AbstractC22354AkF.A0o(zA1Z ? 1 : 0, AbstractC165617oR.A03()), num2, c28u2, 1), num2);
        C2H4 c2h4A0V2 = AbstractC165627oS.A0V(c41681s62);
        C2H9 c2h9A2N = null;
        C29X c29xA00 = C61682qx.A00(null, C0RG.A0j, zA1Z ? 1 : 0, AbstractC22352AkD.A04(f));
        C41681s6 c41681s63 = c2h4A0V2.A00;
        C2H4 c2h4A0V3 = AbstractC165627oS.A0V(c41681s63);
        C41681s6 c41681s64 = c2h4A0V3.A00;
        C2HE c2heA05 = C2H9.A05(c41681s64, zA1Z ? 1 : 0);
        C22663ApP c22663ApPA01 = C22663ApP.A01(this, 9);
        Integer num3 = C0RG.A1G;
        AbstractC22361AkM.A1D(c2heA05, null, num3, c22663ApPA01, 2);
        c2heA05.A1o(c28u2);
        User user2 = this.A02.A07;
        c2heA05.A2q(AbstractC22353AkE.A0z(user2));
        c2heA05.A2L(AbstractC480029j.A09(c2h4A0V3, AbstractC22358AkJ.A0y(user2), 2132029291));
        MigColorScheme migColorScheme = this.A01;
        c2heA05.A2p(migColorScheme);
        c2heA05.A2o(C29T.A0E);
        c2heA05.A2U();
        c2heA05.A0w(2.0f);
        c2heA05.A2g(1);
        AbstractC93744aC.A1H(c2h4A0V3, c2heA05);
        Long l = this.A04;
        if (l != null) {
            long jLongValue = l.longValue();
            C78543ks c78543ksA0O = AbstractC22358AkJ.A0O();
            String strA0y = AbstractC22354AkF.A0y(c78543ksA0O, C0RG.A0z, jLongValue);
            String strA0y2 = AbstractC22354AkF.A0y(c78543ksA0O, C0RG.A10, jLongValue);
            C2HE c2heA052 = C2H9.A05(c41681s64, zA1Z ? 1 : 0);
            AbstractC49322Fi.A00(c2heA052, AbstractC22361AkM.A0M(null, AbstractC165607oQ.A0s(C0RG.A0Y, zA1Z ? 1 : 0, AbstractC165617oR.A04()), num, 1.0f, 1));
            c2heA052.A1o(c28u2);
            c2heA052.A2q(strA0y);
            c2heA052.A2L(strA0y2);
            c2heA052.A1B(EnumC49692Gu.A06.asInt);
            c2heA052.A2p(migColorScheme);
            c2heA052.A2Z();
            c2heA052.A2V();
            c2heA052.A0w(8.0f);
            c2heA052.A2g(1);
            c2h9A2N = c2heA052.A2N();
        }
        AbstractC165627oS.A1H(c2h9A2N, c41681s63, c2h4A0V3, c2h4A0V2, c29xA00);
        c2h4A0V.A00(C2H5.A0N(c41681s62, c2h4A0V2, c29xA0O, enumC49622Gn));
        EnumC34131dQ enumC34131dQ = EnumC34131dQ.A2l;
        MigColorScheme migColorScheme2 = this.A01;
        Integer num4 = C0RG.A08;
        c2h4A0V.A00(new C24959BoC(enumC34131dQ, C61692qy.A01(AbstractC22362AkN.A0O(C61692qy.A01(null, num4, "notes_consumption_more_options", 2), 8.0d, zA1Z ? 1 : 0), num3, C22663ApP.A01(this, 10), 2), migColorScheme2, AbstractC480029j.A08(c2h4A0V, 2132029290)));
        return AbstractC22354AkF.A0c(new C24959BoC(EnumC34131dQ.A2J, C61692qy.A01(C61692qy.A01(null, num4, "notes_consumption_close", 2), num3, C22663ApP.A01(this, 8), 2), this.A01, AbstractC480029j.A08(c2h4A0V, 2132029288)), c41681s6, c2h4A0V, c29xA0X, c28u);
    }
}
