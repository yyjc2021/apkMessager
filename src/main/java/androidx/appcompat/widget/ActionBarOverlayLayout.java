package androidx.appcompat.widget;

import android.animation.AnimatorListenerAdapter;
import android.content.Context;
import android.content.res.Configuration;
import android.content.res.TypedArray;
import android.graphics.Canvas;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import android.view.ContextThemeWrapper;
import android.view.KeyEvent;
import android.view.Menu;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewPropertyAnimator;
import android.view.WindowInsets;
import android.widget.OverScroller;
import com.facebook.orca.R;
import p000X.AbstractC09330Kc;
import p000X.AbstractC36435HSq;
import p000X.AbstractC36436HSr;
import p000X.AbstractC36437HSs;
import p000X.AbstractC36438HSt;
import p000X.AnonymousClass001;
import p000X.C08290Eo;
import p000X.C0A1;
import p000X.C0A3;
import p000X.C0AH;
import p000X.C0B7;
import p000X.C0DX;
import p000X.C0KX;
import p000X.C0PO;
import p000X.C18O;
import p000X.C36896Hf6;
import p000X.C37226Hkq;
import p000X.C37243Hld;
import p000X.C37355Hod;
import p000X.InterfaceC09240Jp;
import p000X.InterfaceC44070Kqb;
import p000X.InterfaceC44406KwA;
import p000X.InterfaceC44409KwD;
import p000X.InterfaceC44595KzF;
import p000X.JY8;
import p000X.K20;
import p000X.K23;
import p000X.K27;
import p000X.K2O;
import p000X.KQL;
import p000X.KQM;

/* loaded from: classes8.dex */
public class ActionBarOverlayLayout extends ViewGroup implements InterfaceC44409KwD, InterfaceC09240Jp, C0KX {
    public static final Rect A0V;
    public static final C0A1 A0W;
    public static final int[] A0X = {R.attr._name_removed__res_0x7f040014, android.R.attr.windowContentOverlay};
    public int A00;
    public int A01;
    public ViewPropertyAnimator A02;
    public OverScroller A03;
    public ActionBarContainer A04;
    public InterfaceC44070Kqb A05;
    public InterfaceC44595KzF A06;
    public boolean A07;
    public boolean A08;
    public int A09;
    public int A0A;
    public Drawable A0B;
    public ContentFrameLayout A0C;
    public C0A1 A0D;
    public C0A1 A0E;
    public C0A1 A0F;
    public C0A1 A0G;
    public boolean A0H;
    public final AnimatorListenerAdapter A0I;
    public final Rect A0J;
    public final C37226Hkq A0K;
    public final Runnable A0L;
    public final Runnable A0M;
    public final Rect A0N;
    public final Rect A0O;
    public final Rect A0P;
    public final Rect A0Q;
    public final Rect A0R;
    public final Rect A0S;
    public final Rect A0T;
    public final C0B7 A0U;

    static {
        C0A3 c0a3 = new C0A3();
        C0PO c0po = new C0PO(0, 1, 0, 1);
        AbstractC09330Kc abstractC09330Kc = c0a3.A00;
        abstractC09330Kc.A06(c0po);
        A0W = abstractC09330Kc.A00();
        A0V = AbstractC36435HSq.A0Y();
    }

    public ActionBarOverlayLayout(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.A01 = 0;
        this.A0N = AbstractC36435HSq.A0Y();
        this.A0R = AbstractC36435HSq.A0Y();
        this.A0P = AbstractC36435HSq.A0Y();
        this.A0J = AbstractC36435HSq.A0Y();
        this.A0O = AbstractC36435HSq.A0Y();
        this.A0S = AbstractC36435HSq.A0Y();
        this.A0Q = AbstractC36435HSq.A0Y();
        this.A0T = AbstractC36435HSq.A0Y();
        C0A1 c0a1 = C0A1.A01;
        this.A0D = c0a1;
        this.A0F = c0a1;
        this.A0E = c0a1;
        this.A0G = c0a1;
        this.A0I = new C36896Hf6((Object) this, 0);
        this.A0M = new KQL(this);
        this.A0L = new KQM(this);
        A00(context);
        this.A0U = new C0B7();
        C37226Hkq c37226Hkq = new C37226Hkq(context);
        c37226Hkq.setWillNotDraw(true);
        this.A0K = c37226Hkq;
        addView(c37226Hkq);
    }

