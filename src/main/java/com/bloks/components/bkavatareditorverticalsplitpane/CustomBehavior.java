package com.bloks.components.bkavatareditorverticalsplitpane;

import android.view.View;
import androidx.coordinatorlayout.widget.CoordinatorLayout;
import com.google.android.material.bottomsheet.BottomSheetBehavior;
import p000X.AbstractC93764aE;
import p000X.C24750yX;
import p000X.C4BM;

/* loaded from: classes8.dex */
public final class CustomBehavior extends BottomSheetBehavior {
    @Override // com.google.android.material.bottomsheet.BottomSheetBehavior, androidx.coordinatorlayout.widget.CoordinatorLayout.Behavior
    public /* bridge */ /* synthetic */ boolean onNestedPreFling(CoordinatorLayout coordinatorLayout, View view, View view2, float f, float f2) {
        AbstractC93764aE.A13(coordinatorLayout, view, view2);
        if (!(view2 instanceof C4BM) || view2.canScrollVertically((int) f2)) {
            return false;
        }
        return super.onNestedPreFling(coordinatorLayout, view, view2, f, f2);
    }

    @Override // com.google.android.material.bottomsheet.BottomSheetBehavior, androidx.coordinatorlayout.widget.CoordinatorLayout.Behavior
    public /* bridge */ /* synthetic */ void onNestedPreScroll(CoordinatorLayout coordinatorLayout, View view, View view2, int i, int i2, int[] iArr, int i3) {
        AbstractC93764aE.A13(coordinatorLayout, view, view2);
        C24750yX.A0G(iArr, 5);
        if (!(view2 instanceof C4BM) || view2.canScrollVertically(i2)) {
            return;
        }
        super.onNestedPreScroll(coordinatorLayout, view, view2, i, i2, iArr, i3);
    }
}
