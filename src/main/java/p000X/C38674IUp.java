package p000X;

import android.view.View;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.common.callercontext.CallerContext;
import com.facebook.common.callercontext.ContextChain;
import com.facebook.litho.annotations.Comparable;
import com.facebook.litho.annotations.Prop;
import java.util.BitSet;
import redex.C$StoreFenceHelper;

/* renamed from: X.IUp */
/* loaded from: classes8.dex */
public final class C38674IUp extends AbstractC63432tz {
    public static final C53F A05 = AbstractC22352AkD.A0G(AbstractC165627oS.A0Q());

    @Comparable(type = 13)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public FbUserSession A00;

    @Comparable(type = 13)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public C40585JKb A01;

    @Comparable(type = 13)
    @Prop(optional = true, resType = EnumC680238d.NONE)
    public String A02;

    @Comparable(type = 13)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public String A03;

    @Comparable(type = 3)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public boolean A04;

    public C38674IUp() {
        super("HomeFragmentComponent");
    }

    @Override // p000X.AbstractC63432tz
    public C1GB A0M(C41681s6 c41681s6, int i, int i2) {
        C38377IJa c38377IJaA05;
        C38735IWy c38735IWy = (C38735IWy) AbstractC165617oR.A0K(c41681s6);
        FbUserSession fbUserSession = this.A00;
        String str = this.A03;
        boolean z = this.A04;
        String str2 = this.A02;
        InterfaceC44086Kqr interfaceC44086Kqr = c38735IWy.A01;
        InterfaceC44086Kqr interfaceC44086Kqr2 = c38735IWy.A02;
        InterfaceC44086Kqr interfaceC44086Kqr3 = c38735IWy.A00;
        InterfaceC44086Kqr interfaceC44086Kqr4 = c38735IWy.A03;
        ContextChain contextChain = (ContextChain) c41681s6.A0L(ContextChain.class);
        AbstractC22360AkL.A1O(fbUserSession, str);
        C24750yX.A0G(interfaceC44086Kqr, 8);
        AbstractC93744aC.A1L(interfaceC44086Kqr2, 9, interfaceC44086Kqr3);
        C24750yX.A0G(interfaceC44086Kqr4, 11);
        CallerContext callerContextA04 = CallerContext.A04(new ContextChain(contextChain, MDo.__redex_internal_original_name, "avatars_home"));
        C26u c26uA01 = C26D.A01(c41681s6, null, 0);
        C38622ISo c38622ISo = new C38622ISo();
        IGD igd = new IGD(c38622ISo, c41681s6, 0, 0);
        igd.A03 = new String[]{"accessibilityLabel", "backgroundAspectRatio", "fbUserSession", "imageComponent"};
        BitSet bitSetA1D = AbstractC93734aB.A1D(4);
        igd.A02 = bitSetA1D;
        igd.A00 = c38622ISo;
        igd.A01 = c41681s6;
        bitSetA1D.clear();
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        c38622ISo.A01 = fbUserSession;
        bitSetA1D.set(2);
        c38622ISo.A03 = str2;
        bitSetA1D.set(0);
        c38622ISo.A00 = View.MeasureSpec.getSize(i) / View.MeasureSpec.getSize(i2);
        bitSetA1D.set(1);
        C53E c53eA06 = C53C.A06(c41681s6);
        c53eA06.A0Y(1.0f);
        AnonymousClass277 anonymousClass277 = AnonymousClass277.TOP;
        c53eA06.A1t(anonymousClass277, 40.0f);
        c53eA06.A2T(callerContextA04);
        AbstractC22354AkF.A1E(c53eA06, str);
        c53eA06.A2R(A05);
        c53eA06.A0D();
        igd.A00.A02 = AbstractC165627oS.A0U(c53eA06.A00);
        igd.A02.set(3);
        c26uA01.A2O(igd);
        AnonymousClass273 anonymousClass273A01 = AbstractC474926y.A01(c41681s6, null);
        C26u c26uA012 = C26D.A01(c41681s6, null, 0);
        C38377IJa c38377IJaA052 = IUP.A05(c41681s6);
        c38377IJaA052.A2P(fbUserSession);
        c38377IJaA052.A2O(0);
        IUP iup = c38377IJaA052.A00;
        iup.A03 = interfaceC44086Kqr;
        iup.A00 = 2132022566;
        c26uA012.A2O(c38377IJaA052);
        anonymousClass273A01.A2O(c26uA012);
        AbstractC88894Cm abstractC88894CmA01 = C26D.A01(c41681s6, null, 0);
        abstractC88894CmA01.A0W(1.0f);
        anonymousClass273A01.A2O(abstractC88894CmA01);
        C26u c26uA013 = C26D.A01(c41681s6, null, 0);
        c26uA013.A1s(anonymousClass277, 6.0f);
        if (z) {
            c38377IJaA05 = IUP.A05(c41681s6);
            c38377IJaA05.A2P(fbUserSession);
            IUP iup2 = c38377IJaA05.A00;
            iup2.A05 = 8;
            iup2.A04 = 0;
            c38377IJaA05.A2O(7);
            iup2.A03 = interfaceC44086Kqr2;
        } else {
            c38377IJaA05 = null;
        }
        c26uA013.A2O(c38377IJaA05);
        C38377IJa c38377IJaA053 = IUP.A05(c41681s6);
        c38377IJaA053.A2P(fbUserSession);
        IUP iup3 = c38377IJaA053.A00;
        iup3.A05 = 8;
        iup3.A04 = 0;
        c38377IJaA053.A2O(8);
        AbstractC165607oQ.A1O(c41681s6);
        String strValueOf = String.valueOf(0);
        IUP iup4 = c38377IJaA053.A00;
        iup4.A06 = strValueOf;
        iup4.A03 = interfaceC44086Kqr4;
        iup4.A00 = 2132022569;
        c26uA013.A2O(c38377IJaA053);
        C38377IJa c38377IJaA054 = IUP.A05(c41681s6);
        c38377IJaA054.A2P(fbUserSession);
        IUP iup5 = c38377IJaA054.A00;
        iup5.A05 = 8;
        iup5.A04 = 0;
        c38377IJaA054.A2O(6);
        iup5.A00 = 2132022565;
        iup5.A03 = interfaceC44086Kqr3;
        c26uA013.A2O(c38377IJaA054);
        anonymousClass273A01.A2O(c26uA013);
        c26uA01.A2O(anonymousClass273A01);
        return c26uA01.A00;
    }

