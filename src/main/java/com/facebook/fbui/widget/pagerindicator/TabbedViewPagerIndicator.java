package com.facebook.fbui.widget.pagerindicator;

import android.content.Context;
import android.content.res.Resources;
import android.content.res.TypedArray;
import android.database.DataSetObserver;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.drawable.Drawable;
import android.text.method.TransformationMethod;
import android.util.AttributeSet;
import android.view.InflateException;
import android.view.KeyEvent;
import android.view.View;
import android.view.ViewGroup;
import android.widget.HorizontalScrollView;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.viewpager.widget.ViewPager;
import com.facebook.fbui.widget.layout.SegmentedLinearLayout;
import com.facebook.messaging.contactstab.intf.FriendsSubTabTag;
import com.facebook.orca.R;
import com.facebook.orca.R$layout.C01932;
import com.facebook.resources.p103ui.FbTextView;
import java.util.List;
import kotlin.jvm.internal.DefaultConstructorMarker;
import p000X.AbstractC165647oU;
import p000X.AbstractC22353AkE;
import p000X.AbstractC22357AkI;
import p000X.AbstractC272018e;
import p000X.AbstractC36435HSq;
import p000X.AbstractC36436HSr;
import p000X.AbstractC36439HSu;
import p000X.AbstractC36440HSv;
import p000X.AbstractC43441vY;
import p000X.AbstractC49542Gf;
import p000X.AnonymousClass001;
import p000X.C0DX;
import p000X.C0RU;
import p000X.C0X5;
import p000X.C18O;
import p000X.C24750yX;
import p000X.C37039HhY;
import p000X.ECH;
import p000X.EEB;
import p000X.InterfaceC12370Yv;
import p000X.InterfaceC44230KtC;
import p000X.KUG;
import p000X.ViewOnClickListenerC42218Jzb;

/* loaded from: classes8.dex */
public class TabbedViewPagerIndicator extends HorizontalScrollView implements InterfaceC12370Yv {
    public int A00;
    public TransformationMethod A01;
    public C0X5 A02;
    public ViewPager A03;
    public boolean A04;
    public boolean A05;
    public float A06;
    public int A07;
    public TabsContainer A08;
    public boolean A09;
    public final List A0A;
    public final DataSetObserver A0B;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public TabbedViewPagerIndicator(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        C24750yX.A0G(context, 1);
        this.A0B = new C37039HhY(this);
        this.A0A = AnonymousClass001.A0t();
        this.A01 = (TransformationMethod) AbstractC272018e.A05(67704);
        setHorizontalScrollBarEnabled(false);
        View viewInflate = ECH.A06(this).inflate(C01932._name_removed__res_0x7f1e021b, (ViewGroup) this, false);
        C24750yX.A0K(viewInflate, "null cannot be cast to non-null type com.facebook.fbui.widget.pagerindicator.TabbedViewPagerIndicator.TabsContainer");
        this.A08 = (TabsContainer) viewInflate;
        addView(A04());
        TypedArray typedArrayA0I = AbstractC36436HSr.A0I(context, attributeSet, AbstractC43441vY.A2Q, i, 0);
        int color = typedArrayA0I.getColor(6, 0);
        TabsContainer tabsContainerA04 = A04();
        tabsContainerA04.A07.setColor(color);
        tabsContainerA04.invalidate();
        int dimensionPixelSize = typedArrayA0I.getDimensionPixelSize(7, 0);
        TabsContainer tabsContainerA042 = A04();
        if (tabsContainerA042.A02 != dimensionPixelSize) {
            tabsContainerA042.A02 = dimensionPixelSize;
            tabsContainerA042.invalidate();
        }
        Drawable drawable = typedArrayA0I.getDrawable(1);
        TabsContainer tabsContainerA043 = A04();
        if (drawable != null) {
            tabsContainerA043.A0H(2);
            A04().A0I(drawable);
            int dimensionPixelSize2 = typedArrayA0I.getDimensionPixelSize(2, 0);
            TabsContainer tabsContainerA044 = A04();
            if (((SegmentedLinearLayout) tabsContainerA044).A01 != dimensionPixelSize2 || ((SegmentedLinearLayout) tabsContainerA044).A00 != dimensionPixelSize2) {
                ((SegmentedLinearLayout) tabsContainerA044).A00 = dimensionPixelSize2;
                ((SegmentedLinearLayout) tabsContainerA044).A01 = dimensionPixelSize2;
                tabsContainerA044.requestLayout();
                tabsContainerA044.invalidate();
            }
            int dimensionPixelSize3 = typedArrayA0I.getDimensionPixelSize(3, 0);
            if (dimensionPixelSize3 > 0) {
                A04().A0G(dimensionPixelSize3);
            }
        } else {
            tabsContainerA043.A0H(0);
            A04().A0I(null);
        }
        int resourceId = typedArrayA0I.getResourceId(5, 0);
        TabsContainer tabsContainerA045 = A04();
        if (resourceId > 0) {
            tabsContainerA045.A01 = resourceId;
        }
        this.A05 = typedArrayA0I.getBoolean(4, true);
        this.A04 = typedArrayA0I.getBoolean(0, false);
        A04().A06 = typedArrayA0I.getBoolean(8, false);
        typedArrayA0I.recycle();
    }

