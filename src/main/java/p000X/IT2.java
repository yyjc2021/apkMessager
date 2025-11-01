package p000X;

import com.facebook.auth.usersession.FbUserSession;
import com.facebook.litho.annotations.Comparable;
import com.facebook.litho.annotations.Prop;
import com.facebook.orca.R;

/* loaded from: classes8.dex */
public final class IT2 extends AbstractC63432tz {

    @Comparable(type = 13)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public FbUserSession A00;

    @Comparable(type = 13)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public C40589JKf A01;

    @Comparable(type = 3)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public boolean A02;

    public IT2() {
        super("StickersListTopSectionComponent");
    }

    @Override // p000X.AbstractC63432tz
    public C45111yW A0k(C41681s6 c41681s6, C45111yW c45111yW) {
        C45111yW c45111yWA00 = AbstractC45101yV.A00(c45111yW);
        AbstractC36437HSs.A1R(c45111yWA00, 361656628182006L);
        return c45111yWA00;
    }

    @Override // p000X.AbstractC63432tz
    public C1GB A0m(C41681s6 c41681s6) {
        IWI iwi = (IWI) AbstractC165617oR.A0K(c41681s6);
        FbUserSession fbUserSession = this.A00;
        boolean z = this.A02;
        InterfaceC44086Kqr interfaceC44086Kqr = iwi.A00;
        InterfaceC44086Kqr interfaceC44086Kqr2 = iwi.A01;
        AbstractC93764aE.A0k(1, fbUserSession, interfaceC44086Kqr, interfaceC44086Kqr2);
        C26u c26uA01 = C26D.A01(c41681s6, null, 0);
        c26uA01.A14(R.attr._name_removed__res_0x7f04043f);
        AnonymousClass273 anonymousClass273A01 = AbstractC474926y.A01(c41681s6, null);
        C38377IJa c38377IJaA05 = IUP.A05(c41681s6);
        c38377IJaA05.A2P(fbUserSession);
        c38377IJaA05.A2O(0);
        if (z) {
            interfaceC44086Kqr = interfaceC44086Kqr2;
        }
        c38377IJaA05.A00.A03 = interfaceC44086Kqr;
        anonymousClass273A01.A2O(c38377IJaA05);
        c26uA01.A2O(anonymousClass273A01);
        return c26uA01.A00;
    }

    @Override // p000X.AbstractC63432tz
    public /* bridge */ /* synthetic */ AbstractC64162vT A0n() {
        return new IWI();
    }

    @Override // p000X.AbstractC63432tz
    public void A0w(C41681s6 c41681s6, AbstractC64162vT abstractC64162vT) {
        IWI iwi = (IWI) abstractC64162vT;
        C40589JKf c40589JKf = this.A01;
        C24750yX.A0G(c40589JKf, 3);
        K5V k5v = new K5V(c40589JKf, 4);
        K5V k5v2 = new K5V(c40589JKf, 5);
        iwi.A00 = k5v;
        iwi.A01 = k5v2;
    }

    @Override // p000X.AbstractC63432tz
    public boolean A0y() {
        return true;
    }

    @Override // p000X.C1GB
    public final Object[] getProps() {
        return new Object[]{this.A00, this.A01, Boolean.valueOf(this.A02)};
    }
}
