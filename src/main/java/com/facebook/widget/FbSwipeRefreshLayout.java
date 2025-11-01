package com.facebook.widget;

import android.content.Context;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.ViewConfiguration;
import androidx.swiperefreshlayout.widget.SwipeRefreshLayout;
import p000X.C41601rw;
import p000X.C41611rx;
import p000X.EnumC41571rt;

/* loaded from: classes2.dex */
public class FbSwipeRefreshLayout extends SwipeRefreshLayout {
    public int A00;
    public float A01;
    public boolean A02;
    public boolean A03;

    public FbSwipeRefreshLayout(Context context) {
        this(context, null);
    }

    @Override // androidx.swiperefreshlayout.widget.SwipeRefreshLayout, android.view.ViewGroup
    public boolean onInterceptTouchEvent(MotionEvent motionEvent) {
        int action = motionEvent.getAction();
        if (this.A03 && (action == 1 || action == 3)) {
            this.A03 = false;
        } else {
            int action2 = motionEvent.getAction();
            if (action2 == 0) {
                this.A01 = motionEvent.getX();
                this.A02 = false;
            } else if (action2 == 2) {
                float fAbs = Math.abs(motionEvent.getX() - this.A01);
                if (this.A02 || fAbs > this.A00) {
                    this.A02 = true;
                    return false;
                }
            }
            if (!this.A03 && super.onInterceptTouchEvent(motionEvent)) {
                return true;
            }
        }
        return false;
    }

    @Override // androidx.swiperefreshlayout.widget.SwipeRefreshLayout, android.view.ViewGroup, android.view.ViewParent
    public void requestDisallowInterceptTouchEvent(boolean z) {
        if (this.A03 != z) {
            this.A03 = z;
            super.requestDisallowInterceptTouchEvent(z);
        }
        if (getParent() != null) {
            getParent().requestDisallowInterceptTouchEvent(z);
        }
    }

    public FbSwipeRefreshLayout(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.A00 = ViewConfiguration.get(context).getScaledTouchSlop();
        EnumC41571rt enumC41571rt = EnumC41571rt.A01;
        C41611rx c41611rx = C41601rw.A02;
        A09(c41611rx.A03(context, enumC41571rt));
        this.A0A.setBackgroundColor(c41611rx.A03(context, EnumC41571rt.A0I));
    }
}
