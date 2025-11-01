package com.facebook.messaging.montage.widget.reboundhorizontalscrollview;

import android.content.Context;
import android.os.Parcel;
import android.os.Parcelable;
import android.util.AttributeSet;
import android.util.TypedValue;
import android.view.GestureDetector;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewConfiguration;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import com.facebook.auth.usersession.FbUserSession;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.CopyOnWriteArrayList;
import kotlin.jvm.internal.DefaultConstructorMarker;
import p000X.AbstractC165617oR;
import p000X.AbstractC165647oU;
import p000X.AbstractC272018e;
import p000X.AbstractC36435HSq;
import p000X.AbstractC36436HSr;
import p000X.AbstractC36437HSs;
import p000X.AbstractC36438HSt;
import p000X.AbstractC36439HSu;
import p000X.AbstractC40274J7t;
import p000X.AbstractC93754aD;
import p000X.C0DX;
import p000X.C0RG;
import p000X.C113465Tw;
import p000X.C113475Ty;
import p000X.C18O;
import p000X.C24750yX;
import p000X.C38785IZh;
import p000X.C5Tz;
import p000X.C865641e;
import p000X.ECK;
import p000X.EIV;
import p000X.InterfaceC164477mF;
import p000X.JFK;
import p000X.K0A;

/* loaded from: classes8.dex */
public final class ReboundHorizontalScrollView extends LinearLayout implements InterfaceC164477mF, GestureDetector.OnGestureListener {
    public float A00;
    public float A01;
    public int A02;
    public int A03;
    public C865641e A04;
    public C865641e A05;
    public C865641e A06;
    public boolean A07;
    public boolean A08;
    public float A09;
    public float A0A;
    public float A0B;
    public Integer A0C;
    public boolean A0D;
    public boolean A0E;
    public boolean A0F;
    public final C113475Ty A0G;
    public final List A0H;
    public final float A0I;
    public final int A0J;
    public final int A0K;
    public final GestureDetector A0L;
    public final C113465Tw A0M;
    public final boolean A0N;
    public static final C865641e A0P = C865641e.A03(50.0d, 10.2d);
    public static final C865641e A0O = C865641e.A03(0.0d, 5.0d);
    public static final C865641e A0Q = C865641e.A03(20.0d, 10.0d);

    public final class SavedState extends View.BaseSavedState {
        public static final Parcelable.Creator CREATOR = new EIV(23);
        public int A00;

