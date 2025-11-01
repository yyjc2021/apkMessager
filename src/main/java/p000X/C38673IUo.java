package p000X;

import com.facebook.auth.usersession.FbUserSession;
import com.facebook.common.callercontext.CallerContext;
import com.facebook.litho.annotations.Comparable;
import com.facebook.litho.annotations.Prop;
import redex.C$StoreFenceHelper;

/* renamed from: X.IUo, reason: case insensitive filesystem */
/* loaded from: classes8.dex */
public final class C38673IUo extends AbstractC63432tz {
    public static final CallerContext A03 = CallerContext.A0B("LatencySelectListComponentSpec");

    @Comparable(type = 13)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public FbUserSession A00;

    @Comparable(type = 13)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public C6IC A01;

    @Comparable(type = 3)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public boolean A02;

    public C38673IUo() {
        super("LatencySelectListComponent");
    }

    @Override // p000X.AbstractC63432tz
    public C45111yW A0k(C41681s6 c41681s6, C45111yW c45111yW) {
        C45111yW c45111yWA00 = AbstractC45101yV.A00(c45111yW);
        AbstractC36437HSs.A1R(c45111yWA00, 900907473652242L);
        return c45111yWA00;
    }

    @Override // p000X.AbstractC63432tz
    public Object A0l(C89744Gn c89744Gn, Object obj) {
        int i = c89744Gn.A01;
        if (i == -1048037474) {
            C1GB.A04(c89744Gn, obj);
            return null;
        }
        if (i == 1019406794) {
            C41681s6 c41681s6 = c89744Gn.A00.A00;
            Object[] objArr = c89744Gn.A03;
            C6IC c6ic = (C6IC) objArr[0];
            boolean zA1b = AbstractC165617oR.A1b(objArr, 1);
            C24750yX.A0G(c41681s6, 0);
            if (c6ic != null) {
                c6ic.A0A(new C39115Ign());
            }
            if (c41681s6.A02 != null) {
                c41681s6.A0S(AbstractC22361AkM.A0H(0, zA1b), "updateState:LatencySelectListComponent.updateIsLowLatencyEnabled");
            }
        }
        return null;
    }

    @Override // p000X.AbstractC63432tz
    public C1GB A0m(C41681s6 c41681s6) {
        IWC iwc = (IWC) AbstractC165617oR.A0K(c41681s6);
        C6IC c6ic = this.A01;
        boolean z = iwc.A00;
        C26u c26uA01 = C26D.A01(c41681s6, null, 0);
        I1F i1f = new I1F(c41681s6);
        i1f.A0r(2132033608);
        i1f.A0q(2132033606);
        i1f.A0B = c6ic != null ? c41681s6.A0G(C38673IUo.class, "LatencySelectListComponent", new Object[]{c6ic, false, false}, 1019406794) : null;
        I0T i0t = new I0T(c41681s6);
        Integer num = C0RG.A00;
        i0t.A06 = num;
        i0t.A07 = true;
        JIT jit = JIT.A00;
        ((AbstractC37922I0s) i0t).A02 = jit;
        JWP jwpA0Q = i0t.A0Q(z ? SY2.A5W : SY2.A5E);
        if (jwpA0Q == null) {
            ((AbstractC42040JuP) i0t).A00 = true;
            jwpA0Q = null;
        }
        ((AbstractC37922I0s) i0t).A00 = jwpA0Q;
        i0t.A08 = !z;
        ((AbstractC37922I0s) i0t).A03 = null;
        ((AbstractC37922I0s) i0t).A04 = "Normal latency toggle icon";
        ((AbstractC37922I0s) i0t).A05 = "Normal latency toggle icon";
        EnumC39929IxC enumC39929IxC = EnumC39929IxC.A08;
        ((AbstractC37922I0s) i0t).A01 = enumC39929IxC;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        i1f.A05 = new C40602JKt(i0t);
        CallerContext callerContext = A03;
        AbstractC42040JuP.A0B(callerContext, i1f, c26uA01);
        I1F i1f2 = new I1F(c41681s6);
        i1f2.A0r(2132033607);
        i1f2.A0q(2132033605);
        i1f2.A0B = c6ic != null ? c41681s6.A0G(C38673IUo.class, "LatencySelectListComponent", new Object[]{c6ic, true, false}, 1019406794) : null;
        I0T i0t2 = new I0T(c41681s6);
        i0t2.A06 = num;
        i0t2.A07 = true;
        ((AbstractC37922I0s) i0t2).A02 = jit;
        JWP jwpA0Q2 = i0t2.A0Q(z ? SY2.A5E : SY2.A5W);
        if (jwpA0Q2 == null) {
            ((AbstractC42040JuP) i0t2).A00 = true;
            jwpA0Q2 = null;
        }
        ((AbstractC37922I0s) i0t2).A00 = jwpA0Q2;
        i0t2.A08 = z;
        ((AbstractC37922I0s) i0t2).A03 = null;
        ((AbstractC37922I0s) i0t2).A04 = "Low latency toggle icon";
        ((AbstractC37922I0s) i0t2).A05 = "Low latency toggle icon";
        ((AbstractC37922I0s) i0t2).A01 = enumC39929IxC;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        i1f2.A05 = new C40602JKt(i0t2);
        AbstractC42040JuP.A0B(callerContext, i1f2, c26uA01);
        return c26uA01.A00;
    }

    @Override // p000X.AbstractC63432tz
    public /* bridge */ /* synthetic */ AbstractC64162vT A0n() {
        return new IWC();
    }

    @Override // p000X.AbstractC63432tz
    public void A0w(C41681s6 c41681s6, AbstractC64162vT abstractC64162vT) {
        ((IWC) abstractC64162vT).A00 = this.A02;
    }

    @Override // p000X.AbstractC63432tz
    public boolean A0y() {
        return true;
    }

    @Override // p000X.C1GB
    public final Object[] getProps() {
        return new Object[]{this.A00, false, Boolean.valueOf(this.A02), this.A01};
    }

    @Override // p000X.C1GB
    public /* bridge */ /* synthetic */ C1GB makeShallowCopy() {
        return super.makeShallowCopy();
    }
}
