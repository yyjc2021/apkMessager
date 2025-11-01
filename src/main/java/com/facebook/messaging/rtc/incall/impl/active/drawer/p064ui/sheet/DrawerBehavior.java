package com.facebook.messaging.rtc.incall.impl.active.drawer.p064ui.sheet;

import android.animation.ValueAnimator;
import android.content.Context;
import android.os.Parcel;
import android.os.Parcelable;
import android.view.MotionEvent;
import android.view.VelocityTracker;
import android.view.View;
import android.view.ViewConfiguration;
import android.view.ViewGroup;
import android.view.ViewParent;
import androidx.coordinatorlayout.widget.CoordinatorLayout;
import androidx.customview.view.AbsSavedState;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.rtc.incall.impl.active.drawer.p064ui.sheet.DrawerBehavior;
import com.facebook.traffic.monitor.impl.SimpleTrafficTransportMonitor;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Map;
import p000X.AbstractC10760Rg;
import p000X.AbstractC93764aE;
import p000X.AnonymousClass001;
import p000X.C0NH;
import p000X.C176058Ju;
import p000X.C176068Jv;
import p000X.C176108Jz;
import p000X.C18N;
import p000X.C18P;
import p000X.C19p;
import p000X.C24750yX;
import p000X.C273318u;
import p000X.C273418w;
import p000X.C42122Jvp;
import p000X.C43461va;
import p000X.C45251ym;
import p000X.ECI;
import p000X.HW0;
import p000X.InterfaceC21877Abw;
import p000X.InterfaceC22107Afp;
import p000X.InterfaceC22286Aj6;
import p000X.JBA;
import p000X.RunnableC21612ATk;
import p000X.RunnableC21613ATl;
import redex.C$StoreFenceHelper;

/* loaded from: classes5.dex */
public final class DrawerBehavior extends CoordinatorLayout.Behavior {
    public int A00;
    public int A01;
    public int A02;
    public int A03;
    public int A04;
    public int A05;
    public ValueAnimator A06;
    public HW0 A07;
    public WeakReference A08;
    public WeakReference A09;
    public Map A0A;
    public boolean A0B;
    public boolean A0C;
    public boolean A0D;
    public boolean A0E;
    public int A0F;
    public boolean A0G;
    public final float A0H;
    public final JBA A0I;
    public final C0NH A0J;
    public final C273418w A0K;
    public final C176068Jv A0L;
    public final C176058Ju A0M;
    public final C176058Ju A0N;
    public final ArrayList A0O;

    /* loaded from: classes8.dex */
    public final class SavedState extends AbsSavedState {
        public static final Parcelable.Creator CREATOR = new C42122Jvp(3);
        public int A00;
        public int A01;
        public boolean A02;
        public boolean A03;

        public SavedState(Parcel parcel, ClassLoader classLoader) {
            super(parcel, classLoader);
            this.A01 = parcel.readInt();
            this.A00 = parcel.readInt();
            this.A02 = AnonymousClass001.A1P(parcel.readInt(), 1);
            this.A03 = ECI.A1Z(parcel);
            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        }

        @Override // androidx.customview.view.AbsSavedState, android.os.Parcelable
        public void writeToParcel(Parcel parcel, int i) {
            C24750yX.A0G(parcel, 0);
            super.writeToParcel(parcel, i);
            parcel.writeInt(this.A01);
            parcel.writeInt(this.A00);
            parcel.writeInt(this.A02 ? 1 : 0);
            parcel.writeInt(this.A03 ? 1 : 0);
        }
    }

