package com.google.android.material.appbar;

import android.content.Context;
import android.content.res.Resources;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.VelocityTracker;
import android.view.View;
import android.view.animation.Interpolator;
import android.widget.OverScroller;
import androidx.coordinatorlayout.widget.CoordinatorLayout;
import com.facebook.traffic.monitor.impl.SimpleTrafficTransportMonitor;
import com.google.android.material.appbar.AppBarLayout;
import java.lang.ref.WeakReference;
import java.util.AbstractList;
import p000X.AbstractC36435HSq;
import p000X.AbstractC36437HSs;
import p000X.AnonymousClass001;
import p000X.C135856Yn;
import p000X.C43461va;
import p000X.KX9;

/* loaded from: classes8.dex */
public abstract class HeaderBehavior extends ViewOffsetBehavior {
    public VelocityTracker A00;
    public OverScroller A01;
    public Runnable A02;
    public int A03;
    public int A04;
    public int A05;
    public boolean A06;

    public HeaderBehavior(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.A03 = -1;
        this.A05 = -1;
    }

    public int A05(View view, CoordinatorLayout coordinatorLayout, int i, int i2, int i3) {
        AbstractList abstractList;
        AppBarLayout.BaseBehavior baseBehavior = (AppBarLayout.BaseBehavior) this;
        AppBarLayout appBarLayout = (AppBarLayout) view;
        int iA05 = ViewOffsetBehavior.A05(baseBehavior);
        int i4 = 0;
        if (i2 == 0 || iA05 < i2 || iA05 > i3) {
            baseBehavior.A02 = 0;
        } else {
            if (i >= i2) {
                i2 = i;
                if (i > i3) {
                    i2 = i3;
                }
            }
            if (iA05 != i2) {
                int iSignum = i2;
                if (appBarLayout.A0A) {
                    int iAbs = Math.abs(i2);
                    int childCount = appBarLayout.getChildCount();
                    int iA02 = 0;
                    int i5 = 0;
                    while (true) {
                        if (i5 >= childCount) {
                            break;
                        }
                        View childAt = appBarLayout.getChildAt(i5);
                        C135856Yn c135856Yn = (C135856Yn) childAt.getLayoutParams();
                        Interpolator interpolator = c135856Yn.A01;
                        if (iAbs < childAt.getTop() || iAbs > childAt.getBottom()) {
                            i5++;
                        } else if (interpolator != null) {
                            int i6 = c135856Yn.A00;
                            if ((i6 & 1) != 0) {
                                iA02 = AbstractC36437HSs.A0G(c135856Yn, childAt.getHeight());
                                if ((i6 & 2) != 0) {
                                    iA02 -= childAt.getMinimumHeight();
                                }
                            }
                            if (childAt.getFitsSystemWindows()) {
                                iA02 -= appBarLayout.A02();
                            }
                            if (iA02 > 0) {
                                float f = iA02;
                                iSignum = Integer.signum(i2) * (childAt.getTop() + AbstractC36435HSq.A0A(f, interpolator.getInterpolation(AbstractC36435HSq.A0N(childAt, iAbs) / f)));
                            }
                        }
                    }
                }
                boolean topAndBottomOffset = baseBehavior.setTopAndBottomOffset(iSignum);
                i4 = iA05 - i2;
                baseBehavior.A02 = i2 - iSignum;
                if (!topAndBottomOffset && appBarLayout.A0A && (abstractList = (AbstractList) coordinatorLayout.A0C.A00.get(appBarLayout)) != null && !abstractList.isEmpty()) {
                    for (int i7 = 0; i7 < abstractList.size(); i7++) {
                        View view2 = (View) abstractList.get(i7);
                        CoordinatorLayout.Behavior behavior = ((C43461va) view2.getLayoutParams()).A0A;
                        if (behavior != null) {
                            behavior.onDependentViewChanged(coordinatorLayout, view2, appBarLayout);
                        }
                    }
                }
                appBarLayout.A04(baseBehavior.getTopAndBottomOffset());
                AppBarLayout.BaseBehavior.A04(coordinatorLayout, appBarLayout, i2, i2 < iA05 ? -1 : 1, false);
            }
        }
        AppBarLayout.BaseBehavior.A02(coordinatorLayout, baseBehavior, appBarLayout);
        return i4;
    }

    public void A06(CoordinatorLayout coordinatorLayout, View view, int i) {
        A05(view, coordinatorLayout, i, Integer.MIN_VALUE, Integer.MAX_VALUE);
    }

