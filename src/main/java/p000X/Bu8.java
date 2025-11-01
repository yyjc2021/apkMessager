package p000X;

import com.facebook.auth.usersession.FbUserSession;
import com.facebook.litho.annotations.Comparable;
import com.facebook.litho.annotations.Prop;
import com.facebook.mig.scheme.interfaces.MigColorScheme;

/* loaded from: classes6.dex */
public final class Bu8 extends AbstractC63432tz {

    @Comparable(type = 13)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public FbUserSession A00;

    @Comparable(type = 13)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public MigColorScheme A01;

    @Comparable(type = 13)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public String A02;

    @Comparable(type = 3)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public boolean A03;

    public Bu8() {
        super("IgMediaShareAccountInfoBanner");
    }

    @Override // p000X.AbstractC63432tz
    public C1GB A0m(C41681s6 c41681s6) {
        String str = this.A02;
        boolean z = this.A03;
        MigColorScheme migColorScheme = this.A01;
        AbstractC165637oT.A11(0, c41681s6, str, migColorScheme);
        C26u c26uA00 = C26D.A00(c41681s6);
        c26uA00.A2V();
        c26uA00.A2U();
        c26uA00.A0s(z ? AbstractC165607oQ.A02(EnumC45451zD.A09) : 0.0f);
        AbstractC165617oR.A1G(c26uA00, EnumC45451zD.A09);
        c26uA00.A0a(28.0f);
        c26uA00.A2F(false);
        C2HE c2heA05 = C2H9.A05(c41681s6, 0);
        c2heA05.A2Q();
        c2heA05.A2w(new Object[]{str}, 2132032165);
        c2heA05.A2T();
        c2heA05.A2Z();
        c2heA05.A2g(1);
        c2heA05.A2p(migColorScheme);
        AbstractC165607oQ.A1L(c26uA00, c2heA05);
        return c26uA00.A00;
    }

    @Override // p000X.C1GB
    public final Object[] getProps() {
        return new Object[]{this.A01, this.A00, Boolean.valueOf(this.A03), this.A02};
    }
}
