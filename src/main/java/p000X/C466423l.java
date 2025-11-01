package p000X;

import android.accessibilityservice.AccessibilityServiceInfo;
import android.content.Context;
import android.view.accessibility.AccessibilityManager;
import androidx.core.view.inputmethod.EditorInfoCompat;
import java.util.List;

/* renamed from: X.23l, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes2.dex */
public final class C466423l {
    public static final C466423l A00 = new C466423l();
    public static volatile boolean A01;
    public static volatile boolean A02;

    public static final boolean A00(Context context) {
        Object systemService = context.getSystemService("accessibility");
        C24750yX.A0K(systemService, "null cannot be cast to non-null type android.view.accessibility.AccessibilityManager");
        return A01((AccessibilityManager) systemService);
    }

    public static final boolean A01(AccessibilityManager accessibilityManager) {
        boolean z;
        if (!A02) {
            synchronized (A00) {
                if (!Boolean.getBoolean("is_accessibility_enabled")) {
                    if (accessibilityManager != null && accessibilityManager.isEnabled()) {
                        if (!accessibilityManager.isTouchExplorationEnabled()) {
                            List<AccessibilityServiceInfo> enabledAccessibilityServiceList = accessibilityManager.getEnabledAccessibilityServiceList(-1);
                            if (enabledAccessibilityServiceList != null) {
                                for (AccessibilityServiceInfo accessibilityServiceInfo : enabledAccessibilityServiceList) {
                                    if ((accessibilityServiceInfo.eventTypes & EditorInfoCompat.MEMORY_EFFICIENT_TEXT_LENGTH) != 2048 || (accessibilityServiceInfo.getCapabilities() & 1) != 1) {
                                    }
                                }
                            }
                        }
                    }
                    z = false;
                    A01 = z;
                    A02 = true;
                }
                z = true;
                A01 = z;
                A02 = true;
            }
        }
        return A01;
    }
}
