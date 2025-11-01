package p000X;

import android.view.View;
import androidx.core.view.accessibility.AccessibilityNodeInfoCompat;
import com.facebook.wearable.common.comms.hera.shared.engine.consts.ConstantsKt;
import dalvik.annotation.optimization.NeverInline;

/* renamed from: X.Cyy, reason: case insensitive filesystem */
/* loaded from: classes6.dex */
public final class C27632Cyy {
    public View A00;
    public C0U5 A01;
    public AccessibilityNodeInfoCompat A02;

    @NeverInline
    public final View A00() {
        View view = this.A00;
        if (view != null) {
            return view;
        }
        C24750yX.A0O(ConstantsKt.DEVICE_ID_HOST);
        throw C0RU.createAndThrow();
    }

    @NeverInline
    public final C0U5 A01() {
        C0U5 c0u5 = this.A01;
        if (c0u5 != null) {
            return c0u5;
        }
        C24750yX.A0O("superDelegate");
        throw C0RU.createAndThrow();
    }

    @NeverInline
    public final AccessibilityNodeInfoCompat A02() {
        AccessibilityNodeInfoCompat accessibilityNodeInfoCompat = this.A02;
        if (accessibilityNodeInfoCompat != null) {
            return accessibilityNodeInfoCompat;
        }
        C24750yX.A0O("info");
        throw C0RU.createAndThrow();
    }
}
