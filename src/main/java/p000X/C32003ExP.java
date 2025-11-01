package p000X;

import android.text.Html;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.litho.annotations.Comparable;
import com.facebook.litho.annotations.Prop;
import com.facebook.mig.scheme.interfaces.MigColorScheme;

/* renamed from: X.ExP, reason: case insensitive filesystem */
/* loaded from: classes7.dex */
public final class C32003ExP extends AbstractC63432tz {

    @Comparable(type = 13)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public FbUserSession A00;

    @Comparable(type = 13)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public MigColorScheme A01;

    public C32003ExP() {
        super("WorkLobbyGuestDisclaimerComponent");
    }

    @Override // p000X.AbstractC63432tz
    public C1GB A0m(C41681s6 c41681s6) {
        C32078Eyc c32078Eyc = (C32078Eyc) AbstractC165617oR.A0K(c41681s6);
        MigColorScheme migColorScheme = this.A01;
        InterfaceC44461Kx3 interfaceC44461Kx3 = c32078Eyc.A00;
        C2HE c2heA0n = AbstractC165607oQ.A0n(c41681s6, migColorScheme, AbstractC22357AkI.A1Y(migColorScheme) ? 1 : 0);
        c2heA0n.A2q(Html.fromHtml(AbstractC165607oQ.A09(c41681s6).getString(2132035551)));
        c2heA0n.A2W();
        c2heA0n.A01.A0O = interfaceC44461Kx3;
        c2heA0n.A2V();
        c2heA0n.A2s(true);
        EnumC45451zD enumC45451zD = EnumC45451zD.A04;
        AbstractC93744aC.A1E(c2heA0n, enumC45451zD);
        AbstractC165617oR.A1H(c2heA0n, EnumC45451zD.A03);
        AbstractC165617oR.A1G(c2heA0n, enumC45451zD);
        c2heA0n.A2S();
        c2heA0n.A0L();
        c2heA0n.A2A("DISCLAIMER_TEXT");
        return c2heA0n.A2N();
    }

    @Override // p000X.AbstractC63432tz
    public /* bridge */ /* synthetic */ AbstractC64162vT A0n() {
        return new C32078Eyc();
    }

    @Override // p000X.AbstractC63432tz
    public void A0w(C41681s6 c41681s6, AbstractC64162vT abstractC64162vT) {
        FbUserSession fbUserSession = this.A00;
        C24750yX.A0I(c41681s6, fbUserSession);
        ((C32078Eyc) abstractC64162vT).A00 = new Gz8(fbUserSession, AbstractC165607oQ.A0Q(), c41681s6);
    }

    @Override // p000X.AbstractC63432tz
    public boolean A0y() {
        return true;
    }

    @Override // p000X.C1GB
    public final Object[] getProps() {
        return new Object[]{this.A01, this.A00};
    }
}