    /* JADX WARN: Removed duplicated region for block: B:19:0x003e  */
    /* JADX WARN: Removed duplicated region for block: B:29:0x0068  */
    /* JADX WARN: Removed duplicated region for block: B:43:0x0093  */
    @Override // androidx.coordinatorlayout.widget.CoordinatorLayout.Behavior
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public boolean onInterceptTouchEvent(CoordinatorLayout coordinatorLayout, View view, MotionEvent motionEvent) {
        VelocityTracker velocityTracker;
        View viewA0h;
        int iFindPointerIndex;
        if (this.A05 < 0) {
            this.A05 = AbstractC36437HSs.A08(coordinatorLayout.getContext());
        }
        if (motionEvent.getActionMasked() == 2 && this.A06) {
            int i = this.A03;
            if (i != -1 && (iFindPointerIndex = motionEvent.findPointerIndex(i)) != -1) {
                int y = (int) motionEvent.getY(iFindPointerIndex);
                if (AbstractC36435HSq.A0D(y, this.A04) > this.A05) {
                    this.A04 = y;
                    return true;
                }
                if (motionEvent.getActionMasked() == 0) {
                }
                velocityTracker = this.A00;
                if (velocityTracker != null) {
                }
            }
        } else {
            if (motionEvent.getActionMasked() == 0) {
                this.A03 = -1;
                int iA0K = AbstractC36435HSq.A0K(motionEvent);
                int iA0L = AbstractC36435HSq.A0L(motionEvent);
                WeakReference weakReference = ((AppBarLayout.BaseBehavior) this).A05;
                if (weakReference == null || ((viewA0h = AbstractC36435HSq.A0h(weakReference)) != null && viewA0h.isShown() && !viewA0h.canScrollVertically(-1))) {
                    boolean z = coordinatorLayout.A0D(view, iA0K, iA0L);
                    this.A06 = z;
                    if (z) {
                        this.A04 = iA0L;
                        this.A03 = motionEvent.getPointerId(0);
                        if (this.A00 == null) {
                            this.A00 = VelocityTracker.obtain();
                        }
                        OverScroller overScroller = this.A01;
                        if (overScroller != null && !overScroller.isFinished()) {
                            this.A01.abortAnimation();
                            return true;
                        }
                    }
                }
            }
            velocityTracker = this.A00;
            if (velocityTracker != null) {
                velocityTracker.addMovement(motionEvent);
            }
        }
        return false;
    }

    /* JADX WARN: Removed duplicated region for block: B:14:0x0037  */
    /* JADX WARN: Removed duplicated region for block: B:17:0x003e A[ADDED_TO_REGION] */
    /* JADX WARN: Removed duplicated region for block: B:36:0x00cf  */
    @Override // androidx.coordinatorlayout.widget.CoordinatorLayout.Behavior
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public boolean onTouchEvent(CoordinatorLayout coordinatorLayout, View view, MotionEvent motionEvent) throws Resources.NotFoundException {
        boolean z;
        VelocityTracker velocityTracker;
        VelocityTracker velocityTracker2;
        int actionMasked = motionEvent.getActionMasked();
        if (actionMasked != 1) {
            if (actionMasked == 2) {
                int iFindPointerIndex = motionEvent.findPointerIndex(this.A03);
                if (iFindPointerIndex != -1) {
                    int y = (int) motionEvent.getY(iFindPointerIndex);
                    int i = this.A04 - y;
                    this.A04 = y;
                    A05(view, coordinatorLayout, ViewOffsetBehavior.A05((AppBarLayout.BaseBehavior) this) - i, -((AppBarLayout) view).A01(), 0);
                }
            }
            if (actionMasked != 3) {
                if (actionMasked == 6) {
                    boolean zA1O = AnonymousClass001.A1O(motionEvent.getActionIndex());
                    this.A03 = motionEvent.getPointerId(zA1O ? 1 : 0);
                    this.A04 = (int) (motionEvent.getY(zA1O ? 1 : 0) + 0.5f);
                }
            }
            z = false;
            velocityTracker2 = this.A00;
            if (velocityTracker2 != null) {
                velocityTracker2.addMovement(motionEvent);
            }
            return !this.A06 || z;
        }
        VelocityTracker velocityTracker3 = this.A00;
        if (velocityTracker3 != null) {
            velocityTracker3.addMovement(motionEvent);
            this.A00.computeCurrentVelocity(SimpleTrafficTransportMonitor.INSTANCE_KEY_CACHE_SIZE);
            float yVelocity = this.A00.getYVelocity(this.A03);
            AppBarLayout appBarLayout = (AppBarLayout) view;
            int i2 = -appBarLayout.A03();
            Runnable runnable = this.A02;
            if (runnable != null) {
                view.removeCallbacks(runnable);
                this.A02 = null;
            }
            OverScroller overScroller = this.A01;
            if (overScroller == null) {
                overScroller = new OverScroller(view.getContext());
                this.A01 = overScroller;
            }
            overScroller.fling(0, getTopAndBottomOffset(), 0, Math.round(yVelocity), 0, 0, i2, 0);
            if (this.A01.computeScrollOffset()) {
                KX9 kx9 = new KX9(view, coordinatorLayout, this);
                this.A02 = kx9;
                view.postOnAnimation(kx9);
            } else {
                AppBarLayout.BaseBehavior.A01(coordinatorLayout, (AppBarLayout.BaseBehavior) this, appBarLayout);
                if (appBarLayout.A0B) {
                    appBarLayout.A06(appBarLayout.A05(AppBarLayout.BaseBehavior.A00(coordinatorLayout)));
                }
            }
            z = true;
        }
        this.A06 = false;
        this.A03 = -1;
        velocityTracker = this.A00;
        if (velocityTracker != null) {
            velocityTracker.recycle();
            this.A00 = null;
        }
        velocityTracker2 = this.A00;
        if (velocityTracker2 != null) {
        }
        if (this.A06) {
        }
        z = false;
        this.A06 = false;
        this.A03 = -1;
        velocityTracker = this.A00;
        if (velocityTracker != null) {
        }
        velocityTracker2 = this.A00;
        if (velocityTracker2 != null) {
        }
        if (this.A06) {
        }
    }

    public HeaderBehavior() {
        this.A03 = -1;
        this.A05 = -1;
    }
}
