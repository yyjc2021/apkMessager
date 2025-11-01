package p000X;

import android.view.View;
import androidx.core.view.accessibility.AccessibilityNodeInfoCompat;

/* renamed from: X.Hpu, reason: case insensitive filesystem */
/* loaded from: classes8.dex */
public final class C37402Hpu extends C0U5 {
    public final /* synthetic */ String A00;

    public C37402Hpu(String str) {
        this.A00 = str;
    }

    @Override // p000X.C0U5
    public void A0Z(View view, AccessibilityNodeInfoCompat accessibilityNodeInfoCompat) {
        super.A0Z(view, accessibilityNodeInfoCompat);
        accessibilityNodeInfoCompat.A0A(new C0QJ(16, this.A00));
    }
}
