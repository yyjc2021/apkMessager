package androidx.appcompat.widget;

import android.content.Context;
import android.content.res.Configuration;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.view.KeyEvent;
import android.view.View;
import android.view.ViewGroup;
import android.view.accessibility.AccessibilityEvent;
import android.widget.LinearLayout;
import androidx.appcompat.view.menu.ActionMenuItemView;
import com.facebook.media.attachment.Kaleidoscope;
import p000X.AbstractC36435HSq;
import p000X.AbstractC36436HSr;
import p000X.AbstractC36437HSs;
import p000X.AbstractC36438HSt;
import p000X.AbstractC93754aD;
import p000X.AnonymousClass001;
import p000X.C0DX;
import p000X.C37321HnY;
import p000X.C37371Hou;
import p000X.C37388HpO;
import p000X.C42287K1s;
import p000X.C42290K1v;
import p000X.HZO;
import p000X.InterfaceC44071Kqc;
import p000X.InterfaceC44199Ksh;
import p000X.InterfaceC44200Ksi;
import p000X.InterfaceC44405Kw9;
import p000X.InterfaceC44406KwA;
import p000X.InterfaceC44408KwC;
import p000X.K23;
import p000X.K2O;
import p000X.K2Q;

/* loaded from: classes8.dex */
public class ActionMenuView extends LinearLayoutCompat implements InterfaceC44199Ksh, InterfaceC44200Ksi {
    public int A00;
    public int A01;
    public int A02;
    public Context A03;
    public InterfaceC44405Kw9 A04;
    public K2O A05;
    public InterfaceC44406KwA A06;
    public K23 A07;
    public InterfaceC44071Kqc A08;
    public boolean A09;
    public int A0A;
    public boolean A0B;

