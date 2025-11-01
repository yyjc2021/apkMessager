package p000X;

import android.os.Build;
import android.view.accessibility.AccessibilityManager;

/* renamed from: X.0Vl, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes.dex */
public abstract class AbstractC11730Vl {
    public static boolean A00(AccessibilityManager accessibilityManager) {
        if (Build.VERSION.SDK_INT >= 34) {
            return AbstractC11710Vj.A00(accessibilityManager);
        }
        return true;
    }
}
