package p000X;

import android.view.View;
import androidx.core.view.accessibility.AccessibilityNodeInfoCompat;

/* renamed from: X.Hpt */
/* loaded from: classes8.dex */
public final class C37401Hpt extends C0U5 {

    /* renamed from: $t */
    public final int f2211$t;

    public C37401Hpt(int i) {
        this.f2211$t = i;
    }

    @Override // p000X.C0U5
    public void A0Z(View view, AccessibilityNodeInfoCompat accessibilityNodeInfoCompat) {
        switch (this.f2211$t) {
            case 0:
                super.A0Z(view, accessibilityNodeInfoCompat);
                AbstractC36437HSs.A1L(accessibilityNodeInfoCompat);
                break;
            case 1:
                super.A0Z(view, accessibilityNodeInfoCompat);
                AbstractC36437HSs.A1L(accessibilityNodeInfoCompat);
                break;
            case 2:
                boolean zA0U = C24750yX.A0U(view, accessibilityNodeInfoCompat);
                super.A0Z(view, accessibilityNodeInfoCompat);
                accessibilityNodeInfoCompat.A0J(zA0U);
                break;
            case 3:
                C24750yX.A0I(view, accessibilityNodeInfoCompat);
                super.A0Z(view, accessibilityNodeInfoCompat);
                accessibilityNodeInfoCompat.A0C(AbstractC41809Jo2.A01(C0RG.A01));
                accessibilityNodeInfoCompat.A0F(view.getResources().getString(2132030962));
                break;
            case 4:
                C24750yX.A0I(view, accessibilityNodeInfoCompat);
                super.A0Z(view, accessibilityNodeInfoCompat);
                accessibilityNodeInfoCompat.A0C("android.widget.Button");
                break;
            default:
                super.A0Z(view, accessibilityNodeInfoCompat);
                break;
        }
    }
}
