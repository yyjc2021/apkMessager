package p000X;

import com.facebook.auth.usersession.FbUserSession;
import com.facebook.mig.scheme.interfaces.MigColorScheme;
import java.util.ArrayList;

/* renamed from: X.BiQ, reason: case insensitive filesystem */
/* loaded from: classes6.dex */
public final class C24601BiQ extends C1H4 {
    public FbUserSession A00;
    public C26865Ckp A01;
    public MigColorScheme A02;
    public boolean A03;
    public boolean A04;
    public boolean A05;

    @Override // p000X.C1H4
    public C1GB render(C479229a c479229a) {
        boolean zA1b = AbstractC93734aB.A1b(c479229a);
        C29X c29xA00 = C61672qw.A00(AbstractC165607oQ.A0d(null, AbstractC22362AkN.A0m(this.A02)), C0RG.A01, 1.0f, 1);
        C41681s6 c41681s6 = c479229a.A06;
        C2H4 c2h4A0V = AbstractC165627oS.A0V(c41681s6);
        C93934aX c93934aXA0h = AbstractC22353AkE.A0h(c2h4A0V);
        AbstractC22361AkM.A1O(this.A02, c93934aXA0h, zA1b);
        c93934aXA0h.A2U(this.A04 ? EnumC34121dP.A06 : EnumC34121dP.A03);
        C28261DSh.A01(c2h4A0V, c93934aXA0h, this, 124);
        EnumC34131dQ enumC34131dQ = EnumC34131dQ.A28;
        String strA08 = AbstractC480029j.A08(c2h4A0V, 2132022082);
        C29V c29v = C29V.A09;
        C29T c29t = C29T.A0D;
        BSR bsrA00 = BSR.A00(enumC34131dQ, c29v, c29t, strA08);
        Integer numValueOf = Integer.valueOf(zA1b ? 1 : 0);
        ArrayList arrayListA1E = AbstractC16250gj.A1E(bsrA00, BSR.A00(EnumC34131dQ.A51, c29v, c29t, AbstractC480029j.A08(c2h4A0V, 2132022083)));
        if (!this.A05) {
            arrayListA1E.add(zA1b ? 1 : 0, BSR.A00(EnumC34131dQ.A5S, c29v, c29t, AbstractC480029j.A08(c2h4A0V, 2132022081)));
        }
        return AbstractC165607oQ.A0Y(new C25014Bp5(null, CJ9.A02, null, new BW6(null, new BT7(DFI.A01(c2h4A0V, this, 25), null, AbstractC480029j.A08(c2h4A0V, 2132032970), null), null, CAZ.A00(COA.A0r, null), AbstractC480029j.A08(c2h4A0V, 2132022084), null, null, numValueOf, numValueOf, arrayListA1E, zA1b, true), this.A02, this.A03), c41681s6, c2h4A0V, c29xA00);
    }
}