    public ActionMenuView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.mBaselineAligned = false;
        float fA05 = AbstractC36438HSt.A05(context);
        this.A01 = (int) (56.0f * fA05);
        this.A00 = (int) (fA05 * 4.0f);
        this.A03 = context;
        this.A02 = 0;
    }

    private boolean A00(int i) {
        boolean zBl4 = false;
        if (i == 0) {
            return false;
        }
        KeyEvent.Callback childAt = getChildAt(i - 1);
        KeyEvent.Callback childAt2 = getChildAt(i);
        if (i < getChildCount() && (childAt instanceof InterfaceC44408KwC)) {
            zBl4 = false | ((InterfaceC44408KwC) childAt).Bl4();
        }
        return (i <= 0 || !(childAt2 instanceof InterfaceC44408KwC)) ? zBl4 : zBl4 | ((InterfaceC44408KwC) childAt2).Bl5();
    }

    public K2O A01() {
        K2O k2o = this.A05;
        if (k2o != null) {
            return k2o;
        }
        Context context = getContext();
        K2O k2o2 = new K2O(context);
        this.A05 = k2o2;
        k2o2.A03 = new C42287K1s(this);
        K23 k23 = new K23(context);
        this.A07 = k23;
        k23.A0E = true;
        k23.A0F = true;
        InterfaceC44406KwA c42290K1v = this.A06;
        if (c42290K1v == null) {
            c42290K1v = new C42290K1v();
        }
        k23.A06 = c42290K1v;
        this.A05.A08(this.A03, k23);
        K23 k232 = this.A07;
        k232.A07 = this;
        K2O k2o3 = k232.A05;
        this.A05 = k2o3;
        return k2o3;
    }

    @Override // androidx.appcompat.widget.LinearLayoutCompat, android.view.ViewGroup
    /* renamed from: A02 */
    public C37388HpO generateLayoutParams(ViewGroup.LayoutParams layoutParams) {
        C37388HpO c37388HpO;
        if (layoutParams != null) {
            if (layoutParams instanceof C37388HpO) {
                C37388HpO c37388HpO2 = (C37388HpO) layoutParams;
                c37388HpO = new C37388HpO(c37388HpO2);
                c37388HpO.A04 = c37388HpO2.A04;
            } else {
                c37388HpO = new C37388HpO(layoutParams);
            }
            if (((LinearLayout.LayoutParams) c37388HpO).gravity <= 0) {
            }
            return c37388HpO;
        }
        c37388HpO = new C37388HpO(-2, -2);
        c37388HpO.A04 = false;
        ((LinearLayout.LayoutParams) c37388HpO).gravity = 16;
        return c37388HpO;
    }

    @Override // p000X.InterfaceC44200Ksi
    public void BTu(K2O k2o) {
        this.A05 = k2o;
    }

    @Override // p000X.InterfaceC44199Ksh
    public boolean BUq(K2Q k2q) {
        return this.A05.A0I(k2q, null, 0);
    }

    @Override // androidx.appcompat.widget.LinearLayoutCompat, android.view.ViewGroup
    public boolean checkLayoutParams(ViewGroup.LayoutParams layoutParams) {
        return layoutParams instanceof C37388HpO;
    }

    @Override // android.view.View
    public boolean dispatchPopulateAccessibilityEvent(AccessibilityEvent accessibilityEvent) {
        return false;
    }

    @Override // androidx.appcompat.widget.LinearLayoutCompat, android.view.ViewGroup
    public /* bridge */ /* synthetic */ C37321HnY generateDefaultLayoutParams() {
        C37388HpO c37388HpO = new C37388HpO(-2, -2);
        c37388HpO.A04 = false;
        ((LinearLayout.LayoutParams) c37388HpO).gravity = 16;
        return c37388HpO;
    }

    @Override // androidx.appcompat.widget.LinearLayoutCompat, android.view.ViewGroup
    public /* bridge */ /* synthetic */ C37321HnY generateLayoutParams(AttributeSet attributeSet) {
        return new C37388HpO(getContext(), attributeSet);
    }

    @Override // android.view.View
    public void onConfigurationChanged(Configuration configuration) {
        super.onConfigurationChanged(configuration);
        K23 k23 = this.A07;
        if (k23 != null) {
            k23.DIW();
            if (this.A07.A02()) {
                this.A07.A01();
                this.A07.A03();
            }
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onDetachedFromWindow() {
        int iA06 = C0DX.A06(-1251837996);
        super.onDetachedFromWindow();
        K23 k23 = this.A07;
        if (k23 != null) {
            k23.A01();
            C37371Hou c37371Hou = k23.A08;
            if (c37371Hou != null) {
                c37371Hou.A01();
            }
        }
        C0DX.A0C(-1776569546, iA06);
    }

    @Override // androidx.appcompat.widget.LinearLayoutCompat, android.view.ViewGroup, android.view.View
    public void onLayout(boolean z, int i, int i2, int i3, int i4) {
        int iA0G;
        int paddingLeft;
        if (!this.A0B) {
            super.onLayout(z, i, i2, i3, i4);
            return;
        }
        int childCount = getChildCount();
        int i5 = (i4 - i2) / 2;
        int i6 = this.mDividerWidth;
        int i7 = i3 - i;
        int paddingRight = (i7 - getPaddingRight()) - getPaddingLeft();
        boolean zA1R = AbstractC93754aD.A1R(getLayoutDirection());
        int i8 = 0;
        int i9 = 0;
        int i10 = 0;
        for (int i11 = 0; i11 < childCount; i11++) {
            View childAt = getChildAt(i11);
            if (childAt.getVisibility() != 8) {
                C37388HpO c37388HpO = (C37388HpO) childAt.getLayoutParams();
                if (c37388HpO.A04) {
                    int measuredWidth = childAt.getMeasuredWidth();
                    if (A00(i11)) {
                        measuredWidth += i6;
                    }
                    int measuredHeight = childAt.getMeasuredHeight();
                    if (zA1R) {
                        paddingLeft = getPaddingLeft() + ((ViewGroup.MarginLayoutParams) c37388HpO).leftMargin;
                        iA0G = paddingLeft + measuredWidth;
                    } else {
                        iA0G = AbstractC36438HSt.A0G(this) - ((ViewGroup.MarginLayoutParams) c37388HpO).rightMargin;
                        paddingLeft = iA0G - measuredWidth;
                    }
                    int i12 = i5 - (measuredHeight / 2);
                    childAt.layout(paddingLeft, i12, iA0G, measuredHeight + i12);
                    paddingRight -= measuredWidth;
                    i9 = 1;
                } else {
                    paddingRight -= AbstractC36437HSs.A0H(c37388HpO, childAt.getMeasuredWidth());
                    A00(i11);
                    i10++;
                }
            }
        }
        if (childCount == 1 && i9 == 0) {
            View childAt2 = getChildAt(0);
            int measuredWidth2 = childAt2.getMeasuredWidth();
            int measuredHeight2 = childAt2.getMeasuredHeight();
            AbstractC36436HSr.A0t(measuredWidth2, (i7 / 2) - (measuredWidth2 / 2), measuredHeight2, i5 - (measuredHeight2 / 2), childAt2);
            return;
        }
        int i13 = i10 - (i9 ^ 1);
        int iMax = Math.max(0, i13 > 0 ? paddingRight / i13 : 0);
        if (zA1R) {
            int iA0G2 = AbstractC36438HSt.A0G(this);
            while (i8 < childCount) {
                View childAt3 = getChildAt(i8);
                C37388HpO c37388HpO2 = (C37388HpO) childAt3.getLayoutParams();
                if (childAt3.getVisibility() != 8 && !c37388HpO2.A04) {
                    int i14 = iA0G2 - ((ViewGroup.MarginLayoutParams) c37388HpO2).rightMargin;
                    int measuredWidth3 = childAt3.getMeasuredWidth();
                    int measuredHeight3 = childAt3.getMeasuredHeight();
                    int i15 = i5 - (measuredHeight3 / 2);
                    childAt3.layout(i14 - measuredWidth3, i15, i14, measuredHeight3 + i15);
                    iA0G2 = i14 - ((measuredWidth3 + ((ViewGroup.MarginLayoutParams) c37388HpO2).leftMargin) + iMax);
                }
                i8++;
            }
            return;
        }
        int paddingLeft2 = getPaddingLeft();
        while (i8 < childCount) {
            View childAt4 = getChildAt(i8);
            C37388HpO c37388HpO3 = (C37388HpO) childAt4.getLayoutParams();
            if (childAt4.getVisibility() != 8 && !c37388HpO3.A04) {
                int i16 = paddingLeft2 + ((ViewGroup.MarginLayoutParams) c37388HpO3).leftMargin;
                int measuredWidth4 = childAt4.getMeasuredWidth();
                int measuredHeight4 = childAt4.getMeasuredHeight();
                int i17 = i5 - (measuredHeight4 / 2);
                childAt4.layout(i16, i17, i16 + measuredWidth4, measuredHeight4 + i17);
                paddingLeft2 = i16 + measuredWidth4 + ((ViewGroup.MarginLayoutParams) c37388HpO3).rightMargin + iMax;
            }
            i8++;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:224:0x00b2  */
    /* JADX WARN: Removed duplicated region for block: B:235:0x00e2  */
    /* JADX WARN: Removed duplicated region for block: B:260:0x0145  */
    /* JADX WARN: Removed duplicated region for block: B:266:0x0150  */
    /* JADX WARN: Removed duplicated region for block: B:301:0x01d5  */
    @Override // androidx.appcompat.widget.LinearLayoutCompat, android.view.View
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void onMeasure(int i, int i2) {
        boolean z;
        boolean z2;
        K2O k2o;
        boolean z3 = this.A0B;
        boolean zA1P = AnonymousClass001.A1P(View.MeasureSpec.getMode(i), Kaleidoscope.KS_CLASSIFY_ALLOW_STREAMING);
        this.A0B = zA1P;
        if (z3 != zA1P) {
            this.A0A = 0;
        }
        int size = View.MeasureSpec.getSize(i);
        if (this.A0B && (k2o = this.A05) != null && size != this.A0A) {
            this.A0A = size;
            k2o.A0C(true);
        }
        int childCount = getChildCount();
        if (!this.A0B) {
            for (int i3 = 0; i3 < childCount; i3++) {
                ViewGroup.MarginLayoutParams marginLayoutParamsA0i = AbstractC36435HSq.A0i(getChildAt(i3));
                marginLayoutParamsA0i.rightMargin = 0;
                marginLayoutParamsA0i.leftMargin = 0;
            }
        } else if (childCount > 0) {
            int mode = View.MeasureSpec.getMode(i2);
            int size2 = View.MeasureSpec.getSize(i);
            int size3 = View.MeasureSpec.getSize(i2);
            int iA0D = AbstractC36438HSt.A0D(this);
            int iA0H = AbstractC36438HSt.A0H(this);
            int childMeasureSpec = ViewGroup.getChildMeasureSpec(i2, iA0H, -2);
            int i4 = size2 - iA0D;
            int i5 = this.A01;
            int i6 = i4 / i5;
            int i7 = i4 % i5;
            if (i6 == 0) {
                setMeasuredDimension(i4, 0);
                return;
            }
            int i8 = i5 + (i7 / i6);
            int childCount2 = getChildCount();
            int iMax = 0;
            boolean z4 = false;
            int i9 = 0;
            int iMax2 = 0;
            int i10 = 0;
            long j = 0;
            for (int i11 = 0; i11 < childCount2; i11++) {
                View childAt = getChildAt(i11);
                if (childAt.getVisibility() != 8) {
                    boolean z5 = childAt instanceof ActionMenuItemView;
                    i9++;
                    if (z5) {
                        int i12 = this.A00;
                        childAt.setPadding(i12, 0, i12, 0);
                    }
                    C37388HpO c37388HpO = (C37388HpO) childAt.getLayoutParams();
                    c37388HpO.A03 = false;
                    c37388HpO.A01 = 0;
                    c37388HpO.A00 = 0;
                    c37388HpO.A02 = false;
                    ((ViewGroup.MarginLayoutParams) c37388HpO).leftMargin = 0;
                    ((ViewGroup.MarginLayoutParams) c37388HpO).rightMargin = 0;
                    if (z5) {
                        boolean z6 = TextUtils.isEmpty(((HZO) childAt).getText()) ^ true;
                        c37388HpO.A05 = z6;
                        int i13 = i6;
                        if (c37388HpO.A04) {
                            i13 = 1;
                        }
                        C37388HpO c37388HpO2 = (C37388HpO) childAt.getLayoutParams();
                        int iA07 = AbstractC36438HSt.A07(childMeasureSpec, iA0H);
                        HZO hzo = childAt instanceof ActionMenuItemView ? (HZO) childAt : null;
                        if (hzo != null) {
                            boolean z7 = TextUtils.isEmpty(hzo.getText()) ^ true;
                            if (i13 > 0) {
                                int i14 = 2;
                                if (!z7 || i13 >= 2) {
                                    AbstractC36436HSr.A19(childAt, i13 * i8, Integer.MIN_VALUE, iA07);
                                    int measuredWidth = childAt.getMeasuredWidth();
                                    int i15 = measuredWidth / i8;
                                    if (measuredWidth % i8 != 0) {
                                        i15++;
                                    }
                                    if (!z7 || i15 >= 2) {
                                        i14 = i15;
                                    }
                                } else {
                                    i14 = 0;
                                }
                                c37388HpO2.A02 = !c37388HpO2.A04 && z7;
                                c37388HpO2.A00 = i14;
                                AbstractC36436HSr.A19(childAt, i8 * i14, Kaleidoscope.KS_CLASSIFY_ALLOW_STREAMING, iA07);
                                iMax2 = Math.max(iMax2, i14);
                                if (c37388HpO.A02) {
                                    i10++;
                                }
                                if (c37388HpO.A04) {
                                    z4 = true;
                                }
                                i6 -= i14;
                                iMax = Math.max(iMax, childAt.getMeasuredHeight());
                                if (i14 == 1) {
                                    j |= 1 << i11;
                                }
                            }
                        }
                    }
                }
            }
            if (z4) {
                z = i9 == 2;
            }
            boolean z8 = false;
            if (i10 > 0) {
                while (i6 > 0) {
                    int i16 = 0;
                    int i17 = Integer.MAX_VALUE;
                    long j2 = 0;
                    for (int i18 = 0; i18 < childCount2; i18++) {
                        C37388HpO c37388HpO3 = (C37388HpO) getChildAt(i18).getLayoutParams();
                        if (c37388HpO3.A02) {
                            if (c37388HpO3.A00 < i17) {
                                i17 = c37388HpO3.A00;
                                j2 = 1 << i18;
                                i16 = 1;
                            } else if (c37388HpO3.A00 == i17) {
                                j2 |= 1 << i18;
                                i16++;
                            }
                        }
                    }
                    j |= j2;
                    if (i16 > i6) {
                        break;
                    }
                    int i19 = i17 + 1;
                    for (int i20 = 0; i20 < childCount2; i20++) {
                        View childAt2 = getChildAt(i20);
                        C37388HpO c37388HpO4 = (C37388HpO) childAt2.getLayoutParams();
                        if ((j2 & (1 << i20)) != 0) {
                            if (z && c37388HpO4.A05 && i6 == 1) {
                                int i21 = this.A00;
                                z = true;
                                childAt2.setPadding(i21 + i8, 0, i21, 0);
                            }
                            c37388HpO4.A00++;
                            c37388HpO4.A03 = true;
                            i6--;
                        } else if (c37388HpO4.A00 == i19) {
                            j |= 1 << i20;
                        }
                    }
                    z8 = true;
                }
            }
            if (!z4) {
                z2 = i9 == 1;
            }
            if (i6 > 0 && j != 0 && (i6 < i9 - 1 || z2 || iMax2 > 1)) {
                float fBitCount = Long.bitCount(j);
                if (!z2) {
                    if ((j & 1) != 0 && !((C37388HpO) getChildAt(0).getLayoutParams()).A05) {
                        fBitCount -= 0.5f;
                    }
                    int i22 = childCount2 - 1;
                    if ((j & (1 << i22)) != 0 && !((C37388HpO) getChildAt(i22).getLayoutParams()).A05) {
                        fBitCount -= 0.5f;
                    }
                }
                int i23 = fBitCount > 0.0f ? (int) ((i6 * i8) / fBitCount) : 0;
                for (int i24 = 0; i24 < childCount2; i24++) {
                    if ((j & (1 << i24)) != 0) {
                        View childAt3 = getChildAt(i24);
                        C37388HpO c37388HpO5 = (C37388HpO) childAt3.getLayoutParams();
                        if (childAt3 instanceof ActionMenuItemView) {
                            c37388HpO5.A01 = i23;
                            c37388HpO5.A03 = true;
                            if (i24 == 0 && !c37388HpO5.A05) {
                                ((ViewGroup.MarginLayoutParams) c37388HpO5).leftMargin = (-i23) / 2;
                            }
                        } else if (c37388HpO5.A04) {
                            c37388HpO5.A01 = i23;
                            c37388HpO5.A03 = true;
                            ((ViewGroup.MarginLayoutParams) c37388HpO5).rightMargin = (-i23) / 2;
                        } else {
                            if (i24 != 0) {
                                ((ViewGroup.MarginLayoutParams) c37388HpO5).leftMargin = i23 / 2;
                            }
                            if (i24 != childCount2 - 1) {
                                ((ViewGroup.MarginLayoutParams) c37388HpO5).rightMargin = i23 / 2;
                            }
                        }
                        z8 = true;
                    }
                }
            }
            if (z8) {
                for (int i25 = 0; i25 < childCount2; i25++) {
                    View childAt4 = getChildAt(i25);
                    C37388HpO c37388HpO6 = (C37388HpO) childAt4.getLayoutParams();
                    if (c37388HpO6.A03) {
                        AbstractC36436HSr.A19(childAt4, (c37388HpO6.A00 * i8) + c37388HpO6.A01, Kaleidoscope.KS_CLASSIFY_ALLOW_STREAMING, childMeasureSpec);
                    }
                }
            }
            if (mode != 1073741824) {
                size3 = iMax;
            }
            setMeasuredDimension(i4, size3);
            return;
        }
        super.onMeasure(i, i2);
    }

    public ActionMenuView(Context context) {
        this(context, null);
    }

    @Override // androidx.appcompat.widget.LinearLayoutCompat, android.view.ViewGroup
    public /* bridge */ /* synthetic */ ViewGroup.LayoutParams generateDefaultLayoutParams() {
        C37388HpO c37388HpO = new C37388HpO(-2, -2);
        c37388HpO.A04 = false;
        ((LinearLayout.LayoutParams) c37388HpO).gravity = 16;
        return c37388HpO;
    }

    @Override // androidx.appcompat.widget.LinearLayoutCompat, android.view.ViewGroup
    public /* bridge */ /* synthetic */ ViewGroup.LayoutParams generateLayoutParams(AttributeSet attributeSet) {
        return new C37388HpO(getContext(), attributeSet);
    }
}
