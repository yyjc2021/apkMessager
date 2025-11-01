package p000X;

import android.os.Bundle;
import android.view.View;
import android.view.accessibility.AccessibilityEvent;
import androidx.core.view.accessibility.AccessibilityNodeInfoCompat;
import androidx.recyclerview.widget.RecyclerView;

/* renamed from: X.1w7, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes2.dex */
public class C43751w7 extends C0U5 {
    public final RecyclerView A00;
    public final C43761w8 A01;

    public C43751w7(RecyclerView recyclerView) {
        this.A00 = recyclerView;
        C0U5 c0u5A0b = A0b();
        this.A01 = (c0u5A0b == null || !(c0u5A0b instanceof C43761w8)) ? new C43761w8(this) : (C43761w8) c0u5A0b;
    }

    @Override // p000X.C0U5
    public void A0T(View view, AccessibilityEvent accessibilityEvent) {
        AbstractC882949k abstractC882949k;
        super.A0T(view, accessibilityEvent);
        if (!(view instanceof RecyclerView) || this.A00.A1P() || (abstractC882949k = ((RecyclerView) view).A0K) == null) {
            return;
        }
        abstractC882949k.A1Y(accessibilityEvent);
    }

    @Override // p000X.C0U5
    public boolean A0W(View view, int i, Bundle bundle) {
        AbstractC882949k abstractC882949k;
        if (super.A0W(view, i, bundle)) {
            return true;
        }
        RecyclerView recyclerView = this.A00;
        if (recyclerView.A1P() || (abstractC882949k = recyclerView.A0K) == null) {
            return false;
        }
        return abstractC882949k.A19(i, bundle);
    }

    @Override // p000X.C0U5
    public void A0Z(View view, AccessibilityNodeInfoCompat accessibilityNodeInfoCompat) {
        AbstractC882949k abstractC882949k;
        super.A0Z(view, accessibilityNodeInfoCompat);
        RecyclerView recyclerView = this.A00;
        if (recyclerView.A1P() || (abstractC882949k = recyclerView.A0K) == null) {
            return;
        }
        RecyclerView recyclerView2 = abstractC882949k.A07;
        abstractC882949k.A1Z(accessibilityNodeInfoCompat, recyclerView2.A10, recyclerView2.mState);
    }

    public C0U5 A0b() {
        return this.A01;
    }
}
