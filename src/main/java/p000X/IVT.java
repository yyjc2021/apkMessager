package p000X;

import com.facebook.auth.usersession.FbUserSession;
import com.facebook.common.callercontext.CallerContext;
import com.facebook.litho.annotations.Comparable;
import com.facebook.litho.annotations.Prop;
import com.facebook.orca.R$dimen.C01882;

/* loaded from: classes8.dex */
public final class IVT extends AbstractC63432tz {
    public static final CallerContext A03 = CallerContext.A0B("ZeroFlexOptinReconsiderComponent");

    @Comparable(type = 13)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public FbUserSession A00;

    @Comparable(type = 13)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public InterfaceC44475KxH A01;

    @Comparable(type = 13)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public String A02;

    public IVT() {
        super("ZeroFlexOptinReconsiderComponent");
    }

    public static C26T A05(C41681s6 c41681s6) {
        C26u c26uA01 = C26D.A01(c41681s6, null, 0);
        C1071951t c1071951tA05 = C1071851s.A05(c41681s6, 0);
        C28u c28u = C28u.CENTER;
        c1071951tA05.A1o(c28u);
        c1071951tA05.A1K(C01882._name_removed__res_0x7f190002);
        c1071951tA05.A1A(C01882._name_removed__res_0x7f190002);
        c1071951tA05.A2O();
        c26uA01.A2O(c1071951tA05);
        c26uA01.A2V();
        c26uA01.A2R(c28u);
        AbstractC36440HSv.A14(c26uA01, c41681s6);
        return c26uA01.A00;
    }

    @Override // p000X.AbstractC63432tz
    public Object A0l(C89744Gn c89744Gn, Object obj) {
        int i = c89744Gn.A01;
        if (i == -1048037474) {
            C1GB.A04(c89744Gn, obj);
            return null;
        }
        if (i == -411249613) {
            C1GF c1gf = c89744Gn.A00;
            C4AQ c4aq = c1gf.A01;
            C41681s6 c41681s6 = c1gf.A00;
            InterfaceC44475KxH interfaceC44475KxH = ((IVT) c4aq).A01;
            if (c41681s6.A02 != null) {
                c41681s6.A0S(AbstractC22359AkK.A0N(), "updateState:ZeroFlexOptinReconsiderComponent.setShouldShowSpinner");
            }
            interfaceC44475KxH.CSV();
            return null;
        }
        if (i == 826983461) {
            C1GF c1gf2 = c89744Gn.A00;
            C4AQ c4aq2 = c1gf2.A01;
            C41681s6 c41681s62 = c1gf2.A00;
            InterfaceC44475KxH interfaceC44475KxH2 = ((IVT) c4aq2).A01;
            if (c41681s62.A02 != null) {
                c41681s62.A0S(AbstractC22359AkK.A0N(), "updateState:ZeroFlexOptinReconsiderComponent.setShouldShowSpinner");
            }
            interfaceC44475KxH2.CMO();
        }
        return null;
    }

    @Override // p000X.AbstractC63432tz
    public C1GB A0m(C41681s6 c41681s6) {
        IWH iwh = (IWH) AbstractC165617oR.A0K(c41681s6);
        String str = this.A02;
        if (iwh.A00) {
            return A05(c41681s6);
        }
        C41921Jrm c41921JrmA00 = C41921Jrm.A00();
        c41921JrmA00.A03();
        EnumC49722Gy enumC49722Gy = EnumC49722Gy.A03;
        c41921JrmA00.A09(enumC49722Gy);
        C40831JUi c40831JUiA02 = c41921JrmA00.A02();
        C26u c26uA01 = C26D.A01(c41681s6, null, 0);
        I14 i14 = new I14(c41681s6);
        i14.A06 = c41681s6.A0P(2132022799);
        i14.A04 = EnumC40022Iym.A0E;
        AnonymousClass277 anonymousClass277 = AnonymousClass277.TOP;
        i14.A0v(anonymousClass277, C01882._name_removed__res_0x7f19000f);
        AnonymousClass277 anonymousClass2772 = AnonymousClass277.HORIZONTAL;
        i14.A0v(anonymousClass2772, C01882._name_removed__res_0x7f19000d);
        C28u c28u = C28u.CENTER;
        i14.A89(c28u);
        i14.A05 = c40831JUiA02;
        CallerContext callerContext = A03;
        AbstractC42040JuP.A0B(callerContext, i14, c26uA01);
        I14 i142 = new I14(c41681s6);
        i142.A06 = c41681s6.A0Q(2132022798, str);
        i142.A04 = EnumC40022Iym.A06;
        i142.A0v(anonymousClass277, 2132344901);
        i142.A0v(AnonymousClass277.BOTTOM, C01882._name_removed__res_0x7f190014);
        i142.A0v(anonymousClass2772, 2132344837);
        i142.A89(c28u);
        AbstractC42040JuP.A0L(EnumC41571rt.A20, i142, C41921Jrm.A00(), enumC49722Gy);
        AbstractC42040JuP.A0B(callerContext, i142, c26uA01);
        I0O i0o = new I0O(c41681s6);
        i0o.A0t(c41681s6.A0P(2132022797));
        ((I1C) i0o).A03 = EnumC39945IxS.A02;
        AbstractC42040JuP.A0G(i0o, c41681s6, IVT.class, "ZeroFlexOptinReconsiderComponent", 826983461);
        i0o.A0i(AnonymousClass277.ALL, C01882._name_removed__res_0x7f19000e);
        AbstractC42040JuP.A0B(callerContext, i0o, c26uA01);
        I0O i0o2 = new I0O(c41681s6);
        i0o2.A0t(c41681s6.A0P(2132022800));
        ((I1C) i0o2).A03 = EnumC39945IxS.A06;
        AbstractC42040JuP.A0G(i0o2, c41681s6, IVT.class, "ZeroFlexOptinReconsiderComponent", -411249613);
        i0o2.A0i(anonymousClass2772, C01882._name_removed__res_0x7f19000e);
        AbstractC42040JuP.A0B(callerContext, i0o2, c26uA01);
        AbstractC36440HSv.A14(c26uA01, c41681s6);
        C22826AsK c22826AsKA05 = C22827AsL.A05(c41681s6);
        c22826AsKA05.A2R(c26uA01.A00);
        c22826AsKA05.A01.A07 = false;
        c22826AsKA05.A2S(true);
        c22826AsKA05.A0K();
        return c22826AsKA05.A2N();
    }

    @Override // p000X.AbstractC63432tz
    public /* bridge */ /* synthetic */ AbstractC64162vT A0n() {
        return new IWH();
    }

    @Override // p000X.AbstractC63432tz
    public boolean A0y() {
        return true;
    }

    @Override // p000X.C1GB
    public final Object[] getProps() {
        return new Object[]{this.A02, this.A00, this.A01};
    }

    @Override // p000X.C1GB
    public /* bridge */ /* synthetic */ C1GB makeShallowCopy() {
        return super.makeShallowCopy();
    }
}
