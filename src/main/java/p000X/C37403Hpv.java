package p000X;

import android.view.View;
import androidx.core.view.accessibility.AccessibilityNodeInfoCompat;

/* renamed from: X.Hpv */
/* loaded from: classes8.dex */
public final class C37403Hpv extends C0U5 {
    public final /* synthetic */ IZL A00;
    public final /* synthetic */ boolean A01;

    public C37403Hpv(IZL izl, boolean z) {
        this.A00 = izl;
        this.A01 = z;
    }

    @Override // p000X.C0U5
    public void A0Z(View view, AccessibilityNodeInfoCompat accessibilityNodeInfoCompat) {
        super.A0Z(view, accessibilityNodeInfoCompat);
        accessibilityNodeInfoCompat.A0E(view.getResources().getString(2132027255));
        accessibilityNodeInfoCompat.A0C(AbstractC41809Jo2.A01(C0RG.A04));
        accessibilityNodeInfoCompat.A0J(true);
        accessibilityNodeInfoCompat.A0K(this.A01);
    }
}