    @Override // p000X.AbstractC63432tz
    public AbstractC51872Rq A0P(C41681s6 c41681s6) {
        EnumC51922Rv enumC51922Rv = AbstractC51872Rq.A04;
        C51932Rw c51932RwA0L = AbstractC22357AkI.A0L(enumC51922Rv, "TRANSITION_KEY_POPOVER_CARD");
        Integer num = C0RG.A0N;
        c51932RwA0L.A04(new C125505vU(num, 100.0f));
        c51932RwA0L.A05(new C125505vU(num, 100.0f));
        C51932Rw c51932RwA00 = AbstractC51872Rq.A00(enumC51922Rv, "TRANSITION_KEY_POPOVER_BACKGROUND");
        AbstractC22352AkD.A1L(c51932RwA00);
        AbstractC22358AkJ.A1J(c51932RwA00);
        return AbstractC22357AkI.A0K(c51932RwA0L, c51932RwA00);
    }

    @Override // p000X.AbstractC63432tz
    public C45111yW A0k(C41681s6 c41681s6, C45111yW c45111yW) {
        C45111yW c45111yWA00 = AbstractC45101yV.A00(c45111yW);
        AbstractC36437HSs.A1R(c45111yWA00, 361656628182006L);
        return c45111yWA00;
    }

    @Override // p000X.AbstractC63432tz
    public /* bridge */ /* synthetic */ AbstractC64162vT A0n() {
        return new C38735IWy();
    }

    @Override // p000X.AbstractC63432tz
    public void A0w(C41681s6 c41681s6, AbstractC64162vT abstractC64162vT) {
        C38735IWy c38735IWy = (C38735IWy) abstractC64162vT;
        C40585JKb c40585JKb = this.A01;
        C24750yX.A0G(c40585JKb, 5);
        K5V k5v = new K5V(c40585JKb, 0);
        K5V k5v2 = new K5V(c40585JKb, 1);
        K5V k5v3 = new K5V(c40585JKb, 2);
        K5V k5v4 = new K5V(c40585JKb, 3);
        c38735IWy.A01 = k5v;
        c38735IWy.A02 = k5v2;
        c38735IWy.A00 = k5v3;
        c38735IWy.A03 = k5v4;
    }

    @Override // p000X.AbstractC63432tz
    public boolean A0y() {
        return true;
    }

    @Override // p000X.C1GB
    public boolean canMeasure() {
        return true;
    }

    @Override // p000X.C1GB
    public final Object[] getProps() {
        return new Object[]{this.A02, this.A03, this.A00, this.A01, Boolean.valueOf(this.A04), AbstractC93734aB.A10()};
    }
}
