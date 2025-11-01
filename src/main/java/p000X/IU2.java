package p000X;

import com.facebook.auth.usersession.FbUserSession;
import com.facebook.common.callercontext.CallerContext;
import com.facebook.litho.annotations.Comparable;
import com.facebook.litho.annotations.Prop;
import com.facebook.orca.R$drawable.C01892;
import com.facebook.zero.cms.ZeroCmsUtil;
import com.facebook.zero.zerobalance.p122ui.AutoflexDataAvailableScreen;

/* loaded from: classes8.dex */
public final class IU2 extends AbstractC63432tz {
    public static final CallerContext A02 = CallerContext.A0B("AutoflexDataAvailableScreenComponentSpec");

    @Comparable(type = 13)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public FbUserSession A00;

    @Comparable(type = 13)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public InterfaceC44145Krp A01;

    public IU2() {
        super("AutoflexDataAvailableScreenComponent");
    }

    @Override // p000X.AbstractC63432tz
    public Object A0l(C89744Gn c89744Gn, Object obj) {
        int i = c89744Gn.A01;
        if (i == -1048037474) {
            C1GB.A04(c89744Gn, obj);
            return null;
        }
        if (i == 826983461) {
            InterfaceC44145Krp interfaceC44145Krp = ((IU2) c89744Gn.A00.A01).A01;
            ((AbstractC90794Lp) C272118f.A01(98397)).A09(C0RG.A0T);
            AutoflexDataAvailableScreen autoflexDataAvailableScreen = (AutoflexDataAvailableScreen) interfaceC44145Krp;
            autoflexDataAvailableScreen.finish();
            C41704Jm7.A00(autoflexDataAvailableScreen.A00);
        }
        return null;
    }

    @Override // p000X.AbstractC63432tz
    public C1GB A0m(C41681s6 c41681s6) {
        FbUserSession fbUserSession = this.A00;
        ZeroCmsUtil zeroCmsUtil = (ZeroCmsUtil) C272118f.A01(49602);
        C26u c26uA01 = C26D.A01(c41681s6, null, 0);
        C49312Fh c49312FhA05 = C49302Fg.A05(c41681s6, 0);
        C28u c28u = C28u.CENTER;
        c49312FhA05.A1o(c28u);
        c49312FhA05.A2R(C01892.null_state_glyphs_news_feed_cross_112);
        c26uA01.A2O(c49312FhA05);
        I14 i14A08 = AbstractC42040JuP.A08(c41681s6, 0);
        String strA04 = zeroCmsUtil.A04(fbUserSession, "autoflex_upgrade_interstitial_title", c41681s6.A0P(2132018936));
        if (strA04 == null) {
            ((AbstractC42040JuP) i14A08).A00 = true;
        }
        i14A08.A06 = strA04;
        i14A08.A04 = EnumC40022Iym.A0G;
        i14A08.A0o(true);
        AbstractC42040JuP.A0N(i14A08, C41921Jrm.A00());
        i14A08.A0t(AnonymousClass277.TOP, 16.0f);
        CallerContext callerContext = A02;
        AbstractC42040JuP.A0B(callerContext, i14A08, c26uA01);
        I14 i14 = new I14(c41681s6);
        String strA042 = zeroCmsUtil.A04(fbUserSession, "autoflex_upgrade_interstitial_desc", c41681s6.A0P(2132018934));
        if (strA042 == null) {
            ((AbstractC42040JuP) i14).A00 = true;
        }
        i14.A06 = strA042;
        AbstractC42040JuP.A0N(i14, AbstractC42040JuP.A09(i14, EnumC40022Iym.A04));
        AnonymousClass277 anonymousClass277 = AnonymousClass277.VERTICAL;
        i14.A0t(anonymousClass277, 10.0f);
        i14.A0t(AnonymousClass277.HORIZONTAL, 40.0f);
        AbstractC42040JuP.A0B(callerContext, i14, c26uA01);
        I0O i0o = new I0O(c41681s6);
        i0o.A89(c28u);
        AbstractC42040JuP.A0G(i0o, c41681s6, IU2.class, "AutoflexDataAvailableScreenComponent", 826983461);
        i0o.A0e(anonymousClass277, 10.0f);
        i0o.A0t(zeroCmsUtil.A04(fbUserSession, "autoflex_upgrade_interstitial_confirm", c41681s6.A0P(2132018933)));
        ((I1C) i0o).A03 = EnumC39945IxS.A06;
        ((I1C) i0o).A02 = EnumC39935IxI.A02;
        AbstractC42040JuP.A0B(CallerContext.A08, i0o, c26uA01);
        c26uA01.A2Q(c28u);
        c26uA01.A2V();
        return c26uA01.A00;
    }

    @Override // p000X.C1GB
    public final Object[] getProps() {
        return new Object[]{this.A00, this.A01};
    }
}