    private void A00(Context context) {
        TypedArray typedArrayObtainStyledAttributes = getContext().getTheme().obtainStyledAttributes(A0X);
        this.A09 = typedArrayObtainStyledAttributes.getDimensionPixelSize(0, 0);
        Drawable drawable = typedArrayObtainStyledAttributes.getDrawable(1);
        this.A0B = drawable;
        setWillNotDraw(drawable == null);
        typedArrayObtainStyledAttributes.recycle();
        this.A03 = new OverScroller(context);
    }

    public static void A01(ActionBarOverlayLayout actionBarOverlayLayout) {
        InterfaceC44595KzF interfaceC44595KzF;
        if (actionBarOverlayLayout.A0C == null) {
            actionBarOverlayLayout.A0C = (ContentFrameLayout) actionBarOverlayLayout.findViewById(R.id._name_removed__res_0x7f0b0050);
            actionBarOverlayLayout.A04 = (ActionBarContainer) actionBarOverlayLayout.findViewById(R.id._name_removed__res_0x7f0b0051);
            KeyEvent.Callback callbackFindViewById = actionBarOverlayLayout.findViewById(R.id._name_removed__res_0x7f0b004f);
            if (callbackFindViewById instanceof InterfaceC44595KzF) {
                interfaceC44595KzF = (InterfaceC44595KzF) callbackFindViewById;
            } else {
                if (!(callbackFindViewById instanceof Toolbar)) {
                    throw C18O.A0W("Can't make a decor toolbar out of ", AnonymousClass001.A0X(callbackFindViewById));
                }
                Toolbar toolbar = (Toolbar) callbackFindViewById;
                K27 k27 = toolbar.A0L;
                if (k27 == null) {
                    k27 = new K27(toolbar, true);
                    toolbar.A0L = k27;
                }
                interfaceC44595KzF = k27;
            }
            actionBarOverlayLayout.A06 = interfaceC44595KzF;
        }
    }

    public void A02() {
        removeCallbacks(this.A0M);
        removeCallbacks(this.A0L);
        ViewPropertyAnimator viewPropertyAnimator = this.A02;
        if (viewPropertyAnimator != null) {
            viewPropertyAnimator.cancel();
        }
    }

    public void A03(boolean z) {
        if (z != this.A0H) {
            this.A0H = z;
            if (z) {
                return;
            }
            A02();
            A02();
            this.A04.setTranslationY(-Math.max(0, Math.min(0, this.A04.getHeight())));
        }
    }

    @Override // p000X.InterfaceC44409KwD
    public boolean BZm() {
        K23 k23;
        A01(this);
        ActionMenuView actionMenuView = ((K27) this.A06).A09.A0H;
        return (actionMenuView == null || (k23 = actionMenuView.A07) == null || !k23.A02()) ? false : true;
    }

    @Override // p000X.InterfaceC09240Jp
    public void CGz(View view, int[] iArr, int i, int i2, int i3) {
    }

    @Override // p000X.InterfaceC09240Jp
    public void CH0(View view, int i, int i2, int i3, int i4, int i5) {
        if (i5 == 0) {
            onNestedScroll(view, i, i2, i3, i4);
        }
    }

    @Override // p000X.C0KX
    public void CH1(View view, int[] iArr, int i, int i2, int i3, int i4, int i5) {
        CH0(view, i, i2, i3, i4, i5);
    }

