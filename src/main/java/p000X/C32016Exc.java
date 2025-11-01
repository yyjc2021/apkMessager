package p000X;

import android.view.ViewOutlineProvider;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.litho.annotations.Comparable;
import com.facebook.litho.annotations.Prop;
import com.facebook.mig.scheme.interfaces.MigColorScheme;
import com.facebook.mig.scheme.schemes.LightColorScheme;

/* renamed from: X.Exc, reason: case insensitive filesystem */
/* loaded from: classes7.dex */
public final class C32016Exc extends AbstractC63432tz {
    public static final MigColorScheme A06 = LightColorScheme.A00();

    @Comparable(type = 3)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public int A00;

    @Comparable(type = 13)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public FbUserSession A01;
    public C89744Gn A02;

    @Comparable(type = 13)
    @Prop(optional = true, resType = EnumC680238d.NONE)
    public MigColorScheme A03;

    @Comparable(type = 13)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public Boolean A04;

    @Comparable(type = 13)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public String A05;

    public C32016Exc() {
        super("MarkAsShippedSubmitButtonComponent");
        this.A03 = A06;
    }

    @Override // p000X.AbstractC63432tz
    public C1GB A0m(C41681s6 c41681s6) {
        Boolean bool = this.A04;
        String str = this.A05;
        int i = this.A00;
        MigColorScheme migColorScheme = this.A03;
        C26u c26uA01 = C26D.A01(c41681s6, null, 0);
        c26uA01.A0L();
        C22935Au7 c22935Au7A05 = C22936Au8.A05(c41681s6);
        c22935Au7A05.A2L("");
        Gw3 gw3 = new Gw3(c41681s6, 5);
        C22936Au8 c22936Au8 = c22935Au7A05.A01;
        c22936Au8.A01 = gw3;
        c22935Au7A05.A2Q(migColorScheme);
        c22935Au7A05.A2M(bool.booleanValue());
        c22936Au8.A04 = str;
        c22935Au7A05.A2P(i);
        c26uA01.A2O(c22935Au7A05);
        AbstractC22353AkE.A1G(c26uA01, migColorScheme);
        c26uA01.A0l(AbstractC22353AkE.A02());
        c26uA01.A1T(ViewOutlineProvider.BOUNDS);
        return c26uA01.A00;
    }

    @Override // p000X.C1GB
    public final Object[] getProps() {
        return new Object[]{this.A05, this.A03, this.A01, this.A04, Integer.valueOf(this.A00)};
    }
}