        @Override // android.view.View.BaseSavedState, android.view.AbsSavedState, android.os.Parcelable
        public void writeToParcel(Parcel parcel, int i) {
            C24750yX.A0G(parcel, 0);
            super.writeToParcel(parcel, i);
            parcel.writeInt(this.A00);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ReboundHorizontalScrollView(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        C24750yX.A0G(context, 1);
        C113465Tw c113465Tw = (C113465Tw) AbstractC272018e.A05(49282);
        this.A0M = c113465Tw;
        this.A02 = -1;
        this.A0C = C0RG.A0C;
        setClipChildren(false);
        setSaveEnabled(false);
        this.A04 = A0P;
        this.A06 = A0Q;
        this.A05 = A0O;
        boolean z = false;
        if ((context.getApplicationInfo().flags & 4194304) != 0 && AbstractC165617oR.A0A(context).getLayoutDirection() == 1) {
            z = true;
        }
        this.A0N = z;
        C113475Ty c113475Ty = new C113475Ty(c113465Tw);
        c113475Ty.A09(this.A05);
        c113475Ty.A00 = 0.001d;
        c113475Ty.A02 = 1.0d;
        this.A0G = c113475Ty;
        this.A0L = new GestureDetector(context, this);
        this.A0H = new CopyOnWriteArrayList();
        this.A0I = TypedValue.applyDimension(1, 8.0f, AbstractC36437HSs.A0X(this));
        this.A0K = ViewConfiguration.get(context).getScaledMinimumFlingVelocity();
        this.A00 = r0 * 3;
        this.A0J = ViewConfiguration.get(context).getScaledMaximumFlingVelocity();
    }

    private final int A00(int i) {
        int childCount = getChildCount();
        int i2 = 0;
        if (childCount <= 1) {
            return 0;
        }
        int i3 = Integer.MAX_VALUE;
        int i4 = 0;
        do {
            getChildAt(i2);
            int iAbs = (int) Math.abs(i - A01(this, i2));
            if (i2 == 0 || iAbs < i3) {
                i4 = i2;
                i3 = iAbs;
            }
            i2++;
        } while (i2 < childCount);
        return i4;
    }

    public static final int A01(ReboundHorizontalScrollView reboundHorizontalScrollView, int i) {
        int iRound;
        if (i > reboundHorizontalScrollView.getChildCount() - 1) {
            return 0;
        }
        if (i > reboundHorizontalScrollView.getChildCount() - 1) {
            iRound = 0;
        } else {
            iRound = Math.round(r0.getRight() - AbstractC36435HSq.A01(reboundHorizontalScrollView.getChildAt(i).getMeasuredWidth()));
        }
        return Math.round(iRound - Math.round(AbstractC36435HSq.A01(reboundHorizontalScrollView.getWidth())));
    }

    private final void A02() {
        if (this.A0F) {
            return;
        }
        this.A0F = true;
        AbstractC36436HSr.A1D(this, true);
        this.A03 = -1;
        List list = this.A0H;
        int size = list.size();
        for (int i = 0; i < size; i++) {
            list.get(i);
        }
        A06(C0RG.A0C);
        this.A08 = false;
        this.A01 = 0.0f;
        this.A0G.A02();
    }

    private final void A03(float f) {
        if (this.A03 == -1) {
            C113475Ty c113475Ty = this.A0G;
            c113475Ty.A09(this.A06);
            c113475Ty.A07(A01(this, A00(getScrollX())));
            c113475Ty.A08(f);
        }
    }

    private final void A04(MotionEvent motionEvent) {
        if (this.A0D) {
            return;
        }
        float rawX = this.A09 - motionEvent.getRawX();
        float rawY = this.A0A - motionEvent.getRawY();
        boolean zA1T = C18O.A1T((Math.sqrt((rawX * rawX) + (rawY * rawY)) > this.A0I ? 1 : (Math.sqrt((rawX * rawX) + (rawY * rawY)) == this.A0I ? 0 : -1)));
        double degrees = Math.toDegrees(Math.atan(Math.abs(rawY / rawX)));
        if (!zA1T || degrees >= 45.0d) {
            return;
        }
        this.A0D = true;
    }

    private final void A05(FbUserSession fbUserSession, float f) {
        C24750yX.A0G(fbUserSession, 0);
        this.A0F = false;
        double d = f;
        if (Math.abs(d) < this.A0K) {
            this.A0G.A09(this.A06);
            if (this.A03 == -1) {
                A03(0.0f);
            }
        } else if (!this.A07) {
            C113475Ty c113475Ty = this.A0G;
            c113475Ty.A02();
            c113475Ty.A06(getScrollX());
            c113475Ty.A09(this.A05);
            c113475Ty.A08(-d);
            A00(getScrollX());
            List list = this.A0H;
            int size = list.size();
            for (int i = 0; i < size; i++) {
                list.get(i);
            }
        }
        A06(C0RG.A01);
    }

    private final void A06(Integer num) {
        if (this.A0C != num) {
            Iterator it = this.A0H.iterator();
            while (it.hasNext()) {
                it.next();
            }
            this.A0C = num;
        }
    }

    private final boolean A07() {
        if (getChildCount() == 0) {
            return false;
        }
        boolean z = this.A0N;
        int iA01 = getChildCount() == 0 ? 0 : A01(this, getChildCount() - 1);
        int scrollX = getScrollX();
        return z ? iA01 > scrollX : iA01 < scrollX;
    }

    private final boolean A08() {
        if (getChildCount() == 0) {
            return false;
        }
        boolean z = this.A0N;
        int scrollX = getScrollX();
        int iA01 = getChildCount() != 0 ? A01(this, 0) : 0;
        return z ? scrollX > iA01 : scrollX < iA01;
    }

    private final float getProgress() {
        int iA08;
        int iA00 = A00(getScrollX());
        int iA01 = A01(this, iA00);
        int scrollX = getScrollX();
        if (!this.A0N ? iA01 < scrollX : iA01 > scrollX) {
            iA08 = iA00;
            iA00 = (int) Math.max(iA00 - 1, 0.0d);
        } else {
            iA08 = AbstractC36435HSq.A08(iA00 + 1, getChildCount() - 1);
        }
        int iA012 = A01(this, iA00);
        int iA013 = A01(this, iA08);
        if (iA00 == iA08) {
            return iA00;
        }
        return iA00 + ((float) JFK.A00(scrollX, iA012, iA013, 0.0d, 1.0d));
    }

    public final void A09(int i) {
        this.A03 = i;
        C113475Ty c113475Ty = this.A0G;
        c113475Ty.A09(this.A04);
        c113475Ty.A07(A01(this, i));
        c113475Ty.A08(0.0d);
        A06(C0RG.A01);
    }

    @Override // p000X.InterfaceC164477mF
    public void CVU(C113475Ty c113475Ty) {
    }

    @Override // p000X.InterfaceC164477mF
    public void CVW(C113475Ty c113475Ty) {
        C24750yX.A0G(c113475Ty, 0);
        if (this.A0C == C0RG.A01) {
            c113475Ty.A06(c113475Ty.A01);
            setScrollX((int) Math.round(this.A0G.A09.A00));
            A06(C0RG.A0C);
        }
    }

    @Override // p000X.InterfaceC164477mF
    public void CVX(C113475Ty c113475Ty) {
    }

    @Override // p000X.InterfaceC164477mF
    public void CVa(C113475Ty c113475Ty) {
        int childCount;
        int scrollX = getScrollX();
        int iA00 = A00(getScrollX());
        C113475Ty c113475Ty2 = this.A0G;
        C5Tz c5Tz = c113475Ty2.A09;
        setScrollX((int) Math.round(c5Tz.A00));
        int scrollX2 = getScrollX();
        int iA002 = A00(getScrollX());
        List list = this.A0H;
        int size = list.size();
        for (int i = 0; i < size; i++) {
            AbstractC40274J7t abstractC40274J7t = (AbstractC40274J7t) list.get(i);
            if (scrollX2 != scrollX) {
                float progress = getProgress();
                double d = progress;
                int iFloor = (int) Math.floor(d);
                int iA07 = AbstractC36435HSq.A07(d);
                float f = progress - iFloor;
                if (abstractC40274J7t instanceof C38785IZh) {
                    double d2 = 1.0f - f;
                    float fA00 = (float) JFK.A00(d2, 0.0d, 1.0d, 0.5d, 1.0d);
                    double d3 = f;
                    float fA002 = (float) JFK.A00(d3, 0.0d, 1.0d, 0.5d, 1.0d);
                    float fA003 = (float) JFK.A00(d2, 0.0d, 1.0d, 0.9285714030265808d, 1.0d);
                    float fA004 = (float) JFK.A00(d3, 0.0d, 1.0d, 0.9285714030265808d, 1.0d);
                    View childAt = getChildAt(iFloor);
                    View childAt2 = getChildAt(iA07);
                    childAt.setAlpha(fA00);
                    childAt.setScaleX(fA003);
                    if (iFloor != iA07) {
                        childAt.setScaleY(fA003);
                        childAt2.setAlpha(fA002);
                        childAt2.setScaleX(fA004);
                        childAt2.setScaleY(fA004);
                        C38785IZh.A00(this, iFloor, iA07);
                    } else {
                        childAt.setScaleY(fA003);
                        C38785IZh.A00(this, iFloor, iFloor);
                    }
                }
            }
            if (iA002 != iA00) {
                abstractC40274J7t.A01(iA002);
            }
        }
        if (this.A0C == C0RG.A01) {
            AbstractC36439HSu.A19(this);
            if (this.A03 == -1) {
                if (A08()) {
                    c113475Ty2.A09(this.A04);
                    childCount = 0;
                    if (getChildCount() != 0) {
                        childCount = A01(this, childCount);
                    }
                    c113475Ty2.A07(childCount);
                } else if (A07()) {
                    c113475Ty2.A09(this.A04);
                    if (getChildCount() == 0) {
                        childCount = 0;
                        c113475Ty2.A07(childCount);
                    } else {
                        childCount = getChildCount() - 1;
                        childCount = A01(this, childCount);
                        c113475Ty2.A07(childCount);
                    }
                }
            }
            double d4 = c5Tz.A01;
            float fAbs = (float) Math.abs(d4);
            if (!this.A08 && fAbs < this.A01 && c113475Ty2.A04 == this.A05 && fAbs < this.A00) {
                this.A08 = true;
                c113475Ty2.A09(this.A06);
                A03((float) d4);
            }
            this.A01 = fAbs;
        }
    }

    @Override // android.view.ViewGroup
    public void addView(View view, int i, ViewGroup.LayoutParams layoutParams) {
        AbstractC93754aD.A1K(view, layoutParams);
        super.addView(view, i, layoutParams);
        view.setClickable(true);
        view.setOnClickListener(new K0A(this, view, 43));
    }

    @Override // android.view.View
    public boolean canScrollHorizontally(int i) {
        return isEnabled();
    }

    @Override // android.view.ViewGroup
    public void measureChild(View view, int i, int i2) {
        C24750yX.A0G(view, 0);
        view.measure(View.MeasureSpec.makeMeasureSpec(0, 0), ViewGroup.getChildMeasureSpec(i2, AbstractC36438HSt.A0H(this), view.getLayoutParams().height));
    }

    @Override // android.view.ViewGroup
    public void measureChildWithMargins(View view, int i, int i2, int i3, int i4) {
        int iA06 = C0DX.A06(179515015);
        C24750yX.A0G(view, 0);
        ViewGroup.MarginLayoutParams marginLayoutParamsA0V = AbstractC36438HSt.A0V(view);
        AbstractC36436HSr.A19(view, marginLayoutParamsA0V.leftMargin + marginLayoutParamsA0V.rightMargin, 0, ViewGroup.getChildMeasureSpec(i3, AbstractC36437HSs.A0G(marginLayoutParamsA0V, AbstractC36438HSt.A0H(this)) + i4, ((ViewGroup.LayoutParams) marginLayoutParamsA0V).height));
        C0DX.A0C(1986615951, iA06);
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onAttachedToWindow() {
        int iA06 = C0DX.A06(-1942556816);
        super.onAttachedToWindow();
        this.A0G.A0A(this);
        A06(C0RG.A0C);
        C0DX.A0C(1989121438, iA06);
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onDetachedFromWindow() {
        int iA06 = C0DX.A06(1907948285);
        super.onDetachedFromWindow();
        this.A0G.A0B(this);
        C0DX.A0C(-1175548031, iA06);
    }

    @Override // android.view.GestureDetector.OnGestureListener
    public boolean onDown(MotionEvent motionEvent) {
        return false;
    }

    @Override // android.view.GestureDetector.OnGestureListener
    public boolean onFling(MotionEvent motionEvent, MotionEvent motionEvent2, float f, float f2) {
        double d = this.A0J;
        this.A0B = (float) Math.min(Math.max(f, -d), d);
        return true;
    }

    /* JADX WARN: Code restructure failed: missing block: B:31:0x001b, code lost:
    
        if (r1 != 3) goto L32;
     */
    @Override // android.view.ViewGroup
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public boolean onInterceptTouchEvent(MotionEvent motionEvent) {
        C24750yX.A0G(motionEvent, 0);
        if (!isEnabled()) {
            return true;
        }
        FbUserSession fbUserSessionA0H = AbstractC36439HSu.A0H(this);
        int actionMasked = motionEvent.getActionMasked();
        if (actionMasked == 0) {
            this.A0D = false;
            this.A0E = false;
            this.A0B = 0.0f;
            this.A09 = motionEvent.getRawX();
            this.A0A = motionEvent.getRawY();
            return false;
        }
        if (actionMasked != 1) {
            if (actionMasked == 2) {
                A04(motionEvent);
                if (this.A0D) {
                    A02();
                    return true;
                }
            }
            return false;
        }
        A05(fbUserSessionA0H, this.A0B);
        return false;
    }

    @Override // android.widget.LinearLayout, android.view.ViewGroup, android.view.View
    public void onLayout(boolean z, int i, int i2, int i3, int i4) {
        super.onLayout(z, i, i2, i3, i4);
        if (this.A02 != -1) {
            AbstractC36439HSu.A19(this);
            this.A0G.A06(A01(this, A00(this.A02)));
            this.A02 = -1;
        }
    }

    @Override // android.view.GestureDetector.OnGestureListener
    public void onLongPress(MotionEvent motionEvent) {
    }

    @Override // android.view.View
    public void onRestoreInstanceState(Parcelable parcelable) {
        C24750yX.A0G(parcelable, 0);
        if (!C24750yX.areEqual(parcelable.getClass(), SavedState.class)) {
            super.onRestoreInstanceState(parcelable);
            return;
        }
        SavedState savedState = (SavedState) parcelable;
        super.onRestoreInstanceState(savedState.getSuperState());
        this.A02 = savedState.A00;
    }

    @Override // android.view.View
    public Parcelable onSaveInstanceState() {
        SavedState savedState = new SavedState(super.onSaveInstanceState());
        savedState.A00 = getScrollX();
        return savedState;
    }

    @Override // android.view.GestureDetector.OnGestureListener
    public boolean onScroll(MotionEvent motionEvent, MotionEvent motionEvent2, float f, float f2) {
        if (!this.A0E) {
            this.A0E = true;
            return true;
        }
        AbstractC36439HSu.A19(this);
        A02();
        A06(C0RG.A00);
        if (A08() && f < 0.0f) {
            f *= 0.25f;
        }
        if (A07() && f > 0.0f) {
            f *= 0.25f;
        }
        C113475Ty c113475Ty = this.A0G;
        c113475Ty.A06(c113475Ty.A09.A00 + f);
        return true;
    }

    @Override // android.view.GestureDetector.OnGestureListener
    public void onShowPress(MotionEvent motionEvent) {
    }

    @Override // android.view.GestureDetector.OnGestureListener
    public boolean onSingleTapUp(MotionEvent motionEvent) {
        return false;
    }

    /* JADX WARN: Removed duplicated region for block: B:50:0x004b  */
    @Override // android.view.View
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public boolean onTouchEvent(MotionEvent motionEvent) {
        int iA05 = C0DX.A05(-1747043161);
        C24750yX.A0G(motionEvent, 0);
        if (!isEnabled()) {
            C0DX.A0B(89889319, iA05);
            return false;
        }
        boolean z = true;
        boolean z2 = super.onTouchEvent(motionEvent) || this.A0L.onTouchEvent(motionEvent);
        FbUserSession fbUserSessionA0H = AbstractC36439HSu.A0H(this);
        int actionMasked = motionEvent.getActionMasked();
        if (actionMasked == 0) {
            A02();
        } else if (actionMasked == 1) {
            A05(fbUserSessionA0H, this.A0B);
            z = z2;
        } else {
            if (actionMasked == 2) {
                A04(motionEvent);
                if (!this.A0D) {
                }
            } else if (actionMasked == 3) {
            }
            z = z2;
        }
        C0DX.A0B(1657645068, iA05);
        return z;
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public ReboundHorizontalScrollView(Context context) {
        this(context, null, 0);
        C24750yX.A0G(context, 1);
    }

    public /* synthetic */ ReboundHorizontalScrollView(Context context, AttributeSet attributeSet, int i, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this(context, AbstractC165647oU.A0H(attributeSet, i2), ECK.A01(i2, i));
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public ReboundHorizontalScrollView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
        C24750yX.A0G(context, 1);
    }
}