    @Override // p000X.InterfaceC09240Jp
    public void CH2(View view, View view2, int i, int i2) {
        if (i2 == 0) {
            onNestedScrollAccepted(view, view2, i);
        }
    }

    @Override // p000X.InterfaceC09240Jp
    public boolean CW0(View view, View view2, int i, int i2) {
        return i2 == 0 && onStartNestedScroll(view, view2, i);
    }

    @Override // p000X.InterfaceC09240Jp
    public void CX3(View view, int i) {
        if (i == 0) {
            onStopNestedScroll(view);
        }
    }

    @Override // p000X.InterfaceC44409KwD
    public void D1I(Menu menu, InterfaceC44406KwA interfaceC44406KwA) {
        A01(this);
        K27 k27 = (K27) this.A06;
        K23 k23 = k27.A08;
        if (k23 == null) {
            k23 = new K23(k27.A09.getContext());
            k27.A08 = k23;
        }
        k23.A06 = interfaceC44406KwA;
        Toolbar toolbar = k27.A09;
        K2O k2o = (K2O) menu;
        if (k2o == null && toolbar.A0H == null) {
            return;
        }
        Toolbar.A0A(toolbar);
        K2O k2o2 = toolbar.A0H.A05;
        if (k2o2 != k2o) {
            if (k2o2 != null) {
                k2o2.A0B(toolbar.A0G);
                k2o2.A0B(toolbar.A0J);
            }
            if (toolbar.A0J == null) {
                toolbar.A0J = new K20(toolbar);
            }
            k23.A0D = true;
            Context context = toolbar.A05;
            if (k2o != null) {
                k2o.A08(context, k23);
                k2o.A08(toolbar.A05, toolbar.A0J);
            } else {
                k23.BTd(context, null);
                toolbar.A0J.BTd(toolbar.A05, null);
                k23.DIW();
                toolbar.A0J.DIW();
            }
            ActionMenuView actionMenuView = toolbar.A0H;
            int i = toolbar.A02;
            if (actionMenuView.A02 != i) {
                actionMenuView.A02 = i;
                actionMenuView.A03 = i == 0 ? actionMenuView.getContext() : new ContextThemeWrapper(actionMenuView.getContext(), i);
            }
            ActionMenuView actionMenuView2 = toolbar.A0H;
            actionMenuView2.A07 = k23;
            k23.A07 = actionMenuView2;
            actionMenuView2.A05 = k23.A05;
            toolbar.A0G = k23;
            toolbar.A0I();
        }
    }

    @Override // android.view.ViewGroup
    public boolean checkLayoutParams(ViewGroup.LayoutParams layoutParams) {
        return layoutParams instanceof C37243Hld;
    }

    @Override // android.view.View
    public void draw(Canvas canvas) {
        super.draw(canvas);
        if (this.A0B != null) {
            int bottom = this.A04.getVisibility() == 0 ? (int) (this.A04.getBottom() + this.A04.getTranslationY() + 0.5f) : 0;
            this.A0B.setBounds(0, bottom, getWidth(), this.A0B.getIntrinsicHeight() + bottom);
            this.A0B.draw(canvas);
        }
    }

    @Override // android.view.View
    public boolean fitSystemWindows(Rect rect) {
        return super.fitSystemWindows(rect);
    }

    @Override // android.view.ViewGroup
    public /* bridge */ /* synthetic */ ViewGroup.LayoutParams generateDefaultLayoutParams() {
        return new C37243Hld(-1, -1);
    }

    @Override // android.view.ViewGroup
    public /* bridge */ /* synthetic */ ViewGroup.LayoutParams generateLayoutParams(AttributeSet attributeSet) {
        return new C37243Hld(getContext(), attributeSet);
    }

    @Override // android.view.ViewGroup
    public int getNestedScrollAxes() {
        C0B7 c0b7 = this.A0U;
        return c0b7.A01 | c0b7.A00;
    }

