package com.facebook.fbui.widget.slidingviewgroup;

import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.Canvas;
import android.graphics.Color;
import android.graphics.Paint;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.VelocityTracker;
import android.view.View;
import android.view.ViewGroup;
import com.facebook.litho.LithoView;
import com.facebook.widget.touch.ViewDragHelper$Callback;
import java.util.Arrays;
import java.util.Set;
import kotlin.jvm.internal.DefaultConstructorMarker;
import p000X.AbstractC10760Rg;
import p000X.AbstractC165647oU;
import p000X.AbstractC36435HSq;
import p000X.AbstractC36436HSr;
import p000X.AbstractC36439HSu;
import p000X.AbstractC40271J7q;
import p000X.AbstractC41631rz;
import p000X.AbstractC43441vY;
import p000X.AbstractC93754aD;
import p000X.AnonymousClass001;
import p000X.C0B7;
import p000X.C0DX;
import p000X.C18N;
import p000X.C18O;
import p000X.C24750yX;
import p000X.C39271Il0;
import p000X.C42035JuG;
import p000X.ECK;
import p000X.EnumC39713Iti;
import p000X.I0K;
import p000X.InterfaceC44231KtD;
import p000X.InterfaceC44232KtE;
import p000X.KXP;
import p000X.ViewGroupOnHierarchyChangeListenerC42258K0p;

/* loaded from: classes8.dex */
public class SlidingViewGroup extends ViewGroup implements ViewGroup.OnHierarchyChangeListener {
    public float A00;
    public float A01;
    public int A02;
    public int A03;
    public int A04;
    public Paint A05;
    public InterfaceC44231KtD A06;
    public AbstractC40271J7q A07;
    public InterfaceC44232KtE A08;
    public EnumC39713Iti A09;
    public C42035JuG A0A;
    public boolean A0B;
    public boolean A0C;
    public boolean A0D;
    public boolean A0E;
    public boolean A0F;
    public boolean A0G;
    public boolean A0H;
    public InterfaceC44231KtD[] A0I;
    public int A0J;
    public boolean A0K;
    public boolean A0L;
    public boolean A0M;
    public boolean A0N;
    public boolean A0O;
    public final ViewGroupOnHierarchyChangeListenerC42258K0p A0P;
    public final Set A0Q;
    public final Set A0R;
    public final Set A0S;
    public final C0B7 A0T;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public SlidingViewGroup(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        C24750yX.A0G(context, 1);
        this.A0T = new C0B7();
        this.A0R = AnonymousClass001.A0x();
        this.A0S = AnonymousClass001.A0x();
        this.A0Q = AnonymousClass001.A0x();
        this.A0P = new ViewGroupOnHierarchyChangeListenerC42258K0p();
        this.A0F = true;
        this.A0B = true;
        this.A0G = true;
        this.A0L = true;
        this.A0O = true;
        this.A0C = true;
        this.A02 = -1;
        this.A01 = 0.5f;
        this.A00 = 0.5f;
        C39271Il0 c39271Il0 = new C39271Il0(this);
        if (attributeSet != null) {
            TypedArray typedArrayA0I = AbstractC36436HSr.A0I(context, attributeSet, AbstractC43441vY.A2B, i, 0);
            try {
                int i2 = typedArrayA0I.getInt(1, EnumC39713Iti.A03.type);
                for (EnumC39713Iti enumC39713Iti : EnumC39713Iti.A00) {
                    if (enumC39713Iti.type == i2) {
                        this.A09 = enumC39713Iti;
                        this.A0B = typedArrayA0I.getBoolean(0, true);
                        String string = typedArrayA0I.getString(2);
                        if (string != null) {
                            try {
                                Object objNewInstance = Class.forName(string).getConstructor(Context.class, ViewGroup.class, ViewDragHelper$Callback.class).newInstance(getContext(), this, c39271Il0);
                                C24750yX.A0K(objNewInstance, "null cannot be cast to non-null type com.facebook.widget.touch.ViewDragHelper");
                                this.A0A = (C42035JuG) objNewInstance;
                            } catch (Exception e) {
                                throw C18N.A0r("Drag helper class with required constructor not found.", e);
                            }
                        }
                    }
                }
                throw AbstractC10760Rg.A03("Invalid SlideDirection type ", i2);
            } finally {
                typedArrayA0I.recycle();
            }
        }
        if (this.A0A == null) {
            this.A0A = new C42035JuG(getContext(), this, c39271Il0);
        }
        if (this.A09 == null) {
            this.A09 = EnumC39713Iti.A03;
        }
        ViewGroupOnHierarchyChangeListenerC42258K0p viewGroupOnHierarchyChangeListenerC42258K0p = this.A0P;
        super.setOnHierarchyChangeListener(viewGroupOnHierarchyChangeListenerC42258K0p);
        viewGroupOnHierarchyChangeListenerC42258K0p.A00.add(this);
    }