    public DrawerBehavior(Context context, C0NH c0nh) {
        C24750yX.A0G(c0nh, 2);
        if (context == null) {
            C24750yX.A0F(context);
        }
        C24750yX.A0G(context, 1);
        this.A0K = C273318u.A01(context, 65552);
        this.A02 = 3;
        this.A05 = 3;
        this.A0O = new ArrayList();
        this.A0M = new C176058Ju(this, true);
        this.A0N = new C176058Ju(this, false);
        this.A0L = new C176068Jv(this);
        this.A0I = new JBA() { // from class: X.8Jw
            @Override // p000X.JBA
            public int A00() {
                DrawerBehavior drawerBehavior = this.A00;
                return drawerBehavior.A0C ? drawerBehavior.A03 : drawerBehavior.A00;
            }

            @Override // p000X.JBA
            public int A01(View view, int i) {
                C24750yX.A0G(view, 0);
                return view.getLeft();
            }

            @Override // p000X.JBA
            public int A02(View view, int i) {
                DrawerBehavior drawerBehavior = this.A00;
                int i2 = drawerBehavior.A01;
                int i3 = drawerBehavior.A0C ? drawerBehavior.A03 : drawerBehavior.A00;
                return i < i2 ? i2 : i > i3 ? i3 : i;
            }

            @Override // p000X.JBA
            public void A03(int i) {
                if (i == 1) {
                    DrawerBehavior drawerBehavior = this.A00;
                    drawerBehavior.A04 = drawerBehavior.A02;
                    drawerBehavior.A06(1, true);
                }
            }

            /* JADX WARN: Removed duplicated region for block: B:17:0x0040  */
            /* JADX WARN: Removed duplicated region for block: B:25:0x0070  */
            @Override // p000X.JBA
            /*
                Code decompiled incorrectly, please refer to instructions dump.
            */
            public void A04(View view, float f, float f2) {
                int i;
                C24750yX.A0G(view, 0);
                int i2 = 4;
                DrawerBehavior drawerBehavior = this.A00;
                if (f2 < 0.0f) {
                    i = drawerBehavior.A01;
                } else if (drawerBehavior.A0C && DrawerBehavior.A03(view, drawerBehavior, f2)) {
                    if (Math.abs(f) >= Math.abs(f2) || f2 <= 500.0f) {
                        int top = view.getTop();
                        int i3 = drawerBehavior.A03;
                        i = drawerBehavior.A01;
                        if (top > (i3 + i) / 2) {
                            i = drawerBehavior.A03;
                            i2 = 0;
                        }
                    }
                } else if (f2 == 0.0f || Math.abs(f) > Math.abs(f2)) {
                    int top2 = view.getTop();
                    i = drawerBehavior.A01;
                    if (Math.abs(top2 - i) >= Math.abs(top2 - drawerBehavior.A00)) {
                        i = drawerBehavior.A00;
                        i2 = 3;
                    }
                }
                drawerBehavior.A05 = i2;
                DrawerBehavior.A02(view, drawerBehavior, i, true);
            }

            @Override // p000X.JBA
            public void A05(View view, int i, int i2) {
                this.A00.A04(i2);
            }

            /* JADX WARN: Removed duplicated region for block: B:23:0x004b  */
            @Override // p000X.JBA
            /*
                Code decompiled incorrectly, please refer to instructions dump.
            */
            public boolean A06(View view, int i) {
                WeakReference weakReference;
                View view2;
                float yVelocity;
                DrawerBehavior drawerBehavior = this.A00;
                int i2 = drawerBehavior.A02;
                if (i2 != 1) {
                    C176058Ju c176058Ju = drawerBehavior.A0M;
                    if (!c176058Ju.A02) {
                        if (i2 != 4 || (!(c176058Ju.A00 == i || drawerBehavior.A0N.A00 == i) || (weakReference = drawerBehavior.A09) == null || (view2 = (View) weakReference.get()) == null)) {
                            WeakReference weakReference2 = drawerBehavior.A08;
                            if (weakReference2 != null && weakReference2.get() == view) {
                                return true;
                            }
                        } else {
                            VelocityTracker velocityTracker = c176058Ju.A01;
                            if (velocityTracker == null) {
                                yVelocity = 0.0f;
                            } else {
                                DrawerBehavior drawerBehavior2 = c176058Ju.A06;
                                velocityTracker.computeCurrentVelocity(SimpleTrafficTransportMonitor.INSTANCE_KEY_CACHE_SIZE, drawerBehavior2.A0H);
                                VelocityTracker velocityTracker2 = c176058Ju.A01;
                                C24750yX.A0F(velocityTracker2);
                                yVelocity = velocityTracker2.getYVelocity(drawerBehavior2.A0M.A00);
                            }
                            if (!view2.canScrollVertically((int) yVelocity)) {
                            }
                        }
                    }
                }
                return false;
            }
        };
        ValueAnimator valueAnimatorOfFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
        this.A06 = valueAnimatorOfFloat;
        if (valueAnimatorOfFloat == null) {
            C24750yX.A0F(valueAnimatorOfFloat);
        }
        valueAnimatorOfFloat.setDuration(500L);
        ValueAnimator valueAnimator = this.A06;
        if (valueAnimator == null) {
            C24750yX.A0F(valueAnimator);
        }
        valueAnimator.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() { // from class: X.8Jx
            @Override // android.animation.ValueAnimator.AnimatorUpdateListener
            public final void onAnimationUpdate(ValueAnimator valueAnimator2) {
                C24750yX.A0G(valueAnimator2, 0);
                C24750yX.A0K(valueAnimator2.getAnimatedValue(), AbstractC76793hO.A00(0));
            }
        });
        this.A0H = ViewConfiguration.get(context).getScaledMaximumFlingVelocity();
        this.A0J = c0nh;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static final View A00(View view, DrawerBehavior drawerBehavior) {
        if (view.isNestedScrollingEnabled() && !view.canScrollHorizontally(-1) && !view.canScrollHorizontally(1)) {
            return view instanceof C45251ym ? ((C45251ym) view).A04 : view;
        }
        if (!(view instanceof ViewGroup)) {
            return null;
        }
        boolean z = view instanceof InterfaceC21877Abw;
        ViewGroup viewGroup = view;
        if (z) {
            C176108Jz c176108Jz = (C176108Jz) ((InterfaceC21877Abw) view);
            InterfaceC22286Aj6 interfaceC22286Aj6 = c176108Jz.A02;
            viewGroup = view;
            if (interfaceC22286Aj6 != null) {
                ViewGroup viewGroup2 = (ViewGroup) c176108Jz.A04.findViewWithTag(Integer.valueOf(interfaceC22286Aj6.getType()));
                viewGroup = view;
                if (viewGroup2 != null) {
                    viewGroup = viewGroup2;
                }
            }
        }
        ViewGroup viewGroup3 = viewGroup;
        int childCount = viewGroup3.getChildCount();
        for (int i = 0; i < childCount; i++) {
            View childAt = viewGroup3.getChildAt(i);
            C24750yX.A0C(childAt);
            View viewA00 = A00(childAt, drawerBehavior);
            if (viewA00 != null) {
                return viewA00;
            }
        }
        return null;
    }

