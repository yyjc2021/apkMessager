package p000X;

import android.os.Bundle;
import android.view.accessibility.AccessibilityNodeInfo;
import android.view.accessibility.AccessibilityNodeProvider;
import androidx.core.view.accessibility.AccessibilityNodeInfoCompat;
import java.util.List;

/* renamed from: X.0Vr */
/* loaded from: classes.dex */
public final class C11770Vr extends AccessibilityNodeProvider {
    public C11780Vs A00;

    @Override // android.view.accessibility.AccessibilityNodeProvider
    public void addExtraDataToAccessibilityNodeInfo(int i, AccessibilityNodeInfo accessibilityNodeInfo, String str, Bundle bundle) {
        this.A00.A02(bundle, new AccessibilityNodeInfoCompat(accessibilityNodeInfo), str, i);
    }

    @Override // android.view.accessibility.AccessibilityNodeProvider
    public AccessibilityNodeInfo createAccessibilityNodeInfo(int i) {
        AccessibilityNodeInfoCompat accessibilityNodeInfoCompatA00 = this.A00.A00(i);
        if (accessibilityNodeInfoCompatA00 == null) {
            return null;
        }
        return accessibilityNodeInfoCompatA00.A02;
    }

    @Override // android.view.accessibility.AccessibilityNodeProvider
    public AccessibilityNodeInfo findFocus(int i) {
        AccessibilityNodeInfoCompat accessibilityNodeInfoCompatA01 = this.A00.A01(i);
        if (accessibilityNodeInfoCompatA01 == null) {
            return null;
        }
        return accessibilityNodeInfoCompatA01.A02;
    }

    @Override // android.view.accessibility.AccessibilityNodeProvider
    public boolean performAction(int i, int i2, Bundle bundle) {
        return this.A00.A03(i, i2, bundle);
    }

    @Override // android.view.accessibility.AccessibilityNodeProvider
    public List findAccessibilityNodeInfosByText(String str, int i) {
        return null;
    }
}
