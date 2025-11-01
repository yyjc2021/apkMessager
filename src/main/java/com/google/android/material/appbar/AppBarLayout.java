package com.google.android.material.appbar;

import android.animation.AnimatorInflater;
import android.animation.ObjectAnimator;
import android.animation.StateListAnimator;
import android.animation.ValueAnimator;
import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.Resources;
import android.content.res.TypedArray;
import android.graphics.Canvas;
import android.graphics.Rect;
import android.graphics.drawable.ColorDrawable;
import android.graphics.drawable.Drawable;
import android.os.Parcel;
import android.os.Parcelable;
import android.util.AttributeSet;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewOutlineProvider;
import android.view.accessibility.AccessibilityNodeInfo;
import android.widget.LinearLayout;
import android.widget.ListView;
import android.widget.ScrollView;
import androidx.coordinatorlayout.widget.CoordinatorLayout;
import androidx.customview.view.AbsSavedState;
import com.facebook.orca.R;
import com.facebook.orca.R$style.C01942;
import com.google.android.material.appbar.AppBarLayout;
import dalvik.annotation.optimization.NeverInline;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import p000X.AbstractC125985wO;
import p000X.AbstractC135826Yk;
import p000X.AbstractC22354AkF;
import p000X.AbstractC36435HSq;
import p000X.AbstractC36436HSr;
import p000X.AbstractC36437HSs;
import p000X.AbstractC93734aB;
import p000X.AnonymousClass001;
import p000X.C0A1;
import p000X.C0AH;
import p000X.C0B9;
import p000X.C0DX;
import p000X.C0ID;
import p000X.C0JV;
import p000X.C0QJ;
import p000X.C125895wF;
import p000X.C135856Yn;
import p000X.C42059Juk;
import p000X.C42067Jus;
import p000X.C42295K2a;
import p000X.C42296K2b;
import p000X.C43461va;
import p000X.C5Z1;
import p000X.C5Z3;
import p000X.C5Z4;
import p000X.InterfaceC11400Ue;
import p000X.InterfaceC11810Vv;
import p000X.InterfaceC163297kD;
import p000X.InterfaceC45291yq;
import p000X.JK0;

/* loaded from: classes4.dex */
public class AppBarLayout extends LinearLayout implements InterfaceC45291yq {
    public int A00;
    public int A01;
    public int A02;
    public int A03;
    public int A04;
    public ValueAnimator A05;
    public Drawable A06;
    public C0A1 A07;
    public WeakReference A08;
    public List A09;
    public boolean A0A;
    public boolean A0B;
    public boolean A0C;
    public boolean A0D;
    public int A0E;
    public int[] A0F;

    public AppBarLayout(Context context) {
        this(context, null);
    }

    public int A00() {
        int iMin;
        int minimumHeight;
        int i = this.A00;
        if (i != -1) {
            return i;
        }
        int i2 = 0;
        for (int childCount = getChildCount() - 1; childCount >= 0; childCount--) {
            View childAt = getChildAt(childCount);
            C135856Yn c135856Yn = (C135856Yn) childAt.getLayoutParams();
            int measuredHeight = childAt.getMeasuredHeight();
            int i3 = c135856Yn.A00;
            if ((i3 & 5) != 5) {
                if (i2 > 0) {
                    break;
                }
            } else {
                int i4 = ((ViewGroup.MarginLayoutParams) c135856Yn).topMargin + ((ViewGroup.MarginLayoutParams) c135856Yn).bottomMargin;
                if ((i3 & 8) != 0) {
                    minimumHeight = childAt.getMinimumHeight();
                } else if ((i3 & 2) != 0) {
                    minimumHeight = measuredHeight - childAt.getMinimumHeight();
                } else {
                    iMin = i4 + measuredHeight;
                    if (childCount == 0 && childAt.getFitsSystemWindows()) {
                        iMin = Math.min(iMin, measuredHeight - A02());
                    }
                    i2 += iMin;
                }
                iMin = i4 + minimumHeight;
                if (childCount == 0) {
                    iMin = Math.min(iMin, measuredHeight - A02());
                }
                i2 += iMin;
            }
        }
        int iMax = Math.max(0, i2);
        this.A00 = iMax;
        return iMax;
    }

    public int A01() {
        int i = this.A01;
        if (i != -1) {
            return i;
        }
        int childCount = getChildCount();
        int i2 = 0;
        int minimumHeight = 0;
        while (true) {
            if (i2 >= childCount) {
                break;
            }
            View childAt = getChildAt(i2);
            C135856Yn c135856Yn = (C135856Yn) childAt.getLayoutParams();
            int measuredHeight = childAt.getMeasuredHeight() + ((ViewGroup.MarginLayoutParams) c135856Yn).topMargin + ((ViewGroup.MarginLayoutParams) c135856Yn).bottomMargin;
            int i3 = c135856Yn.A00;
            if ((i3 & 1) == 0) {
                break;
            }
            minimumHeight += measuredHeight;
            if ((i3 & 2) != 0) {
                minimumHeight -= childAt.getMinimumHeight();
                break;
            }
            i2++;
        }
        int iMax = Math.max(0, minimumHeight);
        this.A01 = iMax;
        return iMax;
    }

    @NeverInline
    public final int A02() {
        C0A1 c0a1 = this.A07;
        if (c0a1 != null) {
            return c0a1.A00.A0B().A03;
        }
        return 0;
    }

    public final int A03() {
        int i = this.A04;
        if (i != -1) {
            return i;
        }
        int childCount = getChildCount();
        int i2 = 0;
        int minimumHeight = 0;
        while (true) {
            if (i2 >= childCount) {
                break;
            }
            View childAt = getChildAt(i2);
            C135856Yn c135856Yn = (C135856Yn) childAt.getLayoutParams();
            int measuredHeight = childAt.getMeasuredHeight();
            int i3 = c135856Yn.A00;
            if ((i3 & 1) == 0) {
                break;
            }
            minimumHeight += measuredHeight + ((ViewGroup.MarginLayoutParams) c135856Yn).topMargin + ((ViewGroup.MarginLayoutParams) c135856Yn).bottomMargin;
            if (i2 == 0 && childAt.getFitsSystemWindows()) {
                minimumHeight -= A02();
            }
            if ((i3 & 2) != 0) {
                minimumHeight -= childAt.getMinimumHeight();
                break;
            }
            i2++;
        }
        int iMax = Math.max(0, minimumHeight);
        this.A04 = iMax;
        return iMax;
    }

