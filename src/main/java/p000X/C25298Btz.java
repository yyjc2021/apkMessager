package p000X;

import com.facebook.auth.usersession.FbUserSession;
import com.facebook.litho.annotations.Comparable;
import com.facebook.litho.annotations.Prop;
import com.facebook.mig.scheme.interfaces.MigColorScheme;
import com.facebook.orca.R$dimen.C01882;
import redex.C$StoreFenceHelper;

/* renamed from: X.Btz, reason: case insensitive filesystem */
/* loaded from: classes6.dex */
public final class C25298Btz extends AbstractC63432tz {

    @Comparable(type = 13)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public FbUserSession A00;

    @Comparable(type = 12)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public C89744Gn A01;

    @Comparable(type = 13)
    @Prop(optional = true, resType = EnumC680238d.NONE)
    public MigColorScheme A02;

    public C25298Btz() {
        super("MarkAsShippedTrackingNumberInputComponent");
    }

    @Override // p000X.AbstractC63432tz
    public C1GB A0m(C41681s6 c41681s6) {
        C89744Gn c89744Gn = this.A01;
        MigColorScheme migColorScheme = this.A02;
        DAl dAlA01 = DAl.A01();
        dAlA01.A08(c41681s6.A0P(2132025147));
        C29T c29t = C29T.A09;
        C06D.A02(c89744Gn);
        C06D.A02(migColorScheme);
        C5BW c5bw = new C5BW();
        c5bw.A05 = "";
        c5bw.A02 = c89744Gn;
        c5bw.A04 = migColorScheme;
        c5bw.A03 = c29t;
        c5bw.A00 = 2132025146;
        c5bw.A01 = C01882._name_removed__res_0x7f19002d;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        dAlA01.A05 = c5bw;
        dAlA01.A07 = migColorScheme;
        InterfaceC163557ke interfaceC163557keA05 = dAlA01.A05();
        C58H c58hA05 = C58G.A05(c41681s6);
        c58hA05.A2P(interfaceC163557keA05);
        AbstractC22353AkE.A1G(c58hA05, migColorScheme);
        return c58hA05.A2N();
    }

    @Override // p000X.C1GB
    public final Object[] getProps() {
        return new Object[]{this.A02, this.A00, this.A01};
    }
}