    public static final int A00(TabbedViewPagerIndicator tabbedViewPagerIndicator, int i) {
        View viewA0G = AbstractC36440HSv.A0G(tabbedViewPagerIndicator, i);
        int iA0F = tabbedViewPagerIndicator.A04().A0J(i) ? tabbedViewPagerIndicator.A04().A0F() : 0;
        return ((tabbedViewPagerIndicator.getPaddingLeft() + (viewA0G.getLeft() - (iA0F / 2))) - (tabbedViewPagerIndicator.getWidth() / 2)) + ((viewA0G.getWidth() + iA0F) / 2);
    }

    private final String A01(int i) {
        String text;
        View childAt = A04().getChildAt(i);
        if (childAt == null) {
            return null;
        }
        C0X5 c0x5 = this.A02;
        C24750yX.A0F(c0x5);
        if (c0x5.A0C(i) != null) {
            C0X5 c0x52 = this.A02;
            C24750yX.A0F(c0x52);
            text = c0x52.A0C(i);
        } else {
            text = childAt instanceof FbTextView ? ((TextView) childAt).getText() : "";
        }
        Resources resources = getResources();
        Integer numValueOf = Integer.valueOf(i + 1);
        C0X5 c0x53 = this.A02;
        C24750yX.A0F(c0x53);
        return resources.getString(2132033856, C18O.A1a(text, numValueOf, c0x53.A0D()));
    }

    private final void A02(int i) {
        if (this.A07 < A04().getChildCount()) {
            AbstractC36436HSr.A0L(this.A07, A04()).setContentDescription(A01(this.A07));
            if (i < A04().getChildCount()) {
                A04().getChildAt(i).setContentDescription(A01(i));
            }
        }
        this.A07 = i;
    }

    public static final void A03(TabbedViewPagerIndicator tabbedViewPagerIndicator, int i) {
        int iA0M;
        int iA0M2;
        int childCount = tabbedViewPagerIndicator.A04().getChildCount();
        if (i < 0 || i >= childCount) {
            return;
        }
        View viewA0G = AbstractC36440HSv.A0G(tabbedViewPagerIndicator, i);
        int scrollX = tabbedViewPagerIndicator.getScrollX();
        int width = tabbedViewPagerIndicator.getWidth();
        int left = viewA0G.getLeft();
        int width2 = viewA0G.getWidth();
        if (i > 0) {
            iA0M = AbstractC36435HSq.A0M(AbstractC36436HSr.A0L(i - 1, tabbedViewPagerIndicator.A04()));
        } else {
            iA0M = 0;
        }
        if (i < childCount - 1) {
            iA0M2 = AbstractC36435HSq.A0M(AbstractC36436HSr.A0L(i + 1, tabbedViewPagerIndicator.A04()));
        } else {
            iA0M2 = 0;
        }
        int i2 = left - iA0M;
        int i3 = left + width2 + iA0M2;
        if (i2 >= scrollX) {
            if (i3 <= scrollX + width) {
                return;
            } else {
                i2 = i3 - width;
            }
        }
        tabbedViewPagerIndicator.scrollTo(i2, 0);
    }

