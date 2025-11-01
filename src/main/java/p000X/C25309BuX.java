package p000X;

import android.content.Context;
import android.view.View;
import androidx.core.view.accessibility.AccessibilityNodeInfoCompat;
import com.facebook.litho.annotations.Comparable;
import com.facebook.litho.annotations.Prop;

/* renamed from: X.BuX, reason: case insensitive filesystem */
/* loaded from: classes6.dex */
public final class C25309BuX extends AbstractC63432tz {

    @Comparable(type = 3)
    @Prop(optional = false, resType = EnumC680238d.COLOR)
    public int A00;

    @Comparable(type = 3)
    @Prop(optional = true, resType = EnumC680238d.COLOR)
    public int A01;

    @Comparable(type = 3)
    @Prop(optional = true, resType = EnumC680238d.NONE)
    public boolean A02;

    public C25309BuX() {
        super("RadioButton");
        this.A02 = false;
        this.A01 = -16777216;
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
            View view = c27632Cyy.A00;
            AccessibilityNodeInfoCompat accessibilityNodeInfoCompat = c27632Cyy.A02;
            C0U5 c0u5 = c27632Cyy.A01;
            boolean zA1b = AbstractC165617oR.A1b(c89744Gn.A03, 0);
            AbstractC93764aE.A0j(1, view, accessibilityNodeInfoCompat, c0u5);
            c0u5.A0Z(view, accessibilityNodeInfoCompat);
            accessibilityNodeInfoCompat.A0J(true);
            accessibilityNodeInfoCompat.A0K(zA1b);
        }
        return null;
    }

    @Override // p000X.AbstractC63432tz
    public C1GB A0m(C41681s6 c41681s6) {
        int i = this.A00;
        boolean z = this.A02;
        int i2 = this.A01;
        C24750yX.A0G(c41681s6, 0);
        Context contextA00 = C41681s6.A00(c41681s6);
        int iA00 = JCC.A00(contextA00, 2.0f);
        int iA002 = JCC.A00(contextA00, 10.0f);
        int iA003 = JCC.A00(contextA00, 20.0f);
        C78993ln c78993lnA05 = C78983lm.A05(c41681s6);
        c78993lnA05.A2R(0);
        C78983lm c78983lm = c78993lnA05.A00;
        c78983lm.A01 = iA00;
        if (z) {
            i = i2;
        }
        c78983lm.A00 = i;
        c78983lm.A03 = iA003;
        c78993lnA05.A02.set(1);
        C1GB c1gbA2O = c78993lnA05.A2O();
        if (z) {
            AnonymousClass273 anonymousClass273A00 = AbstractC474926y.A00(c41681s6);
            anonymousClass273A00.A2U();
            anonymousClass273A00.A2V();
            anonymousClass273A00.A2P(c1gbA2O);
            C78993ln c78993lnA052 = C78983lm.A05(c41681s6);
            c78993lnA052.A2R(i2);
            c78993lnA052.A00.A03 = iA002;
            c78993lnA052.A02.set(1);
            c78993lnA052.A0R();
            anonymousClass273A00.A2O(c78993lnA052);
            c1gbA2O = anonymousClass273A00.A00;
        }
        AnonymousClass273 anonymousClass273A002 = AbstractC474926y.A00(c41681s6);
        anonymousClass273A002.A28("android.widget.RadioButton");
        anonymousClass273A002.A1h(c41681s6.A0G(C25309BuX.class, "RadioButton", AbstractC93744aC.A1a(z), 466811311));
        anonymousClass273A002.A2H(true);
        return AbstractC22352AkD.A0S(c1gbA2O, anonymousClass273A002);
    }

    @Override // p000X.C1GB
    public final Object[] getProps() {
        Boolean boolValueOf = Boolean.valueOf(this.A02);
        Integer numA0r = AbstractC22354AkF.A0r();
        return new Object[]{boolValueOf, numA0r, Integer.valueOf(this.A00), numA0r, numA0r, Integer.valueOf(this.A01)};
    }
}
