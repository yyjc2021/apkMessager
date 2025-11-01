package p000X;

import com.facebook.auth.usersession.FbUserSession;
import com.facebook.mig.scheme.interfaces.MigColorScheme;
import com.facebook.user.model.User;

/* renamed from: X.Bfl, reason: case insensitive filesystem */
/* loaded from: classes6.dex */
public final class C24436Bfl extends C1H4 {
    public FbUserSession A00;
    public BT9 A01;
    public MigColorScheme A02;
    public boolean A03;

    @Override // p000X.C1H4
    public C1GB render(C479229a c479229a) {
        String strA08;
        C41681s6 c41681s6A0N = AbstractC22352AkD.A0N(c479229a);
        C2H4 c2h4A0V = AbstractC165627oS.A0V(c41681s6A0N);
        String strA02 = ((User) this.A01.A04).A0a.A02();
        C24750yX.A0C(strA02);
        String strA09 = AbstractC480029j.A09(c2h4A0V, strA02, 2132035068);
        CAZ cazA00 = CAZ.A00(COA.A03, null);
        EnumC34131dQ enumC34131dQ = EnumC34131dQ.A31;
        String strA082 = AbstractC480029j.A08(c2h4A0V, 2132019257);
        String strA083 = AbstractC480029j.A08(c2h4A0V, 2132019256);
        C29V c29v = C29V.A09;
        C29T c29t = C29T.A0D;
        c2h4A0V.A00(new C25014Bp5(null, CJ9.A03, new BW5(null, cazA00, null, null, strA09, AbstractC22356AkH.A10(new BSR(enumC34131dQ, c29v, c29t, strA082, strA083, null), new BSR(EnumC34131dQ.A48, c29v, c29t, AbstractC480029j.A08(c2h4A0V, 2132019259), AbstractC480029j.A08(c2h4A0V, 2132019258), null), new BSR(EnumC34131dQ.A16, c29v, c29t, AbstractC480029j.A08(c2h4A0V, 2132019261), AbstractC480029j.A08(c2h4A0V, 2132019260), null)), true, true), null, this.A02, false));
        C29Y c29y = C29X.A02;
        EnumC45451zD enumC45451zD = EnumC45451zD.A03;
        long jA08 = AbstractC22359AkK.A08(enumC45451zD);
        EnumC45451zD enumC45451zD2 = EnumC45451zD.A05;
        long jA082 = AbstractC22359AkK.A08(enumC45451zD2);
        Integer num = C0RG.A06;
        C29X c29xA00 = C61682qx.A00(null, num, 0, jA08);
        Integer num2 = C0RG.A07;
        C29X c29xA002 = C61682qx.A00(c29xA00, num2, 0, jA082);
        Integer num3 = C0RG.A00;
        C29X c29xA003 = C61672qw.A00(c29xA002, num3, 100.0f, 0);
        C41681s6 c41681s6 = c2h4A0V.A00;
        C2H4 c2h4A0V2 = AbstractC165627oS.A0V(c41681s6);
        BT9 bt9 = this.A01;
        boolean z = bt9.A06;
        if (z) {
            strA08 = AbstractC480029j.A08(c2h4A0V2, 2132019272);
        } else {
            String strA022 = ((User) bt9.A04).A0a.A02();
            C24750yX.A0C(strA022);
            strA08 = AbstractC480029j.A09(c2h4A0V2, strA022, 2132019254);
        }
        C49332Fj c49332FjA0L = AbstractC22359AkK.A0L(this, 22);
        EnumC112645Ps enumC112645Ps = EnumC112645Ps.A03;
        EnumC94054aj enumC94054aj = EnumC94054aj.A02;
        c2h4A0V2.A00(new C25096BqP(null, c49332FjA0L, null, enumC112645Ps, enumC94054aj, this.A02, strA08, null, !z));
        c2h4A0V.A00(C2H5.A0D(c41681s6, c2h4A0V2, c29xA003));
        C26T c26tA0D = null;
        if (this.A03) {
            C29X c29xA0M = AbstractC22361AkM.A0M(C61682qx.A00(null, num, 0, AbstractC22359AkK.A08(enumC45451zD)), AbstractC165607oQ.A0s(num2, 0, AbstractC22359AkK.A08(enumC45451zD2)), num3, 100.0f, 0);
            C2H4 c2h4A0V3 = AbstractC165627oS.A0V(c41681s6);
            c2h4A0V3.A00(new C25040BpV(AbstractC22359AkK.A0L(this, 23), AbstractC22361AkM.A0I(AbstractC22363AkO.A0K(null, enumC45451zD2, 0)), enumC94054aj, this.A02, AbstractC480029j.A08(c2h4A0V3, 2132019255), null, !this.A01.A06));
            c26tA0D = C2H5.A0D(c41681s6, c2h4A0V3, c29xA0M);
        }
        return AbstractC165617oR.A0H(c26tA0D, c41681s6A0N, c2h4A0V);
    }
}