    public final TabsContainer A04() {
        TabsContainer tabsContainer = this.A08;
        if (tabsContainer != null) {
            return tabsContainer;
        }
        C24750yX.A0O("tabsContainer");
        throw C0RU.createAndThrow();
    }

    /* JADX WARN: Multi-variable type inference failed */
    public void A05() {
        C0X5 c0x5 = this.A02;
        if (c0x5 != null) {
            EEB eeb = c0x5 instanceof EEB ? (EEB) c0x5 : null;
            A04().removeAllViews();
            TabsContainer tabsContainerA04 = A04();
            tabsContainerA04.A03 = 0;
            tabsContainerA04.A04 = 0;
            tabsContainerA04.invalidate();
            C0X5 c0x52 = this.A02;
            C24750yX.A0F(c0x52);
            int iA0D = c0x52.A0D();
            for (int i = 0; i < iA0D; i++) {
                AbstractC36439HSu.A19(this);
                C0X5 c0x53 = this.A02;
                C24750yX.A0F(c0x53);
                CharSequence charSequenceA0C = c0x53.A0C(i);
                TabsContainer tabsContainerA042 = A04();
                View viewA0F = AbstractC22353AkE.A0F(ECH.A06(tabsContainerA042), tabsContainerA042, tabsContainerA042.A01, false);
                if (!(viewA0F instanceof FbTextView)) {
                    throw new InflateException("Tab layout should be a subclass of FbTextView");
                }
                if (tabsContainerA042.A06 && !(viewA0F instanceof InterfaceC44230KtC)) {
                    throw new InflateException("Tab layout should implement TabProgressListenerView if the updateTabProgress attr is true.");
                }
                TextView textView = (TextView) viewA0F;
                if (charSequenceA0C == null || charSequenceA0C.length() == 0) {
                    charSequenceA0C = "";
                }
                textView.setText(charSequenceA0C);
                textView.setTag("tab_item");
                tabsContainerA042.addView(viewA0F);
                if (viewA0F instanceof TextView) {
                    textView.setTransformationMethod(this.A01);
                }
                viewA0F.setContentDescription(A01(i));
                if (eeb != null) {
                    viewA0F.setId(((FriendsSubTabTag) eeb.A01.get(i)).viewId);
                }
                viewA0F.setOnClickListener(new ViewOnClickListenerC42218Jzb(this, i));
            }
            TabsContainer tabsContainerA043 = A04();
            if (tabsContainerA043.A00 < tabsContainerA043.getChildCount()) {
                int i2 = tabsContainerA043.A00;
                AbstractC36436HSr.A0L(i2, tabsContainerA043).setSelected(false);
                View viewA0L = AbstractC36436HSr.A0L(i2, tabsContainerA043);
                viewA0L.setImportantForAccessibility(4);
                viewA0L.setSelected(true);
                viewA0L.setImportantForAccessibility(1);
                tabsContainerA043.A00 = i2;
                tabsContainerA043.invalidate();
            }
            A02(A04().A00);
        }
    }

