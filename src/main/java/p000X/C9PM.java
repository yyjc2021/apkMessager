package p000X;

import android.view.View;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.litho.annotations.Comparable;
import com.facebook.litho.annotations.Prop;
import com.facebook.messaging.business.common.calltoaction.model.CallToAction;
import com.facebook.messaging.threadview.scheme.interfaces.ThreadViewColorScheme;
import com.google.common.collect.ImmutableList;

/* renamed from: X.9PM */
/* loaded from: classes5.dex */
public final class C9PM extends AbstractC63432tz {

    @Comparable(type = 13)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public FbUserSession A00;

    @Comparable(type = 13)
    @Prop(optional = true, resType = EnumC680238d.NONE)
    public EnumC32459FLb A01;

    @Comparable(type = 13)
    @Prop(optional = true, resType = EnumC680238d.NONE)
    public InterfaceC187018r0 A02;

    @Comparable(type = 5)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public ImmutableList A03;

    public C9PM() {
        super("MigXmaCtaLayout");
    }

    @Override // p000X.AbstractC63432tz
    public Object A0l(C89744Gn c89744Gn, Object obj) {
        int i = c89744Gn.A01;
        if (i == -1351902487) {
            C1GF c1gf = c89744Gn.A00;
            C4AQ c4aq = c1gf.A01;
            C41681s6 c41681s6 = c1gf.A00;
            View view = ((C4b5) obj).A00;
            CallToAction callToAction = (CallToAction) c89744Gn.A03[0];
            C9PM c9pm = (C9PM) c4aq;
            EnumC32459FLb enumC32459FLb = c9pm.A01;
            InterfaceC187018r0 interfaceC187018r0 = c9pm.A02;
            C24750yX.A0G(c41681s6, 0);
            C18P.A1I(view, callToAction);
            if (interfaceC187018r0 != null && enumC32459FLb != null) {
                C6ZP c6zp = C6ZO.A09;
                String str = callToAction.A0E;
                if (str == null) {
                    throw AnonymousClass001.A0O();
                }
                InterfaceC187018r0.A00(c6zp.A01(callToAction, str, enumC32459FLb.dbValue, null), view, new ABP(c41681s6, callToAction), interfaceC187018r0);
                return null;
            }
        } else if (i == -1048037474) {
            C1GB.A04(c89744Gn, obj);
            return null;
        }
        return null;
    }

    @Override // p000X.AbstractC63432tz
    public C1GB A0m(C41681s6 c41681s6) {
        C9QH c9qh = (C9QH) AbstractC165617oR.A0K(c41681s6);
        FbUserSession fbUserSession = this.A00;
        ImmutableList immutableList = this.A03;
        boolean z = c9qh.A00;
        C24750yX.A0H(fbUserSession, 1, immutableList);
        ThreadViewColorScheme threadViewColorSchemeA01 = ((C84443wC) C272118f.A01(68315)).A01();
        C26u c26uA00 = C26D.A00(c41681s6);
        c26uA00.A0T();
        c26uA00.A0z(AbstractC165607oQ.A02(EnumC45451zD.A04));
        C4GG c4ggA0e = C18N.A0e(immutableList);
        while (c4ggA0e.hasNext()) {
            CallToAction callToAction = (CallToAction) c4ggA0e.next();
            boolean zA1P = AnonymousClass001.A1P(immutableList.indexOf(callToAction), immutableList.size() - 1);
            C6GF c6gfA05 = C6GE.A05(c41681s6);
            c6gfA05.A2P(fbUserSession);
            String str = callToAction.A0I;
            if (str == null) {
                throw AnonymousClass001.A0O();
            }
            c6gfA05.A2R(str);
            c6gfA05.A2Q(threadViewColorSchemeA01.A0E);
            c6gfA05.A0G();
            c6gfA05.A1a(c41681s6.A0F(C9PM.class, "MigXmaCtaLayout", new Object[]{callToAction}));
            c6gfA05.A01.A07 = (callToAction.A0J || z) ? false : true;
            c6gfA05.A0T();
            c26uA00.A2P(c6gfA05.A2N());
            if (!zA1P) {
                c26uA00.A0r(6.0f);
            }
        }
        return c26uA00.A00;
    }

    @Override // p000X.AbstractC63432tz
    public /* bridge */ /* synthetic */ AbstractC64162vT A0n() {
        return new C9QH();
    }

    @Override // p000X.AbstractC63432tz
    public void A0w(C41681s6 c41681s6, AbstractC64162vT abstractC64162vT) {
        ((C9QH) abstractC64162vT).A00 = false;
    }

    @Override // p000X.AbstractC63432tz
    public boolean A0y() {
        return true;
    }

    @Override // p000X.C1GB
    public final Object[] getProps() {
        return new Object[]{this.A03, this.A02, this.A01, null, this.A00};
    }

    @Override // p000X.C1GB
    public /* bridge */ /* synthetic */ C1GB makeShallowCopy() {
        return super.makeShallowCopy();
    }
}
