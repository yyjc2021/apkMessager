package com.facebook.messaging.threadview.overscroll.p069ui;

import android.view.View;
import androidx.coordinatorlayout.widget.CoordinatorLayout;
import p000X.C24750yX;
import p000X.C48102Mtj;
import redex.C$StoreFenceHelper;

/* loaded from: classes9.dex */
public class ViewOffsetBehavior extends CoordinatorLayout.Behavior {
    public int A00;
    public C48102Mtj A01;

    public final void A05(int i) {
        C48102Mtj c48102Mtj = this.A01;
        if (c48102Mtj == null) {
            this.A00 = i;
        } else if (c48102Mtj.A02 != i) {
            c48102Mtj.A02 = i;
            C48102Mtj.A00(c48102Mtj);
        }
    }

    @Override // androidx.coordinatorlayout.widget.CoordinatorLayout.Behavior
    public boolean onLayoutChild(CoordinatorLayout coordinatorLayout, View view, int i) {
        boolean zA0Q = C24750yX.A0Q(0, coordinatorLayout, view);
        coordinatorLayout.A0B(view, i);
        C48102Mtj c48102Mtj = this.A01;
        if (c48102Mtj == null) {
            c48102Mtj = new C48102Mtj();
            c48102Mtj.A03 = view;
            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
            this.A01 = c48102Mtj;
        }
        View view2 = c48102Mtj.A03;
        c48102Mtj.A01 = view2.getTop();
        c48102Mtj.A00 = view2.getLeft();
        C48102Mtj.A00(c48102Mtj);
        int i2 = this.A00;
        if (i2 != 0) {
            C48102Mtj c48102Mtj2 = this.A01;
            if (c48102Mtj2 != null && c48102Mtj2.A02 != i2) {
                c48102Mtj2.A02 = i2;
                C48102Mtj.A00(c48102Mtj2);
            }
            this.A00 = 0;
        }
        return zA0Q;
    }
}
