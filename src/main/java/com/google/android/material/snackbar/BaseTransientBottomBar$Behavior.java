package com.google.android.material.snackbar;

import android.view.MotionEvent;
import android.view.View;
import androidx.coordinatorlayout.widget.CoordinatorLayout;
import com.google.android.material.behavior.SwipeDismissBehavior;
import p000X.AbstractC36435HSq;
import p000X.AbstractC36437HSs;
import p000X.C42012Jtl;
import p000X.J2Y;

/* loaded from: classes8.dex */
public class BaseTransientBottomBar$Behavior extends SwipeDismissBehavior {
    public final J2Y A00;

    public BaseTransientBottomBar$Behavior() {
        J2Y j2y = new J2Y();
        this.A01 = AbstractC36437HSs.A01(0.0f, 0.1f, 1.0f);
        super.A00 = AbstractC36437HSs.A01(0.0f, 0.6f, 1.0f);
        this.A02 = 0;
        this.A00 = j2y;
    }

    @Override // com.google.android.material.behavior.SwipeDismissBehavior, androidx.coordinatorlayout.widget.CoordinatorLayout.Behavior
    public boolean onInterceptTouchEvent(CoordinatorLayout coordinatorLayout, View view, MotionEvent motionEvent) {
        J2Y j2y = this.A00;
        int actionMasked = motionEvent.getActionMasked();
        if (actionMasked != 0) {
            if (actionMasked == 1 || actionMasked == 3) {
                C42012Jtl.A00().A06(j2y.A00);
            }
        } else if (coordinatorLayout.A0D(view, AbstractC36435HSq.A0K(motionEvent), AbstractC36435HSq.A0L(motionEvent))) {
            C42012Jtl.A00().A05(j2y.A00);
        }
        return super.onInterceptTouchEvent(coordinatorLayout, view, motionEvent);
    }
}