    public void A04(int i) {
        this.A0E = i;
        if (!willNotDraw()) {
            postInvalidateOnAnimation();
        }
        List list = this.A09;
        if (list != null) {
            int size = list.size();
            for (int i2 = 0; i2 < size; i2++) {
                InterfaceC163297kD interfaceC163297kD = (InterfaceC163297kD) this.A09.get(i2);
                if (interfaceC163297kD != null) {
                    interfaceC163297kD.CID(this, i);
                }
            }
        }
    }

    public boolean A05(View view) {
        View view2;
        int i;
        View viewFindViewById;
        if (this.A08 == null && (i = this.A02) != -1 && ((view != null && (viewFindViewById = view.findViewById(i)) != null) || ((getParent() instanceof ViewGroup) && (viewFindViewById = ((View) getParent()).findViewById(i)) != null))) {
            this.A08 = AbstractC93734aB.A1C(viewFindViewById);
        }
        WeakReference weakReference = this.A08;
        if (weakReference != null && (view2 = (View) weakReference.get()) != null) {
            view = view2;
        } else if (view == null) {
            return false;
        }
        return view.canScrollVertically(-1) || view.getScrollY() > 0;
    }

    public boolean A06(boolean z) throws Resources.NotFoundException {
        if (this.A0D == z) {
            return false;
        }
        this.A0D = z;
        refreshDrawableState();
        if (!this.A0B || !(getBackground() instanceof C125895wF)) {
            return true;
        }
        Drawable background = getBackground();
        float dimension = getResources().getDimension(2132344832);
        float f = 0.0f;
        if (!z) {
            f = dimension;
            dimension = 0.0f;
        }
        ValueAnimator valueAnimator = this.A05;
        if (valueAnimator != null) {
            valueAnimator.cancel();
        }
        ValueAnimator valueAnimatorOfFloat = ValueAnimator.ofFloat(f, dimension);
        this.A05 = valueAnimatorOfFloat;
        valueAnimatorOfFloat.setDuration(150L);
        this.A05.setInterpolator(JK0.A03);
        this.A05.addUpdateListener(new C42059Juk(background, this, 2));
        C0ID.A00(this.A05);
        return true;
    }

    @Override // android.widget.LinearLayout, android.view.ViewGroup
    public boolean checkLayoutParams(ViewGroup.LayoutParams layoutParams) {
        return layoutParams instanceof C135856Yn;
    }

    @Override // android.view.View
    public void draw(Canvas canvas) {
        super.draw(canvas);
        Drawable drawable = this.A06;
        if (drawable == null || A02() <= 0) {
            return;
        }
        int iSave = canvas.save();
        canvas.translate(0.0f, -this.A0E);
        drawable.draw(canvas);
        canvas.restoreToCount(iSave);
    }

    @Override // android.view.ViewGroup, android.view.View
    public void drawableStateChanged() {
        super.drawableStateChanged();
        int[] drawableState = getDrawableState();
        Drawable drawable = this.A06;
        if (drawable != null && drawable.isStateful() && drawable.setState(drawableState)) {
            invalidateDrawable(drawable);
        }
    }

    @Override // android.widget.LinearLayout, android.view.ViewGroup
    public /* bridge */ /* synthetic */ LinearLayout.LayoutParams generateDefaultLayoutParams() {
        C135856Yn c135856Yn = new C135856Yn(-1, -2);
        c135856Yn.A00 = 1;
        return c135856Yn;
    }

