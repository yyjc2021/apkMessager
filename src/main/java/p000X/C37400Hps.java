package p000X;

import android.os.Bundle;
import android.view.View;
import androidx.core.view.accessibility.AccessibilityNodeInfoCompat;
import com.instagram.common.p124ui.widget.reboundviewpager.ReboundViewPager;
import java.util.Map;

/* renamed from: X.Hps */
/* loaded from: classes8.dex */
public final class C37400Hps extends C0U5 {
    public C37408Hq0 A00;
    public Map A01;

    @Override // p000X.C0U5
    public boolean A0W(View view, int i, Bundle bundle) {
        C24750yX.A0G(view, 0);
        C0U5 c0u5 = (C0U5) this.A01.get(view);
        return c0u5 != null ? c0u5.A0W(view, i, bundle) : super.A0W(view, i, bundle);
    }

    @Override // p000X.C0U5
    public void A0Z(View view, AccessibilityNodeInfoCompat accessibilityNodeInfoCompat) {
        int i;
        View viewA0F;
        C24750yX.A0I(view, accessibilityNodeInfoCompat);
        ReboundViewPager reboundViewPager = this.A00.A00;
        JA8 ja8 = (JA8) reboundViewPager.A0m.get(view);
        if (ja8 != null && (i = ja8.A01) > 0 && (viewA0F = reboundViewPager.A0F(i - 1)) != null) {
            accessibilityNodeInfoCompat.A02.setTraversalAfter(viewA0F);
        }
        C0U5 c0u5 = (C0U5) this.A01.get(view);
        if (c0u5 != null) {
            c0u5.A0Z(view, accessibilityNodeInfoCompat);
        } else {
            super.A0Z(view, accessibilityNodeInfoCompat);
        }
    }
}
