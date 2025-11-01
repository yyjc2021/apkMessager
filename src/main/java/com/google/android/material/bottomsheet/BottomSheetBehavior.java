package com.google.android.material.bottomsheet;

import android.animation.ValueAnimator;
import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.Resources;
import android.content.res.TypedArray;
import android.os.Build;
import android.os.Parcel;
import android.os.Parcelable;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.util.TypedValue;
import android.view.MotionEvent;
import android.view.VelocityTracker;
import android.view.View;
import android.view.ViewConfiguration;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.view.accessibility.AccessibilityNodeInfo;
import androidx.coordinatorlayout.widget.CoordinatorLayout;
import androidx.customview.view.AbsSavedState;
import com.facebook.common.dextricks.Constants;
import com.facebook.orca.R;
import com.facebook.orca.R$style.C01942;
import com.facebook.traffic.monitor.impl.SimpleTrafficTransportMonitor;
import java.lang.ref.WeakReference;
import java.util.AbstractList;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Map;
import p000X.AbstractC10760Rg;
import p000X.AbstractC165607oQ;
import p000X.AbstractC22351AkC;
import p000X.AbstractC22354AkF;
import p000X.AbstractC36435HSq;
import p000X.AbstractC36436HSr;
import p000X.AbstractC40277J7w;
import p000X.AbstractC41822JoF;
import p000X.AbstractC93734aB;
import p000X.AbstractC93754aD;
import p000X.AnonymousClass001;
import p000X.C0AH;
import p000X.C0B9;
import p000X.C0ID;
import p000X.C0QJ;
import p000X.C125895wF;
import p000X.C125905wG;
import p000X.C18P;
import p000X.C36458HTw;
import p000X.C36866Heb;
import p000X.C36867Hec;
import p000X.C37421HqM;
import p000X.C40194J4i;
import p000X.C42122Jvp;
import p000X.C43461va;
import p000X.C5Z3;
import p000X.C5Z5;
import p000X.ECI;
import p000X.HW0;
import p000X.JBA;
import p000X.K2T;
import p000X.KXB;
import p000X.RunnableC36917HfR;
import p000X.RunnableC36977HgR;
import p000X.ViewOnAttachStateChangeListenerC42190Jz9;
import redex.C$StoreFenceHelper;

/* loaded from: classes8.dex */
public class BottomSheetBehavior extends CoordinatorLayout.Behavior {
    public float A00;
    public float A01;
    public float A02;
    public int A03;
    public int A04;
    public int A05;
    public int A06;
    public int A07;
    public int A08;
    public int A09;
    public int A0A;
    public int A0B;
    public int A0C;
    public int A0D;
    public int A0E;
    public int A0F;
    public int A0G;
    public ValueAnimator A0H;
    public VelocityTracker A0I;
    public HW0 A0J;
    public C125895wF A0K;
    public WeakReference A0L;
    public WeakReference A0M;
    public Map A0N;
    public boolean A0O;
    public boolean A0P;
    public boolean A0Q;
    public boolean A0R;
    public boolean A0S;
    public boolean A0T;
    public boolean A0U;
    public boolean A0V;
    public boolean A0W;
    public boolean A0X;
    public int A0Y;
    public int A0Z;
    public int A0a;
    public int A0b;
    public int A0c;
    public int A0d;
    public RunnableC36977HgR A0e;
    public C5Z5 A0f;
    public boolean A0g;
    public boolean A0h;
    public boolean A0i;
    public boolean A0j;
    public boolean A0k;
    public final ArrayList A0l;
    public final JBA A0m;

    public final class SavedState extends AbsSavedState {
        public static final Parcelable.Creator CREATOR = new C42122Jvp(4);
        public int A00;
        public int A01;
        public boolean A02;
        public boolean A03;
        public boolean A04;

        public SavedState(Parcel parcel, ClassLoader classLoader) {
            super(parcel, classLoader);
            this.A01 = parcel.readInt();
            this.A00 = parcel.readInt();
            this.A02 = AnonymousClass001.A1P(parcel.readInt(), 1);
            this.A03 = C18P.A1T(parcel);
            this.A04 = ECI.A1Z(parcel);
            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        }

        @Override // androidx.customview.view.AbsSavedState, android.os.Parcelable
        public void writeToParcel(Parcel parcel, int i) {
            super.writeToParcel(parcel, i);
            parcel.writeInt(this.A01);
            parcel.writeInt(this.A00);
            parcel.writeInt(this.A02 ? 1 : 0);
            parcel.writeInt(this.A03 ? 1 : 0);
            parcel.writeInt(this.A04 ? 1 : 0);
        }
    }

