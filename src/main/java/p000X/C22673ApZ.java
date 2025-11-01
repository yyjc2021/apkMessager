package p000X;

import com.facebook.auth.usersession.FbUserSession;
import com.facebook.p116ui.emoji.model.BasicEmoji;

/* renamed from: X.ApZ */
/* loaded from: classes6.dex */
public final class C22673ApZ extends C1H4 {
    public final FbUserSession A00;
    public final String A01;
    public final boolean A02;

    public C22673ApZ(FbUserSession fbUserSession, boolean z, String str) {
        C18P.A1I(fbUserSession, str);
        this.A00 = fbUserSession;
        this.A01 = str;
        this.A02 = z;
    }

    @Override // p000X.C1H4
    public C1GB render(C479229a c479229a) {
        boolean zA1Z = AbstractC22360AkL.A1Z(c479229a);
        C08020Dh c08020Dh = AbstractC08010Dg.A00;
        C45441zC c45441zCA0J = AbstractC22355AkG.A0J(c479229a, AbstractC08010Dg.A01.A06(zA1Z ? 1 : 0, AbstractC165637oT.A05(c479229a, 44.0d)));
        boolean z = this.A02;
        C45441zC c45441zCA0J2 = AbstractC22355AkG.A0J(c479229a, z ? -20.0f : -80.0f);
        C45441zC c45441zCA0J3 = AbstractC22355AkG.A0J(c479229a, 1.0f);
        C45441zC c45441zCA01 = AbstractC120625mK.A01(c479229a, AbstractC22355AkG.A0o());
        C45441zC c45441zCA0J4 = AbstractC22355AkG.A0J(c479229a, 0.2f);
        C1075453g c1075453gA00 = C5EN.A00(c479229a, C22674Apa.A00);
        FbUserSession fbUserSession = this.A00;
        boolean zA1X = C18N.A1X(AbstractC93734aB.A0o(fbUserSession, zA1Z ? 1 : 0), 72340576555505191L);
        C2JI.A00(c479229a, new HXQ(2, c1075453gA00, c45441zCA01, c45441zCA0J3, c45441zCA0J4, this, c45441zCA0J2, c45441zCA0J, c479229a), AbstractC22352AkD.A1a());
        C29Y c29y = C29X.A02;
        C29X c29xA0R = AbstractC165637oT.A0R(AbstractC22359AkK.A0O(c45441zCA0J4, AbstractC22359AkK.A0O(c45441zCA0J4, AbstractC22359AkK.A0O(c45441zCA01, AbstractC22359AkK.A0O(c45441zCA0J3, AbstractC22359AkK.A0O(c45441zCA0J2, AbstractC22359AkK.A0O(c45441zCA0J, AbstractC165607oQ.A0d(null, AbstractC22357AkI.A0c()), C0RG.A02), C0RG.A03), C0RG.A00), C0RG.A0j), C0RG.A1G), C0RG.A1O), C0RG.A01, 2, zA1Z);
        C41681s6 c41681s6 = c479229a.A06;
        C2H4 c2h4A0V = AbstractC165627oS.A0V(c41681s6);
        return AbstractC165607oQ.A0Y((z || !zA1X) ? AbstractC165607oQ.A0g(AbstractC165627oS.A0x().Alb(new BasicEmoji(this.A01), AbstractC165637oT.A05(c2h4A0V, 20.0d)), c2h4A0V.A00, zA1Z ? 1 : 0).A2N() : new C123705s5(fbUserSession, null, null, null, C18O.A0Z(), this.A01, 20.0f, 0.002f, true), c41681s6, c2h4A0V, c29xA0R);
    }
}
