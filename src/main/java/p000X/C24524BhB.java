package p000X;

import android.content.res.Resources;
import android.view.View;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.mig.scheme.interfaces.MigColorScheme;
import java.util.List;

/* renamed from: X.BhB */
/* loaded from: classes6.dex */
public final class C24524BhB extends C1H4 {
    public View.OnClickListener A00;
    public FbUserSession A01;
    public CJW A02;
    public MigColorScheme A03;
    public InterfaceC36401HRb A04;

    @Override // p000X.C1H4
    public C1GB render(C479229a c479229a) throws Resources.NotFoundException {
        BW6 bw6;
        C25014Bp5 c25014Bp5;
        boolean zA1b = AbstractC93734aB.A1b(c479229a);
        C29X c29xA0d = AbstractC165607oQ.A0d(null, AbstractC165607oQ.A0t(C0RG.A00, AbstractC165607oQ.A0f(this.A03.BHB()), 2));
        C41681s6 c41681s6 = c479229a.A06;
        C2H4 c2h4A0V = AbstractC165627oS.A0V(c41681s6);
        FbUserSession fbUserSession = this.A01;
        CJW cjw = this.A02;
        CJW cjw2 = CJW.A02;
        c2h4A0V.A00(new C25126Bqt(null, this.A03, EnumC93924aW.A02, cjw == cjw2 ? EnumC34121dP.A03 : EnumC34121dP.A02, this.A04, null, null, null, zA1b ? 1 : 0, true, zA1b, zA1b, zA1b));
        CJW cjw3 = this.A02;
        C41681s6 c41681s62 = c2h4A0V.A00;
        MigColorScheme migColorScheme = this.A03;
        View.OnClickListener onClickListener = this.A00;
        C24750yX.A0G(fbUserSession, zA1b ? 1 : 0);
        C24750yX.A0G(migColorScheme, 2);
        if (cjw3 == cjw2) {
            C24750yX.A0G(onClickListener, 3);
            String strA0w = AbstractC22353AkE.A0w(c41681s62, C18N.A1V(C1DO.A0A, AbstractC165637oT.A0d(), 36318990782839600L) ? 2132019132 : 2132019131);
            String strA0P = c41681s62.A0P(2132019137);
            CAZ cazA00 = CAZ.A00(COA.A0P, 140);
            EnumC34131dQ enumC34131dQ = EnumC34131dQ.A30;
            String strA0P2 = c41681s62.A0P(2132019130);
            C29V c29v = C29V.A09;
            C29T c29t = C29T.A0D;
            BSR bsr = new BSR(enumC34131dQ, c29v, c29t, strA0P2, strA0w, null);
            Integer numValueOf = Integer.valueOf(zA1b ? 1 : 0);
            List listA10 = AbstractC22356AkH.A10(bsr, new BSR(EnumC34131dQ.A1J, c29v, c29t, c41681s62.A0P(2132019133), c41681s62.A0P(2132019134), null), new BSR(EnumC34131dQ.A47, c29v, c29t, c41681s62.A0P(2132019135), c41681s62.A0P(2132019136), null));
            BT7 bt7 = new BT7(DFH.A01(onClickListener, 77), null, c41681s62.A0P(2132021714), null);
            Resources resourcesA0E = AbstractC22358AkJ.A0E(c41681s62);
            C0DK c0dk = new C0DK(resourcesA0E);
            c0dk.A03(resourcesA0E.getString(2132021713));
            String string = resourcesA0E.getString(2132021726);
            C99o c99o = new C99o("https://www.facebook.com/communitystandards");
            c99o.A02 = zA1b;
            c99o.A03 = zA1b;
            c25014Bp5 = new C25014Bp5(null, CJ9.A02, null, new BW6(null, bt7, null, cazA00, strA0P, null, AbstractC22364AkP.A08(c0dk, migColorScheme, c99o, string), numValueOf, numValueOf, listA10, zA1b, true), migColorScheme, zA1b);
        } else {
            C24750yX.A0G(onClickListener, 3);
            boolean zA1X = C18N.A1X(C273418w.A08(D22.A00), 36318990787754839L);
            Integer numValueOf2 = Integer.valueOf(zA1b ? 1 : 0);
            if (zA1X) {
                String strA0P3 = c41681s62.A0P(2132021729);
                CAZ cazA002 = CAZ.A00(COA.A0P, null);
                EnumC34131dQ enumC34131dQ2 = EnumC34131dQ.A1J;
                String strA0P4 = c41681s62.A0P(2132021716);
                String strA0P5 = c41681s62.A0P(2132021718);
                C29V c29v2 = C29V.A09;
                C29T c29t2 = C29T.A0D;
                bw6 = new BW6(null, new BT7(DFH.A01(onClickListener, 78), null, c41681s62.A0P(2132021714), null), null, cazA002, strA0P3, null, D22.A00(AbstractC22358AkJ.A0E(c41681s62), migColorScheme), numValueOf2, numValueOf2, AbstractC22356AkH.A10(new BSR(enumC34131dQ2, c29v2, c29t2, strA0P4, strA0P5, null), new BSR(EnumC34131dQ.A4S, c29v2, c29t2, c41681s62.A0P(2132021720), c41681s62.A0P(2132021722), null), new BSR(EnumC34131dQ.A3A, c29v2, c29t2, c41681s62.A0P(2132021724), c41681s62.A0P(2132021727), null)), zA1b, true);
            } else {
                String strA0P6 = c41681s62.A0P(2132021728);
                CAZ cazA003 = CAZ.A00(COA.A0Y, null);
                EnumC34131dQ enumC34131dQ3 = EnumC34131dQ.A47;
                String strA0P7 = c41681s62.A0P(2132021715);
                String strA0P8 = c41681s62.A0P(2132021717);
                C29V c29v3 = C29V.A09;
                C29T c29t3 = C29T.A0D;
                bw6 = new BW6(null, new BT7(DFH.A01(onClickListener, 79), null, c41681s62.A0P(2132021714), null), null, cazA003, strA0P6, null, null, numValueOf2, numValueOf2, AbstractC22356AkH.A10(new BSR(enumC34131dQ3, c29v3, c29t3, strA0P7, strA0P8, null), new BSR(EnumC34131dQ.A6q, c29v3, c29t3, c41681s62.A0P(2132021719), c41681s62.A0P(2132021721), null), new BSR(EnumC34131dQ.A4M, c29v3, c29t3, c41681s62.A0P(2132021723), D22.A00(AbstractC22358AkJ.A0E(c41681s62), migColorScheme), null)), zA1b, true);
            }
            c25014Bp5 = new C25014Bp5(null, CJ9.A02, null, bw6, migColorScheme, zA1b);
        }
        return AbstractC165607oQ.A0Y(c25014Bp5, c41681s6, c2h4A0V, c29xA0d);
    }
}