    public BottomSheetBehavior(Context context, AttributeSet attributeSet) {
        this.A0F = 0;
        this.A0P = true;
        this.A0B = -1;
        this.A0e = null;
        this.A01 = 0.5f;
        this.A00 = -1.0f;
        this.A0O = true;
        this.A0G = 4;
        this.A0l = AnonymousClass001.A0t();
        this.A0Z = -1;
        this.A0m = new C37421HqM(this);
        this.A0c = AbstractC36436HSr.A08(context.getResources());
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, C5Z3.A02);
        this.A0k = typedArrayObtainStyledAttributes.hasValue(16);
        boolean zHasValue = typedArrayObtainStyledAttributes.hasValue(2);
        if (zHasValue) {
            A05(context, AbstractC41822JoF.A00(context, typedArrayObtainStyledAttributes, 2), attributeSet, zHasValue);
        } else {
            A05(context, null, attributeSet, false);
        }
        ValueAnimator valueAnimatorOfFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
        this.A0H = valueAnimatorOfFloat;
        valueAnimatorOfFloat.setDuration(500L);
        C36458HTw.A03(this.A0H, this, 54);
        this.A00 = typedArrayObtainStyledAttributes.getDimension(1, -1.0f);
        if (typedArrayObtainStyledAttributes.hasValue(0)) {
            this.A0B = typedArrayObtainStyledAttributes.getDimensionPixelSize(0, -1);
        }
        TypedValue typedValuePeekValue = typedArrayObtainStyledAttributes.peekValue(8);
        if (typedValuePeekValue == null || typedValuePeekValue.data != -1) {
            A0D(typedArrayObtainStyledAttributes.getDimensionPixelSize(8, -1), false);
        } else {
            A0D(-1, false);
        }
        A0I(typedArrayObtainStyledAttributes.getBoolean(7, false));
        this.A0Q = typedArrayObtainStyledAttributes.getBoolean(11, false);
        A0H(typedArrayObtainStyledAttributes.getBoolean(5, true));
        this.A0W = typedArrayObtainStyledAttributes.getBoolean(10, false);
        this.A0O = typedArrayObtainStyledAttributes.getBoolean(3, true);
        this.A0F = typedArrayObtainStyledAttributes.getInt(9, 0);
        A09(typedArrayObtainStyledAttributes.getFloat(6, 0.5f));
        TypedValue typedValuePeekValue2 = typedArrayObtainStyledAttributes.peekValue(4);
        int dimensionPixelOffset = (typedValuePeekValue2 == null || typedValuePeekValue2.type != 16) ? typedArrayObtainStyledAttributes.getDimensionPixelOffset(4, 0) : typedValuePeekValue2.data;
        if (dimensionPixelOffset < 0) {
            throw AnonymousClass001.A0L(AbstractC22351AkC.A00(670));
        }
        this.A05 = dimensionPixelOffset;
        this.A0S = typedArrayObtainStyledAttributes.getBoolean(12, false);
        this.A0T = typedArrayObtainStyledAttributes.getBoolean(13, false);
        this.A0U = typedArrayObtainStyledAttributes.getBoolean(14, false);
        this.A0j = typedArrayObtainStyledAttributes.getBoolean(15, true);
        typedArrayObtainStyledAttributes.recycle();
        this.A02 = ViewConfiguration.get(context).getScaledMaximumFlingVelocity();
    }

    private int A00() {
        int iMin;
        int i;
        if (this.A0V) {
            iMin = Math.min(AbstractC36435HSq.A0F(this.A0C, (this.A0D * 9) / 16, this.A0d), this.A0Y);
        } else {
            if (!this.A0Q && !this.A0S && (i = this.A07) > 0) {
                return AbstractC36435HSq.A0E(i, this.A0c, this.A0E);
            }
            iMin = this.A0E;
        }
        return iMin + this.A09;
    }

    private View A01(View view) {
        if (view.isNestedScrollingEnabled()) {
            return view;
        }
        if (view instanceof ViewGroup) {
            ViewGroup viewGroup = (ViewGroup) view;
            int childCount = viewGroup.getChildCount();
            for (int i = 0; i < childCount; i++) {
                View viewA01 = A01(viewGroup.getChildAt(i));
                if (viewA01 != null) {
                    return viewA01;
                }
            }
        }
        return null;
    }

    public static BottomSheetBehavior A02(View view) {
        ViewGroup.LayoutParams layoutParams = view.getLayoutParams();
        if (!(layoutParams instanceof C43461va)) {
            throw AnonymousClass001.A0L("The view is not a child of CoordinatorLayout");
        }
        CoordinatorLayout.Behavior behavior = ((C43461va) layoutParams).A0A;
        if (behavior instanceof BottomSheetBehavior) {
            return (BottomSheetBehavior) behavior;
        }
        throw AnonymousClass001.A0L("The view is not associated with BottomSheetBehavior");
    }

    private void A03() throws Resources.NotFoundException {
        View viewA0h;
        int i;
        C0QJ c0qj;
        int id;
        WeakReference weakReference = this.A0M;
        if (weakReference == null || (viewA0h = AbstractC36435HSq.A0h(weakReference)) == null) {
            return;
        }
        C0AH.A09(viewA0h, Constants.LOAD_RESULT_WITH_VDEX_ODEX);
        C0AH.A09(viewA0h, Constants.LOAD_RESULT_DEX2OAT_TRY_PERIODIC_PGO_COMP_ATTEMPTED);
        C0AH.A09(viewA0h, Constants.LOAD_RESULT_NEED_REOPTIMIZATION);
        int i2 = this.A0Z;
        if (i2 != -1) {
            C0AH.A09(viewA0h, i2);
        }
        if (!this.A0P && this.A0G != 6) {
            String string = viewA0h.getResources().getString(2132019372);
            C36866Heb c36866Heb = new C36866Heb(this, 6);
            AbstractList abstractListA0t = (AbstractList) viewA0h.getTag(R.id._name_removed__res_0x7f0b163f);
            if (abstractListA0t == null) {
                abstractListA0t = AnonymousClass001.A0t();
                viewA0h.setTag(R.id._name_removed__res_0x7f0b163f, abstractListA0t);
            }
            int i3 = 0;
            while (true) {
                if (i3 >= abstractListA0t.size()) {
                    int i4 = 0;
                    id = -1;
                    while (true) {
                        int[] iArr = C0AH.A04;
                        if (i4 >= 32 || id != -1) {
                            break;
                        }
                        int i5 = iArr[i4];
                        boolean zA1U = true;
                        for (int i6 = 0; i6 < abstractListA0t.size(); i6++) {
                            zA1U &= AbstractC93754aD.A1U(((AccessibilityNodeInfo.AccessibilityAction) ((C0QJ) abstractListA0t.get(i6)).A03).getId(), i5);
                        }
                        if (zA1U) {
                            id = i5;
                        }
                        i4++;
                    }
                } else {
                    if (TextUtils.equals(string, ((AccessibilityNodeInfo.AccessibilityAction) ((C0QJ) abstractListA0t.get(i3)).A03).getLabel())) {
                        id = ((AccessibilityNodeInfo.AccessibilityAction) ((C0QJ) abstractListA0t.get(i3)).A03).getId();
                        break;
                    }
                    i3++;
                }
            }
            if (id != -1) {
                C0AH.A0D(viewA0h, new C0QJ(c36866Heb, string, null, null, id));
            }
            this.A0Z = id;
        }
        if (this.A0R && this.A0G != 5) {
            C0AH.A0E(viewA0h, C0QJ.A0D, new C36866Heb(this, 5), null);
        }
        int i7 = this.A0G;
        if (i7 == 3) {
            i = this.A0P ? 4 : 6;
            c0qj = C0QJ.A09;
        } else {
            if (i7 != 4) {
                if (i7 == 6) {
                    C0AH.A0E(viewA0h, C0QJ.A09, new C36866Heb(this, 4), null);
                    C0AH.A0E(viewA0h, C0QJ.A0H, new C36866Heb(this, 3), null);
                    return;
                }
                return;
            }
            i = this.A0P ? 3 : 6;
            c0qj = C0QJ.A0H;
        }
        C0AH.A0E(viewA0h, c0qj, new C36866Heb(this, i), null);
    }

    private void A04(int i) {
        boolean zA1P;
        ValueAnimator valueAnimator;
        if (i == 2 || this.A0h == (zA1P = AnonymousClass001.A1P(i, 3))) {
            return;
        }
        this.A0h = zA1P;
        if (this.A0K == null || (valueAnimator = this.A0H) == null) {
            return;
        }
        if (valueAnimator.isRunning()) {
            this.A0H.reverse();
            return;
        }
        float f = zA1P ? 0.0f : 1.0f;
        this.A0H.setFloatValues(1.0f - f, f);
        C0ID.A00(this.A0H);
    }

    private void A05(Context context, ColorStateList colorStateList, AttributeSet attributeSet, boolean z) {
        if (this.A0k) {
            C5Z5 c5z5 = new C5Z5(C5Z5.A02(context, attributeSet, R.attr._name_removed__res_0x7f04010c, C01942._name_removed__res_0x7f1f05c7));
            this.A0f = c5z5;
            C125895wF c125895wF = new C125895wF(c5z5);
            this.A0K = c125895wF;
            c125895wF.A09(context);
            if (z && colorStateList != null) {
                this.A0K.A0A(colorStateList);
                return;
            }
            TypedValue typedValueA0g = AbstractC36435HSq.A0g();
            context.getTheme().resolveAttribute(android.R.attr.colorBackground, typedValueA0g, true);
            this.A0K.setTint(typedValueA0g.data);
        }
    }

    public static void A06(BottomSheetBehavior bottomSheetBehavior) {
        int iA00 = bottomSheetBehavior.A00();
        boolean z = bottomSheetBehavior.A0P;
        int i = bottomSheetBehavior.A0C - iA00;
        if (z) {
            bottomSheetBehavior.A04 = Math.max(i, bottomSheetBehavior.A06);
        } else {
            bottomSheetBehavior.A04 = i;
        }
    }

    public static void A07(BottomSheetBehavior bottomSheetBehavior, int i) {
        View viewA0h = AbstractC36435HSq.A0h(bottomSheetBehavior.A0M);
        if (viewA0h != null) {
            ViewParent parent = viewA0h.getParent();
            if (parent != null && parent.isLayoutRequested() && viewA0h.isAttachedToWindow()) {
                viewA0h.post(new RunnableC36917HfR(viewA0h, bottomSheetBehavior, i));
            } else {
                bottomSheetBehavior.A0E(viewA0h, i);
            }
        }
    }

    public int A08() {
        if (this.A0P) {
            return this.A06;
        }
        return Math.max(this.A05, this.A0j ? 0 : this.A0A);
    }

    public void A09(float f) {
        if (f <= 0.0f || f >= 1.0f) {
            throw AnonymousClass001.A0L("ratio must be a float value between 0 and 1");
        }
        this.A01 = f;
        if (this.A0M != null) {
            this.A08 = (int) (this.A0C * (1.0f - f));
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:41:0x003d  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void A0A(int i) {
        float f;
        int i2;
        View view = (View) this.A0M.get();
        if (view != null) {
            ArrayList arrayList = this.A0l;
            if (arrayList.isEmpty()) {
                return;
            }
            int i3 = this.A04;
            if (i > i3) {
                f = i3 - i;
                i2 = this.A0C - i3;
            } else {
                int iA08 = this.A0P ? this.A06 : A08();
                if (i3 != iA08) {
                    f = i3 - i;
                    i2 = i3 - iA08;
                }
            }
            float f2 = f / i2;
            for (int i4 = 0; i4 < arrayList.size(); i4++) {
                ((AbstractC40277J7w) arrayList.get(i4)).A01(view, f2);
            }
        }
    }

    public void A0B(int i) {
        if (i != this.A0G) {
            if (this.A0M != null) {
                A07(this, i);
                return;
            }
            if (i == 4 || i == 3 || i == 6 || (this.A0R && i == 5)) {
                this.A0G = i;
            }
        }
    }

    public void A0C(int i) {
        View viewA0h;
        WeakReference weakReference;
        if (this.A0G == i) {
            return;
        }
        this.A0G = i;
        WeakReference weakReference2 = this.A0M;
        if (weakReference2 == null || (viewA0h = AbstractC36435HSq.A0h(weakReference2)) == null) {
            return;
        }
        int i2 = 0;
        if (i == 3) {
            WeakReference weakReference3 = this.A0M;
            if (weakReference3 != null) {
                ViewParent parent = AbstractC36435HSq.A0h(weakReference3).getParent();
                if (parent instanceof CoordinatorLayout) {
                    ViewGroup viewGroup = (ViewGroup) parent;
                    int childCount = viewGroup.getChildCount();
                    if (this.A0N == null) {
                        this.A0N = new HashMap(childCount);
                        for (int i3 = 0; i3 < childCount; i3++) {
                            View childAt = viewGroup.getChildAt(i3);
                            if (childAt != this.A0M.get()) {
                                this.A0N.put(childAt, Integer.valueOf(childAt.getImportantForAccessibility()));
                            }
                        }
                    }
                }
            }
        } else if ((i == 6 || i == 5 || i == 4) && (weakReference = this.A0M) != null) {
            ViewParent parent2 = AbstractC36435HSq.A0h(weakReference).getParent();
            if (parent2 instanceof CoordinatorLayout) {
                ViewGroup viewGroup2 = (ViewGroup) parent2;
                int childCount2 = viewGroup2.getChildCount();
                for (int i4 = 0; i4 < childCount2; i4++) {
                    viewGroup2.getChildAt(i4);
                    this.A0M.get();
                }
                this.A0N = null;
            }
        }
        A04(i);
        while (true) {
            ArrayList arrayList = this.A0l;
            if (i2 >= arrayList.size()) {
                A03();
                return;
            } else {
                ((AbstractC40277J7w) arrayList.get(i2)).A02(viewA0h, i);
                i2++;
            }
        }
    }

    public final void A0D(int i, boolean z) {
        View viewA0h;
        boolean z2 = this.A0V;
        if (i == -1) {
            if (z2) {
                return;
            } else {
                this.A0V = true;
            }
        } else {
            if (!z2 && this.A0E == i) {
                return;
            }
            this.A0V = false;
            this.A0E = Math.max(0, i);
        }
        WeakReference weakReference = this.A0M;
        if (weakReference != null) {
            A06(this);
            int i2 = this.A0G;
            if (i2 != 4 || (viewA0h = AbstractC36435HSq.A0h(weakReference)) == null) {
                return;
            }
            if (z) {
                A07(this, i2);
            } else {
                viewA0h.requestLayout();
            }
        }
    }

    public void A0E(View view, int i) {
        int iA08;
        int i2;
        if (i == 4) {
            iA08 = this.A04;
        } else if (i == 6) {
            iA08 = this.A08;
            if (this.A0P && iA08 <= (i2 = this.A06)) {
                iA08 = i2;
                i = 3;
            }
        } else if (i == 3) {
            iA08 = this.A0P ? this.A06 : A08();
        } else {
            if (!this.A0R || i != 5) {
                throw AbstractC10760Rg.A03("Illegal state argument: ", i);
            }
            iA08 = this.A0C;
        }
        A0F(view, i, iA08, false);
    }

    /* JADX WARN: Code restructure failed: missing block: B:32:0x000e, code lost:
    
        if (r2.A0F(r1, r6) != false) goto L33;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void A0F(View view, int i, int i2, boolean z) {
        HW0 hw0 = this.A0J;
        if (hw0 != null) {
            int left = view.getLeft();
            if (!z) {
                hw0.A07 = view;
                hw0.A02 = -1;
                if (!HW0.A0A(hw0, left, i2, 0, 0)) {
                    if (hw0.A03 == 0 && hw0.A07 != null) {
                        hw0.A07 = null;
                    }
                }
                A0C(2);
                A04(i);
                RunnableC36977HgR runnableC36977HgR = this.A0e;
                if (runnableC36977HgR == null) {
                    runnableC36977HgR = new RunnableC36977HgR(view, this, i);
                    this.A0e = runnableC36977HgR;
                }
                boolean z2 = runnableC36977HgR.A01;
                runnableC36977HgR.A00 = i;
                if (z2) {
                    return;
                }
                view.postOnAnimation(runnableC36977HgR);
                this.A0e.A01 = true;
                return;
            }
        }
        A0C(i);
    }

    public void A0G(AbstractC40277J7w abstractC40277J7w) {
        ArrayList arrayList = this.A0l;
        if (arrayList.contains(abstractC40277J7w)) {
            return;
        }
        arrayList.add(abstractC40277J7w);
    }

    public void A0H(boolean z) {
        if (this.A0P != z) {
            this.A0P = z;
            if (this.A0M != null) {
                A06(this);
            }
            A0C((z && this.A0G == 6) ? 3 : this.A0G);
            A03();
        }
    }

    public void A0I(boolean z) {
        if (this.A0R != z) {
            this.A0R = z;
            if (!z && this.A0G == 5) {
                A0B(4);
            }
            A03();
        }
    }

    public boolean A0J(View view, float f) {
        if (!this.A0W) {
            if (view.getTop() >= this.A04) {
                if (AbstractC165607oQ.A01(view.getTop() + (f * 0.1f), this.A04) / A00() > 0.5f) {
                }
            }
            return false;
        }
        return true;
    }

    @Override // androidx.coordinatorlayout.widget.CoordinatorLayout.Behavior
    public void onAttachedToLayoutParams(C43461va c43461va) {
        this.A0M = null;
        this.A0J = null;
    }

    @Override // androidx.coordinatorlayout.widget.CoordinatorLayout.Behavior
    public void onDetachedFromLayoutParams() {
        this.A0M = null;
        this.A0J = null;
    }

    /* JADX WARN: Removed duplicated region for block: B:106:0x0087  */
    @Override // androidx.coordinatorlayout.widget.CoordinatorLayout.Behavior
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public boolean onInterceptTouchEvent(CoordinatorLayout coordinatorLayout, View view, MotionEvent motionEvent) {
        WeakReference weakReference;
        View viewA0h;
        HW0 hw0;
        if (view.isShown() && this.A0O) {
            int actionMasked = motionEvent.getActionMasked();
            if (actionMasked == 0) {
                this.A03 = -1;
                VelocityTracker velocityTracker = this.A0I;
                if (velocityTracker != null) {
                    velocityTracker.recycle();
                    this.A0I = null;
                }
            }
            VelocityTracker velocityTrackerObtain = this.A0I;
            if (velocityTrackerObtain == null) {
                velocityTrackerObtain = VelocityTracker.obtain();
                this.A0I = velocityTrackerObtain;
            }
            velocityTrackerObtain.addMovement(motionEvent);
            if (actionMasked == 0) {
                int iA0K = AbstractC36435HSq.A0K(motionEvent);
                int iA0L = AbstractC36435HSq.A0L(motionEvent);
                this.A0a = iA0L;
                if (this.A0G != 2 && (weakReference = this.A0L) != null && (viewA0h = AbstractC36435HSq.A0h(weakReference)) != null && coordinatorLayout.A0D(viewA0h, iA0K, iA0L)) {
                    this.A03 = motionEvent.getPointerId(motionEvent.getActionIndex());
                    this.A0X = true;
                }
                if (this.A03 == -1) {
                    boolean z = coordinatorLayout.A0D(view, iA0K, this.A0a) ? false : true;
                    this.A0g = z;
                }
            } else if (actionMasked == 1 || actionMasked == 3) {
                this.A0X = false;
                this.A03 = -1;
                if (this.A0g) {
                    this.A0g = false;
                    return false;
                }
            }
            if (!this.A0g && (hw0 = this.A0J) != null && hw0.A0G(motionEvent)) {
                return true;
            }
            WeakReference weakReference2 = this.A0L;
            View view2 = weakReference2 != null ? (View) weakReference2.get() : null;
            if (actionMasked == 2 && view2 != null && !this.A0g && this.A0G != 1 && !coordinatorLayout.A0D(view2, AbstractC36435HSq.A0K(motionEvent), AbstractC36435HSq.A0L(motionEvent)) && this.A0J != null && AbstractC165607oQ.A01(this.A0a, motionEvent.getY()) > this.A0J.A06) {
                return true;
            }
        } else {
            this.A0g = true;
        }
        return false;
    }

    /* JADX WARN: Removed duplicated region for block: B:113:0x0056  */
    /* JADX WARN: Removed duplicated region for block: B:124:0x008c  */
    /* JADX WARN: Removed duplicated region for block: B:162:0x0133  */
    /* JADX WARN: Removed duplicated region for block: B:164:0x0160  */
    /* JADX WARN: Removed duplicated region for block: B:165:0x0165  */
    /* JADX WARN: Removed duplicated region for block: B:98:0x0032  */
    @Override // androidx.coordinatorlayout.widget.CoordinatorLayout.Behavior
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public boolean onLayoutChild(CoordinatorLayout coordinatorLayout, View view, int i) throws Resources.NotFoundException {
        boolean z;
        C125895wF c125895wF;
        int measuredWidth;
        int i2;
        C125895wF c125895wF2;
        if (coordinatorLayout.getFitsSystemWindows() && !view.getFitsSystemWindows()) {
            view.setFitsSystemWindows(true);
        }
        if (this.A0M == null) {
            this.A0d = coordinatorLayout.getResources().getDimensionPixelSize(2132344848);
            if (Build.VERSION.SDK_INT < 29 || this.A0Q) {
                z = false;
                if (!this.A0S || this.A0T || this.A0U || z) {
                    C36867Hec c36867Hec = new C36867Hec(this, z);
                    int paddingStart = view.getPaddingStart();
                    view.getPaddingTop();
                    int paddingEnd = view.getPaddingEnd();
                    int paddingBottom = view.getPaddingBottom();
                    C40194J4i c40194J4i = new C40194J4i();
                    c40194J4i.A02 = paddingStart;
                    c40194J4i.A01 = paddingEnd;
                    c40194J4i.A00 = paddingBottom;
                    C0B9.A00(view, new K2T(c40194J4i, c36867Hec, 1));
                    if (view.isAttachedToWindow()) {
                        view.addOnAttachStateChangeListener(new ViewOnAttachStateChangeListenerC42190Jz9());
                    } else {
                        view.requestApplyInsets();
                    }
                }
                this.A0M = AbstractC93734aB.A1C(view);
                if (this.A0k && (c125895wF2 = this.A0K) != null) {
                    view.setBackground(c125895wF2);
                }
                c125895wF = this.A0K;
                if (c125895wF != null) {
                    float elevation = this.A00;
                    if (elevation == -1.0f) {
                        elevation = view.getElevation();
                    }
                    c125895wF.A08(elevation);
                    boolean zA1P = AnonymousClass001.A1P(this.A0G, 3);
                    this.A0h = zA1P;
                    C125895wF c125895wF3 = this.A0K;
                    float f = zA1P ? 0.0f : 1.0f;
                    C125905wG c125905wG = c125895wF3.A00;
                    if (c125905wG.A01 != f) {
                        c125905wG.A01 = f;
                        c125895wF3.A02 = true;
                        c125895wF3.invalidateSelf();
                    }
                }
                A03();
                if (view.getImportantForAccessibility() == 0) {
                    view.setImportantForAccessibility(1);
                }
                measuredWidth = view.getMeasuredWidth();
                i2 = this.A0B;
                if (measuredWidth > i2 && i2 != -1) {
                    ViewGroup.LayoutParams layoutParams = view.getLayoutParams();
                    layoutParams.width = this.A0B;
                    view.post(new KXB(view, layoutParams, this));
                }
            } else {
                z = true;
                if (this.A0V) {
                }
                if (!this.A0S) {
                    C36867Hec c36867Hec2 = new C36867Hec(this, z);
                    int paddingStart2 = view.getPaddingStart();
                    view.getPaddingTop();
                    int paddingEnd2 = view.getPaddingEnd();
                    int paddingBottom2 = view.getPaddingBottom();
                    C40194J4i c40194J4i2 = new C40194J4i();
                    c40194J4i2.A02 = paddingStart2;
                    c40194J4i2.A01 = paddingEnd2;
                    c40194J4i2.A00 = paddingBottom2;
                    C0B9.A00(view, new K2T(c40194J4i2, c36867Hec2, 1));
                    if (view.isAttachedToWindow()) {
                    }
                    this.A0M = AbstractC93734aB.A1C(view);
                    if (this.A0k) {
                        view.setBackground(c125895wF2);
                    }
                    c125895wF = this.A0K;
                    if (c125895wF != null) {
                    }
                    A03();
                    if (view.getImportantForAccessibility() == 0) {
                    }
                    measuredWidth = view.getMeasuredWidth();
                    i2 = this.A0B;
                    if (measuredWidth > i2) {
                        ViewGroup.LayoutParams layoutParams2 = view.getLayoutParams();
                        layoutParams2.width = this.A0B;
                        view.post(new KXB(view, layoutParams2, this));
                    }
                }
            }
        }
        if (this.A0J == null) {
            this.A0J = new HW0(coordinatorLayout.getContext(), coordinatorLayout, this.A0m);
        }
        int top = view.getTop();
        coordinatorLayout.A0B(view, i);
        this.A0D = coordinatorLayout.getWidth();
        this.A0C = coordinatorLayout.getHeight();
        int height = view.getHeight();
        this.A0Y = height;
        int i3 = this.A0C;
        int i4 = i3 - height;
        int i5 = this.A0A;
        if (i4 < i5) {
            if (this.A0j) {
                this.A0Y = i3;
                height = i3;
            } else {
                height = i3 - i5;
                this.A0Y = height;
            }
        }
        int iA0F = AbstractC36435HSq.A0F(i3, height, 0);
        this.A06 = iA0F;
        int i6 = (int) (i3 * (1.0f - this.A01));
        this.A08 = i6;
        A06(this);
        int i7 = this.A0G;
        if (i7 == 3) {
            if (!this.A0P) {
                iA0F = A08();
            }
        } else if (i7 == 6) {
            iA0F = i6;
        } else if (this.A0R && i7 == 5) {
            iA0F = i3;
        } else {
            if (i7 != 4) {
                if (i7 == 1 || i7 == 2) {
                    iA0F = AbstractC36435HSq.A0N(view, top);
                }
                this.A0L = AbstractC93734aB.A1C(A01(view));
                return true;
            }
            iA0F = this.A04;
        }
        view.offsetTopAndBottom(iA0F);
        this.A0L = AbstractC93734aB.A1C(A01(view));
        return true;
    }

    @Override // androidx.coordinatorlayout.widget.CoordinatorLayout.Behavior
    public boolean onNestedPreFling(CoordinatorLayout coordinatorLayout, View view, View view2, float f, float f2) {
        WeakReference weakReference = this.A0L;
        return (weakReference == null || view2 != weakReference.get() || this.A0G == 3) ? false : true;
    }

    /* JADX WARN: Removed duplicated region for block: B:57:0x004f  */
    /* JADX WARN: Removed duplicated region for block: B:61:? A[RETURN, SYNTHETIC] */
    @Override // androidx.coordinatorlayout.widget.CoordinatorLayout.Behavior
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void onNestedPreScroll(CoordinatorLayout coordinatorLayout, View view, View view2, int i, int i2, int[] iArr, int i3) {
        int i4;
        if (i3 != 1) {
            WeakReference weakReference = this.A0L;
            if (view2 == (weakReference != null ? weakReference.get() : null)) {
                int top = view.getTop();
                int i5 = top - i2;
                if (i2 > 0) {
                    int iA08 = A08();
                    if (i5 < iA08) {
                        int i6 = top - iA08;
                        iArr[1] = i6;
                        view.offsetTopAndBottom(-i6);
                        i4 = 3;
                        A0C(i4);
                    }
                    if (this.A0O) {
                        return;
                    }
                    iArr[1] = i2;
                    view.offsetTopAndBottom(-i2);
                    A0C(1);
                } else if (i2 < 0 && !AbstractC22354AkF.A1Z(view2)) {
                    int i7 = this.A04;
                    if (i5 > i7 && !this.A0R) {
                        int i8 = top - i7;
                        iArr[1] = i8;
                        view.offsetTopAndBottom(-i8);
                        i4 = 4;
                        A0C(i4);
                    }
                    if (this.A0O) {
                    }
                }
                A0A(view.getTop());
                this.A0b = i2;
                this.A0i = true;
            }
        }
    }

    @Override // androidx.coordinatorlayout.widget.CoordinatorLayout.Behavior
    public void onNestedScroll(CoordinatorLayout coordinatorLayout, View view, View view2, int i, int i2, int i3, int i4, int i5, int[] iArr) {
    }

    @Override // androidx.coordinatorlayout.widget.CoordinatorLayout.Behavior
    public void onRestoreInstanceState(CoordinatorLayout coordinatorLayout, View view, Parcelable parcelable) {
        SavedState savedState = (SavedState) parcelable;
        int i = this.A0F;
        if (i != 0) {
            if (i == -1 || (i & 1) == 1) {
                this.A0E = savedState.A00;
            }
            if (i == -1 || (i & 2) == 2) {
                this.A0P = savedState.A02;
            }
            if (i == -1 || (i & 4) == 4) {
                this.A0R = savedState.A03;
            }
            if (i == -1 || (i & 8) == 8) {
                this.A0W = savedState.A04;
            }
        }
        int i2 = savedState.A01;
        if (i2 == 1 || i2 == 2) {
            this.A0G = 4;
        } else {
            this.A0G = i2;
        }
    }

    @Override // androidx.coordinatorlayout.widget.CoordinatorLayout.Behavior
    public Parcelable onSaveInstanceState(CoordinatorLayout coordinatorLayout, View view) {
        SavedState savedState = new SavedState(android.view.AbsSavedState.EMPTY_STATE);
        savedState.A01 = this.A0G;
        savedState.A00 = this.A0E;
        savedState.A02 = this.A0P;
        savedState.A03 = this.A0R;
        savedState.A04 = this.A0W;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        return savedState;
    }

    @Override // androidx.coordinatorlayout.widget.CoordinatorLayout.Behavior
    public boolean onStartNestedScroll(CoordinatorLayout coordinatorLayout, View view, View view2, View view3, int i, int i2) {
        this.A0b = 0;
        this.A0i = false;
        return (i & 2) != 0;
    }

    /* JADX WARN: Code restructure failed: missing block: B:88:0x0069, code lost:
    
        if (r1 >= p000X.AbstractC36435HSq.A0D(r3, r4)) goto L89;
     */
    /* JADX WARN: Code restructure failed: missing block: B:89:0x006b, code lost:
    
        r2 = r4;
     */
    /* JADX WARN: Code restructure failed: missing block: B:96:0x0086, code lost:
    
        if (r1 >= java.lang.Math.abs(r3)) goto L89;
     */
    /* JADX WARN: Removed duplicated region for block: B:100:0x0091 A[PHI: r2
      0x0091: PHI (r2v10 int) = (r2v2 int), (r2v5 int), (r2v12 int) binds: [B:96:0x0086, B:104:0x009d, B:99:0x008f] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:105:0x009f  */
    /* JADX WARN: Removed duplicated region for block: B:83:0x0051  */
    @Override // androidx.coordinatorlayout.widget.CoordinatorLayout.Behavior
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void onStopNestedScroll(CoordinatorLayout coordinatorLayout, View view, View view2, int i) {
        int iA08;
        int iA0D;
        int i2;
        int i3;
        float yVelocity;
        int i4 = 3;
        if (view.getTop() == A08()) {
            A0C(3);
            return;
        }
        WeakReference weakReference = this.A0L;
        if (weakReference != null && view2 == weakReference.get() && this.A0i) {
            if (this.A0b > 0) {
                if (this.A0P) {
                    iA08 = this.A06;
                } else {
                    int top = view.getTop();
                    iA08 = this.A08;
                    if (top > iA08) {
                        i4 = 6;
                    } else {
                        iA08 = A08();
                    }
                }
            } else if (this.A0R) {
                VelocityTracker velocityTracker = this.A0I;
                if (velocityTracker == null) {
                    yVelocity = 0.0f;
                } else {
                    velocityTracker.computeCurrentVelocity(SimpleTrafficTransportMonitor.INSTANCE_KEY_CACHE_SIZE, this.A02);
                    yVelocity = this.A0I.getYVelocity(this.A03);
                }
                if (A0J(view, yVelocity)) {
                    iA08 = this.A0C;
                    i4 = 5;
                }
            } else if (this.A0b == 0) {
                int top2 = view.getTop();
                if (this.A0P) {
                    iA08 = this.A06;
                    int iA0D2 = AbstractC36435HSq.A0D(top2, iA08);
                    i2 = this.A04;
                } else {
                    iA08 = this.A08;
                    if (top2 >= iA08) {
                        iA0D = AbstractC36435HSq.A0D(top2, iA08);
                        i2 = this.A04;
                        i3 = top2 - i2;
                    } else if (top2 < AbstractC36435HSq.A0D(top2, this.A04)) {
                    }
                }
            } else if (this.A0P) {
                iA08 = this.A04;
                i4 = 4;
            } else {
                int top3 = view.getTop();
                iA08 = this.A08;
                iA0D = AbstractC36435HSq.A0D(top3, iA08);
                i2 = this.A04;
                i3 = top3 - i2;
            }
            A0F(view, i4, iA08, false);
            this.A0i = false;
        }
    }

    @Override // androidx.coordinatorlayout.widget.CoordinatorLayout.Behavior
    public boolean onTouchEvent(CoordinatorLayout coordinatorLayout, View view, MotionEvent motionEvent) {
        if (!view.isShown()) {
            return false;
        }
        int actionMasked = motionEvent.getActionMasked();
        if (this.A0G == 1 && actionMasked == 0) {
            return true;
        }
        HW0 hw0 = this.A0J;
        if (hw0 != null) {
            hw0.A0C(motionEvent);
        }
        if (actionMasked == 0) {
            this.A03 = -1;
            VelocityTracker velocityTracker = this.A0I;
            if (velocityTracker != null) {
                velocityTracker.recycle();
                this.A0I = null;
            }
        }
        VelocityTracker velocityTrackerObtain = this.A0I;
        if (velocityTrackerObtain == null) {
            velocityTrackerObtain = VelocityTracker.obtain();
            this.A0I = velocityTrackerObtain;
        }
        velocityTrackerObtain.addMovement(motionEvent);
        if (this.A0J != null && actionMasked == 2 && !this.A0g) {
            float fA01 = AbstractC165607oQ.A01(this.A0a, motionEvent.getY());
            HW0 hw02 = this.A0J;
            if (fA01 > hw02.A06) {
                hw02.A0D(view, motionEvent.getPointerId(motionEvent.getActionIndex()));
            }
        }
        return !this.A0g;
    }

    public BottomSheetBehavior() {
        this.A0F = 0;
        this.A0P = true;
        this.A0B = -1;
        this.A0e = null;
        this.A01 = 0.5f;
        this.A00 = -1.0f;
        this.A0O = true;
        this.A0G = 4;
        this.A0l = AnonymousClass001.A0t();
        this.A0Z = -1;
        this.A0m = new C37421HqM(this);
    }
}
