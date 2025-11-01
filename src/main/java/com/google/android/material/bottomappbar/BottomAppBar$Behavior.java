package com.google.android.material.bottomappbar;

import android.content.Context;
import android.graphics.Rect;
import android.util.AttributeSet;
import android.view.View;
import androidx.coordinatorlayout.widget.CoordinatorLayout;
import com.google.android.material.behavior.HideBottomViewOnScrollBehavior;
import java.lang.ref.WeakReference;
import p000X.AbstractC36435HSq;
import p000X.AbstractC93734aB;
import p000X.AnonymousClass001;
import p000X.K0K;

/* loaded from: classes8.dex */
public class BottomAppBar$Behavior extends HideBottomViewOnScrollBehavior {
    public WeakReference A00;
    public final Rect A01;
    public final View.OnLayoutChangeListener A02;

    public BottomAppBar$Behavior(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.A02 = new K0K(this, 12);
        this.A01 = AbstractC36435HSq.A0Y();
    }

    @Override // com.google.android.material.behavior.HideBottomViewOnScrollBehavior, androidx.coordinatorlayout.widget.CoordinatorLayout.Behavior
    public /* bridge */ /* synthetic */ boolean onLayoutChild(CoordinatorLayout coordinatorLayout, View view, int i) {
        this.A00 = AbstractC93734aB.A1C(null);
        throw AnonymousClass001.A0R("findDependentView");
    }

    @Override // com.google.android.material.behavior.HideBottomViewOnScrollBehavior, androidx.coordinatorlayout.widget.CoordinatorLayout.Behavior
    public /* bridge */ /* synthetic */ boolean onStartNestedScroll(CoordinatorLayout coordinatorLayout, View view, View view2, View view3, int i, int i2) {
        throw AnonymousClass001.A0R("getHideOnScroll");
    }

    public BottomAppBar$Behavior() {
        this.A02 = new K0K(this, 12);
        this.A01 = AbstractC36435HSq.A0Y();
    }
}