    public static final void A01(View view, DrawerBehavior drawerBehavior) {
        int i;
        int i2 = drawerBehavior.A05;
        if (i2 == 3) {
            i = drawerBehavior.A00;
        } else if (i2 == 4) {
            i = drawerBehavior.A01;
        } else if (drawerBehavior.A0C && i2 == 0) {
            i = drawerBehavior.A03;
        } else {
            drawerBehavior.A0J.DBI("DrawerBehavior", AbstractC10760Rg.A0V("Illegal mState argument ", i2));
            i = drawerBehavior.A03;
        }
        A02(view, drawerBehavior, i, false);
    }

    /* JADX WARN: Code restructure failed: missing block: B:7:0x000e, code lost:
    
        if (r2.A0F(r1, r5) != false) goto L8;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final void A02(View view, DrawerBehavior drawerBehavior, int i, boolean z) {
        boolean zA1P;
        HW0 hw0 = drawerBehavior.A07;
        if (hw0 != null) {
            int left = view.getLeft();
            if (!z) {
                hw0.A07 = view;
                hw0.A02 = -1;
                if (!HW0.A0A(hw0, left, i, 0, 0)) {
                    if (hw0.A03 == 0 && hw0.A07 != null) {
                        hw0.A07 = null;
                    }
                }
                drawerBehavior.A06(2, z);
                int i2 = drawerBehavior.A05;
                if (i2 != 2 && drawerBehavior.A0D != (zA1P = AnonymousClass001.A1P(i2, 4))) {
                    drawerBehavior.A0D = zA1P;
                }
                view.postOnAnimation(new RunnableC21612ATk(view, drawerBehavior, z));
                return;
            }
        }
        drawerBehavior.A06(drawerBehavior.A05, z);
    }

    public static final boolean A03(View view, DrawerBehavior drawerBehavior, float f) {
        return drawerBehavior.A0E || (view.getTop() >= drawerBehavior.A00 && Math.abs((double) ((((float) view.getTop()) + (f * 0.1f)) - ((float) drawerBehavior.A00))) / 0.0d > 0.5d);
    }

    public final void A04(int i) {
        View view;
        float f;
        int i2;
        int i3;
        WeakReference weakReference = this.A08;
        if (weakReference == null || (view = (View) weakReference.get()) == null) {
            return;
        }
        ArrayList arrayList = this.A0O;
        if (arrayList.isEmpty()) {
            return;
        }
        int i4 = this.A00;
        if (i > i4 || i4 == (i3 = this.A01)) {
            f = i4 - i;
            i2 = this.A03 - i4;
        } else {
            f = i4 - i;
            i2 = i4 - i3;
        }
        float f2 = f / i2;
        int size = arrayList.size();
        for (int i5 = 0; i5 < size; i5++) {
            ((InterfaceC22107Afp) arrayList.get(i5)).CUs(view, f2);
        }
    }

    public final void A05(int i) {
        View view;
        if (i != this.A02) {
            if (this.A08 == null) {
                if (i == 3 || i == 4 || (this.A0C && i == 0)) {
                    this.A02 = i;
                    return;
                }
                return;
            }
            this.A05 = i;
            FbUserSession fbUserSession = C19p.A07;
            FbUserSession fbUserSessionA04 = C273418w.A04(this.A0K);
            WeakReference weakReference = this.A08;
            if (weakReference == null || (view = (View) weakReference.get()) == null) {
                return;
            }
            ViewParent parent = view.getParent();
            if (parent != null && parent.isLayoutRequested() && view.isAttachedToWindow()) {
                view.post(new RunnableC21613ATl(view, fbUserSessionA04, this));
            } else {
                A01(view, this);
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:17:0x0023  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void A06(int i, boolean z) {
        View view;
        ViewGroup viewGroup;
        String str;
        int i2;
        boolean zA1P;
        if (this.A02 != i) {
            this.A02 = i;
            WeakReference weakReference = this.A08;
            if (weakReference == null || (view = (View) weakReference.get()) == null) {
                return;
            }
            boolean z2 = false;
            if (i == 0 || i == 3) {
                if (weakReference.get() != null) {
                    Object obj = weakReference.get();
                    C24750yX.A0F(obj);
                    ViewParent parent = ((View) obj).getParent();
                    if ((parent instanceof CoordinatorLayout) && (viewGroup = (ViewGroup) parent) != null) {
                        int childCount = viewGroup.getChildCount();
                        if (!z2 || this.A0A == null) {
                            for (int i3 = 0; i3 < childCount; i3++) {
                                View childAt = viewGroup.getChildAt(i3);
                                WeakReference weakReference2 = this.A08;
                                C24750yX.A0F(weakReference2);
                                if (childAt != weakReference2.get() && z2) {
                                    Map map = this.A0A;
                                    if (map == null) {
                                        map = new HashMap(childCount);
                                        this.A0A = map;
                                    }
                                    C18N.A1N(childAt, map, childAt.getImportantForAccessibility());
                                }
                            }
                            if (!z2) {
                                this.A0A = null;
                            }
                        }
                    }
                }
            } else if (i == 4) {
                z2 = true;
                if (weakReference.get() != null) {
                }
            }
            if (i != 2 && this.A0D != (zA1P = AnonymousClass001.A1P(i, 4))) {
                this.A0D = zA1P;
            }
            ArrayList arrayList = this.A0O;
            int size = arrayList.size();
            for (int i4 = 0; i4 < size; i4++) {
                InterfaceC22107Afp interfaceC22107Afp = (InterfaceC22107Afp) arrayList.get(i4);
                if (z) {
                    str = this.A0B ? "outside_swipe" : "inside_swipe";
                    i2 = this.A04;
                } else {
                    str = "none";
                    i2 = 0;
                }
                interfaceC22107Afp.CWJ(view, str, i, i2);
            }
        }
    }

    @Override // androidx.coordinatorlayout.widget.CoordinatorLayout.Behavior
    public void onAttachedToLayoutParams(C43461va c43461va) {
        C24750yX.A0G(c43461va, 0);
        this.A08 = null;
        this.A07 = null;
    }

    @Override // androidx.coordinatorlayout.widget.CoordinatorLayout.Behavior
    public void onDetachedFromLayoutParams() {
        this.A08 = null;
        this.A07 = null;
    }

    @Override // androidx.coordinatorlayout.widget.CoordinatorLayout.Behavior
    public boolean onInterceptTouchEvent(CoordinatorLayout coordinatorLayout, View view, MotionEvent motionEvent) {
        C24750yX.A0G(coordinatorLayout, 0);
        C24750yX.A0G(view, 1);
        C24750yX.A0G(motionEvent, 2);
        return this.A0M.A01(coordinatorLayout, view, motionEvent);
    }

    @Override // androidx.coordinatorlayout.widget.CoordinatorLayout.Behavior
    public boolean onLayoutChild(CoordinatorLayout coordinatorLayout, View view, int i) {
        C24750yX.A0G(coordinatorLayout, 0);
        C24750yX.A0G(view, 1);
        if (coordinatorLayout.getFitsSystemWindows() && !view.getFitsSystemWindows()) {
            view.setFitsSystemWindows(true);
        }
        if (this.A08 == null) {
            this.A08 = new WeakReference(view);
            if (view.getImportantForAccessibility() == 0) {
                view.setImportantForAccessibility(1);
            }
        }
        if (this.A07 == null) {
            this.A07 = new HW0(coordinatorLayout.getContext(), coordinatorLayout, this.A0I);
        }
        int top = view.getTop();
        coordinatorLayout.A0B(view, i);
        this.A03 = coordinatorLayout.getHeight();
        int iMax = (int) Math.max(0.0d, r1 - view.getHeight());
        this.A01 = iMax;
        int i2 = this.A03;
        int iMax2 = (int) Math.max(i2, iMax);
        this.A00 = iMax2;
        int i3 = this.A02;
        if (i3 == 4) {
            view.offsetTopAndBottom(iMax);
        } else {
            if (this.A0C && i3 == 0) {
                iMax = i2;
            } else if (i3 == 3) {
                iMax = iMax2;
            } else if (i3 == 1 || i3 == 2) {
                iMax = top - view.getTop();
            }
            view.offsetTopAndBottom(iMax);
        }
        this.A09 = new WeakReference(A00(view, this));
        return true;
    }

    @Override // androidx.coordinatorlayout.widget.CoordinatorLayout.Behavior
    public boolean onNestedPreFling(CoordinatorLayout coordinatorLayout, View view, View view2, float f, float f2) {
        AbstractC93764aE.A13(coordinatorLayout, view, view2);
        WeakReference weakReference = this.A09;
        return (weakReference == null || view2 != weakReference.get() || this.A02 == 4) ? false : true;
    }

    @Override // androidx.coordinatorlayout.widget.CoordinatorLayout.Behavior
    public void onNestedPreScroll(CoordinatorLayout coordinatorLayout, View view, View view2, int i, int i2, int[] iArr, int i3) {
        WeakReference weakReference;
        int i4;
        C24750yX.A0H(view, 1, view2);
        C24750yX.A0G(iArr, 5);
        if (i3 == 1 || (weakReference = this.A09) == null || view2 != weakReference.get()) {
            return;
        }
        int top = view.getTop();
        int i5 = top - i2;
        if (i2 > 0) {
            int i6 = this.A01;
            if (i5 < i6) {
                int i7 = top - i6;
                iArr[1] = i7;
                view.offsetTopAndBottom(-i7);
                i4 = 4;
                A06(i4, false);
            }
            iArr[1] = i2;
            view.offsetTopAndBottom(-i2);
            A06(1, false);
        } else if (i2 < 0 && !view2.canScrollVertically(-1)) {
            int i8 = this.A00;
            if (i5 > i8 && !this.A0C) {
                int i9 = top - i8;
                iArr[1] = i9;
                view.offsetTopAndBottom(-i9);
                i4 = 3;
                A06(i4, false);
            }
            iArr[1] = i2;
            view.offsetTopAndBottom(-i2);
            A06(1, false);
        }
        A04(view.getTop());
        this.A0F = i2;
        this.A0G = true;
    }

    @Override // androidx.coordinatorlayout.widget.CoordinatorLayout.Behavior
    public void onNestedScroll(CoordinatorLayout coordinatorLayout, View view, View view2, int i, int i2, int i3, int i4, int i5, int[] iArr) {
    }

    @Override // androidx.coordinatorlayout.widget.CoordinatorLayout.Behavior
    public void onRestoreInstanceState(CoordinatorLayout coordinatorLayout, View view, Parcelable parcelable) {
        boolean zA0V = C24750yX.A0V(coordinatorLayout, view);
        C24750yX.A0G(parcelable, 2);
        SavedState savedState = (SavedState) parcelable;
        if (((AbsSavedState) savedState).A00 == null) {
            throw AnonymousClass001.A0O();
        }
        int i = savedState.A01;
        if (i == zA0V || i == 2) {
            i = 3;
        }
        A05(i);
    }

    @Override // androidx.coordinatorlayout.widget.CoordinatorLayout.Behavior
    public Parcelable onSaveInstanceState(CoordinatorLayout coordinatorLayout, View view) {
        C24750yX.A0I(coordinatorLayout, view);
        android.view.AbsSavedState absSavedState = android.view.AbsSavedState.EMPTY_STATE;
        if (absSavedState == null) {
            return null;
        }
        SavedState savedState = new SavedState(absSavedState);
        savedState.A01 = this.A02;
        savedState.A00 = 0;
        savedState.A02 = this.A0C;
        savedState.A03 = this.A0E;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        return savedState;
    }

    @Override // androidx.coordinatorlayout.widget.CoordinatorLayout.Behavior
    public boolean onStartNestedScroll(CoordinatorLayout coordinatorLayout, View view, View view2, View view3, int i, int i2) {
        this.A0F = 0;
        this.A0G = false;
        return (i & 2) != 0;
    }

    /* JADX WARN: Removed duplicated region for block: B:25:0x0057  */
    /* JADX WARN: Removed duplicated region for block: B:29:0x0074 A[PHI: r7
      0x0074: PHI (r7v1 int) = (r7v0 int), (r7v2 int) binds: [B:13:0x0022, B:28:0x0072] A[DONT_GENERATE, DONT_INLINE]] */
    @Override // androidx.coordinatorlayout.widget.CoordinatorLayout.Behavior
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void onStopNestedScroll(CoordinatorLayout coordinatorLayout, View view, View view2, int i) {
        int i2;
        float yVelocity;
        C18P.A1I(view, view2);
        int top = view.getTop();
        int i3 = this.A01;
        int i4 = 4;
        if (top == i3) {
            A06(4, false);
            return;
        }
        WeakReference weakReference = this.A09;
        if (weakReference != null && view2 == weakReference.get() && this.A0G) {
            if (this.A0F > 0) {
                i2 = i3;
            } else if (this.A0C) {
                C176058Ju c176058Ju = this.A0M;
                VelocityTracker velocityTracker = c176058Ju.A01;
                if (velocityTracker == null) {
                    yVelocity = 0.0f;
                } else {
                    DrawerBehavior drawerBehavior = c176058Ju.A06;
                    velocityTracker.computeCurrentVelocity(SimpleTrafficTransportMonitor.INSTANCE_KEY_CACHE_SIZE, drawerBehavior.A0H);
                    VelocityTracker velocityTracker2 = c176058Ju.A01;
                    C24750yX.A0F(velocityTracker2);
                    yVelocity = velocityTracker2.getYVelocity(drawerBehavior.A0M.A00);
                }
                if (A03(view, this, yVelocity)) {
                    i2 = this.A03;
                    i4 = 0;
                }
            } else {
                if (this.A0F == 0) {
                    int top2 = view.getTop();
                    i3 = this.A01;
                    double dAbs = Math.abs(top2 - i3);
                    i2 = this.A00;
                    if (dAbs < Math.abs(top2 - i2)) {
                    }
                } else {
                    i2 = this.A00;
                }
                i4 = 3;
            }
            this.A05 = i4;
            A02(view, this, i2, false);
            this.A0G = false;
        }
    }

    @Override // androidx.coordinatorlayout.widget.CoordinatorLayout.Behavior
    public boolean onTouchEvent(CoordinatorLayout coordinatorLayout, View view, MotionEvent motionEvent) {
        C24750yX.A0G(coordinatorLayout, 0);
        C24750yX.A0G(view, 1);
        C24750yX.A0G(motionEvent, 2);
        return this.A0M.A00(view, motionEvent);
    }
}
