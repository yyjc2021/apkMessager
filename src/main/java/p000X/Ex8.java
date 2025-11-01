package p000X;

import com.facebook.auth.usersession.FbUserSession;
import com.facebook.litho.annotations.Comparable;
import com.facebook.litho.annotations.Prop;
import com.facebook.mig.scheme.interfaces.MigColorScheme;
import com.google.common.collect.ImmutableList;
import java.util.BitSet;
import java.util.Collection;
import java.util.List;

/* loaded from: classes7.dex */
public final class Ex8 extends AbstractC63432tz {

    @Comparable(type = 13)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public FbUserSession A00;

    @Comparable(type = 13)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public InterfaceC82763se A01;

    @Comparable(type = 13)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public MigColorScheme A02;

    @Comparable(type = 13)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public InterfaceC36401HRb A03;

    @Comparable(type = 13)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public String A04;

    @Comparable(type = 5)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public List A05;

    @Comparable(type = 3)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public boolean A06;

    public Ex8() {
        super("RestrictedListPickerComponent");
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // p000X.AbstractC63432tz
    public C1GB A0m(C41681s6 c41681s6) {
        C31881Euy c31881Euy;
        FbUserSession fbUserSession = this.A00;
        MigColorScheme migColorScheme = this.A02;
        String str = this.A04;
        boolean z = this.A06;
        List list = this.A05;
        InterfaceC36401HRb interfaceC36401HRb = this.A03;
        InterfaceC82763se interfaceC82763se = this.A01;
        C24750yX.A0G(c41681s6, 0);
        C18Q.A0W(fbUserSession, migColorScheme, str);
        AbstractC93764aE.A14(list, interfaceC36401HRb, interfaceC82763se);
        C26u c26uA00 = C26D.A00(c41681s6);
        C31872Eup c31872EupA05 = C32019Exf.A05(c41681s6);
        C32019Exf c32019Exf = c31872EupA05.A01;
        c32019Exf.A00 = fbUserSession;
        BitSet bitSet = c31872EupA05.A02;
        bitSet.set(1);
        c32019Exf.A05 = str;
        bitSet.set(3);
        c32019Exf.A03 = migColorScheme;
        bitSet.set(0);
        c32019Exf.A06 = true;
        c32019Exf.A04 = interfaceC36401HRb;
        bitSet.set(2);
        c26uA00.A2O(c31872EupA05);
        C480129k c480129kA05 = C29h.A05(c41681s6);
        c480129kA05.A2P(fbUserSession);
        String strA0P = c41681s6.A0P(2132029776);
        C29h c29h = c480129kA05.A01;
        c29h.A0A = strA0P;
        AbstractC22353AkE.A1G(c480129kA05, migColorScheme);
        AbstractC22356AkH.A1I(c480129kA05, migColorScheme);
        c480129kA05.A2Q(C35291GpY.A00);
        c29h.A05 = interfaceC82763se;
        c29h.A00 = 268435456;
        c26uA00.A2P(c480129kA05.A2N());
        if (z) {
            C26u c26uA002 = C26D.A00(c41681s6);
            AbstractC22353AkE.A1G(c26uA002, migColorScheme);
            c26uA002.A2V();
            c26uA002.A0K();
            c26uA002.A2P(ECL.A07(fbUserSession, c41681s6, migColorScheme));
            c31881Euy = c26uA002;
        } else {
            C31881Euy c31881EuyA05 = C32014Exa.A05(c41681s6);
            c31881EuyA05.A2R(fbUserSession);
            AbstractC22353AkE.A1G(c31881EuyA05, migColorScheme);
            c31881EuyA05.A0K();
            c31881EuyA05.A2S(ImmutableList.copyOf((Collection) list));
            c31881Euy = c31881EuyA05;
        }
        c26uA00.A2O(c31881Euy);
        return c26uA00.A00;
    }

    @Override // p000X.C1GB
    public final Object[] getProps() {
        return new Object[]{this.A02, this.A01, this.A00, Boolean.valueOf(this.A06), this.A03, this.A04, this.A05};
    }
}
