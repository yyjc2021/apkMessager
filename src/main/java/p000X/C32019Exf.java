package p000X;

import com.facebook.auth.usersession.FbUserSession;
import com.facebook.litho.annotations.Comparable;
import com.facebook.litho.annotations.Prop;
import com.facebook.mig.scheme.interfaces.MigColorScheme;
import java.util.BitSet;
import redex.C$StoreFenceHelper;

/* renamed from: X.Exf, reason: case insensitive filesystem */
/* loaded from: classes7.dex */
public final class C32019Exf extends AbstractC63432tz {

    @Comparable(type = 13)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public FbUserSession A00;

    @Comparable(type = 13)
    @Prop(optional = true, resType = EnumC680238d.NONE)
    public C45761zk A01;

    @Comparable(type = 13)
    @Prop(optional = true, resType = EnumC680238d.NONE)
    public S2B A02;

    @Comparable(type = 13)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public MigColorScheme A03;

    @Comparable(type = 13)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public InterfaceC36401HRb A04;

    @Comparable(type = 13)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public String A05;

    @Comparable(type = 3)
    @Prop(optional = true, resType = EnumC680238d.NONE)
    public boolean A06;

    public C32019Exf() {
        super("RestrictedListTitleBarComponent");
    }

    public static C31872Eup A05(C41681s6 c41681s6) {
        C32019Exf c32019Exf = new C32019Exf();
        C31872Eup c31872Eup = new C31872Eup(c32019Exf, c41681s6, 0, 0);
        c31872Eup.A03 = new String[]{"colorScheme", "fbUserSession", "onUpListener", "title"};
        BitSet bitSetA1D = AbstractC93734aB.A1D(4);
        c31872Eup.A02 = bitSetA1D;
        c31872Eup.A01 = c32019Exf;
        c31872Eup.A00 = c41681s6;
        bitSetA1D.clear();
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        return c31872Eup;
    }

    @Override // p000X.AbstractC63432tz
    public C1GB A0m(C41681s6 c41681s6) {
        FbUserSession fbUserSession = this.A00;
        MigColorScheme migColorScheme = this.A03;
        String str = this.A05;
        InterfaceC36401HRb interfaceC36401HRb = this.A04;
        boolean z = this.A06;
        C45761zk c45761zk = this.A01;
        S2B s2b = this.A02;
        C24750yX.A0G(c41681s6, 0);
        AbstractC22363AkO.A1U(fbUserSession, migColorScheme, str, interfaceC36401HRb);
        C93934aX c93934aXA05 = C93914aV.A05(c41681s6);
        c93934aXA05.A2X(str);
        c93934aXA05.A2T(migColorScheme);
        c93934aXA05.A2a(false);
        c93934aXA05.A2U(z ? EnumC34121dP.A03 : EnumC34121dP.A02);
        c93934aXA05.A2V(interfaceC36401HRb);
        C114015Wm c114015Wm = null;
        if (c45761zk != null) {
            int iA02 = c45761zk.A02(EnumC34141dR.A1f);
            if (Integer.valueOf(iA02) != null) {
                int i = AbstractC93944aY.A00;
                C141436jZ c141436jZ = new C141436jZ(AbstractC165607oQ.A09(c41681s6).getString(2132031800));
                c141436jZ.A06 = migColorScheme;
                c141436jZ.A00 = iA02;
                c141436jZ.A04 = s2b;
                c114015Wm = new C114015Wm(c141436jZ);
            }
        }
        c93934aXA05.A2W(c114015Wm);
        return c93934aXA05.A2N();
    }

    @Override // p000X.C1GB
    public final Object[] getProps() {
        return new Object[]{this.A02, this.A03, this.A00, this.A01, this.A04, this.A05, Boolean.valueOf(this.A06)};
    }
}