    @Override // android.view.View
    public WindowInsets onApplyWindowInsets(WindowInsets windowInsets) {
        boolean z;
        A01(this);
        C0A1 c0a1A01 = C0A1.A01(this, windowInsets);
        C08290Eo c08290Eo = c0a1A01.A00;
        Rect rectA0Z = AbstractC36435HSq.A0Z(c08290Eo.A0B().A01, c08290Eo.A0B().A03, c08290Eo.A0B().A02, c08290Eo.A0B().A00);
        ViewGroup.MarginLayoutParams marginLayoutParamsA0i = AbstractC36435HSq.A0i(this.A04);
        int i = marginLayoutParamsA0i.leftMargin;
        int i2 = rectA0Z.left;
        if (i != i2) {
            marginLayoutParamsA0i.leftMargin = i2;
            z = true;
        } else {
            z = false;
        }
        int i3 = marginLayoutParamsA0i.topMargin;
        int i4 = rectA0Z.top;
        if (i3 != i4) {
            marginLayoutParamsA0i.topMargin = i4;
            z = true;
        }
        int i5 = marginLayoutParamsA0i.rightMargin;
        int i6 = rectA0Z.right;
        if (i5 != i6) {
            marginLayoutParamsA0i.rightMargin = i6;
            z = true;
        }
        Rect rect = this.A0N;
        WindowInsets windowInsetsA02 = c0a1A01.A02();
        if (windowInsetsA02 != null) {
            C0A1.A01(this, computeSystemWindowInsets(windowInsetsA02, rect));
        } else {
            rect.setEmpty();
        }
        C0A1 c0a1A0E = c08290Eo.A0E(rect.left, rect.top, rect.right, rect.bottom);
        this.A0D = c0a1A0E;
        if (!this.A0F.equals(c0a1A0E)) {
            this.A0F = this.A0D;
            z = true;
        }
        Rect rect2 = this.A0R;
        if (rect2.equals(rect)) {
            if (z) {
            }
            return c08290Eo.A06().A00.A08().A00.A07().A02();
        }
        rect2.set(rect);
        requestLayout();
        return c08290Eo.A06().A00.A08().A00.A07().A02();
    }

