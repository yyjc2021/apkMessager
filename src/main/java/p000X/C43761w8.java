package p000X;

import android.os.Bundle;
import android.view.View;
import android.view.ViewGroup;
import android.view.accessibility.AccessibilityEvent;
import androidx.core.view.accessibility.AccessibilityNodeInfoCompat;
import androidx.recyclerview.widget.RecyclerView;
import java.util.Map;
import java.util.WeakHashMap;

/* renamed from: X.1w8 */
/* loaded from: classes2.dex */
public final class C43761w8 extends C0U5 {
    public Map A00 = new WeakHashMap();
    public final C43751w7 A01;

    public C43761w8(C43751w7 c43751w7) {
        this.A01 = c43751w7;
    }

    @Override // p000X.C0U5
    public void A0S(View view, int i) {
        C0U5 c0u5 = (C0U5) this.A00.get(view);
        if (c0u5 != null) {
            c0u5.A0S(view, i);
        } else {
            super.A0S(view, i);
        }
    }

    @Override // p000X.C0U5
    public void A0T(View view, AccessibilityEvent accessibilityEvent) {
        C0U5 c0u5 = (C0U5) this.A00.get(view);
        if (c0u5 != null) {
            c0u5.A0T(view, accessibilityEvent);
        } else {
            super.A0T(view, accessibilityEvent);
        }
    }

    @Override // p000X.C0U5
    public void A0U(View view, AccessibilityEvent accessibilityEvent) {
        C0U5 c0u5 = (C0U5) this.A00.get(view);
        if (c0u5 != null) {
            c0u5.A0U(view, accessibilityEvent);
        } else {
            super.A0U(view, accessibilityEvent);
        }
    }

    @Override // p000X.C0U5
    public void A0V(View view, AccessibilityEvent accessibilityEvent) {
        C0U5 c0u5 = (C0U5) this.A00.get(view);
        if (c0u5 != null) {
            c0u5.A0V(view, accessibilityEvent);
        } else {
            super.A0V(view, accessibilityEvent);
        }
    }

    @Override // p000X.C0U5
    public boolean A0W(View view, int i, Bundle bundle) {
        RecyclerView recyclerView = this.A01.A00;
        if (recyclerView.A1P() || recyclerView.A0K == null) {
            return super.A0W(view, i, bundle);
        }
        C0U5 c0u5 = (C0U5) this.A00.get(view);
        return c0u5 != null ? c0u5.A0W(view, i, bundle) : super.A0W(view, i, bundle);
    }

    @Override // p000X.C0U5
    public boolean A0X(View view, AccessibilityEvent accessibilityEvent) {
        C0U5 c0u5 = (C0U5) this.A00.get(view);
        return c0u5 != null ? c0u5.A0X(view, accessibilityEvent) : super.A01.dispatchPopulateAccessibilityEvent(view, accessibilityEvent);
    }

    @Override // p000X.C0U5
    public boolean A0Y(ViewGroup viewGroup, View view, AccessibilityEvent accessibilityEvent) {
        C0U5 c0u5 = (C0U5) this.A00.get(viewGroup);
        return c0u5 != null ? c0u5.A0Y(viewGroup, view, accessibilityEvent) : super.A0Y(viewGroup, view, accessibilityEvent);
    }

    @Override // p000X.C0U5
    public void A0Z(View view, AccessibilityNodeInfoCompat accessibilityNodeInfoCompat) {
        AbstractC882949k abstractC882949k;
        RecyclerView recyclerView = this.A01.A00;
        if (recyclerView.A1P() || (abstractC882949k = recyclerView.A0K) == null) {
            super.A0Z(view, accessibilityNodeInfoCompat);
            return;
        }
        abstractC882949k.A0t(view, accessibilityNodeInfoCompat);
        C0U5 c0u5 = (C0U5) this.A00.get(view);
        if (c0u5 != null) {
            c0u5.A0Z(view, accessibilityNodeInfoCompat);
        } else {
            super.A0Z(view, accessibilityNodeInfoCompat);
        }
    }

    @Override // p000X.C0U5
    public C11780Vs A0a(View view) {
        C0U5 c0u5 = (C0U5) this.A00.get(view);
        return c0u5 != null ? c0u5.A0a(view) : super.A0a(view);
    }
}
