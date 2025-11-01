package p000X;

import android.content.Context;
import android.graphics.drawable.Drawable;
import android.text.Spannable;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.attachments.OtherAttachmentData;
import com.facebook.orca.R$dimen.C01882;
import com.facebook.orca.R$drawable.C01892;

/* renamed from: X.9LQ, reason: invalid class name */
/* loaded from: classes5.dex */
public final class C9LQ extends C1H4 {
    public FbUserSession A00;
    public OtherAttachmentData A01;
    public InterfaceC187048r6 A02;
    public InterfaceC22325Ajm A03;
    public C181488gO A04;

    @Override // p000X.C1H4
    public C1GB render(C479229a c479229a) {
        C24750yX.A0G(c479229a, 0);
        C273418w c273418wA00 = C273518x.A00(148084);
        AbstractC272018e.A05(148052);
        Spannable spannableNewSpannable = Spannable.Factory.getInstance().newSpannable(this.A01.A02);
        spannableNewSpannable.setSpan(new C1931199e(), 0, spannableNewSpannable.length(), 33);
        InterfaceC187048r6 interfaceC187048r6 = this.A02;
        C181488gO c181488gO = this.A04;
        int iB2I = interfaceC187048r6.B2I(c181488gO.A0a ? C0RG.A00 : C0RG.A01);
        FbUserSession fbUserSession = this.A00;
        C41681s6 c41681s6 = c479229a.A06;
        C24750yX.A0G(fbUserSession, 0);
        Context contextA00 = C41681s6.A00(c41681s6);
        AbstractC272018e.A05(82071);
        Drawable drawable = contextA00.getDrawable(C01892.orca_convo_bubble_generic_download);
        Drawable drawableA03 = C45801zo.A03.A03(C18N.A0F(contextA00), drawable, iB2I);
        if (drawableA03 != null) {
            drawable = drawableA03;
        }
        C2GO c2goA0e = AbstractC165607oQ.A0e(AbstractC165607oQ.A0g(drawable, c41681s6, 0).A2N(), c41681s6);
        c2goA0e.A0M();
        c2goA0e.A1t(AnonymousClass277.END, 5.0f);
        C2GM c2gmA2N = c2goA0e.A2N();
        C2HE c2heA05 = C2H9.A05(c41681s6, 0);
        InterfaceC187048r6.A00(interfaceC187048r6, c2heA05);
        c2heA05.A2Z();
        AbstractC165617oR.A1R(c2heA05, iB2I);
        c2heA05.A01.A0J = new C2O6(iB2I, iB2I);
        c2heA05.A2q(spannableNewSpannable);
        C2H9 c2h9A2N = c2heA05.A2N();
        C28u c28u = C28u.FLEX_START;
        EnumC49622Gn enumC49622Gn = EnumC49622Gn.FLEX_START;
        C28u c28u2 = C28u.CENTER;
        C29Y c29y = C29X.A02;
        C29X c29xA00 = C61672qw.A00(null, C0RG.A0C, 0.0f, 1).A00(AbstractC165637oT.A0L(null, AbstractC165607oQ.A0r(0, AbstractC480029j.A05(c479229a, C01882._name_removed__res_0x7f19002c)), 0, AbstractC480029j.A05(c479229a, C01882._name_removed__res_0x7f19002c))).A00(AbstractC165637oT.A0P(null, C0RG.A0N, 0));
        C2H4 c2h4A0V = AbstractC165627oS.A0V(c41681s6);
        c2h4A0V.A00(c2gmA2N);
        c2h4A0V.A00(c2h9A2N);
        C178498aH c178498aHA06 = C178498aH.A06(fbUserSession, C2H5.A0k(c41681s6, c2h4A0V, c29xA00, c28u, c28u2, enumC49622Gn), c41681s6, c181488gO);
        c178498aHA06.A01.A04 = new AEA(c273418wA00, this, 1);
        c178498aHA06.A2R(this.A03);
        return c178498aHA06.A2N();
    }
}