    public static final InterfaceC44231KtD A00(View view, SlidingViewGroup slidingViewGroup, int i, int i2) {
        int iAbs;
        InterfaceC44231KtD[] interfaceC44231KtDArr = slidingViewGroup.A0I;
        InterfaceC44231KtD interfaceC44231KtD = null;
        if (interfaceC44231KtDArr != null) {
            int i3 = Integer.MAX_VALUE;
            for (InterfaceC44231KtD interfaceC44231KtD2 : interfaceC44231KtDArr) {
                if (interfaceC44231KtD2 != null && (iAbs = (int) Math.abs(interfaceC44231KtD2.B6c(view, i2) - i)) < i3) {
                    interfaceC44231KtD = interfaceC44231KtD2;
                    i3 = iAbs;
                }
            }
        }
        return interfaceC44231KtD;
    }

    public static final InterfaceC44231KtD A01(SlidingViewGroup slidingViewGroup) {
        View viewA0N = AbstractC36436HSr.A0N(slidingViewGroup);
        if (viewA0N == null || !viewA0N.isLaidOut()) {
            return null;
        }
        int height = slidingViewGroup.getHeight();
        EnumC39713Iti enumC39713Iti = slidingViewGroup.A09;
        if (enumC39713Iti == null) {
            return null;
        }
        int top = viewA0N.getTop();
        return A00(viewA0N, slidingViewGroup, enumC39713Iti instanceof I0K ? height - top : top + viewA0N.getMeasuredHeight(), height);
    }

