package p000X;

import android.net.Uri;
import android.text.Layout;
import android.text.TextUtils;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.common.callercontext.CallerContext;
import com.facebook.mig.scheme.interfaces.MigColorScheme;
import com.facebook.orca.R$dimen.C01882;

/* renamed from: X.Boz */
/* loaded from: classes6.dex */
public final class C25008Boz extends C1H4 {
    public static final CallerContext A05 = CallerContext.A0B("MessengerThinQpBannerComponent");
    public FbUserSession A00;
    public C29X A01;
    public C27311CsR A02;
    public MVj A03;
    public MigColorScheme A04;

    @Override // p000X.C1H4
    public C1GB render(C479229a c479229a) {
        C53C c53cA0F;
        C2H1 c2h1;
        C2H1 c2h12;
        C41681s6 c41681s6A0N = AbstractC22352AkD.A0N(c479229a);
        C6G4 c6g4A05 = C6G3.A05(c41681s6A0N);
        FbUserSession fbUserSession = this.A00;
        C29Y c29y = C29X.A02;
        EnumC45451zD enumC45451zD = EnumC45451zD.A04;
        C29X c29xA00 = C61682qx.A00(null, C0RG.A08, 0, C18O.A05(enumC45451zD));
        C2H4 c2h4A0V = AbstractC165627oS.A0V(c41681s6A0N);
        CharSequence charSequence = this.A03.A03;
        if (charSequence == null) {
            c53cA0F = null;
        } else {
            Uri uriA0F = AbstractC93734aB.A0F(charSequence.toString());
            C53E c53eA0L = AbstractC22353AkE.A0L(c2h4A0V);
            AbstractC22358AkJ.A19(c53eA0L, AbstractC165627oS.A0Q(), C53V.A06);
            AbstractC22361AkM.A12(uriA0F, c53eA0L);
            c53eA0L.A2T(A05);
            AbstractC165617oR.A1E(c53eA0L, enumC45451zD);
            AbstractC22357AkI.A1F(c53eA0L);
            c53eA0L.A0M();
            c53cA0F = AbstractC22352AkD.A0F(c53eA0L);
        }
        c2h4A0V.A00(c53cA0F);
        C29X c29xA002 = C61672qw.A00(null, C0RG.A01, 1.0f, 1);
        C41681s6 c41681s6 = c2h4A0V.A00;
        C2H4 c2h4A0V2 = AbstractC165627oS.A0V(c41681s6);
        CharSequence charSequence2 = this.A03.A06;
        if (charSequence2 == null) {
            c2h1 = null;
        } else {
            C29X c29xA0G = AbstractC22362AkN.A0G(null, 2.0d, 0);
            C29T c29t = C29T.A0E;
            c2h1 = new C2H1(Layout.Alignment.ALIGN_NORMAL, TextUtils.TruncateAt.END, AbstractC43861wL.A03, null, c29xA0G, null, EnumC49722Gy.A04, C29V.A09, null, c29t, this.A04, null, charSequence2, null, null, 1.0f, Float.MAX_VALUE, Integer.MAX_VALUE, true, false, true, false, false, false, false);
        }
        c2h4A0V2.A00(c2h1);
        CharSequence charSequence3 = this.A03.A02;
        if (charSequence3 == null) {
            c2h12 = null;
        } else {
            C29X c29xA0G2 = AbstractC22362AkN.A0G(null, 2.0d, 0);
            C29T c29t2 = C29T.A04;
            c2h12 = new C2H1(Layout.Alignment.ALIGN_NORMAL, TextUtils.TruncateAt.END, AbstractC43861wL.A03, null, c29xA0G2, null, EnumC49722Gy.A04, C29V.A0B, null, c29t2, this.A04, null, charSequence3, null, null, 1.0f, Float.MAX_VALUE, Integer.MAX_VALUE, true, false, true, false, false, false, false);
        }
        c2h4A0V2.A00(c2h12);
        CharSequence charSequence4 = this.A03.A04;
        AnonymousClass271 anonymousClass271A0c = null;
        if (charSequence4 != null) {
            C28u c28u = C28u.FLEX_START;
            C41681s6 c41681s62 = c2h4A0V2.A00;
            anonymousClass271A0c = AbstractC22354AkF.A0c(new C22925Atx(DFH.A01(this, 103), fbUserSession, EnumC94054aj.A02, this.A04, C2IH.A05, charSequence4, "", 0, C01882._name_removed__res_0x7f19000a, 0, true), c41681s62, AbstractC165627oS.A0V(c41681s62), null, c28u);
        }
        AbstractC165627oS.A1I(anonymousClass271A0c, c41681s6, c2h4A0V2, c2h4A0V, c29xA002);
        C9NO c9no = null;
        if (this.A03.A07) {
            c9no = new C9NO(AbstractC165607oQ.A0b(C22690Apq.A01(this, 8)), AbstractC22362AkN.A0T(C61692qy.A01(null, C0RG.A00, C28u.FLEX_START, 1), AbstractC22354AkF.A0o(0, AbstractC22359AkK.A07()), 1), C9YR.A04, this.A04, "", true);
        }
        c6g4A05.A2d(AbstractC165617oR.A0J(c9no, c41681s6A0N, c2h4A0V, c29xA00));
        MigColorScheme migColorScheme = this.A04;
        AbstractC22355AkG.A1Q(c6g4A05, migColorScheme);
        c6g4A05.A2X(migColorScheme.BHB());
        c6g4A05.A2Y(C01882._name_removed__res_0x7f19000a);
        c6g4A05.A2Z(C01882._name_removed__res_0x7f190004);
        c6g4A05.A2c(migColorScheme.AbF());
        c6g4A05.A2b(0);
        AbstractC49322Fi.A00(c6g4A05, this.A01);
        return c6g4A05.A2N();
    }
}
