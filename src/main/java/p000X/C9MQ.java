package p000X;

import android.graphics.drawable.Drawable;
import android.widget.ImageView;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.mig.scheme.interfaces.MigColorScheme;

/* renamed from: X.9MQ */
/* loaded from: classes5.dex */
public final class C9MQ extends C1H4 {
    public int A00;
    public ImageView.ScaleType A01;
    public FbUserSession A02;
    public C29X A03;
    public C29V A04;
    public C29T A05;
    public MigColorScheme A06;
    public InterfaceC22548AnS A07;
    public InterfaceC30163EAx A08;
    public C137236bs A09;
    public boolean A0A;

    @Override // p000X.C1H4
    public C1GB render(C479229a c479229a) {
        C24750yX.A0G(c479229a, 0);
        int i = this.A00;
        Object objA00 = C2J4.A00(c479229a, new C22387Akn(this, 44), AnonymousClass001.A1Z(i));
        C24750yX.A0C(objA00);
        Drawable drawable = (Drawable) objA00;
        if (!this.A0A) {
            FbUserSession fbUserSession = this.A02;
            C29X c29x = this.A03;
            C22387Akn c22387Akn = new C22387Akn(this, 43);
            EnumC78663l7 enumC78663l7 = EnumC78663l7.A0O;
            InterfaceC22548AnS interfaceC22548AnS = this.A07;
            return new C25067Bpw(fbUserSession, c29x, enumC78663l7, Integer.valueOf(interfaceC22548AnS.CsH(C0RG.A0V)), AbstractC480029j.A08(c479229a, 2132026800), c22387Akn, interfaceC22548AnS.CsH(C0RG.A0l), true);
        }
        C29Y c29y = C29X.A02;
        C29959E3a c29959E3a = new C29959E3a(this, 44);
        Integer num = C0RG.A1G;
        C29X c29xA00 = C80U.A00(AbstractC165637oT.A0V(num, c29959E3a, 2), num, AbstractC480029j.A04(c479229a));
        C41681s6 c41681s6 = c479229a.A06;
        C2H4 c2h4A0V = AbstractC165627oS.A0V(c41681s6);
        C41681s6 c41681s62 = c2h4A0V.A00;
        C2GG c2ggA05 = C2GF.A05(c41681s62);
        AbstractC49322Fi.A00(c2ggA05, this.A03);
        c2ggA05.A2U(this.A01);
        c2ggA05.A2L(AbstractC480029j.A08(c2h4A0V, 2132026799));
        c2ggA05.A2P(i);
        c2ggA05.A0t(2.0f);
        c2ggA05.A2T(drawable);
        AbstractC165617oR.A17(c2ggA05, c2h4A0V);
        C2HE c2heA05 = C2H9.A05(c41681s62, 0);
        c2heA05.A2p(this.A06);
        AbstractC165607oQ.A1S(c2heA05, c2h4A0V, 2132034750);
        c2heA05.A2o(this.A05);
        c2heA05.A2n(this.A04);
        c2heA05.A0G();
        c2heA05.A2g(1);
        AbstractC93744aC.A1H(c2h4A0V, c2heA05);
        return C2H5.A0Y(c41681s6, c2h4A0V, c29xA00);
    }
}