    /* JADX WARN: Removed duplicated region for block: B:117:0x00a3  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private final boolean A02(int i, int i2) {
        EnumC39713Iti enumC39713Iti;
        boolean z;
        int length;
        int iB6c;
        int length2;
        View childAt = getChildAt(0);
        if (getNestedScrollAxes() == 1) {
            return i2 != 0 && Math.abs((double) i) / Math.abs((double) i2) <= 0.699999988079071d;
        }
        if (childAt == null || (enumC39713Iti = this.A09) == null) {
            return false;
        }
        int height = getHeight();
        InterfaceC44231KtD[] interfaceC44231KtDArr = this.A0I;
        if (enumC39713Iti instanceof I0K) {
            if (interfaceC44231KtDArr == null || (length2 = interfaceC44231KtDArr.length) == 0) {
                iB6c = 0;
            } else {
                InterfaceC44231KtD interfaceC44231KtD = interfaceC44231KtDArr[0];
                iB6c = height - (interfaceC44231KtD != null ? interfaceC44231KtD.B6c(childAt, height) : 0);
                for (int i3 = 1; i3 < length2; i3++) {
                    InterfaceC44231KtD interfaceC44231KtD2 = interfaceC44231KtDArr[i3];
                    iB6c = AbstractC36435HSq.A08(iB6c, height - (interfaceC44231KtD2 != null ? interfaceC44231KtD2.B6c(childAt, height) : 0));
                }
            }
            if (childAt.getBottom() > height) {
                z = true;
                if (childAt.getTop() <= iB6c) {
                    z = false;
                }
            }
        } else {
            if (interfaceC44231KtDArr != null && (length = interfaceC44231KtDArr.length) != 0) {
                InterfaceC44231KtD interfaceC44231KtD3 = interfaceC44231KtDArr[0];
                int iB6c2 = (interfaceC44231KtD3 != null ? interfaceC44231KtD3.B6c(childAt, height) : 0) - childAt.getMeasuredHeight();
                int i4 = 0;
                do {
                    iB6c2 = (int) Math.max(iB6c2, (interfaceC44231KtDArr[i4] != null ? r0.B6c(childAt, height) : 0) - childAt.getMeasuredHeight());
                    i4++;
                } while (i4 < length);
                height = iB6c2;
            }
            if (childAt.getTop() < 0) {
                z = true;
                if (childAt.getTop() >= height) {
                }
            }
        }
        Boolean boolValueOf = Boolean.valueOf(z);
        if (boolValueOf != null) {
            return boolValueOf.booleanValue();
        }
        return false;
    }

    public final void A03(InterfaceC44231KtD interfaceC44231KtD, int i, boolean z) {
        View viewA0N = AbstractC36436HSr.A0N(this);
        if (viewA0N != null) {
            this.A06 = interfaceC44231KtD;
            AbstractC41631rz.A01(this, new KXP(viewA0N, this, i, z));
        }
    }

    public final void A04(InterfaceC44231KtD[] interfaceC44231KtDArr, boolean z) {
        Object[] objArrCopyOf = Arrays.copyOf(interfaceC44231KtDArr, interfaceC44231KtDArr.length);
        C24750yX.A0C(objArrCopyOf);
        this.A0I = (InterfaceC44231KtD[]) objArrCopyOf;
        InterfaceC44231KtD interfaceC44231KtD = this.A06;
        if (interfaceC44231KtD != null) {
            View viewA0N = AbstractC36436HSr.A0N(this);
            int height = getHeight();
            if (viewA0N != null) {
                this.A06 = A00(viewA0N, this, interfaceC44231KtD.B6c(viewA0N, height), height);
            }
        }
        if (z) {
            InterfaceC44231KtD interfaceC44231KtDA01 = this.A06;
            if (interfaceC44231KtDA01 == null && (interfaceC44231KtDA01 = A01(this)) == null) {
                return;
            }
            A03(interfaceC44231KtDA01, this.A02, false);
        }
    }

    @Override // android.view.ViewGroup
    public void addView(View view, int i, ViewGroup.LayoutParams layoutParams) {
        C24750yX.A0H(view, 0, layoutParams);
        if (getChildCount() > 0) {
            throw C18O.A0W(AnonymousClass001.A0X(this), " only supports a single child");
        }
        if (this.A0J > 0) {
            view.setTop(getHeight() - this.A0J);
        }
        this.A0J = 0;
        super.addView(view, i, layoutParams);
    }

    @Override // android.view.View
    public void computeScroll() {
        C42035JuG c42035JuG = this.A0A;
        if (c42035JuG == null || !c42035JuG.A0G()) {
            return;
        }
        postInvalidateOnAnimation();
    }

    @Override // android.view.ViewGroup, android.view.View
    public void dispatchDraw(Canvas canvas) {
        Paint paint;
        C24750yX.A0G(canvas, 0);
        if (Color.alpha(this.A03) > 0) {
            canvas.drawColor(this.A03);
        }
        View childAt = getChildAt(0);
        if (childAt != null && !this.A0G && this.A05 != null && canvas.getHeight() - childAt.getBottom() >= 0 && (paint = this.A05) != null) {
            EnumC39713Iti enumC39713Iti = this.A09;
            EnumC39713Iti enumC39713Iti2 = EnumC39713Iti.A03;
            canvas.drawRect(0.0f, enumC39713Iti == enumC39713Iti2 ? childAt.getBottom() - AbstractC36435HSq.A01(childAt.getHeight()) : 0.0f, canvas.getWidth(), enumC39713Iti == enumC39713Iti2 ? canvas.getHeight() : childAt.getTop() + AbstractC36435HSq.A01(childAt.getHeight()), paint);
        }
        super.dispatchDraw(canvas);
    }

    @Override // android.view.ViewGroup
    public int getNestedScrollAxes() {
        C0B7 c0b7 = this.A0T;
        return c0b7.A01 | c0b7.A00;
    }

    @Override // android.view.ViewGroup.OnHierarchyChangeListener
    public void onChildViewAdded(View view, View view2) {
        C24750yX.A0G(view2, 1);
        if (view2 instanceof LithoView) {
            (this.A0E ? this.A0R : this.A0Q).add(view2);
        }
    }

    @Override // android.view.ViewGroup.OnHierarchyChangeListener
    public void onChildViewRemoved(View view, View view2) {
        C24750yX.A0G(view2, 1);
        if (view2 instanceof LithoView) {
            if (this.A0E) {
                this.A0S.add(view2);
            } else {
                this.A0Q.remove(view2);
            }
        }
    }

    @Override // android.view.ViewGroup
    public boolean onInterceptTouchEvent(MotionEvent motionEvent) {
        C42035JuG c42035JuG;
        C42035JuG c42035JuG2;
        C24750yX.A0G(motionEvent, 0);
        if (this.A0F) {
            int actionMasked = motionEvent.getActionMasked();
            boolean z = this.A0K;
            if (z && (actionMasked == 1 || actionMasked == 3)) {
                this.A0K = false;
                if (!this.A0N && (c42035JuG2 = this.A0A) != null) {
                    c42035JuG2.A0C();
                }
            } else if (this.A0N || z || !this.A0B || (c42035JuG = this.A0A) == null || !c42035JuG.A0H(motionEvent)) {
            }
            return false;
        }
        return true;
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onLayout(boolean z, int i, int i2, int i3, int i4) {
        InterfaceC44231KtD interfaceC44231KtD;
        View childAt = getChildAt(0);
        if (childAt != null) {
            boolean z2 = this.A0O;
            EnumC39713Iti enumC39713Iti = this.A09;
            EnumC39713Iti enumC39713Iti2 = EnumC39713Iti.A03;
            int top = !z2 ? enumC39713Iti == enumC39713Iti2 ? childAt.getTop() : childAt.getBottom() - childAt.getMeasuredHeight() : enumC39713Iti == enumC39713Iti2 ? getHeight() : -childAt.getMeasuredHeight();
            int iA0O = AbstractC36435HSq.A0O(childAt, top);
            if (this.A0H) {
                if (enumC39713Iti == enumC39713Iti2) {
                    iA0O = (int) Math.max(getHeight(), iA0O);
                } else {
                    top = AbstractC36435HSq.A08(0.0d, top);
                }
            }
            childAt.layout(0, top, getWidth(), iA0O);
            boolean zA1U = AbstractC93754aD.A1U(childAt.getMeasuredHeight(), this.A0J);
            this.A0J = childAt.getMeasuredHeight();
            if ((z || zA1U) && (interfaceC44231KtD = this.A06) != null && !this.A0O) {
                A03(interfaceC44231KtD, this.A02, AnonymousClass001.A1O(this.A0C ? 1 : 0));
            }
            AbstractC40271J7q abstractC40271J7q = this.A07;
            if (abstractC40271J7q != null) {
                abstractC40271J7q.A00(childAt, getHeight());
            }
            this.A0O = false;
        }
    }

    @Override // android.view.View
    public void onMeasure(int i, int i2) {
        super.onMeasure(i, i2);
        measureChildren(i, i2);
        if (this.A0D) {
            View viewA0N = AbstractC36436HSr.A0N(this);
            int i3 = 0;
            if (this.A0I != null && viewA0N != null) {
                int measuredHeight = getMeasuredHeight();
                InterfaceC44231KtD[] interfaceC44231KtDArr = this.A0I;
                if (interfaceC44231KtDArr != null) {
                    int length = interfaceC44231KtDArr.length;
                    int iMax = 0;
                    while (i3 < length) {
                        InterfaceC44231KtD interfaceC44231KtD = interfaceC44231KtDArr[i3];
                        if (interfaceC44231KtD != null) {
                            iMax = Math.max(iMax, interfaceC44231KtD.B6c(viewA0N, measuredHeight));
                        }
                        i3++;
                    }
                    i3 = iMax;
                }
            }
            measureChildren(i, AbstractC36436HSr.A06(i3));
        }
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public boolean onNestedFling(View view, float f, float f2, boolean z) {
        if (!this.A0B || z) {
            return false;
        }
        AbstractC36439HSu.A1M(this, f2);
        return true;
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public boolean onNestedPreFling(View view, float f, float f2) {
        if (!this.A0B || !A02((int) f, (int) f2)) {
            return false;
        }
        AbstractC36439HSu.A1M(this, f2);
        return true;
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public void onNestedPreScroll(View view, int i, int i2, int[] iArr) {
        C42035JuG c42035JuG;
        C24750yX.A0G(iArr, 3);
        if (this.A0B && A02(i, i2)) {
            if (getChildAt(0) != null && (c42035JuG = this.A0A) != null) {
                int i3 = -i;
                int i4 = -i2;
                View view2 = c42035JuG.A09;
                if (view2 != null) {
                    int left = view2.getLeft() + i3;
                    int top = c42035JuG.A09.getTop() + i4;
                    C42035JuG.A06(c42035JuG, top, i3, i4);
                    View view3 = c42035JuG.A09;
                    if (view3 != null) {
                        int left2 = left - view3.getLeft();
                        int iA0N = AbstractC36435HSq.A0N(c42035JuG.A09, top);
                        iArr[0] = left2 - i3;
                        iArr[1] = iA0N - i4;
                    }
                }
            }
            if (getNestedScrollAxes() != 1 || iArr[1] == 0) {
                return;
            }
            iArr[0] = i;
        }
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public void onNestedScroll(View view, int i, int i2, int i3, int i4) {
        C42035JuG c42035JuG;
        if (!this.A0B || AbstractC36436HSr.A0N(this) == null || (c42035JuG = this.A0A) == null) {
            return;
        }
        int i5 = -i3;
        int i6 = -i4;
        View view2 = c42035JuG.A09;
        if (view2 != null) {
            view2.getLeft();
            C42035JuG.A06(c42035JuG, c42035JuG.A09.getTop() + i6, i5, i6);
        }
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public void onNestedScrollAccepted(View view, View view2, int i) {
        C24750yX.A0I(view, view2);
        this.A0T.A01 = i;
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public boolean onStartNestedScroll(View view, View view2, int i) {
        C42035JuG c42035JuG;
        if (this.A0N) {
            return false;
        }
        this.A0N = true;
        View viewA0N = AbstractC36436HSr.A0N(this);
        if (viewA0N == null || (c42035JuG = this.A0A) == null) {
            return true;
        }
        if (c42035JuG.A08 == null) {
            c42035JuG.A08 = VelocityTracker.obtain();
        }
        c42035JuG.A0D(1);
        c42035JuG.A09 = viewA0N;
        return true;
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public void onStopNestedScroll(View view) {
        C42035JuG c42035JuG;
        C24750yX.A0G(view, 0);
        this.A0T.A01 = 0;
        this.A0N = false;
        View childAt = getChildAt(0);
        if (childAt == null || (c42035JuG = this.A0A) == null) {
            return;
        }
        c42035JuG.A09 = childAt;
        if (c42035JuG.A03 != 2) {
            C42035JuG.A05(c42035JuG, 0.0f);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:68:0x006f  */
    /* JADX WARN: Removed duplicated region for block: B:70:0x0072  */
    /* JADX WARN: Removed duplicated region for block: B:74:0x0079  */
    /* JADX WARN: Removed duplicated region for block: B:84:0x0090  */
    @Override // android.view.View
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public boolean onTouchEvent(MotionEvent motionEvent) {
        boolean z;
        int i;
        InterfaceC44232KtE interfaceC44232KtE;
        C42035JuG c42035JuG;
        int iA05 = C0DX.A05(-2055923303);
        boolean z2 = false;
        C24750yX.A0G(motionEvent, 0);
        boolean z3 = true;
        if (!this.A0F) {
            i = 1011250274;
        } else if (getChildAt(0) == null) {
            z3 = this.A0L;
            i = 2015517471;
        } else {
            if (this.A0B && (c42035JuG = this.A0A) != null) {
                c42035JuG.A0F(motionEvent);
            }
            int iRound = Math.round(motionEvent.getX());
            int iRound2 = Math.round(motionEvent.getY());
            int actionMasked = motionEvent.getActionMasked();
            float f = iRound;
            float f2 = iRound2;
            if (getChildAt(0) == null || f < r6.getLeft() || f > r6.getRight() || f2 < r6.getTop()) {
                z = false;
                if (actionMasked != 0) {
                    z2 = !z;
                } else if (actionMasked != 1) {
                    if (actionMasked == 3) {
                    }
                    if (!z && !this.A0L) {
                        z3 = false;
                    }
                    i = -309754689;
                } else if (this.A0M && !z && (interfaceC44232KtE = this.A08) != null) {
                    interfaceC44232KtE.CIq();
                }
                this.A0M = z2;
                if (!z) {
                    z3 = false;
                }
                i = -309754689;
            } else {
                z = true;
                if (f2 > r6.getBottom()) {
                }
                if (actionMasked != 0) {
                }
                this.A0M = z2;
                if (!z) {
                }
                i = -309754689;
            }
        }
        C0DX.A0B(i, iA05);
        return z3;
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public void requestDisallowInterceptTouchEvent(boolean z) {
        if (this.A0K != z) {
            this.A0K = z;
            super.requestDisallowInterceptTouchEvent(z);
        }
    }

    @Override // android.view.ViewGroup
    public void setOnHierarchyChangeListener(ViewGroup.OnHierarchyChangeListener onHierarchyChangeListener) {
        throw AnonymousClass001.A0q("SlidingViewGroup does not support this currently.");
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public SlidingViewGroup(Context context) {
        this(context, null, 0);
        C24750yX.A0G(context, 1);
    }

    public /* synthetic */ SlidingViewGroup(Context context, AttributeSet attributeSet, int i, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this(context, AbstractC165647oU.A0H(attributeSet, i2), ECK.A01(i2, i));
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public SlidingViewGroup(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
        C24750yX.A0G(context, 1);
    }
}
