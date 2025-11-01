package p000X;

import android.view.accessibility.AccessibilityEvent;

/* renamed from: X.3i6, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes3.dex */
public final class C77143i6 {
    public final C0M4 A00 = new C271818c(16661);

    public void A00(AccessibilityEvent accessibilityEvent) {
        C35261ff c35261ff;
        String str;
        int eventType = accessibilityEvent.getEventType();
        if (eventType == 128) {
            c35261ff = (C35261ff) this.A00.get();
            str = "a11y_view_hover_enter";
        } else {
            if (eventType != 32768) {
                return;
            }
            c35261ff = (C35261ff) this.A00.get();
            str = "a11y_accessibility_focused";
        }
        c35261ff.A00(str);
    }
}
