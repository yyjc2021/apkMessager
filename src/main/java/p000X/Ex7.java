package p000X;

import android.view.View;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.litho.annotations.Comparable;
import com.facebook.litho.annotations.Prop;
import com.facebook.mig.scheme.interfaces.MigColorScheme;

/* loaded from: classes7.dex */
public final class Ex7 extends AbstractC63432tz {

    @Comparable(type = 13)
    @Prop(optional = true, resType = EnumC680238d.NONE)
    public View.OnClickListener A00;

    @Comparable(type = 13)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public FbUserSession A01;

    @Comparable(type = 13)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public MigColorScheme A02;

    @Comparable(type = 13)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public InterfaceC36401HRb A03;

    @Comparable(type = 13)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public String A04;

    @Comparable(type = 3)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public boolean A05;

    public Ex7() {
        super("MessageSearchM4SearchToolbar");
    }

    @Override // p000X.AbstractC63432tz
    public C1GB A0m(C41681s6 c41681s6) {
        C93954aZ c93954aZA09;
        FbUserSession fbUserSession = this.A01;
        String str = this.A04;
        boolean z = this.A05;
        MigColorScheme migColorScheme = this.A02;
        InterfaceC36401HRb interfaceC36401HRb = this.A03;
        View.OnClickListener onClickListener = this.A00;
        C24750yX.A0G(c41681s6, 0);
        AbstractC22361AkM.A0y(1, fbUserSession, migColorScheme, interfaceC36401HRb);
        C93934aX c93934aXA0X = AbstractC22355AkG.A0X(c41681s6, false);
        c93934aXA0X.A2T(migColorScheme);
        c93934aXA0X.A2X(str);
        c93934aXA0X.A2V(interfaceC36401HRb);
        if (z) {
            String strA0P = c41681s6.A0P(2132032674);
            int i = AbstractC93944aY.A00;
            DBA dba = new DBA(AbstractC165617oR.A0u(c41681s6, strA0P, 2132032659));
            dba.A02 = migColorScheme;
            dba.A03 = strA0P;
            dba.A0A(new Gw3(onClickListener, 10));
            c93954aZA09 = dba.A09();
        } else {
            c93954aZA09 = null;
        }
        c93934aXA0X.A2W(c93954aZA09);
        return c93934aXA0X.A2N();
    }

    @Override // p000X.C1GB
    public final Object[] getProps() {
        return new Object[]{Boolean.valueOf(this.A05), this.A02, this.A00, this.A01, this.A04, this.A03};
    }
}