    public void A06(int i) {
        TabsContainer tabsContainerA04 = A04();
        if (tabsContainerA04.A02 != i) {
            tabsContainerA04.A02 = i;
            tabsContainerA04.invalidate();
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:38:0x0042 A[LOOP:1: B:36:0x003c->B:38:0x0042, LOOP_END] */
    /* JADX WARN: Removed duplicated region for block: B:41:0x005c  */
    /* JADX WARN: Removed duplicated region for block: B:45:? A[RETURN, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void A07(ViewPager viewPager) {
        C0X5 c0x5A0J;
        C24750yX.A0G(viewPager, 0);
        ViewPager viewPager2 = this.A03;
        if (viewPager2 != viewPager) {
            if (viewPager2 != null) {
            }
            this.A03 = viewPager;
            viewPager.A0U(this);
            for (InterfaceC12370Yv interfaceC12370Yv : this.A0A) {
                ViewPager viewPager3 = this.A03;
                C24750yX.A0F(viewPager3);
                viewPager3.A0U(interfaceC12370Yv);
            }
            ViewPager viewPager4 = this.A03;
            C24750yX.A0F(viewPager4);
            c0x5A0J = viewPager4.A0J();
            if (c0x5A0J == null) {
                this.A02 = c0x5A0J;
                A05();
                return;
            }
            return;
        }
        if (viewPager2.A0J() == this.A02) {
            return;
        }
        viewPager2.A0V(this);
        for (InterfaceC12370Yv interfaceC12370Yv2 : this.A0A) {
            ViewPager viewPager5 = this.A03;
            C24750yX.A0F(viewPager5);
            viewPager5.A0V(interfaceC12370Yv2);
        }
        this.A03 = viewPager;
        viewPager.A0U(this);
        while (r2.hasNext()) {
        }
        ViewPager viewPager42 = this.A03;
        C24750yX.A0F(viewPager42);
        c0x5A0J = viewPager42.A0J();
        if (c0x5A0J == null) {
        }
    }

    @Override // p000X.InterfaceC12370Yv
    public void CJ4(int i) {
        this.A00 = i;
        if (i != 0) {
            if (i == 1) {
                this.A09 = true;
            }
        } else {
            this.A09 = false;
            TabsContainer tabsContainerA04 = A04();
            tabsContainerA04.A03 = 0;
            tabsContainerA04.A04 = 0;
            tabsContainerA04.invalidate();
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // p000X.InterfaceC12370Yv
    public void CJ5(int i, float f, int i2) {
        int i3;
        float f2;
        float f3 = i + f;
        int i4 = i + 1;
        if (this.A06 > f3) {
            f2 = 1.0f - f;
            i3 = i4;
            i4 = i;
        } else {
            i3 = i;
            f2 = f;
        }
        if (f > 0.0f) {
            if (!this.A04) {
                A03(this, i4);
            } else if (this.A09 && this.A00 != 0 && i >= 0 && i != A04().getChildCount() - 1) {
                scrollTo(A00(this, i) + ((int) (f * (AbstractC36435HSq.A0M(AbstractC36440HSv.A0G(this, i)) + AbstractC36435HSq.A0M(AbstractC36440HSv.A0G(this, i4)) + A04().A0F()))), 0);
            }
        }
        this.A06 = f3;
        TabsContainer tabsContainerA04 = A04();
        boolean zA1W = AbstractC22357AkI.A1W(i3, tabsContainerA04.getChildCount());
        boolean z = i4 < tabsContainerA04.getChildCount();
        if (zA1W && z) {
            View viewA0L = AbstractC36436HSr.A0L(i3, tabsContainerA04);
            View viewA0L2 = AbstractC36436HSr.A0L(i4, tabsContainerA04);
            tabsContainerA04.A03 = (int) (viewA0L.getLeft() + ((viewA0L2.getLeft() - r2) * f2));
            tabsContainerA04.A04 = (int) (viewA0L.getRight() + ((viewA0L2.getRight() - r2) * f2));
            if (tabsContainerA04.A06) {
                ((InterfaceC44230KtC) viewA0L2).CZ8(f2);
                ((InterfaceC44230KtC) viewA0L).CZ8(1.0f - f2);
                if (i3 < i4) {
                    for (int i5 = i3 - 1; -1 < i5; i5--) {
                        KeyEvent.Callback childAt = tabsContainerA04.getChildAt(i5);
                        C24750yX.A0K(childAt, "null cannot be cast to non-null type com.facebook.fbui.widget.pagerindicator.TabbedViewPagerIndicator.TabProgressListenerView");
                        ((InterfaceC44230KtC) childAt).CZ8(0.0f);
                    }
                } else {
                    int childCount = tabsContainerA04.getChildCount();
                    for (int i6 = i3 + 1; i6 < childCount; i6++) {
                        KeyEvent.Callback childAt2 = tabsContainerA04.getChildAt(i6);
                        C24750yX.A0K(childAt2, "null cannot be cast to non-null type com.facebook.fbui.widget.pagerindicator.TabbedViewPagerIndicator.TabProgressListenerView");
                        ((InterfaceC44230KtC) childAt2).CZ8(0.0f);
                    }
                }
            }
            tabsContainerA04.invalidate();
        }
    }

    @Override // p000X.InterfaceC12370Yv
    public void CJ6(int i) {
        TabsContainer tabsContainerA04 = A04();
        AbstractC36436HSr.A0L(tabsContainerA04.A00, tabsContainerA04).setSelected(false);
        AbstractC36436HSr.A0L(i, tabsContainerA04).setSelected(true);
        tabsContainerA04.A00 = i;
        tabsContainerA04.invalidate();
        if (A04().getWindowToken() == null || !A04().A05) {
            post(new KUG(this, i));
        } else {
            boolean z = this.A04;
            int i2 = this.A00;
            if (z) {
                if ((i2 == 2 || i2 == 0) && !this.A09) {
                    smoothScrollTo(A00(this, i), 0);
                    TabsContainer tabsContainerA042 = A04();
                    tabsContainerA042.A03 = 0;
                    tabsContainerA042.A04 = 0;
                    tabsContainerA042.invalidate();
                }
            } else if (i2 == 0) {
                A03(this, i);
                TabsContainer tabsContainerA0422 = A04();
                tabsContainerA0422.A03 = 0;
                tabsContainerA0422.A04 = 0;
                tabsContainerA0422.invalidate();
            }
        }
        A02(i);
        AbstractC49542Gf.A07(this, AbstractC36440HSv.A0G(this, i).getContentDescription());
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onDetachedFromWindow() {
        int iA06 = C0DX.A06(-973439408);
        super.onDetachedFromWindow();
        C0DX.A0C(-1840368353, iA06);
    }

    @Override // android.widget.HorizontalScrollView, android.widget.FrameLayout, android.view.ViewGroup, android.view.View
    public void onLayout(boolean z, int i, int i2, int i3, int i4) {
        super.onLayout(z, i, i2, i3, i4);
        if (this.A02 != null) {
            int i5 = (int) this.A06;
            if (!z || i5 < 0 || i5 >= A04().getChildCount()) {
                return;
            }
            smoothScrollTo(A00(this, i5), 0);
        }
    }

    @Override // android.widget.HorizontalScrollView, android.widget.FrameLayout, android.view.View
    public void onMeasure(int i, int i2) {
        setFillViewport(false);
        super.onMeasure(i, i2);
        if (A04().getMeasuredWidth() >= getMeasuredWidth() || !this.A05) {
            return;
        }
        setFillViewport(true);
        int childCount = A04().getChildCount();
        for (int i3 = 0; i3 < childCount; i3++) {
            View viewA0G = AbstractC36440HSv.A0G(this, i3);
            ViewGroup.LayoutParams layoutParams = viewA0G.getLayoutParams();
            C24750yX.A0K(layoutParams, "null cannot be cast to non-null type android.widget.LinearLayout.LayoutParams");
            LinearLayout.LayoutParams layoutParams2 = (LinearLayout.LayoutParams) layoutParams;
            ((ViewGroup.LayoutParams) layoutParams2).width = 1;
            layoutParams2.weight = 1.0f;
            viewA0G.setLayoutParams(layoutParams2);
        }
        super.onMeasure(i, i2);
        for (int i4 = 0; i4 < childCount; i4++) {
            View viewA0G2 = AbstractC36440HSv.A0G(this, i4);
            if ((viewA0G2 instanceof FbTextView) && ((TextView) viewA0G2).getLayout().getEllipsisCount(0) > 0) {
                setFillViewport(true);
                for (int i5 = 0; i5 < childCount; i5++) {
                    View viewA0G3 = AbstractC36440HSv.A0G(this, i5);
                    ViewGroup.LayoutParams layoutParams3 = viewA0G3.getLayoutParams();
                    C24750yX.A0K(layoutParams3, "null cannot be cast to non-null type android.widget.LinearLayout.LayoutParams");
                    LinearLayout.LayoutParams layoutParams4 = (LinearLayout.LayoutParams) layoutParams3;
                    ((ViewGroup.LayoutParams) layoutParams4).width = -2;
                    layoutParams4.weight = 1.0f;
                    viewA0G3.setLayoutParams(layoutParams4);
                }
                super.onMeasure(i, i2);
                return;
            }
        }
    }

    public class TabsContainer extends SegmentedLinearLayout {
        public int A00;
        public int A01;
        public int A02;
        public int A03;
        public int A04;
        public boolean A05;
        public boolean A06;
        public final Paint A07;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public TabsContainer(Context context, AttributeSet attributeSet) {
            super(context, attributeSet);
            C24750yX.A0G(context, 1);
            this.A07 = AbstractC36435HSq.A0V(1);
            this.A01 = C01932._name_removed__res_0x7f1e021a;
            setWillNotDraw(false);
        }

        @Override // com.facebook.fbui.widget.layout.SegmentedLinearLayout, android.widget.LinearLayout, android.view.View
        public void onDraw(Canvas canvas) {
            C24750yX.A0G(canvas, 0);
            super.onDraw(canvas);
            if (getChildCount() != 0) {
                if (this.A03 == 0 && this.A04 == 0) {
                    View viewA0L = AbstractC36436HSr.A0L(this.A00, this);
                    this.A03 = viewA0L.getLeft();
                    this.A04 = viewA0L.getRight();
                }
                canvas.drawRect(this.A03, r1 - this.A02, this.A04, getMeasuredHeight(), this.A07);
            }
        }

        @Override // com.facebook.widget.CustomLinearLayout, android.widget.LinearLayout, android.view.ViewGroup, android.view.View
        public void onLayout(boolean z, int i, int i2, int i3, int i4) {
            super.onLayout(z, i, i2, i3, i4);
            if (z) {
                this.A03 = 0;
                this.A04 = 0;
            }
        }

        @Override // com.facebook.widget.CustomLinearLayout, android.widget.LinearLayout, android.view.View
        public void onMeasure(int i, int i2) {
            super.onMeasure(i, i2);
            this.A05 = true;
        }

        /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
        public TabsContainer(Context context) {
            this(context, null);
            C24750yX.A0G(context, 1);
        }

        public /* synthetic */ TabsContainer(Context context, AttributeSet attributeSet, int i, DefaultConstructorMarker defaultConstructorMarker) {
            this(context, AbstractC165647oU.A0H(attributeSet, i));
        }
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public TabbedViewPagerIndicator(Context context) {
        this(context, null, R.attr._name_removed__res_0x7f040d20);
        C24750yX.A0G(context, 1);
    }

    public /* synthetic */ TabbedViewPagerIndicator(Context context, AttributeSet attributeSet, int i, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this(context, AbstractC165647oU.A0H(attributeSet, i2), (i2 & 4) != 0 ? R.attr._name_removed__res_0x7f040d20 : i);
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public TabbedViewPagerIndicator(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, R.attr._name_removed__res_0x7f040d20);
        C24750yX.A0G(context, 1);
    }
}
