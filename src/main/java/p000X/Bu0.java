package p000X;

import com.facebook.auth.usersession.FbUserSession;
import com.facebook.litho.annotations.Comparable;
import com.facebook.litho.annotations.Prop;
import com.facebook.mig.scheme.interfaces.MigColorScheme;
import com.facebook.orca.R$dimen.C01882;

/* loaded from: classes6.dex */
public final class Bu0 extends AbstractC63432tz {

    @Comparable(type = 13)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public FbUserSession A00;

    @Comparable(type = 13)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public G9X A01;

    @Comparable(type = 13)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public MigColorScheme A02;

    public Bu0() {
        super("MontageArchiveComponent");
    }

    @Override // p000X.AbstractC63432tz
    public C1GB A0m(C41681s6 c41681s6) {
        FbUserSession fbUserSession = this.A00;
        G9X g9x = this.A01;
        MigColorScheme migColorScheme = this.A02;
        boolean zA1a = AbstractC22361AkM.A1a(c41681s6, fbUserSession, g9x);
        C24750yX.A0G(migColorScheme, 3);
        C2Sd c2SdA05 = C2SV.A05(c41681s6);
        c2SdA05.A2Q(new C23191Ayj(AbstractC165607oQ.A09(c41681s6).getDimension(C01882._name_removed__res_0x7f190008)));
        c2SdA05.A01.A0W = false;
        AbstractC22352AkD.A1I(c41681s6);
        C25599BzD c25599BzD = new C25599BzD();
        c25599BzD.A00 = fbUserSession;
        c25599BzD.A01 = g9x;
        c25599BzD.A02 = migColorScheme;
        c2SdA05.A2W(c25599BzD);
        C2SX c2sx = new C2SX();
        C44261x0 c44261x0A00 = AbstractC1287864x.A00();
        c44261x0A00.A00 = 1.0f;
        c2sx.A00 = c44261x0A00.A00();
        C2SY c2syA00 = c2sx.A00();
        C59F c59f = new C59F();
        c59f.A02 = zA1a ? 1 : 0;
        c59f.A01 = 3;
        c59f.A0A = false;
        c59f.A08 = c2syA00;
        c59f.A09 = zA1a;
        c2SdA05.A2Y(c59f.ACS());
        c2SdA05.A2a(zA1a);
        return c2SdA05.A2N();
    }

    @Override // p000X.C1GB
    public final Object[] getProps() {
        return new Object[]{this.A00, this.A01, this.A02};
    }
}
