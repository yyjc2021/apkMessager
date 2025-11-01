package p000X;

import com.facebook.auth.usersession.FbUserSession;
import com.facebook.litho.annotations.Comparable;
import com.facebook.litho.annotations.Prop;
import com.facebook.mig.scheme.interfaces.MigColorScheme;

/* loaded from: classes6.dex */
public final class BuA extends AbstractC63432tz {

    @Comparable(type = 13)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public FbUserSession A00;

    @Comparable(type = 13)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public MigColorScheme A01;

    @Comparable(type = 13)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public CYW A02;

    @Comparable(type = 3)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public boolean A03;

    public BuA() {
        super("CryptoKeysDeviceView");
    }

    @Override // p000X.AbstractC63432tz
    public C1GB A0m(C41681s6 c41681s6) {
        FbUserSession fbUserSession = this.A00;
        MigColorScheme migColorScheme = this.A01;
        CYW cyw = this.A02;
        boolean z = this.A03;
        C24750yX.A0G(c41681s6, 0);
        AbstractC93764aE.A0j(1, fbUserSession, migColorScheme, cyw);
        C26u c26uA01 = C26D.A01(c41681s6, null, 0);
        c26uA01.A0Y(1.0f);
        C2Sd c2SdA05 = C2SV.A05(c41681s6);
        AbstractC22358AkJ.A1L(new C2SW(), new C2SY(new C44241wy(null, null, null, EnumC44251wz.A03, null, null, 2.0f, 0, 0, 0, false, false, false, false, false), null, null, false, false), c2SdA05);
        c2SdA05.A2a(true);
        c2SdA05.A0Z(1.0f);
        AbstractC22352AkD.A1I(c41681s6);
        C25605BzJ c25605BzJ = new C25605BzJ();
        c25605BzJ.A00 = fbUserSession;
        c25605BzJ.A01 = migColorScheme;
        c25605BzJ.A02 = cyw;
        c25605BzJ.A03 = z;
        c2SdA05.A2W(c25605BzJ);
        return AbstractC165607oQ.A0X(c26uA01, c2SdA05.A2N());
    }

    @Override // p000X.C1GB
    public final Object[] getProps() {
        return new Object[]{this.A01, this.A00, Boolean.valueOf(this.A03), this.A02};
    }
}
