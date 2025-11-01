package p000X;

import com.facebook.auth.usersession.FbUserSession;
import com.facebook.litho.annotations.Comparable;
import com.facebook.litho.annotations.Prop;
import com.facebook.mig.scheme.interfaces.MigColorScheme;
import com.google.common.collect.ImmutableList;

/* loaded from: classes7.dex */
public final class ExB extends AbstractC63432tz {

    @Comparable(type = 3)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public int A00;

    @Comparable(type = 13)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public FbUserSession A01;

    @Comparable(type = 13)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public C45761zk A02;

    @Comparable(type = 13)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public FKW A03;

    @Comparable(type = 13)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public S2B A04;

    @Comparable(type = 13)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public HOG A05;

    @Comparable(type = 13)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public MigColorScheme A06;

    @Comparable(type = 13)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public InterfaceC36401HRb A07;

    @Comparable(type = 5)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public ImmutableList A08;

    @Comparable(type = 5)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public ImmutableList A09;

    @Comparable(type = 3)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public boolean A0A;

    @Comparable(type = 3)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public boolean A0B;

    public ExB() {
        super("BlockPeopleFragmentV2View");
    }

    /* JADX WARN: Removed duplicated region for block: B:6:0x0045  */
    @Override // p000X.AbstractC63432tz
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public C1GB A0m(C41681s6 c41681s6) {
        int i;
        C114015Wm c114015Wm;
        C1GB c1gbA2N;
        FbUserSession fbUserSession = this.A01;
        FKW fkw = this.A03;
        ImmutableList immutableList = this.A08;
        MigColorScheme migColorScheme = this.A06;
        InterfaceC36401HRb interfaceC36401HRb = this.A07;
        S2B s2b = this.A04;
        C45761zk c45761zk = this.A02;
        boolean z = this.A0A;
        ImmutableList immutableList2 = this.A09;
        boolean z2 = this.A0B;
        HOG hog = this.A05;
        int i2 = this.A00;
        C18O.A1K(c41681s6, 0, fbUserSession);
        AbstractC22363AkO.A1V(fkw, immutableList, migColorScheme, interfaceC36401HRb, s2b);
        C18O.A1Q(c45761zk, 7, immutableList2);
        C24750yX.A0G(hog, 11);
        C272118f.A01(99183);
        C26u c26uA00 = C26D.A00(c41681s6);
        boolean zA00 = C182508iO.A00(fbUserSession);
        if (fkw == FKW.A02) {
            i = zA00 ? 2132019290 : 2132019289;
        }
        C93934aX c93934aXA05 = C93914aV.A05(c41681s6);
        c93934aXA05.A2S(i);
        c93934aXA05.A2T(migColorScheme);
        c93934aXA05.A2a(false);
        if (fkw != FKW.A03) {
            int iA02 = c45761zk.A02(EnumC34141dR.A1f);
            int i3 = AbstractC93944aY.A00;
            C141436jZ c141436jZ = new C141436jZ(AbstractC165607oQ.A09(c41681s6).getString(2132019285));
            c141436jZ.A06 = migColorScheme;
            c141436jZ.A00 = iA02;
            c141436jZ.A04 = s2b;
            c114015Wm = new C114015Wm(c141436jZ);
        } else {
            c114015Wm = null;
        }
        c93934aXA05.A2W(c114015Wm);
        c93934aXA05.A2V(interfaceC36401HRb);
        c26uA00.A2P(c93934aXA05.A2N());
        if (z2) {
            C31882Euz c31882EuzA06 = C32057EyH.A06(c41681s6);
            c31882EuzA06.A2P(fbUserSession);
            c31882EuzA06.A2R(immutableList2);
            C32057EyH c32057EyH = c31882EuzA06.A01;
            c32057EyH.A02 = i2;
            c32057EyH.A05 = FKY.A03;
            c32057EyH.A04 = hog;
            AbstractC22353AkE.A1G(c31882EuzA06, migColorScheme);
            c31882EuzA06.A2Q(migColorScheme);
            C32057EyH c32057EyHA2N = c31882EuzA06.A2N();
            C24750yX.A0C(c32057EyHA2N);
            c26uA00.A2P(c32057EyHA2N);
        }
        if (z) {
            C26u c26uA002 = C26D.A00(c41681s6);
            AbstractC22353AkE.A1G(c26uA002, migColorScheme);
            c26uA002.A2V();
            c26uA002.A0K();
            c26uA002.A2P(ECL.A07(fbUserSession, c41681s6, migColorScheme));
            c26uA00.A2O(c26uA002);
        } else {
            if (immutableList.isEmpty()) {
                C26u c26uA003 = C26D.A00(c41681s6);
                AbstractC22353AkE.A1G(c26uA003, migColorScheme);
                c26uA003.A0K();
                C2HE c2heA0n = AbstractC165607oQ.A0n(c41681s6, migColorScheme, 0);
                c2heA0n.A2q(AbstractC165607oQ.A09(c41681s6).getString(2132029125));
                c2heA0n.A2V();
                c2heA0n.A2W();
                c2heA0n.A2S();
                AbstractC165607oQ.A1L(c26uA003, c2heA0n);
                c1gbA2N = c26uA003.A00;
            } else {
                C31881Euy c31881EuyA05 = C32014Exa.A05(c41681s6);
                c31881EuyA05.A2R(fbUserSession);
                AbstractC22353AkE.A1G(c31881EuyA05, migColorScheme);
                c31881EuyA05.A0K();
                c31881EuyA05.A2S(immutableList);
                c1gbA2N = c31881EuyA05.A2N();
                C24750yX.A0C(c1gbA2N);
            }
            c26uA00.A2P(c1gbA2N);
        }
        return c26uA00.A00;
    }

    @Override // p000X.C1GB
    public final Object[] getProps() {
        return new Object[]{this.A04, this.A08, this.A03, this.A06, this.A01, Boolean.valueOf(this.A0A), this.A02, Integer.valueOf(this.A00), Boolean.valueOf(this.A0B), this.A05, this.A09, this.A07};
    }
}
