package com.google.android.material.behavior;

import android.view.MotionEvent;
import android.view.View;
import androidx.coordinatorlayout.widget.CoordinatorLayout;
import com.facebook.common.dextricks.Constants;
import com.google.android.material.snackbar.BaseTransientBottomBar$Behavior;
import p000X.AbstractC36435HSq;
import p000X.AbstractC37304Hmt;
import p000X.C0AH;
import p000X.C0QJ;
import p000X.C37422HqN;
import p000X.HW0;
import p000X.InterfaceC44362KvQ;
import p000X.JBA;
import p000X.K2Z;

/* loaded from: classes8.dex */
public class SwipeDismissBehavior extends CoordinatorLayout.Behavior {
    public HW0 A03;
    public InterfaceC44362KvQ A04;
    public boolean A05;
    public int A02 = 2;
    public float A01 = 0.0f;
    public float A00 = 0.5f;
    public final JBA A06 = new C37422HqN(this);

    @Override // androidx.coordinatorlayout.widget.CoordinatorLayout.Behavior
    public boolean onInterceptTouchEvent(CoordinatorLayout coordinatorLayout, View view, MotionEvent motionEvent) {
        boolean zA0D = this.A05;
        int actionMasked = motionEvent.getActionMasked();
        if (actionMasked == 0) {
            zA0D = coordinatorLayout.A0D(view, AbstractC36435HSq.A0K(motionEvent), AbstractC36435HSq.A0L(motionEvent));
            this.A05 = zA0D;
        } else if (actionMasked == 1 || actionMasked == 3) {
            this.A05 = false;
        }
        if (!zA0D) {
            return false;
        }
        HW0 hw0 = this.A03;
        if (hw0 == null) {
            hw0 = new HW0(coordinatorLayout.getContext(), coordinatorLayout, this.A06);
            this.A03 = hw0;
        }
        return hw0.A0G(motionEvent);
    }

    @Override // androidx.coordinatorlayout.widget.CoordinatorLayout.Behavior
    public boolean onLayoutChild(CoordinatorLayout coordinatorLayout, View view, int i) {
        if (view.getImportantForAccessibility() == 0) {
            view.setImportantForAccessibility(1);
            C0AH.A09(view, Constants.LOAD_RESULT_NEED_REOPTIMIZATION);
            if (!(this instanceof BaseTransientBottomBar$Behavior) || (view instanceof AbstractC37304Hmt)) {
                C0AH.A0E(view, C0QJ.A0D, new K2Z(this, 2), null);
            }
        }
        return false;
    }

    @Override // androidx.coordinatorlayout.widget.CoordinatorLayout.Behavior
    public boolean onTouchEvent(CoordinatorLayout coordinatorLayout, View view, MotionEvent motionEvent) {
        HW0 hw0 = this.A03;
        if (hw0 == null) {
            return false;
        }
        hw0.A0C(motionEvent);
        return true;
    }
}
