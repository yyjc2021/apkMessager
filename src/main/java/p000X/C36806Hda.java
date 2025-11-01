package p000X;

import android.view.View;
import android.view.accessibility.AccessibilityNodeInfo;
import androidx.core.view.accessibility.AccessibilityNodeInfoCompat;

/* renamed from: X.Hda, reason: case insensitive filesystem */
/* loaded from: classes8.dex */
public final class C36806Hda extends C0U5 {
    public final L02 A00;

    public C36806Hda(L02 l02) {
        this.A00 = l02;
    }

    @Override // p000X.C0U5
    public void A0Z(View view, AccessibilityNodeInfoCompat accessibilityNodeInfoCompat) {
        boolean zA0U = C24750yX.A0U(view, accessibilityNodeInfoCompat);
        super.A0Z(view, accessibilityNodeInfoCompat);
        L02 l02 = this.A00;
        String strA05 = L02.A05(l02);
        String strA06 = L02.A06(l02);
        if (strA05 != null) {
            accessibilityNodeInfoCompat.A0E(strA05);
        }
        JFB.A00(view.getContext(), view, accessibilityNodeInfoCompat, strA06);
        String strA07 = L02.A07(l02);
        if (strA07 != null) {
            AbstractC165627oS.A1D(accessibilityNodeInfoCompat, strA07);
        }
        boolean z = l02.getBoolean(42, zA0U);
        boolean z2 = l02.getBoolean(43, zA0U);
        AccessibilityNodeInfo accessibilityNodeInfo = accessibilityNodeInfoCompat.A02;
        accessibilityNodeInfo.setSelected(z);
        accessibilityNodeInfo.setEnabled(!z2);
    }
}
