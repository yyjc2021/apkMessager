package com.google.android.material.transformation;

import android.content.Context;
import android.graphics.Rect;
import android.graphics.RectF;
import android.util.AttributeSet;
import android.view.View;
import androidx.coordinatorlayout.widget.CoordinatorLayout;
import p000X.AbstractC36435HSq;
import p000X.AnonymousClass001;
import p000X.C43461va;

@Deprecated
/* loaded from: classes8.dex */
public abstract class FabTransformationBehavior extends ExpandableTransformationBehavior {
    public final Rect A00 = AbstractC36435HSq.A0Y();
    public final RectF A01 = AbstractC36435HSq.A0a();
    public final RectF A02 = AbstractC36435HSq.A0a();

    public FabTransformationBehavior(Context context, AttributeSet attributeSet) {
    }

    @Override // androidx.coordinatorlayout.widget.CoordinatorLayout.Behavior
    public boolean layoutDependsOn(CoordinatorLayout coordinatorLayout, View view, View view2) {
        if (view.getVisibility() != 8) {
            return false;
        }
        throw AnonymousClass001.A0P("This behavior cannot be attached to a GONE view. Set the view to INVISIBLE instead.");
    }

    @Override // androidx.coordinatorlayout.widget.CoordinatorLayout.Behavior
    public void onAttachedToLayoutParams(C43461va c43461va) {
        if (c43461va.A01 == 0) {
            c43461va.A01 = 80;
        }
    }

    public FabTransformationBehavior() {
    }
}