    @Override // android.view.View
    public void onConfigurationChanged(Configuration configuration) {
        super.onConfigurationChanged(configuration);
        A00(getContext());
        requestApplyInsets();
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onDetachedFromWindow() {
        int iA06 = C0DX.A06(2033358046);
        super.onDetachedFromWindow();
        A02();
        C0DX.A0C(-140243450, iA06);
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onLayout(boolean z, int i, int i2, int i3, int i4) {
        int childCount = getChildCount();
        int paddingLeft = getPaddingLeft();
        int paddingTop = getPaddingTop();
        for (int i5 = 0; i5 < childCount; i5++) {
            View childAt = getChildAt(i5);
            if (childAt.getVisibility() != 8) {
                ViewGroup.MarginLayoutParams marginLayoutParamsA0i = AbstractC36435HSq.A0i(childAt);
                AbstractC36436HSr.A0t(childAt.getMeasuredWidth(), marginLayoutParamsA0i.leftMargin + paddingLeft, childAt.getMeasuredHeight(), marginLayoutParamsA0i.topMargin + paddingTop, childAt);
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:69:0x0116  */
    @Override // android.view.View
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void onMeasure(int i, int i2) {
        boolean z;
        int measuredHeight;
        C0A1 c0a1A00;
        A01(this);
        measureChildWithMargins(this.A04, i, 0, i2, 0);
        ViewGroup.MarginLayoutParams marginLayoutParamsA0i = AbstractC36435HSq.A0i(this.A04);
        int iMax = Math.max(0, AbstractC36437HSs.A0H(marginLayoutParamsA0i, this.A04.getMeasuredWidth()));
        int iMax2 = Math.max(0, AbstractC36437HSs.A0G(marginLayoutParamsA0i, this.A04.getMeasuredHeight()));
        int iA0E = AbstractC36437HSs.A0E(this.A04, 0);
        if ((getWindowSystemUiVisibility() & 256) != 0) {
            z = true;
            measuredHeight = this.A09;
        } else {
            z = false;
            measuredHeight = this.A04.getVisibility() != 8 ? this.A04.getMeasuredHeight() : 0;
        }
        Rect rect = this.A0P;
        rect.set(this.A0N);
        this.A0E = this.A0D;
        if (this.A08 || z) {
            C0PO c0poA00 = C0PO.A00(this.A0E.A00.A0B().A01, this.A0E.A00.A0B().A03 + measuredHeight, this.A0E.A00.A0B().A02, this.A0E.A00.A0B().A00);
            AbstractC09330Kc abstractC09330Kc = new C0A3(this.A0E).A00;
            abstractC09330Kc.A06(c0poA00);
            c0a1A00 = abstractC09330Kc.A00();
        } else {
            C37226Hkq c37226Hkq = this.A0K;
            C0A1 c0a1 = A0W;
            Rect rect2 = this.A0J;
            WindowInsets windowInsetsA02 = c0a1.A02();
            if (windowInsetsA02 != null) {
                C0A1.A01(c37226Hkq, c37226Hkq.computeSystemWindowInsets(windowInsetsA02, rect2));
            } else {
                rect2.setEmpty();
            }
            if (!rect2.equals(A0V)) {
                rect.top += measuredHeight;
                rect.bottom = rect.bottom;
                c0a1A00 = this.A0E.A00.A0E(0, measuredHeight, 0, 0);
            }
        }
        this.A0E = c0a1A00;
        ViewGroup.MarginLayoutParams marginLayoutParamsA0i2 = AbstractC36435HSq.A0i(this.A0C);
        int i3 = marginLayoutParamsA0i2.leftMargin;
        int i4 = rect.left;
        if (i3 != i4) {
            marginLayoutParamsA0i2.leftMargin = i4;
        }
        int i5 = marginLayoutParamsA0i2.topMargin;
        int i6 = rect.top;
        if (i5 != i6) {
            marginLayoutParamsA0i2.topMargin = i6;
        }
        int i7 = marginLayoutParamsA0i2.rightMargin;
        int i8 = rect.right;
        if (i7 != i8) {
            marginLayoutParamsA0i2.rightMargin = i8;
        }
        int i9 = marginLayoutParamsA0i2.bottomMargin;
        int i10 = rect.bottom;
        if (i9 != i10) {
            marginLayoutParamsA0i2.bottomMargin = i10;
        }
        if (!this.A0G.equals(this.A0E)) {
            C0A1 c0a12 = this.A0E;
            this.A0G = c0a12;
            C0AH.A04(this.A0C, c0a12);
        }
        measureChildWithMargins(this.A0C, i, 0, i2, 0);
        ViewGroup.MarginLayoutParams marginLayoutParamsA0i3 = AbstractC36435HSq.A0i(this.A0C);
        int iMax3 = Math.max(iMax, AbstractC36437HSs.A0H(marginLayoutParamsA0i3, this.A0C.getMeasuredWidth()));
        int iMax4 = Math.max(iMax2, AbstractC36437HSs.A0G(marginLayoutParamsA0i3, this.A0C.getMeasuredHeight()));
        int iA0E2 = AbstractC36437HSs.A0E(this.A0C, iA0E);
        setMeasuredDimension(View.resolveSizeAndState(Math.max(iMax3 + AbstractC36438HSt.A0D(this), getSuggestedMinimumWidth()), i, iA0E2), View.resolveSizeAndState(Math.max(iMax4 + AbstractC36438HSt.A0H(this), getSuggestedMinimumHeight()), i2, iA0E2 << 16));
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public boolean onNestedFling(View view, float f, float f2, boolean z) {
        Runnable runnable;
        if (!this.A0H || !z) {
            return false;
        }
        this.A03.fling(0, 0, 0, (int) f2, 0, 0, Integer.MIN_VALUE, Integer.MAX_VALUE);
        if (this.A03.getFinalY() > this.A04.getHeight()) {
            A02();
            runnable = this.A0L;
        } else {
            A02();
            runnable = this.A0M;
        }
        runnable.run();
        this.A07 = true;
        return true;
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public boolean onNestedPreFling(View view, float f, float f2) {
        return false;
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public void onNestedPreScroll(View view, int i, int i2, int[] iArr) {
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public void onNestedScroll(View view, int i, int i2, int i3, int i4) {
        this.A0A = this.A0A + i2;
        A02();
        this.A04.setTranslationY(-Math.max(0, Math.min(r2, this.A04.getHeight())));
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public void onNestedScrollAccepted(View view, View view2, int i) {
        C37355Hod c37355Hod;
        JY8 jy8;
        this.A0U.A01 = i;
        ActionBarContainer actionBarContainer = this.A04;
        this.A0A = actionBarContainer != null ? -((int) actionBarContainer.getTranslationY()) : 0;
        A02();
        InterfaceC44070Kqb interfaceC44070Kqb = this.A05;
        if (interfaceC44070Kqb == null || (jy8 = (c37355Hod = (C37355Hod) interfaceC44070Kqb).A07) == null) {
            return;
        }
        jy8.A00();
        c37355Hod.A07 = null;
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public boolean onStartNestedScroll(View view, View view2, int i) {
        if ((i & 2) == 0 || this.A04.getVisibility() != 0) {
            return false;
        }
        return this.A0H;
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public void onStopNestedScroll(View view) {
        Runnable runnable;
        if (!this.A0H || this.A07) {
            return;
        }
        if (this.A0A <= this.A04.getHeight()) {
            A02();
            runnable = this.A0M;
        } else {
            A02();
            runnable = this.A0L;
        }
        postDelayed(runnable, 600L);
    }

    @Override // android.view.View
    @Deprecated
    public void onWindowSystemUiVisibilityChanged(int i) {
        boolean z;
        super.onWindowSystemUiVisibilityChanged(i);
        A01(this);
        int i2 = this.A00 ^ i;
        this.A00 = i;
        boolean zA1O = AnonymousClass001.A1O(i & 4);
        boolean z2 = (i & 256) != 0;
        InterfaceC44070Kqb interfaceC44070Kqb = this.A05;
        if (interfaceC44070Kqb != null) {
            C37355Hod c37355Hod = (C37355Hod) interfaceC44070Kqb;
            c37355Hod.A0D = !z2;
            if (zA1O || !z2) {
                if (c37355Hod.A0G) {
                    c37355Hod.A0G = false;
                    z = true;
                    C37355Hod.A01(c37355Hod, z);
                }
            } else if (!c37355Hod.A0G) {
                z = true;
                c37355Hod.A0G = true;
                C37355Hod.A01(c37355Hod, z);
            }
        }
        if ((i2 & 256) == 0 || this.A05 == null) {
            return;
        }
        requestApplyInsets();
    }

    @Override // android.view.View
    public void onWindowVisibilityChanged(int i) {
        int iA06 = C0DX.A06(133357578);
        super.onWindowVisibilityChanged(i);
        this.A01 = i;
        InterfaceC44070Kqb interfaceC44070Kqb = this.A05;
        if (interfaceC44070Kqb != null) {
            ((C37355Hod) interfaceC44070Kqb).A00 = i;
        }
        C0DX.A0C(2116487754, iA06);
    }

    @Override // android.view.ViewGroup
    public boolean shouldDelayChildPressedState() {
        return false;
    }

    public ActionBarOverlayLayout(Context context) {
        this(context, null);
    }

    @Override // android.view.ViewGroup
    public ViewGroup.LayoutParams generateLayoutParams(ViewGroup.LayoutParams layoutParams) {
        return new C37243Hld(layoutParams);
    }
}
