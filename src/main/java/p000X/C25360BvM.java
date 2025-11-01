package p000X;

import android.view.View;
import androidx.core.view.accessibility.AccessibilityNodeInfoCompat;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.litho.annotations.Comparable;
import com.facebook.litho.annotations.Prop;
import com.facebook.messaging.business.common.calltoaction.model.CallToAction;
import com.facebook.mig.scheme.interfaces.MigColorScheme;

/* renamed from: X.BvM, reason: case insensitive filesystem */
/* loaded from: classes6.dex */
public final class C25360BvM extends AbstractC63432tz {

    @Comparable(type = 13)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public FbUserSession A00;

    @Comparable(type = 13)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public C28066DKl A01;

    @Comparable(type = 13)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public S2B A02;

    @Comparable(type = 13)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public MigColorScheme A03;

    public C25360BvM() {
        super("LandingPageCtaButtonComponent");
    }

    @Override // p000X.AbstractC63432tz
    public Object A0l(C89744Gn c89744Gn, Object obj) {
        int i = c89744Gn.A01;
        if (i == -1048037474) {
            C1GB.A04(c89744Gn, obj);
            return null;
        }
        if (i == 466811311) {
            C27632Cyy c27632Cyy = (C27632Cyy) obj;
            C41681s6 c41681s6 = c89744Gn.A00.A00;
            C0U5 c0u5 = c27632Cyy.A01;
            View view = c27632Cyy.A00;
            AccessibilityNodeInfoCompat accessibilityNodeInfoCompat = c27632Cyy.A02;
            C24750yX.A0G(c41681s6, 0);
            C18Q.A0W(c0u5, view, accessibilityNodeInfoCompat);
            c0u5.A0Z(view, accessibilityNodeInfoCompat);
            C0QJ c0qj = C0QJ.A08;
            AbstractC165627oS.A1D(accessibilityNodeInfoCompat, c41681s6.A0C.getString(2132017774));
        }
        return null;
    }

    @Override // p000X.AbstractC63432tz
    public C1GB A0m(C41681s6 c41681s6) {
        String strA0P;
        C25518Bxu c25518Bxu = (C25518Bxu) AbstractC165617oR.A0K(c41681s6);
        FbUserSession fbUserSession = this.A00;
        C28066DKl c28066DKl = this.A01;
        S2B s2b = this.A02;
        MigColorScheme migColorScheme = this.A03;
        boolean z = c25518Bxu.A00;
        AbstractC22363AkO.A1U(fbUserSession, c28066DKl, s2b, migColorScheme);
        AbstractC272018e.A05(82451);
        CallToAction callToAction = c28066DKl.A00;
        if (callToAction == null || (strA0P = callToAction.A00()) == null) {
            strA0P = c41681s6.A0P(2132030575);
        }
        CharSequence charSequence = c28066DKl.A01;
        DS3 ds3 = new DS3(c41681s6, s2b, 10);
        AnonymousClass273 anonymousClass273A01 = AbstractC474926y.A01(c41681s6, null);
        if (!C0BV.A01(migColorScheme.BHB())) {
            anonymousClass273A01.A0l(1.0f);
            anonymousClass273A01.A1T(new HU7(2));
        }
        C29Y c29y = C29X.A02;
        anonymousClass273A01.A2P(new C25098BqR(AbstractC165637oT.A0T(null, C0RG.A08, "landing_page_cta_button_component"), C29V.A0B, ds3, EnumC94054aj.A02, migColorScheme, strA0P, "", null, charSequence, z));
        anonymousClass273A01.A2A("landing_page_cta_button_row_component");
        anonymousClass273A01.A1h(c41681s6.A08(C25360BvM.class, "LandingPageCtaButtonComponent"));
        return anonymousClass273A01.A00;
    }

    @Override // p000X.AbstractC63432tz
    public /* bridge */ /* synthetic */ AbstractC64162vT A0n() {
        return new C25518Bxu();
    }

    @Override // p000X.AbstractC63432tz
    public void A0w(C41681s6 c41681s6, AbstractC64162vT abstractC64162vT) {
        Boolean boolValueOf;
        C25518Bxu c25518Bxu = (C25518Bxu) abstractC64162vT;
        C28066DKl c28066DKl = this.A01;
        boolean zA1Z = AbstractC22357AkI.A1Z(c28066DKl);
        CallToAction callToAction = c28066DKl.A00;
        if (callToAction != null) {
            boolValueOf = AbstractC22353AkE.A0q(callToAction.A0J);
            if (boolValueOf == null) {
                return;
            }
        } else {
            boolValueOf = Boolean.valueOf(zA1Z);
        }
        c25518Bxu.A00 = boolValueOf.booleanValue();
    }

    @Override // p000X.AbstractC63432tz
    public boolean A0y() {
        return true;
    }

    @Override // p000X.C1GB
    public final Object[] getProps() {
        return new Object[]{this.A03, this.A02, this.A00, this.A01};
    }

    @Override // p000X.C1GB
    public /* bridge */ /* synthetic */ C1GB makeShallowCopy() {
        return super.makeShallowCopy();
    }
}
