package p000X;

import com.facebook.auth.usersession.FbUserSession;
import com.facebook.common.callercontext.CallerContext;
import com.facebook.litho.LithoView;
import com.facebook.litho.annotations.Comparable;
import com.facebook.litho.annotations.Prop;
import com.google.common.base.Preconditions;

/* loaded from: classes8.dex */
public final class ISJ extends AbstractC63432tz {

    @Comparable(type = 3)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public int A00;

    @Comparable(type = 13)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public FbUserSession A01;

    @Comparable(type = 13)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public JL5 A02;

    public ISJ() {
        super("GuidedActionItemConfirmComponent");
    }

    @Override // p000X.AbstractC63432tz
    public Object A0l(C89744Gn c89744Gn, Object obj) {
        C39214IjK c39214IjK;
        FbUserSession fbUserSessionA0I;
        Integer num;
        int i = c89744Gn.A01;
        if (i != -1118622769) {
            if (i == -1048037474) {
                C1GB.A04(c89744Gn, obj);
                return null;
            }
            if (i == 2036748691) {
                c39214IjK = ((JL5) c89744Gn.A03[0]).A00;
                if (c39214IjK.A0B != null) {
                    AbstractC36439HSu.A1U("frx_confirmation_screen", c39214IjK.A08.A00.name());
                }
                LithoView lithoView = c39214IjK.A0C;
                Preconditions.checkNotNull(lithoView);
                lithoView.setVisibility(8);
                fbUserSessionA0I = AbstractC36439HSu.A0I(c39214IjK);
                num = C0RG.A0N;
            }
            return null;
        }
        c39214IjK = ((JL5) c89744Gn.A03[0]).A00;
        if (c39214IjK.A0B != null) {
            AbstractC36439HSu.A1U("frx_confirmation_screen", c39214IjK.A08.A00.name());
        }
        LithoView lithoView2 = c39214IjK.A0C;
        Preconditions.checkNotNull(lithoView2);
        lithoView2.setVisibility(8);
        fbUserSessionA0I = AbstractC36439HSu.A0I(c39214IjK);
        num = C0RG.A00;
        C39214IjK.A00(fbUserSessionA0I, c39214IjK, num);
        return null;
    }

    @Override // p000X.AbstractC63432tz
    public C1GB A0m(C41681s6 c41681s6) {
        int i = this.A00;
        JL5 jl5 = this.A02;
        I0O i0oA04 = AbstractC42040JuP.A04(c41681s6);
        i0oA04.A0q(i);
        i0oA04.A06 = c41681s6.A0G(ISJ.class, "GuidedActionItemConfirmComponent", new Object[]{jl5}, 2036748691);
        ((I1C) i0oA04).A03 = EnumC39945IxS.A02;
        EnumC39935IxI enumC39935IxI = EnumC39935IxI.A03;
        ((I1C) i0oA04).A02 = enumC39935IxI;
        CallerContext callerContext = CallerContext.A08;
        C1GB c1gbA0T = i0oA04.A0T(callerContext);
        I0O i0o = new I0O(c41681s6);
        i0o.A06 = c41681s6.A0G(ISJ.class, "GuidedActionItemConfirmComponent", new Object[]{jl5}, -1118622769);
        ((I1C) i0o).A03 = EnumC39945IxS.A06;
        ((I1C) i0o).A02 = enumC39935IxI;
        i0o.A0q(2132021593);
        C1GB c1gbA0T2 = i0o.A0T(callerContext);
        AnonymousClass273 anonymousClass273A0S = AbstractC22353AkE.A0S(c41681s6);
        anonymousClass273A0S.A2P(c1gbA0T);
        return AbstractC22352AkD.A0S(c1gbA0T2, anonymousClass273A0S);
    }

    @Override // p000X.C1GB
    public final Object[] getProps() {
        return new Object[]{Integer.valueOf(this.A00), this.A02, this.A01};
    }
}
