package p000X;

import android.content.Context;
import android.view.View;
import android.view.accessibility.AccessibilityManager;
import androidx.compose.p002ui.platform.AndroidComposeViewAccessibilityDelegateCompat;

/* loaded from: classes5.dex */
public final class A7c implements View.OnAttachStateChangeListener {

    /* renamed from: $t */
    public final int f721$t;
    public final Object A00;

    public A7c(Object obj, int i) {
        this.f721$t = i;
        this.A00 = obj;
    }

    @Override // android.view.View.OnAttachStateChangeListener
    public void onViewAttachedToWindow(View view) {
        int i = this.f721$t;
        Object obj = this.A00;
        if (i != 0) {
            AndroidComposeViewAccessibilityDelegateCompat androidComposeViewAccessibilityDelegateCompat = (AndroidComposeViewAccessibilityDelegateCompat) obj;
            AbstractC57332SlW abstractC57332SlW = AndroidComposeViewAccessibilityDelegateCompat.A0a;
            AccessibilityManager accessibilityManager = androidComposeViewAccessibilityDelegateCompat.A07;
            androidComposeViewAccessibilityDelegateCompat.A0S = accessibilityManager.getEnabledAccessibilityServiceList(-1);
            accessibilityManager.addAccessibilityStateChangeListener(androidComposeViewAccessibilityDelegateCompat.A05);
            accessibilityManager.addTouchExplorationStateChangeListener(androidComposeViewAccessibilityDelegateCompat.A06);
            return;
        }
        C58653TaQ c58653TaQ = (C58653TaQ) obj;
        Context context = view.getContext();
        if (c58653TaQ.A04) {
            return;
        }
        context.getApplicationContext().registerComponentCallbacks(c58653TaQ.A00);
        c58653TaQ.A04 = true;
    }

    @Override // android.view.View.OnAttachStateChangeListener
    public void onViewDetachedFromWindow(View view) {
        int i = this.f721$t;
        Object obj = this.A00;
        if (i != 0) {
            AndroidComposeViewAccessibilityDelegateCompat androidComposeViewAccessibilityDelegateCompat = (AndroidComposeViewAccessibilityDelegateCompat) obj;
            AbstractC57332SlW abstractC57332SlW = AndroidComposeViewAccessibilityDelegateCompat.A0a;
            androidComposeViewAccessibilityDelegateCompat.A04.removeCallbacks(androidComposeViewAccessibilityDelegateCompat.A0R);
            AccessibilityManager accessibilityManager = androidComposeViewAccessibilityDelegateCompat.A07;
            accessibilityManager.removeAccessibilityStateChangeListener(androidComposeViewAccessibilityDelegateCompat.A05);
            accessibilityManager.removeTouchExplorationStateChangeListener(androidComposeViewAccessibilityDelegateCompat.A06);
            return;
        }
        C58653TaQ c58653TaQ = (C58653TaQ) obj;
        Context context = view.getContext();
        if (c58653TaQ.A04) {
            context.getApplicationContext().unregisterComponentCallbacks(c58653TaQ.A00);
            c58653TaQ.A04 = false;
        }
    }
}
