package p000X;

import com.facebook.auth.login.p006ui.AuthFragmentLogoViewGroup;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.mig.scheme.interfaces.MigColorScheme;

/* renamed from: X.BeY, reason: case insensitive filesystem */
/* loaded from: classes6.dex */
public final class C24361BeY extends C1H4 {
    public FbUserSession A00;
    public C26866Ckq A01;
    public MigColorScheme A02;
    public boolean A03;

    @Override // p000X.C1H4
    public C1GB render(C479229a c479229a) {
        AbstractC22356AkH.A1R(c479229a);
        C29X c29xA00 = C61672qw.A00(AbstractC165607oQ.A0d(null, AbstractC22362AkN.A0m(this.A02)), C0RG.A01, 1.0f, 1);
        C41681s6 c41681s6 = c479229a.A06;
        C2H4 c2h4A0V = AbstractC165627oS.A0V(c41681s6);
        C41681s6 c41681s62 = c2h4A0V.A00;
        C93934aX c93934aXA05 = C93914aV.A05(c41681s62);
        AbstractC22361AkM.A1O(this.A02, c93934aXA05, false);
        C28261DSh.A03(c93934aXA05, this, AuthFragmentLogoViewGroup.LOGIN_GROUP_ANIM_DURATION_MS);
        c93934aXA05.A2U(this.A03 ? EnumC34121dP.A06 : EnumC34121dP.A03);
        AbstractC22355AkG.A1L(c2h4A0V, c93934aXA05);
        String strA08 = AbstractC480029j.A08(c2h4A0V, 2132031014);
        CAZ cazA00 = CAZ.A00(COA.A0F, null);
        EnumC34131dQ enumC34131dQ = EnumC34131dQ.A7S;
        String strA082 = AbstractC480029j.A08(c2h4A0V, 2132031011);
        C29V c29v = C29V.A09;
        C29T c29t = C29T.A0D;
        return AbstractC165607oQ.A0Y(new C25014Bp5(null, CJ9.A02, null, new BW6(null, new BT7(DFI.A01(c2h4A0V, this, 26), DFI.A01(c2h4A0V, this, 27), AbstractC480029j.A08(c2h4A0V, 2132032970), AbstractC480029j.A08(c2h4A0V, 2132031015)), null, cazA00, strA08, null, null, 0, 0, AbstractC22356AkH.A10(BSR.A00(enumC34131dQ, c29v, c29t, strA082), BSR.A00(EnumC34131dQ.A5S, c29v, c29t, AbstractC22362AkN.A0x(c41681s62.A0C, c2h4A0V, 2132031012)), BSR.A00(EnumC34131dQ.A4P, c29v, c29t, AbstractC480029j.A08(c2h4A0V, 2132031013))), false, true), this.A02, false), c41681s6, c2h4A0V, c29xA00);
    }
}
