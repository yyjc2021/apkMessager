package p000X;

import com.facebook.auth.usersession.FbUserSession;
import com.facebook.litho.annotations.Comparable;
import com.facebook.litho.annotations.Prop;
import com.facebook.mig.scheme.interfaces.MigColorScheme;
import com.google.common.collect.ImmutableList;

/* loaded from: classes7.dex */
public final class Ex4 extends AbstractC63432tz {

    @Comparable(type = 13)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public FbUserSession A00;

    @Comparable(type = 13)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public MigColorScheme A01;

    @Comparable(type = 13)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public InterfaceC36401HRb A02;

    @Comparable(type = 5)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public ImmutableList A03;

    @Comparable(type = 13)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public String A04;

    public Ex4() {
        super("ReachabilitySettingsIgAccountsLayout");
    }

    @Override // p000X.AbstractC63432tz
    public C1GB A0m(C41681s6 c41681s6) {
        String str = this.A04;
        InterfaceC36401HRb interfaceC36401HRb = this.A02;
        MigColorScheme migColorScheme = this.A01;
        ImmutableList immutableList = this.A03;
        AbstractC93764aE.A0k(0, c41681s6, interfaceC36401HRb, migColorScheme);
        C24750yX.A0G(immutableList, 5);
        C26u c26uA00 = C26D.A00(c41681s6);
        c26uA00.A0K();
        AbstractC22353AkE.A1G(c26uA00, migColorScheme);
        C93934aX c93934aXA05 = C93914aV.A05(c41681s6);
        c93934aXA05.A2X(str);
        c93934aXA05.A2T(migColorScheme);
        c93934aXA05.A2a(false);
        c93934aXA05.A2V(interfaceC36401HRb);
        c26uA00.A2O(c93934aXA05);
        C22957AuU c22957AuUA05 = C22945AuI.A05(c41681s6);
        c22957AuUA05.A2O(immutableList);
        c22957AuUA05.A0K();
        c22957AuUA05.A0D();
        return AbstractC165607oQ.A0X(c26uA00, c22957AuUA05.A01);
    }

    @Override // p000X.C1GB
    public final Object[] getProps() {
        return new Object[]{this.A01, this.A00, this.A03, this.A04, this.A02};
    }
}
