package androidx.core.widget;

import android.R;
import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.Canvas;
import android.graphics.Rect;
import android.os.Build;
import android.os.Parcel;
import android.os.Parcelable;
import android.util.AttributeSet;
import android.util.Log;
import android.util.TypedValue;
import android.view.FocusFinder;
import android.view.KeyEvent;
import android.view.MotionEvent;
import android.view.VelocityTracker;
import android.view.View;
import android.view.ViewConfiguration;
import android.view.ViewGroup;
import android.view.animation.AnimationUtils;
import android.widget.EdgeEffect;
import android.widget.FrameLayout;
import android.widget.OverScroller;
import com.facebook.common.dextricks.Constants;
import com.facebook.traffic.monitor.impl.SimpleTrafficTransportMonitor;
import java.util.ArrayList;
import p000X.AbstractC10760Rg;
import p000X.AbstractC22355AkG;
import p000X.AbstractC36435HSq;
import p000X.AbstractC36436HSr;
import p000X.AbstractC36437HSs;
import p000X.AbstractC36438HSt;
import p000X.AbstractC36439HSu;
import p000X.AbstractC94824cH;
import p000X.AnonymousClass001;
import p000X.C07510Be;
import p000X.C07520Bf;
import p000X.C0AH;
import p000X.C0B7;
import p000X.C0DX;
import p000X.C0JV;
import p000X.C0KX;
import p000X.C18O;
import p000X.C37406Hpy;
import p000X.C48760NRu;
import p000X.C5LR;
import p000X.HZZ;
import p000X.InterfaceC09770Mn;
import p000X.InterfaceC44205Ksn;

/* loaded from: classes8.dex */
public class NestedScrollView extends FrameLayout implements C0KX, C0JV, InterfaceC09770Mn {
    public static final float A0T = (float) (Math.log(0.78d) / Math.log(0.9d));
    public static final C37406Hpy A0U = new C37406Hpy();
    public static final int[] A0V = {R.attr.fillViewport};
    public int A00;
    public int A01;
    public int A02;
    public int A03;
    public int A04;
    public int A05;
    public VelocityTracker A06;
    public EdgeEffect A07;
    public EdgeEffect A08;
    public OverScroller A09;
    public C07520Bf A0A;
    public InterfaceC44205Ksn A0B;
    public boolean A0C;
    public boolean A0D;
    public boolean A0E;
    public float A0F;
    public int A0G;
    public long A0H;
    public View A0I;
    public SavedState A0J;
    public boolean A0K;
    public boolean A0L;
    public final float A0M;
    public final Rect A0N;
    public final C07510Be A0O;
    public final HZZ A0P;
    public final C0B7 A0Q;
    public final int[] A0R;
    public final int[] A0S;

    public final class SavedState extends View.BaseSavedState {
        public static final Parcelable.Creator CREATOR = new C48760NRu(16);
        public int A00;

        public String toString() {
            return AbstractC10760Rg.A0J(this.A00, "HorizontalScrollView.SavedState{", Integer.toHexString(System.identityHashCode(this)), " scrollPosition=", "}");
        }

        @Override // android.view.View.BaseSavedState, android.view.AbsSavedState, android.os.Parcelable
        public void writeToParcel(Parcel parcel, int i) {
            super.writeToParcel(parcel, i);
            parcel.writeInt(this.A00);
        }
    }

