package com.google.android.material.floatingactionbutton;

import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.Rect;
import android.util.AttributeSet;
import android.view.View;
import android.view.ViewGroup;
import androidx.coordinatorlayout.widget.CoordinatorLayout;
import com.google.android.material.appbar.AppBarLayout;
import com.google.android.material.bottomsheet.BottomSheetBehavior;
import java.util.List;
import p000X.AnonymousClass001;
import p000X.C0RU;
import p000X.C43461va;
import p000X.C5Z3;

/* loaded from: classes8.dex */
public class FloatingActionButton$BaseBehavior extends CoordinatorLayout.Behavior {
    public FloatingActionButton$BaseBehavior(Context context, AttributeSet attributeSet) {
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, C5Z3.A07);
        typedArrayObtainStyledAttributes.getBoolean(0, true);
        typedArrayObtainStyledAttributes.recycle();
    }

    public void A00(CoordinatorLayout coordinatorLayout, int i) {
        List listA09 = coordinatorLayout.A09(null);
        int size = listA09.size();
        for (int i2 = 0; i2 < size; i2++) {
            View view = (View) listA09.get(i2);
            if (view instanceof AppBarLayout) {
                throw AnonymousClass001.A0R("getLayoutParams");
            }
            ViewGroup.LayoutParams layoutParams = view.getLayoutParams();
            if ((layoutParams instanceof C43461va) && (((C43461va) layoutParams).A0A instanceof BottomSheetBehavior)) {
                throw AnonymousClass001.A0R("getLayoutParams");
            }
        }
        coordinatorLayout.A0B(null, i);
        throw C0RU.createAndThrow();
    }

    @Override // androidx.coordinatorlayout.widget.CoordinatorLayout.Behavior
    public /* bridge */ /* synthetic */ boolean getInsetDodgeRect(CoordinatorLayout coordinatorLayout, View view, Rect rect) {
        throw AnonymousClass001.A0R("shadowPadding");
    }

    @Override // androidx.coordinatorlayout.widget.CoordinatorLayout.Behavior
    public void onAttachedToLayoutParams(C43461va c43461va) {
        if (c43461va.A01 == 0) {
            c43461va.A01 = 80;
        }
    }

    @Override // androidx.coordinatorlayout.widget.CoordinatorLayout.Behavior
    public /* bridge */ /* synthetic */ boolean onDependentViewChanged(CoordinatorLayout coordinatorLayout, View view, View view2) {
        if (view2 instanceof AppBarLayout) {
            throw AnonymousClass001.A0R("getLayoutParams");
        }
        ViewGroup.LayoutParams layoutParams = view2.getLayoutParams();
        if ((layoutParams instanceof C43461va) && (((C43461va) layoutParams).A0A instanceof BottomSheetBehavior)) {
            throw AnonymousClass001.A0R("getLayoutParams");
        }
        return false;
    }

    @Override // androidx.coordinatorlayout.widget.CoordinatorLayout.Behavior
    public /* bridge */ /* synthetic */ boolean onLayoutChild(CoordinatorLayout coordinatorLayout, View view, int i) {
        A00(coordinatorLayout, i);
        throw null;
    }

    public FloatingActionButton$BaseBehavior() {
    }
}