    @Override // android.widget.LinearLayout, android.view.ViewGroup
    public /* bridge */ /* synthetic */ ViewGroup.LayoutParams generateLayoutParams(AttributeSet attributeSet) {
        return new C135856Yn(getContext(), attributeSet);
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onAttachedToWindow() {
        int iA06 = C0DX.A06(1110133092);
        super.onAttachedToWindow();
        Drawable background = getBackground();
        if (background instanceof C125895wF) {
            AbstractC125985wO.A00(this, (C125895wF) background);
        }
        C0DX.A0C(31956987, iA06);
    }

    /* JADX WARN: Removed duplicated region for block: B:35:0x0025  */
    /* JADX WARN: Removed duplicated region for block: B:43:0x003f  */
    @Override // android.view.ViewGroup, android.view.View
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public int[] onCreateDrawableState(int i) {
        int i2;
        int i3;
        int[] iArr = this.A0F;
        if (iArr == null) {
            iArr = new int[4];
            this.A0F = iArr;
        }
        int[] iArrOnCreateDrawableState = super.onCreateDrawableState(i + iArr.length);
        boolean z = this.A0C;
        int i4 = R.attr._name_removed__res_0x7f040c7e;
        if (!z) {
            i4 = -2130971774;
        }
        iArr[0] = i4;
        if (z) {
            boolean z2 = this.A0D;
            i2 = R.attr._name_removed__res_0x7f040c7f;
            if (!z2) {
                i2 = -2130971775;
            }
        }
        iArr[1] = i2;
        int i5 = R.attr._name_removed__res_0x7f040c7b;
        if (!z) {
            i5 = -2130971771;
        }
        iArr[2] = i5;
        if (z) {
            boolean z3 = this.A0D;
            i3 = R.attr._name_removed__res_0x7f040c7a;
            if (!z3) {
                i3 = -2130971770;
            }
        }
        iArr[3] = i3;
        return View.mergeDrawableStates(iArrOnCreateDrawableState, iArr);
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onDetachedFromWindow() {
        int iA06 = C0DX.A06(875153656);
        super.onDetachedFromWindow();
        WeakReference weakReference = this.A08;
        if (weakReference != null) {
            weakReference.clear();
        }
        this.A08 = null;
        C0DX.A0C(1583163271, iA06);
    }

    @Override // android.widget.LinearLayout, android.view.ViewGroup, android.view.View
    public void onLayout(boolean z, int i, int i2, int i3, int i4) {
        super.onLayout(z, i, i2, i3, i4);
        boolean z2 = true;
        if (getFitsSystemWindows() && getChildCount() > 0) {
            View childAt = getChildAt(0);
            if (childAt.getVisibility() != 8 && !childAt.getFitsSystemWindows()) {
                int iA02 = A02();
                for (int childCount = getChildCount() - 1; childCount >= 0; childCount--) {
                    getChildAt(childCount).offsetTopAndBottom(iA02);
                }
            }
        }
        this.A04 = -1;
        this.A00 = -1;
        this.A01 = -1;
        this.A0A = false;
        int childCount2 = getChildCount();
        int i5 = 0;
        while (true) {
            if (i5 >= childCount2) {
                break;
            }
            if (((C135856Yn) getChildAt(i5).getLayoutParams()).A01 != null) {
                this.A0A = true;
                break;
            }
            i5++;
        }
        Drawable drawable = this.A06;
        if (drawable != null) {
            drawable.setBounds(0, 0, getWidth(), A02());
        }
        if (!this.A0B) {
            int childCount3 = getChildCount();
            int i6 = 0;
            while (true) {
                if (i6 >= childCount3) {
                    z2 = false;
                    break;
                }
                int i7 = ((C135856Yn) getChildAt(i6).getLayoutParams()).A00;
                if ((i7 & 1) == 1 && (i7 & 10) != 0) {
                    break;
                } else {
                    i6++;
                }
            }
        }
        if (this.A0C != z2) {
            this.A0C = z2;
            refreshDrawableState();
        }
    }

    @Override // android.widget.LinearLayout, android.view.View
    public void onMeasure(int i, int i2) {
        super.onMeasure(i, i2);
        int mode = View.MeasureSpec.getMode(i2);
        if (mode != 1073741824 && getFitsSystemWindows() && getChildCount() > 0) {
            View childAt = getChildAt(0);
            if (childAt.getVisibility() != 8 && !childAt.getFitsSystemWindows()) {
                int measuredHeight = getMeasuredHeight();
                if (mode == Integer.MIN_VALUE) {
                    measuredHeight = getMeasuredHeight() + A02();
                    int size = View.MeasureSpec.getSize(i2);
                    if (measuredHeight < 0) {
                        measuredHeight = 0;
                    } else if (measuredHeight > size) {
                        measuredHeight = size;
                    }
                } else if (mode == 0) {
                    measuredHeight += A02();
                }
                setMeasuredDimension(getMeasuredWidth(), measuredHeight);
            }
        }
        this.A04 = -1;
        this.A00 = -1;
        this.A01 = -1;
    }

    @Override // android.view.View
    public void setElevation(float f) {
        super.setElevation(f);
        Drawable background = getBackground();
        if (background instanceof C125895wF) {
            ((C125895wF) background).A08(f);
        }
    }

    @Override // android.widget.LinearLayout
    public void setOrientation(int i) {
        if (i != 1) {
            throw AnonymousClass001.A0L("AppBarLayout is always vertical and does not support horizontal orientation");
        }
        super.setOrientation(i);
    }

    @Override // android.view.View
    public void setVisibility(int i) {
        super.setVisibility(i);
        boolean zA1O = AnonymousClass001.A1O(i);
        Drawable drawable = this.A06;
        if (drawable != null) {
            drawable.setVisible(zA1O, false);
        }
    }

    @Override // android.view.View
    public boolean verifyDrawable(Drawable drawable) {
        return super.verifyDrawable(drawable) || drawable == this.A06;
    }

    /* loaded from: classes8.dex */
    public class BaseBehavior extends HeaderBehavior {
        public float A00;
        public int A01;
        public int A02;
        public int A03;
        public ValueAnimator A04;
        public WeakReference A05;
        public boolean A06;

        /* loaded from: classes4.dex */
        public final class SavedState extends AbsSavedState {
            public static final Parcelable.Creator CREATOR = new Parcelable.ClassLoaderCreator() { // from class: X.6ea
                @Override // android.os.Parcelable.Creator
                public /* bridge */ /* synthetic */ Object createFromParcel(Parcel parcel) {
                    AppBarLayout.BaseBehavior.SavedState savedState = new AppBarLayout.BaseBehavior.SavedState(parcel, null);
                    savedState.A01 = parcel.readInt();
                    savedState.A00 = parcel.readFloat();
                    savedState.A02 = AbstractC93754aD.A1V(parcel);
                    synchronized (AnonymousClass085.A00) {
                    }
                    return savedState;
                }

                @Override // android.os.Parcelable.Creator
                public /* bridge */ /* synthetic */ Object[] newArray(int i) {
                    return new AppBarLayout.BaseBehavior.SavedState[i];
                }

                @Override // android.os.Parcelable.ClassLoaderCreator
                public /* bridge */ /* synthetic */ Object createFromParcel(Parcel parcel, ClassLoader classLoader) {
                    AppBarLayout.BaseBehavior.SavedState savedState = new AppBarLayout.BaseBehavior.SavedState(parcel, classLoader);
                    savedState.A01 = parcel.readInt();
                    savedState.A00 = parcel.readFloat();
                    savedState.A02 = AbstractC93754aD.A1V(parcel);
                    return savedState;
                }
            };
            public float A00;
            public int A01;
            public boolean A02;

            @Override // androidx.customview.view.AbsSavedState, android.os.Parcelable
            public void writeToParcel(Parcel parcel, int i) {
                super.writeToParcel(parcel, i);
                parcel.writeInt(this.A01);
                parcel.writeFloat(this.A00);
                parcel.writeByte(this.A02 ? (byte) 1 : (byte) 0);
            }
        }

        public BaseBehavior(Context context, AttributeSet attributeSet) {
            super(context, attributeSet);
            this.A03 = -1;
        }

        public static View A00(CoordinatorLayout coordinatorLayout) {
            int childCount = coordinatorLayout.getChildCount();
            for (int i = 0; i < childCount; i++) {
                View childAt = coordinatorLayout.getChildAt(i);
                if ((childAt instanceof C0JV) || (childAt instanceof ListView) || (childAt instanceof ScrollView)) {
                    return childAt;
                }
            }
            return null;
        }

        public static void A01(CoordinatorLayout coordinatorLayout, BaseBehavior baseBehavior, AppBarLayout appBarLayout) {
            int iA05 = ViewOffsetBehavior.A05(baseBehavior);
            int childCount = appBarLayout.getChildCount();
            for (int i = 0; i < childCount; i++) {
                View childAt = appBarLayout.getChildAt(i);
                int top = childAt.getTop();
                int bottom = childAt.getBottom();
                C135856Yn c135856Yn = (C135856Yn) childAt.getLayoutParams();
                if ((c135856Yn.A00 & 32) == 32) {
                    top -= ((ViewGroup.MarginLayoutParams) c135856Yn).topMargin;
                    bottom += ((ViewGroup.MarginLayoutParams) c135856Yn).bottomMargin;
                }
                int i2 = -iA05;
                if (top <= i2 && bottom >= i2) {
                    if (i >= 0) {
                        View childAt2 = appBarLayout.getChildAt(i);
                        C135856Yn c135856Yn2 = (C135856Yn) childAt2.getLayoutParams();
                        int i3 = c135856Yn2.A00;
                        if ((i3 & 17) == 17) {
                            int i4 = -childAt2.getTop();
                            int minimumHeight = -childAt2.getBottom();
                            if (i == appBarLayout.getChildCount() - 1) {
                                minimumHeight += appBarLayout.A02();
                            }
                            if ((i3 & 2) == 2) {
                                minimumHeight += childAt2.getMinimumHeight();
                            } else if ((i3 & 5) == 5) {
                                int minimumHeight2 = childAt2.getMinimumHeight() + minimumHeight;
                                if (iA05 < minimumHeight2) {
                                    i4 = minimumHeight2;
                                } else {
                                    minimumHeight = minimumHeight2;
                                }
                            }
                            if ((i3 & 32) == 32) {
                                i4 += ((ViewGroup.MarginLayoutParams) c135856Yn2).topMargin;
                                minimumHeight -= ((ViewGroup.MarginLayoutParams) c135856Yn2).bottomMargin;
                            }
                            if (iA05 < (minimumHeight + i4) / 2) {
                                i4 = minimumHeight;
                            }
                            int i5 = -appBarLayout.A03();
                            if (i4 >= i5) {
                                i5 = i4;
                                if (i4 > 0) {
                                    i5 = 0;
                                }
                            }
                            baseBehavior.A03(coordinatorLayout, appBarLayout, i5);
                            return;
                        }
                        return;
                    }
                    return;
                }
            }
        }

        public static void A02(CoordinatorLayout coordinatorLayout, BaseBehavior baseBehavior, AppBarLayout appBarLayout) {
            InterfaceC11810Vv c42295K2a;
            C0QJ c0qj = C0QJ.A0Z;
            C0AH.A09(coordinatorLayout, ((AccessibilityNodeInfo.AccessibilityAction) c0qj.A03).getId());
            C0QJ c0qj2 = C0QJ.A0X;
            C0AH.A09(coordinatorLayout, ((AccessibilityNodeInfo.AccessibilityAction) c0qj2.A03).getId());
            View viewA00 = A00(coordinatorLayout);
            if (viewA00 == null || appBarLayout.A03() == 0 || !(((C43461va) viewA00.getLayoutParams()).A0A instanceof ScrollingViewBehavior)) {
                return;
            }
            if (ViewOffsetBehavior.A05(baseBehavior) != (-appBarLayout.A03()) && viewA00.canScrollVertically(1)) {
                C0AH.A0E(coordinatorLayout, c0qj, new C42295K2a(baseBehavior, appBarLayout, false), null);
            }
            if (ViewOffsetBehavior.A05(baseBehavior) != 0) {
                if (AbstractC22354AkF.A1Z(viewA00)) {
                    int i = -appBarLayout.A00();
                    if (i == 0) {
                        return;
                    } else {
                        c42295K2a = new C42296K2b(viewA00, coordinatorLayout, baseBehavior, appBarLayout, i);
                    }
                } else {
                    c42295K2a = new C42295K2a(baseBehavior, appBarLayout, true);
                }
                C0AH.A0E(coordinatorLayout, c0qj2, c42295K2a, null);
            }
        }

        private void A03(CoordinatorLayout coordinatorLayout, AppBarLayout appBarLayout, int i) {
            int iA0D = AbstractC36435HSq.A0D(ViewOffsetBehavior.A05(this), i);
            float fAbs = Math.abs(0.0f);
            int iA0A = fAbs > 0.0f ? AbstractC36435HSq.A0A(iA0D / fAbs, 1000.0f) * 3 : (int) ((AbstractC36436HSr.A04(appBarLayout, iA0D) + 1.0f) * 150.0f);
            int iA05 = ViewOffsetBehavior.A05(this);
            ValueAnimator valueAnimator = this.A04;
            if (iA05 == i) {
                if (valueAnimator == null || !valueAnimator.isRunning()) {
                    return;
                }
                this.A04.cancel();
                return;
            }
            if (valueAnimator == null) {
                ValueAnimator valueAnimator2 = new ValueAnimator();
                this.A04 = valueAnimator2;
                valueAnimator2.setInterpolator(JK0.A00);
                this.A04.addUpdateListener(new C42067Jus(3, this, appBarLayout, coordinatorLayout));
            } else {
                valueAnimator.cancel();
            }
            this.A04.setDuration(Math.min(iA0A, 600));
            this.A04.setIntValues(iA05, i);
            C0ID.A00(this.A04);
        }

        public static void A04(CoordinatorLayout coordinatorLayout, AppBarLayout appBarLayout, int i, int i2, boolean z) {
            int iAbs = Math.abs(i);
            int childCount = appBarLayout.getChildCount();
            for (int i3 = 0; i3 < childCount; i3++) {
                View childAt = appBarLayout.getChildAt(i3);
                if (iAbs >= childAt.getTop() && iAbs <= childAt.getBottom()) {
                    int i4 = ((C135856Yn) childAt.getLayoutParams()).A00;
                    boolean zA05 = false;
                    if ((i4 & 1) != 0) {
                        int minimumHeight = childAt.getMinimumHeight();
                        if (((i2 > 0 && (i4 & 12) != 0) || (i4 & 2) != 0) && (-i) >= (childAt.getBottom() - minimumHeight) - appBarLayout.A02()) {
                            zA05 = true;
                        }
                    }
                    if (appBarLayout.A0B) {
                        zA05 = appBarLayout.A05(A00(coordinatorLayout));
                    }
                    boolean zA06 = appBarLayout.A0D != zA05 ? appBarLayout.A06(zA05) : false;
                    if (!z) {
                        if (zA06) {
                            ArrayList arrayList = (ArrayList) coordinatorLayout.A0C.A00.get(appBarLayout);
                            List listEmptyList = arrayList == null ? Collections.emptyList() : AnonymousClass001.A0v(arrayList);
                            int size = listEmptyList.size();
                            for (int i5 = 0; i5 < size; i5++) {
                                CoordinatorLayout.Behavior behavior = ((C43461va) ((View) listEmptyList.get(i5)).getLayoutParams()).A0A;
                                if (behavior instanceof ScrollingViewBehavior) {
                                    if (((HeaderScrollingViewBehavior) behavior).overlayTop == 0) {
                                        return;
                                    }
                                }
                            }
                            return;
                        }
                        return;
                    }
                    appBarLayout.jumpDrawablesToCurrentState();
                    return;
                }
            }
        }

        public void A07(View view, CoordinatorLayout coordinatorLayout, AppBarLayout appBarLayout, int[] iArr, int i) throws Resources.NotFoundException {
            if (i != 0) {
                int i2 = -appBarLayout.A03();
                int iA00 = i < 0 ? appBarLayout.A00() + i2 : 0;
                if (i2 != iA00) {
                    iArr[1] = A05(appBarLayout, coordinatorLayout, ViewOffsetBehavior.A05(this) - i, i2, iA00);
                }
            }
            if (appBarLayout.A0B) {
                appBarLayout.A06(appBarLayout.A05(view));
            }
        }

        /* JADX WARN: Removed duplicated region for block: B:46:0x003b  */
        /* JADX WARN: Removed duplicated region for block: B:49:0x0052  */
        @Override // com.google.android.material.appbar.ViewOffsetBehavior, androidx.coordinatorlayout.widget.CoordinatorLayout.Behavior
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        public /* bridge */ /* synthetic */ boolean onLayoutChild(CoordinatorLayout coordinatorLayout, View view, int i) {
            int minimumHeight;
            int topAndBottomOffset;
            int i2;
            AppBarLayout appBarLayout = (AppBarLayout) view;
            boolean zOnLayoutChild = super.onLayoutChild(coordinatorLayout, appBarLayout, i);
            int i3 = appBarLayout.A03;
            int i4 = this.A03;
            if (i4 < 0 || (i3 & 8) != 0) {
                if (i3 != 0) {
                    boolean z = (i3 & 4) != 0;
                    if ((i3 & 2) != 0) {
                        minimumHeight = -appBarLayout.A03();
                        if (z) {
                            A03(coordinatorLayout, appBarLayout, minimumHeight);
                        }
                    } else if ((i3 & 1) != 0) {
                        if (z) {
                            A03(coordinatorLayout, appBarLayout, 0);
                        } else {
                            A06(coordinatorLayout, appBarLayout, 0);
                        }
                    }
                }
                appBarLayout.A03 = 0;
                this.A03 = -1;
                topAndBottomOffset = getTopAndBottomOffset();
                i2 = -appBarLayout.A03();
                if (topAndBottomOffset >= i2) {
                    topAndBottomOffset = i2;
                } else if (topAndBottomOffset > 0) {
                    topAndBottomOffset = 0;
                }
                setTopAndBottomOffset(topAndBottomOffset);
                A04(coordinatorLayout, appBarLayout, getTopAndBottomOffset(), 0, true);
                appBarLayout.A04(getTopAndBottomOffset());
                A02(coordinatorLayout, this, appBarLayout);
                return zOnLayoutChild;
            }
            View childAt = appBarLayout.getChildAt(i4);
            minimumHeight = (-childAt.getBottom()) + (this.A06 ? childAt.getMinimumHeight() + appBarLayout.A02() : AbstractC36435HSq.A0A(AbstractC36435HSq.A05(childAt), this.A00));
            A06(coordinatorLayout, appBarLayout, minimumHeight);
            appBarLayout.A03 = 0;
            this.A03 = -1;
            topAndBottomOffset = getTopAndBottomOffset();
            i2 = -appBarLayout.A03();
            if (topAndBottomOffset >= i2) {
            }
            setTopAndBottomOffset(topAndBottomOffset);
            A04(coordinatorLayout, appBarLayout, getTopAndBottomOffset(), 0, true);
            appBarLayout.A04(getTopAndBottomOffset());
            A02(coordinatorLayout, this, appBarLayout);
            return zOnLayoutChild;
        }

        @Override // androidx.coordinatorlayout.widget.CoordinatorLayout.Behavior
        public /* bridge */ /* synthetic */ boolean onMeasureChild(CoordinatorLayout coordinatorLayout, View view, int i, int i2, int i3, int i4) {
            if (view.getLayoutParams().height != -2) {
                return false;
            }
            coordinatorLayout.A0C(view, i, i2, View.MeasureSpec.makeMeasureSpec(0, 0), i4);
            return true;
        }

        @Override // androidx.coordinatorlayout.widget.CoordinatorLayout.Behavior
        public /* bridge */ /* synthetic */ void onNestedPreScroll(CoordinatorLayout coordinatorLayout, View view, View view2, int i, int i2, int[] iArr, int i3) throws Resources.NotFoundException {
            A07(view2, coordinatorLayout, (AppBarLayout) view, iArr, i2);
        }

        @Override // androidx.coordinatorlayout.widget.CoordinatorLayout.Behavior
        public /* bridge */ /* synthetic */ void onNestedScroll(CoordinatorLayout coordinatorLayout, View view, View view2, int i, int i2, int i3, int i4, int i5, int[] iArr) {
            AppBarLayout appBarLayout = (AppBarLayout) view;
            if (i4 < 0) {
                iArr[1] = A05(appBarLayout, coordinatorLayout, ViewOffsetBehavior.A05(this) - i4, -appBarLayout.A01(), 0);
            } else if (i4 == 0) {
                A02(coordinatorLayout, this, appBarLayout);
            }
        }

        @Override // androidx.coordinatorlayout.widget.CoordinatorLayout.Behavior
        public /* bridge */ /* synthetic */ void onRestoreInstanceState(CoordinatorLayout coordinatorLayout, View view, Parcelable parcelable) {
            if (!(parcelable instanceof SavedState)) {
                this.A03 = -1;
                return;
            }
            SavedState savedState = (SavedState) parcelable;
            this.A03 = savedState.A01;
            this.A00 = savedState.A00;
            this.A06 = savedState.A02;
        }

        @Override // androidx.coordinatorlayout.widget.CoordinatorLayout.Behavior
        public /* bridge */ /* synthetic */ Parcelable onSaveInstanceState(CoordinatorLayout coordinatorLayout, View view) {
            AppBarLayout appBarLayout = (AppBarLayout) view;
            android.view.AbsSavedState absSavedState = android.view.AbsSavedState.EMPTY_STATE;
            int topAndBottomOffset = getTopAndBottomOffset();
            int childCount = appBarLayout.getChildCount();
            for (int i = 0; i < childCount; i++) {
                View childAt = appBarLayout.getChildAt(i);
                int bottom = childAt.getBottom() + topAndBottomOffset;
                if (childAt.getTop() + topAndBottomOffset <= 0 && bottom >= 0) {
                    SavedState savedState = new SavedState(absSavedState);
                    savedState.A01 = i;
                    savedState.A02 = bottom == childAt.getMinimumHeight() + appBarLayout.A02();
                    savedState.A00 = AbstractC36436HSr.A04(childAt, bottom);
                    return savedState;
                }
            }
            return absSavedState;
        }

        @Override // androidx.coordinatorlayout.widget.CoordinatorLayout.Behavior
        public /* bridge */ /* synthetic */ boolean onStartNestedScroll(CoordinatorLayout coordinatorLayout, View view, View view2, View view3, int i, int i2) {
            boolean z;
            AppBarLayout appBarLayout = (AppBarLayout) view;
            if ((i & 2) == 0 || (!appBarLayout.A0B && (appBarLayout.A03() == 0 || coordinatorLayout.getHeight() - view2.getHeight() > appBarLayout.getHeight()))) {
                z = false;
            } else {
                z = true;
                ValueAnimator valueAnimator = this.A04;
                if (valueAnimator != null) {
                    valueAnimator.cancel();
                }
            }
            this.A05 = null;
            this.A01 = i2;
            return z;
        }

        @Override // androidx.coordinatorlayout.widget.CoordinatorLayout.Behavior
        public /* bridge */ /* synthetic */ void onStopNestedScroll(CoordinatorLayout coordinatorLayout, View view, View view2, int i) throws Resources.NotFoundException {
            AppBarLayout appBarLayout = (AppBarLayout) view;
            if (this.A01 == 0 || i == 1) {
                A01(coordinatorLayout, this, appBarLayout);
                if (appBarLayout.A0B) {
                    appBarLayout.A06(appBarLayout.A05(view2));
                }
            }
            this.A05 = AbstractC93734aB.A1C(view2);
        }

        public BaseBehavior() {
            this.A03 = -1;
        }
    }

    public class Behavior extends BaseBehavior {
        public Behavior(Context context, AttributeSet attributeSet) {
            super(context, attributeSet);
        }

        public Behavior() {
        }
    }

    /* loaded from: classes8.dex */
    public class ScrollingViewBehavior extends HeaderScrollingViewBehavior {
        public ScrollingViewBehavior(Context context, AttributeSet attributeSet) {
            super(context, attributeSet);
            TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, C5Z3.A0J);
            this.overlayTop = typedArrayObtainStyledAttributes.getDimensionPixelSize(0, 0);
            typedArrayObtainStyledAttributes.recycle();
        }

        public static int getAppBarLayoutOffset(AppBarLayout appBarLayout) {
            CoordinatorLayout.Behavior behavior = ((C43461va) appBarLayout.getLayoutParams()).A0A;
            if (behavior instanceof BaseBehavior) {
                return ViewOffsetBehavior.A05((BaseBehavior) behavior);
            }
            return 0;
        }

        private void offsetChildAsNeeded(View view, View view2) {
            CoordinatorLayout.Behavior behavior = ((C43461va) view2.getLayoutParams()).A0A;
            if (behavior instanceof BaseBehavior) {
                view.offsetTopAndBottom(((AbstractC36435HSq.A0N(view, view2.getBottom()) + ((BaseBehavior) behavior).A02) + this.verticalLayoutGap) - getOverlapPixelsForOffset(view2));
            }
        }

        private void updateLiftedStateIfNeeded(View view, View view2) throws Resources.NotFoundException {
            if (view2 instanceof AppBarLayout) {
                AppBarLayout appBarLayout = (AppBarLayout) view2;
                if (appBarLayout.A0B) {
                    appBarLayout.A06(appBarLayout.A05(view));
                }
            }
        }

        @Override // com.google.android.material.appbar.HeaderScrollingViewBehavior
        public AppBarLayout findFirstDependency(List list) {
            int size = list.size();
            for (int i = 0; i < size; i++) {
                View view = (View) list.get(i);
                if (view instanceof AppBarLayout) {
                    return (AppBarLayout) view;
                }
            }
            return null;
        }

        @Override // com.google.android.material.appbar.ViewOffsetBehavior
        public /* bridge */ /* synthetic */ int getLeftAndRightOffset() {
            return super.getLeftAndRightOffset();
        }

        @Override // com.google.android.material.appbar.HeaderScrollingViewBehavior
        public float getOverlapRatioForOffset(View view) {
            int i;
            if (view instanceof AppBarLayout) {
                AppBarLayout appBarLayout = (AppBarLayout) view;
                int iA03 = appBarLayout.A03();
                int iA00 = appBarLayout.A00();
                int appBarLayoutOffset = getAppBarLayoutOffset(appBarLayout);
                if ((iA00 == 0 || iA03 + appBarLayoutOffset > iA00) && (i = iA03 - iA00) != 0) {
                    return (appBarLayoutOffset / i) + 1.0f;
                }
            }
            return 0.0f;
        }

        @Override // com.google.android.material.appbar.HeaderScrollingViewBehavior
        public int getScrollRange(View view) {
            return view instanceof AppBarLayout ? ((AppBarLayout) view).A03() : view.getMeasuredHeight();
        }

        @Override // com.google.android.material.appbar.ViewOffsetBehavior
        public /* bridge */ /* synthetic */ int getTopAndBottomOffset() {
            return super.getTopAndBottomOffset();
        }

        @Override // com.google.android.material.appbar.ViewOffsetBehavior
        public /* bridge */ /* synthetic */ boolean isHorizontalOffsetEnabled() {
            return super.isHorizontalOffsetEnabled();
        }

        @Override // com.google.android.material.appbar.ViewOffsetBehavior
        public /* bridge */ /* synthetic */ boolean isVerticalOffsetEnabled() {
            return super.isVerticalOffsetEnabled();
        }

        @Override // androidx.coordinatorlayout.widget.CoordinatorLayout.Behavior
        public boolean layoutDependsOn(CoordinatorLayout coordinatorLayout, View view, View view2) {
            return view2 instanceof AppBarLayout;
        }

        @Override // androidx.coordinatorlayout.widget.CoordinatorLayout.Behavior
        public boolean onDependentViewChanged(CoordinatorLayout coordinatorLayout, View view, View view2) throws Resources.NotFoundException {
            offsetChildAsNeeded(view, view2);
            updateLiftedStateIfNeeded(view, view2);
            return false;
        }

        @Override // androidx.coordinatorlayout.widget.CoordinatorLayout.Behavior
        public void onDependentViewRemoved(CoordinatorLayout coordinatorLayout, View view, View view2) {
            if (view2 instanceof AppBarLayout) {
                C0AH.A09(coordinatorLayout, ((AccessibilityNodeInfo.AccessibilityAction) C0QJ.A0Z.A03).getId());
                C0AH.A09(coordinatorLayout, ((AccessibilityNodeInfo.AccessibilityAction) C0QJ.A0X.A03).getId());
            }
        }

        @Override // com.google.android.material.appbar.ViewOffsetBehavior, androidx.coordinatorlayout.widget.CoordinatorLayout.Behavior
        public /* bridge */ /* synthetic */ boolean onLayoutChild(CoordinatorLayout coordinatorLayout, View view, int i) {
            return super.onLayoutChild(coordinatorLayout, view, i);
        }

        @Override // com.google.android.material.appbar.HeaderScrollingViewBehavior, androidx.coordinatorlayout.widget.CoordinatorLayout.Behavior
        public /* bridge */ /* synthetic */ boolean onMeasureChild(CoordinatorLayout coordinatorLayout, View view, int i, int i2, int i3, int i4) {
            return super.onMeasureChild(coordinatorLayout, view, i, i2, i3, i4);
        }

        @Override // androidx.coordinatorlayout.widget.CoordinatorLayout.Behavior
        public boolean onRequestChildRectangleOnScreen(CoordinatorLayout coordinatorLayout, View view, Rect rect, boolean z) {
            AppBarLayout appBarLayoutFindFirstDependency = findFirstDependency(coordinatorLayout.A09(view));
            if (appBarLayoutFindFirstDependency != null) {
                rect.offset(view.getLeft(), view.getTop());
                Rect rect2 = this.tempRect1;
                rect2.set(0, 0, coordinatorLayout.getWidth(), coordinatorLayout.getHeight());
                if (!rect2.contains(rect)) {
                    appBarLayoutFindFirstDependency.A03 = AbstractC36437HSs.A03(!z ? 1 : 0) | 2 | 8;
                    appBarLayoutFindFirstDependency.requestLayout();
                    return true;
                }
            }
            return false;
        }

        @Override // com.google.android.material.appbar.ViewOffsetBehavior
        public /* bridge */ /* synthetic */ void setHorizontalOffsetEnabled(boolean z) {
            super.setHorizontalOffsetEnabled(z);
        }

        @Override // com.google.android.material.appbar.ViewOffsetBehavior
        public /* bridge */ /* synthetic */ boolean setLeftAndRightOffset(int i) {
            return super.setLeftAndRightOffset(i);
        }

        @Override // com.google.android.material.appbar.ViewOffsetBehavior
        public /* bridge */ /* synthetic */ boolean setTopAndBottomOffset(int i) {
            return super.setTopAndBottomOffset(i);
        }

        @Override // com.google.android.material.appbar.ViewOffsetBehavior
        public /* bridge */ /* synthetic */ void setVerticalOffsetEnabled(boolean z) {
            super.setVerticalOffsetEnabled(z);
        }

        public ScrollingViewBehavior() {
        }
    }

    @Override // android.widget.LinearLayout, android.view.ViewGroup
    public /* bridge */ /* synthetic */ ViewGroup.LayoutParams generateDefaultLayoutParams() {
        C135856Yn c135856Yn = new C135856Yn(-1, -2);
        c135856Yn.A00 = 1;
        return c135856Yn;
    }

    @Override // android.widget.LinearLayout, android.view.ViewGroup
    public /* bridge */ /* synthetic */ ViewGroup.LayoutParams generateLayoutParams(ViewGroup.LayoutParams layoutParams) {
        C135856Yn c135856Yn;
        if (layoutParams instanceof LinearLayout.LayoutParams) {
            c135856Yn = new C135856Yn((LinearLayout.LayoutParams) layoutParams);
        } else if (layoutParams instanceof ViewGroup.MarginLayoutParams) {
            c135856Yn = new C135856Yn((ViewGroup.MarginLayoutParams) layoutParams);
        } else {
            c135856Yn = new C135856Yn(layoutParams);
        }
        c135856Yn.A00 = 1;
        return c135856Yn;
    }

    /* JADX WARN: Removed duplicated region for block: B:91:0x015a  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public AppBarLayout(Context context, AttributeSet attributeSet, int i) {
        super(C5Z1.A00(context, attributeSet, i, C01942._name_removed__res_0x7f1f05c5), attributeSet, i);
        this.A04 = -1;
        this.A00 = -1;
        this.A01 = -1;
        this.A03 = 0;
        Context context2 = getContext();
        setOrientation(1);
        setOutlineProvider(ViewOutlineProvider.BOUNDS);
        TypedArray typedArrayA00 = C5Z4.A00(context2, attributeSet, AbstractC135826Yk.A00, new int[0], i, C01942._name_removed__res_0x7f1f05c5);
        try {
            if (typedArrayA00.hasValue(0)) {
                setStateListAnimator(AnimatorInflater.loadStateListAnimator(context2, typedArrayA00.getResourceId(0, 0)));
            }
            typedArrayA00.recycle();
            TypedArray typedArrayA002 = C5Z4.A00(context2, attributeSet, C5Z3.A00, new int[0], i, C01942._name_removed__res_0x7f1f05c5);
            setBackground(typedArrayA002.getDrawable(0));
            if (getBackground() instanceof ColorDrawable) {
                ColorDrawable colorDrawable = (ColorDrawable) getBackground();
                C125895wF c125895wF = new C125895wF();
                c125895wF.A0A(ColorStateList.valueOf(colorDrawable.getColor()));
                c125895wF.A09(context2);
                setBackground(c125895wF);
            }
            if (typedArrayA002.hasValue(4)) {
                this.A03 = typedArrayA002.getBoolean(4, false) ? 1 : 2;
                requestLayout();
            }
            if (typedArrayA002.hasValue(3)) {
                float dimensionPixelSize = typedArrayA002.getDimensionPixelSize(3, 0);
                StateListAnimator stateListAnimator = new StateListAnimator();
                stateListAnimator.addState(new int[]{android.R.attr.enabled, R.attr._name_removed__res_0x7f040c7e, -2130971775}, ObjectAnimator.ofFloat(this, "elevation", 0.0f).setDuration(150L));
                stateListAnimator.addState(new int[]{android.R.attr.enabled}, ObjectAnimator.ofFloat(this, "elevation", dimensionPixelSize).setDuration(150L));
                stateListAnimator.addState(new int[0], ObjectAnimator.ofFloat(this, "elevation", 0.0f).setDuration(0L));
                setStateListAnimator(stateListAnimator);
            }
            if (typedArrayA002.hasValue(2)) {
                setKeyboardNavigationCluster(typedArrayA002.getBoolean(2, false));
            }
            if (typedArrayA002.hasValue(1)) {
                setTouchscreenBlocksFocus(typedArrayA002.getBoolean(1, false));
            }
            this.A0B = typedArrayA002.getBoolean(5, false);
            this.A02 = typedArrayA002.getResourceId(6, -1);
            Drawable drawable = typedArrayA002.getDrawable(7);
            Drawable drawable2 = this.A06;
            if (drawable2 != drawable) {
                if (drawable2 != null) {
                    drawable2.setCallback(null);
                }
                Drawable drawableMutate = drawable != null ? drawable.mutate() : null;
                this.A06 = drawableMutate;
                if (drawableMutate != null) {
                    if (drawableMutate.isStateful()) {
                        this.A06.setState(getDrawableState());
                    }
                    this.A06.setLayoutDirection(getLayoutDirection());
                    this.A06.setVisible(AnonymousClass001.A1O(getVisibility()), false);
                    this.A06.setCallback(this);
                }
                if (this.A06 != null) {
                    boolean z = A02() > 0;
                    setWillNotDraw(!z);
                    postInvalidateOnAnimation();
                }
            }
            typedArrayA002.recycle();
            C0B9.A00(this, new InterfaceC11400Ue() { // from class: X.6Ym
                public C135846Ym() {
                }

                /* JADX WARN: Removed duplicated region for block: B:39:0x001f  */
                @Override // p000X.InterfaceC11400Ue
                /*
                    Code decompiled incorrectly, please refer to instructions dump.
                */
                public C0A1 BpV(View view, C0A1 c0a1) {
                    AppBarLayout appBarLayout = this.A00;
                    C0A1 c0a12 = appBarLayout.getFitsSystemWindows() ? c0a1 : null;
                    if (!C0FU.A00(appBarLayout.A07, c0a12)) {
                        appBarLayout.A07 = c0a12;
                        if (appBarLayout.A06 != null) {
                            boolean z2 = appBarLayout.A02() > 0;
                            appBarLayout.setWillNotDraw(!z2);
                            appBarLayout.requestLayout();
                        }
                    }
                    return c0a1;
                }
            });
        } catch (Throwable th) {
            typedArrayA00.recycle();
            throw th;
        }
    }

    public AppBarLayout(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, R.attr._name_removed__res_0x7f04007a);
    }

    @Override // android.widget.LinearLayout, android.view.ViewGroup
    public /* bridge */ /* synthetic */ LinearLayout.LayoutParams generateLayoutParams(AttributeSet attributeSet) {
        return new C135856Yn(getContext(), attributeSet);
    }

    @Override // android.widget.LinearLayout, android.view.ViewGroup
    public /* bridge */ /* synthetic */ LinearLayout.LayoutParams generateLayoutParams(ViewGroup.LayoutParams layoutParams) {
        C135856Yn c135856Yn;
        if (layoutParams instanceof LinearLayout.LayoutParams) {
            c135856Yn = new C135856Yn((LinearLayout.LayoutParams) layoutParams);
        } else if (layoutParams instanceof ViewGroup.MarginLayoutParams) {
            c135856Yn = new C135856Yn((ViewGroup.MarginLayoutParams) layoutParams);
        } else {
            c135856Yn = new C135856Yn(layoutParams);
        }
        c135856Yn.A00 = 1;
        return c135856Yn;
    }
}
