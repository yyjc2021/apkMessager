package p000X;

import android.graphics.drawable.Drawable;
import android.view.View;
import android.widget.ImageView;
import androidx.core.view.accessibility.AccessibilityNodeInfoCompat;
import com.facebook.litho.annotations.Comparable;
import com.facebook.litho.annotations.Prop;
import com.facebook.mig.scheme.interfaces.MigColorScheme;

/* renamed from: X.4ag */
/* loaded from: classes4.dex */
public final class C94024ag extends AbstractC63432tz {

    @Comparable(type = 3)
    @Prop(optional = false, resType = EnumC680238d.DIMEN_SIZE)
    public int A00;

    @Comparable(type = 3)
    @Prop(optional = false, resType = EnumC680238d.COLOR)
    public int A01;

    @Comparable(type = 13)
    @Prop(optional = true, resType = EnumC680238d.DRAWABLE)
    public Drawable A02;

    @Comparable(type = 13)
    @Prop(optional = true, resType = EnumC680238d.NONE)
    public S2B A03;

    @Comparable(type = 13)
    @Prop(optional = true, resType = EnumC680238d.NONE)
    public S2B A04;

    @Comparable(type = 13)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public MigColorScheme A05;

    @Comparable(type = 13)
    @Prop(optional = true, resType = EnumC680238d.NONE)
    public CharSequence A06;

    @Comparable(type = 3)
    @Prop(optional = true, resType = EnumC680238d.NONE)
    public boolean A07;

    @Comparable(type = 3)
    @Prop(optional = true, resType = EnumC680238d.NONE)
    public boolean A08;

    @Comparable(type = 3)
    @Prop(optional = true, resType = EnumC680238d.NONE)
    public boolean A09;

    @Comparable(type = 3)
    @Prop(optional = true, resType = EnumC680238d.NONE)
    public boolean A0A;

    public C94024ag() {
        super("MigTitleBarButtonComponent");
        this.A07 = true;
        this.A0A = true;
    }