    public NestedScrollView(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        this.A0N = AbstractC36435HSq.A0Y();
        this.A0L = true;
        this.A0K = false;
        this.A0I = null;
        this.A0D = false;
        this.A0E = true;
        this.A00 = -1;
        this.A0S = new int[2];
        this.A0R = new int[2];
        HZZ hzz = new HZZ(this);
        this.A0P = hzz;
        Context context2 = getContext();
        this.A0A = new C07520Bf(context2, hzz);
        int i2 = Build.VERSION.SDK_INT;
        this.A08 = i2 >= 31 ? C5LR.A02(context, attributeSet) : new EdgeEffect(context);
        this.A07 = i2 >= 31 ? C5LR.A02(context, attributeSet) : new EdgeEffect(context);
        this.A0M = AbstractC36438HSt.A05(context) * 160.0f * 386.0878f * 0.84f;
        this.A09 = new OverScroller(context2);
        setFocusable(true);
        setDescendantFocusability(Constants.LOAD_RESULT_DEX2OAT_TRY_PERIODIC_PGO_COMP_ATTEMPTED);
        setWillNotDraw(false);
        ViewConfiguration viewConfiguration = ViewConfiguration.get(context2);
        this.A05 = viewConfiguration.getScaledTouchSlop();
        this.A04 = viewConfiguration.getScaledMinimumFlingVelocity();
        this.A03 = viewConfiguration.getScaledMaximumFlingVelocity();
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, A0V, i, 0);
        boolean z = typedArrayObtainStyledAttributes.getBoolean(0, false);
        if (z != this.A0C) {
            this.A0C = z;
            requestLayout();
        }
        typedArrayObtainStyledAttributes.recycle();
        this.A0Q = new C0B7();
        this.A0O = new C07510Be(this);
        setNestedScrollingEnabled(true);
        C0AH.A0B(this, A0U);
    }

    /* JADX WARN: Removed duplicated region for block: B:62:0x0046  */
    /* JADX WARN: Removed duplicated region for block: B:75:0x008a  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private int A07(int i, int i2, int i3, boolean z) {
        boolean z2;
        EdgeEffect edgeEffect;
        int i4 = i;
        if (i3 == 1) {
            this.A0O.A07(2, 1);
        }
        int[] iArr = this.A0R;
        int[] iArr2 = this.A0S;
        int i5 = 0;
        C07510Be c07510Be = this.A0O;
        if (c07510Be.A08(iArr, iArr2, 0, i4, i3)) {
            i4 = i - iArr[1];
            i5 = iArr2[1];
        }
        int scrollY = getScrollY();
        int iA0L = A0L();
        int overScrollMode = getOverScrollMode();
        if (overScrollMode == 0 || (overScrollMode == 1 && A0L() > 0)) {
            z2 = z ? false : true;
        }
        boolean z3 = false;
        if (A0F(i4, 0, scrollY, iA0L)) {
            if ((i3 != 0 ? c07510Be.A00 : c07510Be.A01) == null) {
                z3 = true;
            }
        }
        int scrollY2 = getScrollY() - scrollY;
        iArr[1] = 0;
        C07510Be.A02(c07510Be, iArr2, iArr, 0, scrollY2, 0, i4 - scrollY2, i3);
        int i6 = i5 + iArr2[1];
        int i7 = i4 - iArr[1];
        int i8 = scrollY + i7;
        if (i8 < 0) {
            if (z2) {
                AbstractC94824cH.A01(this.A08, AbstractC36436HSr.A04(this, -i7), AbstractC36436HSr.A03(this, i2));
                edgeEffect = this.A07;
                if (!edgeEffect.isFinished()) {
                    edgeEffect.onRelease();
                }
            }
        } else if (i8 > iA0L && z2) {
            AbstractC94824cH.A01(this.A07, AbstractC36436HSr.A04(this, i7), 1.0f - AbstractC36436HSr.A03(this, i2));
            edgeEffect = this.A08;
            if (!edgeEffect.isFinished()) {
            }
        }
        EdgeEffect edgeEffect2 = this.A08;
        if (edgeEffect2.isFinished() && this.A07.isFinished()) {
            if (z3 && i3 == 0) {
                VelocityTracker velocityTracker = this.A06;
                if (velocityTracker != null) {
                    velocityTracker.clear();
                }
            }
            return i6;
        }
        postInvalidateOnAnimation();
        if (i3 == 1) {
            c07510Be.A03(1);
            edgeEffect2.onRelease();
            this.A07.onRelease();
            return i6;
        }
        return i6;
    }

    private int A08(Rect rect) {
        if (getChildCount() != 0) {
            int height = getHeight();
            int scrollY = getScrollY();
            int i = scrollY + height;
            int verticalFadingEdgeLength = getVerticalFadingEdgeLength();
            if (rect.top > 0) {
                scrollY += verticalFadingEdgeLength;
            }
            View childAt = getChildAt(0);
            ViewGroup.MarginLayoutParams marginLayoutParamsA0i = AbstractC36435HSq.A0i(childAt);
            int i2 = i;
            if (rect.bottom < AbstractC36437HSs.A0G(marginLayoutParamsA0i, childAt.getHeight())) {
                i2 = i - verticalFadingEdgeLength;
            }
            int i3 = rect.bottom;
            if (i3 > i2 && rect.top > scrollY) {
                return Math.min(rect.height() > height ? rect.top - scrollY : rect.bottom - i2, (childAt.getBottom() + marginLayoutParamsA0i.bottomMargin) - i);
            }
            if (rect.top < scrollY && i3 < i2) {
                return Math.max(-(rect.height() > height ? i2 - rect.bottom : scrollY - rect.top), -getScrollY());
            }
        }
        return 0;
    }

    private void A09(int i) {
        int iA08;
        int i2 = 0;
        boolean zA1P = AnonymousClass001.A1P(i, 130);
        int height = getHeight();
        Rect rect = this.A0N;
        if (zA1P) {
            rect.top = getScrollY() + height;
            int childCount = getChildCount();
            if (childCount > 0 && rect.top + height > (iA08 = AbstractC36439HSu.A08(this, childCount - 1) + getPaddingBottom())) {
                i2 = iA08 - height;
                rect.top = i2;
            }
        } else {
            int scrollY = getScrollY() - height;
            rect.top = scrollY;
            if (scrollY < 0) {
                rect.top = i2;
            }
        }
        int i3 = rect.top;
        int i4 = i3 + height;
        rect.bottom = i4;
        A0E(i, i3, i4);
    }

    private void A0A(int i, int[] iArr, int i2) {
        int scrollY = getScrollY();
        scrollBy(0, i);
        int scrollY2 = getScrollY() - scrollY;
        if (iArr != null) {
            iArr[1] = iArr[1] + scrollY2;
        }
        C07510Be.A02(this.A0O, null, iArr, 0, scrollY2, 0, i - scrollY2, i2);
    }

    private void A0B(MotionEvent motionEvent) {
        int actionIndex = motionEvent.getActionIndex();
        if (motionEvent.getPointerId(actionIndex) == this.A00) {
            boolean zA1O = AnonymousClass001.A1O(actionIndex);
            this.A01 = (int) motionEvent.getY(zA1O ? 1 : 0);
            this.A00 = motionEvent.getPointerId(zA1O ? 1 : 0);
            VelocityTracker velocityTracker = this.A06;
            if (velocityTracker != null) {
                velocityTracker.clear();
            }
        }
    }

    public static void A0C(NestedScrollView nestedScrollView, int i, int i2, boolean z) {
        if (nestedScrollView.getChildCount() != 0) {
            if (AnimationUtils.currentAnimationTimeMillis() - nestedScrollView.A0H > 250) {
                View childAt = nestedScrollView.getChildAt(0);
                int iA0G = AbstractC36437HSs.A0G(AbstractC36435HSq.A0i(childAt), childAt.getHeight());
                int iA05 = AbstractC36439HSu.A05(nestedScrollView);
                int scrollY = nestedScrollView.getScrollY();
                nestedScrollView.A09.startScroll(nestedScrollView.getScrollX(), scrollY, 0, Math.max(0, Math.min(i2 + scrollY, AbstractC36435HSq.A0F(iA0G, iA05, 0))) - scrollY, 250);
                if (z) {
                    nestedScrollView.A0O.A07(2, 1);
                } else {
                    nestedScrollView.A0O.A03(1);
                }
                nestedScrollView.A02 = nestedScrollView.getScrollY();
                nestedScrollView.postInvalidateOnAnimation();
            } else {
                OverScroller overScroller = nestedScrollView.A09;
                if (!overScroller.isFinished()) {
                    overScroller.abortAnimation();
                    nestedScrollView.A0O.A03(1);
                }
                nestedScrollView.scrollBy(i, i2);
            }
            nestedScrollView.A0H = AnimationUtils.currentAnimationTimeMillis();
        }
    }

    private boolean A0D(int i) {
        View viewFindFocus = findFocus();
        if (viewFindFocus == this) {
            viewFindFocus = null;
        }
        View viewFindNextFocus = FocusFinder.getInstance().findNextFocus(this, viewFindFocus, i);
        int iA05 = (int) (AbstractC36435HSq.A05(this) * 0.5f);
        if (viewFindNextFocus == null || !A0H(viewFindNextFocus, iA05, getHeight())) {
            if (i == 33) {
                if (getScrollY() < iA05) {
                    iA05 = getScrollY();
                }
            } else if (i == 130 && getChildCount() > 0) {
                iA05 = Math.min(AbstractC36439HSu.A08(this, 0) - AbstractC36436HSr.A0B(this, getScrollY() + getHeight()), iA05);
            }
            if (iA05 == 0) {
                return false;
            }
            if (i != 130) {
                iA05 = -iA05;
            }
            A07(iA05, 0, 1, true);
        } else {
            Rect rect = this.A0N;
            viewFindNextFocus.getDrawingRect(rect);
            offsetDescendantRectToMyCoords(viewFindNextFocus, rect);
            A07(A08(rect), 0, 1, true);
            viewFindNextFocus.requestFocus(i);
        }
        if (viewFindFocus != null && viewFindFocus.isFocused() && (!A0H(viewFindFocus, 0, getHeight()))) {
            int descendantFocusability = getDescendantFocusability();
            setDescendantFocusability(131072);
            requestFocus();
            setDescendantFocusability(descendantFocusability);
        }
        return true;
    }

    /* JADX WARN: Removed duplicated region for block: B:59:0x003f  */
    /* JADX WARN: Removed duplicated region for block: B:69:0x0055  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private boolean A0E(int i, int i2, int i3) {
        int height = getHeight();
        int scrollY = getScrollY();
        int i4 = height + scrollY;
        boolean z = false;
        boolean zA1P = AnonymousClass001.A1P(i, 33);
        ArrayList<View> focusables = getFocusables(2);
        int size = focusables.size();
        View view = null;
        boolean z2 = false;
        for (int i5 = 0; i5 < size; i5++) {
            View view2 = focusables.get(i5);
            int top = view2.getTop();
            int bottom = view2.getBottom();
            if (i2 < bottom && top < i3) {
                if (i2 < top) {
                    boolean z3 = bottom < i3;
                    if (view == null) {
                        view = view2;
                        z2 = z3;
                    } else {
                        boolean z4 = !zA1P ? bottom <= view.getBottom() : top >= view.getTop();
                        if (z2) {
                            if (z3) {
                                if (z4) {
                                    view = view2;
                                }
                            }
                        } else if (z3) {
                            view = view2;
                            z2 = true;
                        }
                    }
                }
            }
        }
        if (view == null) {
            view = this;
        }
        if (i2 < scrollY || i3 > i4) {
            int i6 = i3 - i4;
            if (zA1P) {
                i6 = i2 - scrollY;
            }
            A07(i6, 0, 1, true);
            z = true;
        }
        if (view != findFocus()) {
            view.requestFocus(i);
        }
        return z;
    }

    private boolean A0F(int i, int i2, int i3, int i4) {
        boolean z;
        boolean z2;
        int i5 = i2;
        getOverScrollMode();
        computeHorizontalScrollRange();
        computeHorizontalScrollExtent();
        computeVerticalScrollRange();
        computeVerticalScrollExtent();
        int i6 = i3 + i;
        if (i2 > 0 || i2 < 0) {
            i5 = 0;
            z = true;
        } else {
            z = false;
        }
        if (i6 > i4) {
            i6 = i4;
        } else {
            if (i6 >= 0) {
                z2 = false;
                onOverScrolled(i5, i6, z, z2);
                return !z || z2;
            }
            i6 = 0;
        }
        z2 = true;
        if (this.A0O.A00 == null) {
            this.A09.springBack(i5, i6, 0, 0, 0, A0L());
        }
        onOverScrolled(i5, i6, z, z2);
        if (z) {
        }
    }

    private boolean A0G(MotionEvent motionEvent) {
        boolean z;
        EdgeEffect edgeEffect = this.A08;
        if (AbstractC94824cH.A00(edgeEffect) != 0.0f) {
            AbstractC94824cH.A01(edgeEffect, 0.0f, AbstractC36436HSr.A03(this, motionEvent.getX()));
            z = true;
        } else {
            z = false;
        }
        EdgeEffect edgeEffect2 = this.A07;
        if (AbstractC94824cH.A00(edgeEffect2) == 0.0f) {
            return z;
        }
        AbstractC94824cH.A01(edgeEffect2, 0.0f, 1.0f - AbstractC36436HSr.A03(this, motionEvent.getX()));
        return true;
    }

    private boolean A0H(View view, int i, int i2) {
        Rect rect = this.A0N;
        view.getDrawingRect(rect);
        offsetDescendantRectToMyCoords(view, rect);
        return rect.bottom + i >= getScrollY() && rect.top - i <= getScrollY() + i2;
    }

    public static boolean A0I(View view, View view2) {
        if (view != view2) {
            Object parent = view.getParent();
            if (!(parent instanceof ViewGroup) || !A0I((View) parent, view2)) {
                return false;
            }
        }
        return true;
    }

    private boolean A0J(EdgeEffect edgeEffect, int i) {
        if (i > 0) {
            return true;
        }
        float fA00 = AbstractC94824cH.A00(edgeEffect) * AbstractC36435HSq.A05(this);
        float fAbs = Math.abs(-i) * 0.35f;
        float f = this.A0M * 0.015f;
        double dLog = Math.log(fAbs / f);
        double d = A0T;
        return ((float) (((double) f) * Math.exp((d / (d - 1.0d)) * dLog))) < fA00;
    }

    public float A0K() {
        float f = this.A0F;
        if (f != 0.0f) {
            return f;
        }
        TypedValue typedValueA0g = AbstractC36435HSq.A0g();
        Context context = getContext();
        if (!context.getTheme().resolveAttribute(R.attr.listPreferredItemHeight, typedValueA0g, true)) {
            throw AnonymousClass001.A0P("Expected theme to define listPreferredItemHeight.");
        }
        float dimension = typedValueA0g.getDimension(C18O.A08(context));
        this.A0F = dimension;
        return dimension;
    }

    public int A0L() {
        if (getChildCount() <= 0) {
            return 0;
        }
        View childAt = getChildAt(0);
        return AbstractC36435HSq.A0F(AbstractC36437HSs.A0G(AbstractC36435HSq.A0i(childAt), childAt.getHeight()), AbstractC36439HSu.A05(this), 0);
    }

    public void A0M(int i) {
        if (getChildCount() > 0) {
            this.A09.fling(getScrollX(), getScrollY(), 0, i, 0, 0, Integer.MIN_VALUE, Integer.MAX_VALUE, 0, 0);
            this.A0O.A07(2, 1);
            this.A02 = getScrollY();
            postInvalidateOnAnimation();
        }
    }

    public boolean A0N(int i) {
        int childCount;
        boolean zA1P = AnonymousClass001.A1P(i, 130);
        int height = getHeight();
        Rect rect = this.A0N;
        rect.top = 0;
        rect.bottom = height;
        if (zA1P && (childCount = getChildCount()) > 0) {
            int iA08 = AbstractC36439HSu.A08(this, childCount - 1) + getPaddingBottom();
            rect.bottom = iA08;
            rect.top = iA08 - height;
        }
        return A0E(i, rect.top, rect.bottom);
    }

    public boolean A0O(KeyEvent keyEvent) {
        this.A0N.setEmpty();
        boolean z = false;
        if (getChildCount() > 0) {
            View childAt = getChildAt(0);
            if (AbstractC36437HSs.A0G(AbstractC36435HSq.A0i(childAt), childAt.getHeight()) > AbstractC36439HSu.A05(this)) {
                z = true;
            }
        }
        int i = 130;
        if (!z) {
            if (!isFocused() || keyEvent.getKeyCode() == 4) {
                return false;
            }
            View viewFindFocus = findFocus();
            if (viewFindFocus == this) {
                viewFindFocus = null;
            }
            View viewFindNextFocus = FocusFinder.getInstance().findNextFocus(this, viewFindFocus, 130);
            return (viewFindNextFocus == null || viewFindNextFocus == this || !viewFindNextFocus.requestFocus(130)) ? false : true;
        }
        if (keyEvent.getAction() != 0) {
            return false;
        }
        int keyCode = keyEvent.getKeyCode();
        if (keyCode != 19) {
            if (keyCode != 20) {
                if (keyCode != 62) {
                    if (keyCode != 92) {
                        if (keyCode != 93) {
                            if (keyCode == 122) {
                                A09(33);
                                return false;
                            }
                            if (keyCode != 123) {
                                return false;
                            }
                        }
                    }
                } else if (keyEvent.isShiftPressed()) {
                    i = 33;
                }
                A09(i);
                return false;
            }
            if (!keyEvent.isAltPressed()) {
                return A0D(130);
            }
            return A0N(130);
        }
        if (!keyEvent.isAltPressed()) {
            return A0D(33);
        }
        return A0N(33);
    }

    @Override // p000X.InterfaceC09240Jp
    public void CGz(View view, int[] iArr, int i, int i2, int i3) {
        this.A0O.A08(iArr, null, i, i2, i3);
    }

    @Override // p000X.InterfaceC09240Jp
    public void CH0(View view, int i, int i2, int i3, int i4, int i5) {
        A0A(i4, null, i5);
    }

    @Override // p000X.C0KX
    public void CH1(View view, int[] iArr, int i, int i2, int i3, int i4, int i5) {
        A0A(i4, iArr, i5);
    }

    @Override // p000X.InterfaceC09240Jp
    public void CH2(View view, View view2, int i, int i2) {
        C0B7 c0b7 = this.A0Q;
        if (i2 == 1) {
            c0b7.A00 = i;
        } else {
            c0b7.A01 = i;
        }
        this.A0O.A07(2, i2);
    }

    @Override // p000X.InterfaceC09240Jp
    public boolean CW0(View view, View view2, int i, int i2) {
        return (i & 2) != 0;
    }

    @Override // p000X.InterfaceC09240Jp
    public void CX3(View view, int i) {
        C0B7 c0b7 = this.A0Q;
        if (i == 1) {
            c0b7.A00 = 0;
        } else {
            c0b7.A01 = 0;
        }
        this.A0O.A03(i);
    }

    @Override // android.view.ViewGroup
    public void addView(View view, int i, ViewGroup.LayoutParams layoutParams) {
        if (getChildCount() > 0) {
            throw AnonymousClass001.A0P("ScrollView can host only one direct child");
        }
        super.addView(view, i, layoutParams);
    }

    @Override // android.view.View
    public int computeHorizontalScrollExtent() {
        return super.computeHorizontalScrollExtent();
    }

    @Override // android.view.View
    public int computeHorizontalScrollOffset() {
        return super.computeHorizontalScrollOffset();
    }

    @Override // android.view.View
    public int computeHorizontalScrollRange() {
        return super.computeHorizontalScrollRange();
    }

    /* JADX WARN: Removed duplicated region for block: B:50:0x003c  */
    @Override // android.view.View
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void computeScroll() {
        EdgeEffect edgeEffect;
        float f;
        float f2;
        int iA0A;
        OverScroller overScroller = this.A09;
        if (overScroller.isFinished()) {
            return;
        }
        overScroller.computeScrollOffset();
        int currY = overScroller.getCurrY();
        int i = currY - this.A02;
        int height = getHeight();
        if (i > 0) {
            edgeEffect = this.A08;
            if (AbstractC94824cH.A00(edgeEffect) != 0.0f) {
                f2 = ((-i) * 4.0f) / height;
                f = -height;
                iA0A = AbstractC36435HSq.A0A(f / 4.0f, AbstractC94824cH.A01(edgeEffect, f2, 0.5f));
                if (iA0A != i) {
                    edgeEffect.finish();
                }
                i -= iA0A;
            }
        } else if (i < 0) {
            edgeEffect = this.A07;
            if (AbstractC94824cH.A00(edgeEffect) != 0.0f) {
                f = height;
                f2 = (i * 4.0f) / f;
                iA0A = AbstractC36435HSq.A0A(f / 4.0f, AbstractC94824cH.A01(edgeEffect, f2, 0.5f));
                if (iA0A != i) {
                }
                i -= iA0A;
            }
        }
        this.A02 = currY;
        int[] iArr = this.A0R;
        iArr[1] = 0;
        C07510Be c07510Be = this.A0O;
        c07510Be.A08(iArr, null, 0, i, 1);
        int i2 = i - iArr[1];
        int iA0L = A0L();
        if (i2 != 0) {
            int scrollY = getScrollY();
            A0F(i2, getScrollX(), scrollY, iA0L);
            int scrollY2 = getScrollY() - scrollY;
            int i3 = i2 - scrollY2;
            iArr[1] = 0;
            C07510Be.A02(c07510Be, this.A0S, iArr, 0, scrollY2, 0, i3, 1);
            int i4 = i3 - iArr[1];
            if (i4 != 0) {
                int overScrollMode = getOverScrollMode();
                if (overScrollMode == 0 || (overScrollMode == 1 && iA0L > 0)) {
                    EdgeEffect edgeEffect2 = i4 < 0 ? this.A08 : this.A07;
                    if (edgeEffect2.isFinished()) {
                        edgeEffect2.onAbsorb((int) overScroller.getCurrVelocity());
                    }
                }
                overScroller.abortAnimation();
                c07510Be.A03(1);
            }
        }
        if (overScroller.isFinished()) {
            c07510Be.A03(1);
        } else {
            postInvalidateOnAnimation();
        }
    }

    @Override // android.view.View
    public int computeVerticalScrollExtent() {
        return super.computeVerticalScrollExtent();
    }

    @Override // android.view.View
    public int computeVerticalScrollOffset() {
        return Math.max(0, super.computeVerticalScrollOffset());
    }

    @Override // android.view.View
    public int computeVerticalScrollRange() {
        int childCount = getChildCount();
        int iA0F = AbstractC36438HSt.A0F(this) - getPaddingTop();
        if (childCount == 0) {
            return iA0F;
        }
        int iA08 = AbstractC36439HSu.A08(this, 0);
        int scrollY = getScrollY();
        int iA0F2 = AbstractC36435HSq.A0F(iA08, iA0F, 0);
        return scrollY < 0 ? iA08 - scrollY : scrollY > iA0F2 ? iA08 + (scrollY - iA0F2) : iA08;
    }

    @Override // android.view.ViewGroup, android.view.View
    public boolean dispatchKeyEvent(KeyEvent keyEvent) {
        return super.dispatchKeyEvent(keyEvent) || A0O(keyEvent);
    }

    @Override // android.view.View
    public boolean dispatchNestedFling(float f, float f2, boolean z) {
        return this.A0O.A06(f, f2, z);
    }

    @Override // android.view.View
    public boolean dispatchNestedPreFling(float f, float f2) {
        return this.A0O.A05(f, f2);
    }

    @Override // android.view.View
    public boolean dispatchNestedPreScroll(int i, int i2, int[] iArr, int[] iArr2) {
        return this.A0O.A08(iArr, iArr2, i, i2, 0);
    }

    @Override // android.view.View
    public boolean dispatchNestedScroll(int i, int i2, int i3, int i4, int[] iArr) {
        return C07510Be.A02(this.A0O, iArr, null, i, i2, i3, i4, 0);
    }

    @Override // android.view.View
    public void draw(Canvas canvas) {
        int paddingLeft;
        super.draw(canvas);
        int scrollY = getScrollY();
        EdgeEffect edgeEffect = this.A08;
        int paddingLeft2 = 0;
        if (!edgeEffect.isFinished()) {
            int iSave = canvas.save();
            int width = getWidth();
            int height = getHeight();
            int iMin = Math.min(0, scrollY);
            if (getClipToPadding()) {
                width -= AbstractC36438HSt.A0D(this);
                paddingLeft = getPaddingLeft();
            } else {
                paddingLeft = 0;
            }
            if (getClipToPadding()) {
                height -= AbstractC36438HSt.A0H(this);
                iMin += getPaddingTop();
            }
            canvas.translate(paddingLeft, iMin);
            edgeEffect.setSize(width, height);
            if (edgeEffect.draw(canvas)) {
                postInvalidateOnAnimation();
            }
            canvas.restoreToCount(iSave);
        }
        EdgeEffect edgeEffect2 = this.A07;
        if (edgeEffect2.isFinished()) {
            return;
        }
        int iSave2 = canvas.save();
        int width2 = getWidth();
        int height2 = getHeight();
        int iMax = Math.max(A0L(), scrollY) + height2;
        if (getClipToPadding()) {
            width2 -= AbstractC36438HSt.A0D(this);
            paddingLeft2 = 0 + getPaddingLeft();
        }
        if (getClipToPadding()) {
            height2 -= AbstractC36438HSt.A0H(this);
            iMax = AbstractC36436HSr.A0B(this, iMax);
        }
        canvas.translate(paddingLeft2 - width2, iMax);
        canvas.rotate(180.0f, width2, 0.0f);
        edgeEffect2.setSize(width2, height2);
        if (edgeEffect2.draw(canvas)) {
            postInvalidateOnAnimation();
        }
        canvas.restoreToCount(iSave2);
    }

    @Override // android.view.View
    public float getBottomFadingEdgeStrength() {
        if (getChildCount() == 0) {
            return 0.0f;
        }
        View viewA0N = AbstractC36436HSr.A0N(this);
        ViewGroup.MarginLayoutParams marginLayoutParamsA0i = AbstractC36435HSq.A0i(viewA0N);
        int verticalFadingEdgeLength = getVerticalFadingEdgeLength();
        int bottom = ((viewA0N.getBottom() + marginLayoutParamsA0i.bottomMargin) - getScrollY()) - AbstractC36438HSt.A0F(this);
        if (bottom < verticalFadingEdgeLength) {
            return bottom / verticalFadingEdgeLength;
        }
        return 1.0f;
    }

    @Override // android.view.ViewGroup
    public int getNestedScrollAxes() {
        C0B7 c0b7 = this.A0Q;
        return c0b7.A01 | c0b7.A00;
    }

    @Override // android.view.View
    public float getTopFadingEdgeStrength() {
        if (getChildCount() == 0) {
            return 0.0f;
        }
        int verticalFadingEdgeLength = getVerticalFadingEdgeLength();
        int scrollY = getScrollY();
        if (scrollY < verticalFadingEdgeLength) {
            return scrollY / verticalFadingEdgeLength;
        }
        return 1.0f;
    }

    @Override // android.view.View
    public boolean hasNestedScrollingParent() {
        return this.A0O.A01 != null;
    }

    @Override // android.view.View
    public boolean isNestedScrollingEnabled() {
        return this.A0O.A02;
    }

    @Override // android.view.ViewGroup
    public void measureChild(View view, int i, int i2) {
        view.measure(ViewGroup.getChildMeasureSpec(i, AbstractC36438HSt.A0D(this), view.getLayoutParams().width), View.MeasureSpec.makeMeasureSpec(0, 0));
    }

    @Override // android.view.ViewGroup
    public void measureChildWithMargins(View view, int i, int i2, int i3, int i4) {
        int iA06 = C0DX.A06(-1177636964);
        ViewGroup.MarginLayoutParams marginLayoutParamsA0i = AbstractC36435HSq.A0i(view);
        AbstractC36436HSr.A1A(view, marginLayoutParamsA0i.topMargin + marginLayoutParamsA0i.bottomMargin, 0, ViewGroup.getChildMeasureSpec(i, AbstractC36437HSs.A0H(marginLayoutParamsA0i, AbstractC36438HSt.A0D(this)) + i2, ((ViewGroup.LayoutParams) marginLayoutParamsA0i).width));
        C0DX.A0C(-494415307, iA06);
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onAttachedToWindow() {
        int iA06 = C0DX.A06(-435033462);
        super.onAttachedToWindow();
        this.A0K = false;
        C0DX.A0C(-1278200131, iA06);
    }

    @Override // android.view.View
    public boolean onGenericMotionEvent(MotionEvent motionEvent) {
        float axisValue;
        int iA0M;
        int i;
        if (motionEvent.getAction() == 8 && !this.A0D) {
            if (AnonymousClass001.A1P(motionEvent.getSource() & 2, 2)) {
                i = 9;
                axisValue = motionEvent.getAxisValue(9);
                iA0M = AbstractC36435HSq.A0K(motionEvent);
            } else if ((motionEvent.getSource() & 4194304) == 4194304) {
                axisValue = motionEvent.getAxisValue(26);
                iA0M = AbstractC36435HSq.A0M(this);
                i = 26;
            }
            if (axisValue != 0.0f) {
                A07(-((int) (axisValue * A0K())), iA0M, 1, AnonymousClass001.A1P(motionEvent.getSource() & 8194, 8194));
                this.A0A.A03(motionEvent, i);
                return true;
            }
        }
        return false;
    }

    /* JADX WARN: Removed duplicated region for block: B:126:0x00fc  */
    /* JADX WARN: Removed duplicated region for block: B:99:0x0069  */
    @Override // android.view.ViewGroup
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public boolean onInterceptTouchEvent(MotionEvent motionEvent) {
        int action = motionEvent.getAction();
        boolean z = true;
        if (action == 2 && this.A0D) {
            return true;
        }
        int i = action & 255;
        if (i == 0) {
            int iA0L = AbstractC36435HSq.A0L(motionEvent);
            int iA0K = AbstractC36435HSq.A0K(motionEvent);
            if (getChildCount() > 0) {
                int scrollY = getScrollY();
                View childAt = getChildAt(0);
                if (iA0L < childAt.getTop() - scrollY || iA0L >= childAt.getBottom() - scrollY || iA0K < childAt.getLeft() || iA0K >= childAt.getRight()) {
                    if (!A0G(motionEvent) && this.A09.isFinished()) {
                        z = false;
                    }
                    this.A0D = z;
                    VelocityTracker velocityTracker = this.A06;
                    if (velocityTracker != null) {
                        velocityTracker.recycle();
                        this.A06 = null;
                    }
                } else {
                    this.A01 = iA0L;
                    this.A00 = motionEvent.getPointerId(0);
                    VelocityTracker velocityTracker2 = this.A06;
                    if (velocityTracker2 == null) {
                        this.A06 = VelocityTracker.obtain();
                    } else {
                        velocityTracker2.clear();
                    }
                    this.A06.addMovement(motionEvent);
                    OverScroller overScroller = this.A09;
                    overScroller.computeScrollOffset();
                    if (!A0G(motionEvent) && overScroller.isFinished()) {
                        z = false;
                    }
                    this.A0D = z;
                    this.A0O.A07(2, 0);
                }
            }
        } else if (i == 1) {
            this.A0D = false;
            this.A00 = -1;
            VelocityTracker velocityTracker3 = this.A06;
            if (velocityTracker3 != null) {
                velocityTracker3.recycle();
                this.A06 = null;
            }
            if (this.A09.springBack(getScrollX(), getScrollY(), 0, 0, 0, A0L())) {
                postInvalidateOnAnimation();
            }
            this.A0O.A03(0);
        } else if (i == 2) {
            int i2 = this.A00;
            if (i2 != -1) {
                int iFindPointerIndex = motionEvent.findPointerIndex(i2);
                if (iFindPointerIndex == -1) {
                    Log.e("NestedScrollView", AbstractC10760Rg.A0i("Invalid pointerId=", " in onInterceptTouchEvent", i2));
                } else {
                    int y = (int) motionEvent.getY(iFindPointerIndex);
                    if (AbstractC36435HSq.A0D(y, this.A01) > this.A05 && (getNestedScrollAxes() & 2) == 0) {
                        this.A0D = true;
                        this.A01 = y;
                        VelocityTracker velocityTrackerObtain = this.A06;
                        if (velocityTrackerObtain == null) {
                            velocityTrackerObtain = VelocityTracker.obtain();
                            this.A06 = velocityTrackerObtain;
                        }
                        velocityTrackerObtain.addMovement(motionEvent);
                        this.A0G = 0;
                        AbstractC36438HSt.A1D(this, true);
                    }
                }
            }
        } else if (i != 3) {
            if (i == 6) {
                A0B(motionEvent);
            }
        }
        return this.A0D;
    }

    @Override // android.widget.FrameLayout, android.view.ViewGroup, android.view.View
    public void onLayout(boolean z, int i, int i2, int i3, int i4) {
        super.onLayout(z, i, i2, i3, i4);
        int iA0G = 0;
        this.A0L = false;
        View view = this.A0I;
        if (view != null && A0I(view, this)) {
            View view2 = this.A0I;
            Rect rect = this.A0N;
            view2.getDrawingRect(rect);
            offsetDescendantRectToMyCoords(view2, rect);
            int iA08 = A08(rect);
            if (iA08 != 0) {
                scrollBy(0, iA08);
            }
        }
        this.A0I = null;
        if (!this.A0K) {
            if (this.A0J != null) {
                scrollTo(getScrollX(), this.A0J.A00);
                this.A0J = null;
            }
            if (getChildCount() > 0) {
                View childAt = getChildAt(0);
                iA0G = AbstractC36437HSs.A0G(AbstractC36435HSq.A0i(childAt), childAt.getMeasuredHeight());
            }
            int iA0I = AbstractC36438HSt.A0I(this, i4 - i2);
            int scrollY = getScrollY();
            int i5 = scrollY;
            if (iA0I >= iA0G || scrollY < 0) {
                i5 = 0;
            } else if (iA0I + scrollY > iA0G) {
                i5 = iA0G - iA0I;
            }
            if (i5 != scrollY) {
                scrollTo(getScrollX(), i5);
            }
        }
        scrollTo(getScrollX(), getScrollY());
        this.A0K = true;
    }

    @Override // android.widget.FrameLayout, android.view.View
    public void onMeasure(int i, int i2) {
        super.onMeasure(i, i2);
        if (!this.A0C || View.MeasureSpec.getMode(i2) == 0 || getChildCount() <= 0) {
            return;
        }
        View viewA0N = AbstractC36436HSr.A0N(this);
        ViewGroup.MarginLayoutParams marginLayoutParamsA0i = AbstractC36435HSq.A0i(viewA0N);
        int measuredHeight = viewA0N.getMeasuredHeight();
        int iA0I = (AbstractC36438HSt.A0I(this, getMeasuredHeight()) - marginLayoutParamsA0i.topMargin) - marginLayoutParamsA0i.bottomMargin;
        if (measuredHeight < iA0I) {
            viewA0N.measure(ViewGroup.getChildMeasureSpec(i, AbstractC36437HSs.A0H(marginLayoutParamsA0i, AbstractC36438HSt.A0D(this)), ((ViewGroup.LayoutParams) marginLayoutParamsA0i).width), AbstractC22355AkG.A00(iA0I));
        }
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public boolean onNestedFling(View view, float f, float f2, boolean z) {
        if (z) {
            return false;
        }
        dispatchNestedFling(0.0f, f2, true);
        A0M((int) f2);
        return true;
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public boolean onNestedPreFling(View view, float f, float f2) {
        return this.A0O.A05(f, f2);
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public void onNestedPreScroll(View view, int i, int i2, int[] iArr) {
        CGz(view, iArr, i, i2, 0);
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public void onNestedScroll(View view, int i, int i2, int i3, int i4) {
        A0A(i4, null, 0);
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public void onNestedScrollAccepted(View view, View view2, int i) {
        CH2(view, view2, i, 0);
    }

    @Override // android.view.View
    public void onOverScrolled(int i, int i2, boolean z, boolean z2) {
        super.scrollTo(i, i2);
    }

    @Override // android.view.ViewGroup
    public boolean onRequestFocusInDescendants(int i, Rect rect) {
        if (i == 2) {
            i = 130;
        } else if (i == 1) {
            i = 33;
        }
        FocusFinder focusFinder = FocusFinder.getInstance();
        View viewFindNextFocus = rect == null ? focusFinder.findNextFocus(this, null, i) : focusFinder.findNextFocusFromRect(this, rect, i);
        if (viewFindNextFocus == null || (!A0H(viewFindNextFocus, 0, getHeight()))) {
            return false;
        }
        return viewFindNextFocus.requestFocus(i, rect);
    }

    @Override // android.view.View
    public void onRestoreInstanceState(Parcelable parcelable) {
        if (!(parcelable instanceof SavedState)) {
            super.onRestoreInstanceState(parcelable);
            return;
        }
        SavedState savedState = (SavedState) parcelable;
        super.onRestoreInstanceState(savedState.getSuperState());
        this.A0J = savedState;
        requestLayout();
    }

    @Override // android.view.View
    public Parcelable onSaveInstanceState() {
        SavedState savedState = new SavedState(super.onSaveInstanceState());
        savedState.A00 = getScrollY();
        return savedState;
    }

    @Override // android.view.View
    public void onScrollChanged(int i, int i2, int i3, int i4) {
        super.onScrollChanged(i, i2, i3, i4);
        InterfaceC44205Ksn interfaceC44205Ksn = this.A0B;
        if (interfaceC44205Ksn != null) {
            interfaceC44205Ksn.CRr(this, i2, i4);
        }
    }

    @Override // android.view.View
    public void onSizeChanged(int i, int i2, int i3, int i4) {
        int i5;
        int iA06 = C0DX.A06(-901040595);
        super.onSizeChanged(i, i2, i3, i4);
        View viewFindFocus = findFocus();
        if (viewFindFocus == null || this == viewFindFocus) {
            i5 = -1691735934;
        } else {
            if (A0H(viewFindFocus, 0, i4)) {
                Rect rect = this.A0N;
                viewFindFocus.getDrawingRect(rect);
                offsetDescendantRectToMyCoords(viewFindFocus, rect);
                int iA08 = A08(rect);
                if (iA08 != 0) {
                    if (this.A0E) {
                        A0C(this, 0, iA08, false);
                    } else {
                        scrollBy(0, iA08);
                    }
                }
            }
            i5 = 485153778;
        }
        C0DX.A0C(i5, iA06);
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public boolean onStartNestedScroll(View view, View view2, int i) {
        return (i & 2) != 0;
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public void onStopNestedScroll(View view) {
        CX3(view, 0);
    }

    /* JADX WARN: Removed duplicated region for block: B:125:0x00c1  */
    /* JADX WARN: Removed duplicated region for block: B:128:0x00c9  */
    /* JADX WARN: Removed duplicated region for block: B:133:0x00d9 A[PHI: r9
      0x00d9: PHI (r9v3 int) = (r9v2 int), (r9v4 int), (r9v5 int) binds: [B:127:0x00c7, B:134:0x00ec, B:132:0x00d8] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:148:0x0136  */
    /* JADX WARN: Removed duplicated region for block: B:162:0x0179  */
    @Override // android.view.View
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public boolean onTouchEvent(MotionEvent motionEvent) {
        VelocityTracker velocityTracker;
        int iA0A;
        int iA05 = C0DX.A05(-2134087325);
        if (this.A06 == null) {
            this.A06 = VelocityTracker.obtain();
        }
        int actionMasked = motionEvent.getActionMasked();
        if (actionMasked == 0) {
            this.A0G = 0;
        }
        MotionEvent motionEventObtain = MotionEvent.obtain(motionEvent);
        motionEventObtain.offsetLocation(0.0f, this.A0G);
        if (actionMasked != 0) {
            if (actionMasked == 1) {
                VelocityTracker velocityTracker2 = this.A06;
                velocityTracker2.computeCurrentVelocity(SimpleTrafficTransportMonitor.INSTANCE_KEY_CACHE_SIZE, this.A03);
                int yVelocity = (int) velocityTracker2.getYVelocity(this.A00);
                if (Math.abs(yVelocity) >= this.A04) {
                    EdgeEffect edgeEffect = this.A08;
                    if (AbstractC94824cH.A00(edgeEffect) != 0.0f) {
                        if (!A0J(edgeEffect, yVelocity)) {
                            yVelocity = -yVelocity;
                            A0M(yVelocity);
                        }
                        edgeEffect.onAbsorb(yVelocity);
                    } else {
                        edgeEffect = this.A07;
                        yVelocity = -yVelocity;
                        if (AbstractC94824cH.A00(edgeEffect) == 0.0f) {
                            float f = yVelocity;
                            if (!this.A0O.A05(0.0f, f)) {
                                dispatchNestedFling(0.0f, f, true);
                            }
                        } else if (A0J(edgeEffect, yVelocity)) {
                            edgeEffect.onAbsorb(yVelocity);
                        }
                        A0M(yVelocity);
                    }
                }
                this.A00 = -1;
                this.A0D = false;
                velocityTracker = this.A06;
                if (velocityTracker != null) {
                }
                this.A0O.A03(0);
                this.A08.onRelease();
                this.A07.onRelease();
            } else if (actionMasked == 2) {
                int iFindPointerIndex = motionEvent.findPointerIndex(this.A00);
                if (iFindPointerIndex == -1) {
                    Log.e("NestedScrollView", AbstractC10760Rg.A0i("Invalid pointerId=", " in onTouchEvent", this.A00));
                } else {
                    int y = (int) motionEvent.getY(iFindPointerIndex);
                    int i = this.A01 - y;
                    float fA03 = AbstractC36436HSr.A03(this, motionEvent.getX(iFindPointerIndex));
                    float fA04 = AbstractC36436HSr.A04(this, i);
                    EdgeEffect edgeEffect2 = this.A08;
                    float fA01 = 0.0f;
                    if (AbstractC94824cH.A00(edgeEffect2) != 0.0f) {
                        fA01 = -AbstractC94824cH.A01(edgeEffect2, -fA04, fA03);
                    } else {
                        edgeEffect2 = this.A07;
                        if (AbstractC94824cH.A00(edgeEffect2) != 0.0f) {
                            fA01 = AbstractC94824cH.A01(edgeEffect2, fA04, 1.0f - fA03);
                        }
                        iA0A = AbstractC36435HSq.A0A(fA01, AbstractC36435HSq.A05(this));
                        if (iA0A != 0) {
                            invalidate();
                        }
                        int i2 = i - iA0A;
                        if (this.A0D) {
                            int iAbs = Math.abs(i2);
                            int i3 = this.A05;
                            if (iAbs > i3) {
                                AbstractC36438HSt.A1D(this, true);
                                this.A0D = true;
                                i2 = i2 > 0 ? i2 - i3 : i2 + i3;
                                int iA07 = A07(i2, (int) motionEvent.getX(iFindPointerIndex), 0, false);
                                this.A01 = y - iA07;
                                this.A0G += iA07;
                            }
                        } else {
                            int iA072 = A07(i2, (int) motionEvent.getX(iFindPointerIndex), 0, false);
                            this.A01 = y - iA072;
                            this.A0G += iA072;
                        }
                    }
                    if (AbstractC94824cH.A00(edgeEffect2) == 0.0f) {
                        edgeEffect2.onRelease();
                    }
                    iA0A = AbstractC36435HSq.A0A(fA01, AbstractC36435HSq.A05(this));
                    if (iA0A != 0) {
                    }
                    int i22 = i - iA0A;
                    if (this.A0D) {
                    }
                }
            } else if (actionMasked == 3) {
                if (this.A0D && getChildCount() > 0) {
                    if (this.A09.springBack(getScrollX(), getScrollY(), 0, 0, 0, A0L())) {
                        postInvalidateOnAnimation();
                    }
                }
                this.A00 = -1;
                this.A0D = false;
                velocityTracker = this.A06;
                if (velocityTracker != null) {
                    velocityTracker.recycle();
                    this.A06 = null;
                }
                this.A0O.A03(0);
                this.A08.onRelease();
                this.A07.onRelease();
            } else if (actionMasked == 5) {
                int actionIndex = motionEvent.getActionIndex();
                this.A01 = (int) motionEvent.getY(actionIndex);
                this.A00 = motionEvent.getPointerId(actionIndex);
            } else if (actionMasked == 6) {
                A0B(motionEvent);
                this.A01 = (int) motionEvent.getY(motionEvent.findPointerIndex(this.A00));
            }
        } else {
            if (getChildCount() == 0) {
                C0DX.A0B(-762310293, iA05);
                return false;
            }
            if (this.A0D) {
                AbstractC36438HSt.A1D(this, true);
            }
            OverScroller overScroller = this.A09;
            if (!overScroller.isFinished()) {
                overScroller.abortAnimation();
                this.A0O.A03(1);
            }
            int iA0L = AbstractC36435HSq.A0L(motionEvent);
            int pointerId = motionEvent.getPointerId(0);
            this.A01 = iA0L;
            this.A00 = pointerId;
            this.A0O.A07(2, 0);
        }
        VelocityTracker velocityTracker3 = this.A06;
        if (velocityTracker3 != null) {
            velocityTracker3.addMovement(motionEventObtain);
        }
        motionEventObtain.recycle();
        C0DX.A0B(-101315344, iA05);
        return true;
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public void requestChildFocus(View view, View view2) {
        if (this.A0L) {
            this.A0I = view2;
        } else {
            Rect rect = this.A0N;
            view2.getDrawingRect(rect);
            offsetDescendantRectToMyCoords(view2, rect);
            int iA08 = A08(rect);
            if (iA08 != 0) {
                scrollBy(0, iA08);
            }
        }
        super.requestChildFocus(view, view2);
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public boolean requestChildRectangleOnScreen(View view, Rect rect, boolean z) {
        rect.offset(view.getLeft() - view.getScrollX(), view.getTop() - view.getScrollY());
        int iA08 = A08(rect);
        if (iA08 == 0) {
            return false;
        }
        if (z) {
            scrollBy(0, iA08);
            return true;
        }
        A0C(this, 0, iA08, false);
        return true;
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public void requestDisallowInterceptTouchEvent(boolean z) {
        VelocityTracker velocityTracker;
        if (z && (velocityTracker = this.A06) != null) {
            velocityTracker.recycle();
            this.A06 = null;
        }
        super.requestDisallowInterceptTouchEvent(z);
    }

    @Override // android.view.View, android.view.ViewParent
    public void requestLayout() {
        this.A0L = true;
        super.requestLayout();
    }

    @Override // android.view.View
    public void scrollTo(int i, int i2) {
        if (getChildCount() > 0) {
            View viewA0N = AbstractC36436HSr.A0N(this);
            ViewGroup.MarginLayoutParams marginLayoutParamsA0i = AbstractC36435HSq.A0i(viewA0N);
            int iA0J = AbstractC36438HSt.A0J(this, getWidth());
            int iA0H = AbstractC36437HSs.A0H(marginLayoutParamsA0i, viewA0N.getWidth());
            int iA05 = AbstractC36439HSu.A05(this);
            int iA0G = AbstractC36437HSs.A0G(marginLayoutParamsA0i, viewA0N.getHeight());
            if (iA0J >= iA0H || i < 0) {
                i = 0;
            } else if (iA0J + i > iA0H) {
                i = iA0H - iA0J;
            }
            if (iA05 >= iA0G || i2 < 0) {
                i2 = 0;
            } else if (iA05 + i2 > iA0G) {
                i2 = iA0G - iA05;
            }
            if (i == getScrollX() && i2 == getScrollY()) {
                return;
            }
            super.scrollTo(i, i2);
        }
    }

    @Override // android.view.View
    public void setNestedScrollingEnabled(boolean z) {
        this.A0O.A04(z);
    }

    @Override // android.widget.FrameLayout, android.view.ViewGroup
    public boolean shouldDelayChildPressedState() {
        return true;
    }

    @Override // android.view.View
    public boolean startNestedScroll(int i) {
        return this.A0O.A07(i, 0);
    }

    @Override // android.view.View
    public void stopNestedScroll() {
        this.A0O.A03(0);
    }

    public NestedScrollView(Context context) {
        this(context, null);
    }

    @Override // android.view.ViewGroup
    public void addView(View view) {
        if (getChildCount() <= 0) {
            super.addView(view);
            return;
        }
        throw AnonymousClass001.A0P("ScrollView can host only one direct child");
    }

    public NestedScrollView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, com.facebook.orca.R.attr._name_removed__res_0x7f040a31);
    }

    @Override // android.view.ViewGroup
    public void addView(View view, int i) {
        if (getChildCount() <= 0) {
            super.addView(view, i);
            return;
        }
        throw AnonymousClass001.A0P("ScrollView can host only one direct child");
    }

    @Override // android.view.ViewGroup, android.view.ViewManager
    public void addView(View view, ViewGroup.LayoutParams layoutParams) {
        if (getChildCount() <= 0) {
            super.addView(view, layoutParams);
            return;
        }
        throw AnonymousClass001.A0P("ScrollView can host only one direct child");
    }
}