    public static C94034ah A05(C41681s6 c41681s6) {
        return new C94034ah(c41681s6, new C94024ag());
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    @Override // p000X.AbstractC63432tz
    public Object A0l(C89744Gn c89744Gn, Object obj) {
        switch (c89744Gn.A01) {
            case -1933296085:
                C27632Cyy c27632Cyy = (C27632Cyy) obj;
                C1GF c1gf = c89744Gn.A00;
                C4AQ c4aq = c1gf.A01;
                C41681s6 c41681s6 = c1gf.A00;
                C0U5 c0u5 = c27632Cyy.A01;
                View view = c27632Cyy.A00;
                AccessibilityNodeInfoCompat accessibilityNodeInfoCompat = c27632Cyy.A02;
                C94024ag c94024ag = (C94024ag) c4aq;
                AnonymousClass260 anonymousClass260A0I = c41681s6.A05;
                if (anonymousClass260A0I == null) {
                    anonymousClass260A0I = c41681s6.A0I();
                }
                C94044ai c94044ai = (C94044ai) anonymousClass260A0I.A00();
                boolean z = c94024ag.A09;
                boolean z2 = c94044ai.A01;
                C24750yX.A0G(c0u5, 2);
                C24750yX.A0G(view, 3);
                C24750yX.A0G(accessibilityNodeInfoCompat, 4);
                c0u5.A0Z(view, accessibilityNodeInfoCompat);
                if (z2 && z && AbstractC879047q.A01(c41681s6.A0C, true)) {
                    view.performAccessibilityAction(64, null);
                    if (c41681s6.A02 != null) {
                        c41681s6.A0S(new C52122Sr(AbstractC93744aC.A1a(false), 0), "updateState:MigTitleBarButtonComponent.updateInitializedState");
                        return null;
                    }
                }
                return null;
            case -1351902487:
                View view2 = ((C4b5) obj).A00;
                S2B s2b = (S2B) c89744Gn.A03[0];
                C24750yX.A0G(view2, 1);
                C24750yX.A0G(s2b, 2);
                s2b.onClick(view2);
                return null;
            case -1048037474:
                C1GB.A04(c89744Gn, obj);
                return null;
            case 71235917:
                C4AQ c4aq2 = c89744Gn.A00.A01;
                View view3 = ((C208549vb) obj).A00;
                S2B s2b2 = ((C94024ag) c4aq2).A04;
                C24750yX.A0G(view3, 2);
                if (s2b2 != null) {
                    s2b2.onClick(view3);
                }
                return AnonymousClass001.A0K();
            case 1803022739:
                C41681s6 c41681s62 = c89744Gn.A00.A00;
                AnonymousClass260 anonymousClass260A0I2 = c41681s62.A05;
                if (anonymousClass260A0I2 == null) {
                    anonymousClass260A0I2 = c41681s62.A0I();
                }
                C24750yX.A0G(((C94044ai) anonymousClass260A0I2.A00()).A00, 2);
                return null;
            default:
                return null;
        }
    }

    @Override // p000X.AbstractC63432tz
    public C1GB A0m(C41681s6 c41681s6) {
        AnonymousClass260 anonymousClass260A0I = c41681s6.A05;
        if (anonymousClass260A0I == null) {
            anonymousClass260A0I = c41681s6.A0I();
        }
        C94044ai c94044ai = (C94044ai) anonymousClass260A0I.A00();
        MigColorScheme migColorScheme = this.A05;
        int i = this.A00;
        int iAk7 = this.A01;
        boolean z = this.A0A;
        Drawable drawable = this.A02;
        CharSequence charSequence = this.A06;
        boolean z2 = this.A07;
        S2B s2b = this.A03;
        S2B s2b2 = this.A04;
        boolean z3 = this.A08;
        boolean z4 = c94044ai.A01;
        C57162hE c57162hE = c94044ai.A00;
        C24750yX.A0G(migColorScheme, 1);
        C24750yX.A0G(c57162hE, 12);
        if (z3 && !z4 && c41681s6.A02 != null) {
            c41681s6.A0S(new C52122Sr(AbstractC93744aC.A1a(true), 0), "updateState:MigTitleBarButtonComponent.updateInitializedState");
        }
        C2GG c2ggA05 = C2GF.A05(c41681s6);
        c2ggA05.A2A("title_bar_icon");
        c2ggA05.A2U(ImageView.ScaleType.CENTER);
        c2ggA05.A1J(i);
        c2ggA05.A19(i);
        c2ggA05.A2T(drawable);
        c2ggA05.A1Q(AbstractC50172Iv.A02(migColorScheme, i / 2.0f));
        c2ggA05.A28("android.widget.Button");
        c2ggA05.A2L(charSequence);
        c2ggA05.A2H(z4);
        c2ggA05.A1a(s2b != null ? c41681s6.A06(C1GE.A03, C94024ag.class, "MigTitleBarButtonComponent", new Object[]{s2b}, -1351902487) : null);
        c2ggA05.A1g(s2b2 != null ? c41681s6.A06(C1GE.A03, C94024ag.class, "MigTitleBarButtonComponent", null, 71235917) : null);
        C1GE c1ge = C1GE.A03;
        c2ggA05.A1l(c41681s6.A06(c1ge, C94024ag.class, "MigTitleBarButtonComponent", null, 1803022739));
        c2ggA05.A1h(c41681s6.A06(c1ge, C94024ag.class, "MigTitleBarButtonComponent", null, -1933296085));
        c2ggA05.A1m(c57162hE);
        if (z) {
            if (!z2) {
                iAk7 = migColorScheme.Ak7();
            }
            c2ggA05.A2P(iAk7);
        }
        if (AnonymousClass050.isZeroAlphaLoggingEnabled) {
            c2ggA05.A0D();
        }
        C2GF c2gf = c2ggA05.A00;
        C24750yX.A0C(c2gf);
        return c2gf;
    }

    @Override // p000X.AbstractC63432tz
    public /* bridge */ /* synthetic */ AbstractC64162vT A0n() {
        return new C94044ai();
    }

    @Override // p000X.AbstractC63432tz
    public void A0w(C41681s6 c41681s6, AbstractC64162vT abstractC64162vT) {
        C94044ai c94044ai = (C94044ai) abstractC64162vT;
        C57162hE c57162hE = new C57162hE();
        c94044ai.A01 = true;
        c94044ai.A00 = c57162hE;
    }

    @Override // p000X.AbstractC63432tz
    public boolean A0y() {
        return true;
    }

    @Override // p000X.C1GB
    public final Object[] getProps() {
        return new Object[]{this.A03, this.A05, this.A06, this.A02, Boolean.valueOf(this.A07), null, this.A04, Boolean.valueOf(this.A08), Boolean.valueOf(this.A09), Boolean.valueOf(this.A0A), Integer.valueOf(this.A00), Integer.valueOf(this.A01)};
    }

    @Override // p000X.C1GB
    public /* bridge */ /* synthetic */ C1GB makeShallowCopy() {
        return super.makeShallowCopy();
    }
}
