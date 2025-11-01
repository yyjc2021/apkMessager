package com.facebook.fbui.widget.contentview;

import android.content.Context;
import android.content.res.Resources;
import android.content.res.TypedArray;
import android.graphics.Canvas;
import android.graphics.drawable.Drawable;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.util.TypedValue;
import android.view.View;
import android.view.ViewGroup;
import android.view.accessibility.AccessibilityNodeInfo;
import com.facebook.fbui.widget.layout.ImageBlockLayout;
import com.facebook.orca.R;
import com.facebook.orca.R$dimen.C01882;
import com.google.common.base.Preconditions;
import p000X.AbstractC165627oS;
import p000X.AbstractC36435HSq;
import p000X.AbstractC36437HSs;
import p000X.AbstractC41011Jai;
import p000X.AbstractC43441vY;
import p000X.AbstractC49542Gf;
import p000X.AnonymousClass001;
import p000X.C0RG;
import p000X.C18O;
import p000X.C41923Jro;
import p000X.HTS;
import p000X.I08;

/* loaded from: classes8.dex */
public class ContentView extends ImageBlockLayout {
    public static final int[] A09 = {R.attr._name_removed__res_0x7f0402ab, R.attr._name_removed__res_0x7f0402aa, R.attr._name_removed__res_0x7f0402a9, R.attr._name_removed__res_0x7f0402a8, R.attr._name_removed__res_0x7f0402ac};
    public int A00;
    public int A01;
    public int A02;
    public C41923Jro A03;
    public C41923Jro A04;
    public C41923Jro A05;
    public Integer A06;
    public boolean A07;
    public boolean A08;

    public ContentView(Context context, AttributeSet attributeSet, int i) throws Resources.NotFoundException {
        super(context, attributeSet, i);
        this.A07 = true;
        this.A05 = new C41923Jro(this);
        this.A04 = new C41923Jro(this);
        this.A03 = new C41923Jro(this);
        TypedValue typedValueA0g = AbstractC36435HSq.A0g();
        context.getTheme().resolveAttribute(R.attr._name_removed__res_0x7f0402ad, typedValueA0g, true);
        AbstractC41011Jai.A01(context, this.A05.A05, typedValueA0g.resourceId);
        context.getTheme().resolveAttribute(R.attr._name_removed__res_0x7f0402a7, typedValueA0g, true);
        AbstractC41011Jai.A01(context, this.A04.A05, typedValueA0g.resourceId);
        context.getTheme().resolveAttribute(R.attr._name_removed__res_0x7f0402a4, typedValueA0g, true);
        AbstractC41011Jai.A01(context, this.A03.A05, typedValueA0g.resourceId);
        boolean z = false;
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, AbstractC43441vY.A0M, i, 0);
        int resourceId = typedArrayObtainStyledAttributes.getResourceId(8, 0);
        if (resourceId > 0) {
            this.A05.A0B(AbstractC36437HSs.A0w(this, resourceId));
        } else {
            this.A05.A0B(typedArrayObtainStyledAttributes.getText(8));
        }
        requestLayout();
        invalidate();
        int resourceId2 = typedArrayObtainStyledAttributes.getResourceId(4, 0);
        if (resourceId2 > 0) {
            this.A04.A0B(AbstractC36437HSs.A0w(this, resourceId2));
        } else {
            this.A04.A0B(typedArrayObtainStyledAttributes.getText(4));
        }
        requestLayout();
        invalidate();
        int resourceId3 = typedArrayObtainStyledAttributes.getResourceId(1, 0);
        if (resourceId3 > 0) {
            this.A03.A0B(AbstractC36437HSs.A0w(this, resourceId3));
        } else {
            this.A03.A0B(typedArrayObtainStyledAttributes.getText(1));
        }
        requestLayout();
        invalidate();
        int resourceId4 = typedArrayObtainStyledAttributes.getResourceId(9, 0);
        if (resourceId4 > 0) {
            this.A05.A07(resourceId4);
            requestLayout();
            invalidate();
        }
        int resourceId5 = typedArrayObtainStyledAttributes.getResourceId(5, 0);
        if (resourceId5 > 0) {
            this.A04.A07(resourceId5);
            requestLayout();
            invalidate();
        }
        int resourceId6 = typedArrayObtainStyledAttributes.getResourceId(2, 0);
        if (resourceId6 > 0) {
            this.A03.A07(resourceId6);
            requestLayout();
            invalidate();
        }
        Integer num = C0RG.A00(5)[typedArrayObtainStyledAttributes.getInteger(6, 0)];
        if (num != this.A06) {
            this.A06 = num;
            TypedValue typedValueA0g2 = AbstractC36435HSq.A0g();
            getContext().getTheme().resolveAttribute(A09[this.A06.intValue()], typedValueA0g2, true);
            int i2 = typedValueA0g2.resourceId;
            int dimensionPixelSize = getResources().getDimensionPixelSize(i2 == 0 ? C01882._name_removed__res_0x7f190002 : i2);
            this.A01 = dimensionPixelSize;
            A0G(dimensionPixelSize, dimensionPixelSize);
            requestLayout();
        }
        this.A07 = typedArrayObtainStyledAttributes.getBoolean(0, true);
        boolean zHasValue = typedArrayObtainStyledAttributes.hasValue(7);
        boolean zHasValue2 = typedArrayObtainStyledAttributes.hasValue(3);
        Preconditions.checkState(AnonymousClass001.A1P(zHasValue ? 1 : 0, zHasValue2 ? 1 : 0), "titleMaxLines and subtitleMaxLines must both be specified if one is specified");
        if (zHasValue && zHasValue2) {
            z = true;
        }
        this.A08 = z;
        this.A02 = typedArrayObtainStyledAttributes.getInteger(7, 1);
        this.A00 = typedArrayObtainStyledAttributes.getInteger(3, 1);
        A01(this);
        typedArrayObtainStyledAttributes.recycle();
        if (super.A06 != 16) {
            super.A06 = 16;
            requestLayout();
        }
    }

    private void A00(View view) {
        C41923Jro c41923Jro;
        if (view.getLayoutParams() instanceof I08) {
            int iIntValue = ((I08) view.getLayoutParams()).A00.intValue();
            if (iIntValue == 0) {
                c41923Jro = this.A05;
            } else if (iIntValue == 1) {
                c41923Jro = this.A04;
            } else if (iIntValue != 2) {
                return;
            } else {
                c41923Jro = this.A03;
            }
            c41923Jro.A04 = null;
            c41923Jro.A05 = null;
            c41923Jro.A03 = null;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:6:0x000a  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static void A01(ContentView contentView) {
        boolean z;
        boolean z2 = true;
        if (contentView.A02 >= 0) {
            z = contentView.A00 >= 0;
        }
        Preconditions.checkState(z, "titleMaxLines and subtitleMaxLines must be non-negative");
        if (contentView.A07 && contentView.A08) {
            z2 = false;
        }
        Preconditions.checkState(z2, "maxLinesFromThumbnailSize must be false if titleMaxLines and subtitleMaxLines are specified");
    }

    @Override // com.facebook.fbui.widget.layout.ImageBlockLayout
    public void A0H(Drawable drawable) {
        int i = this.A01;
        A0G(i, i);
        super.A0H(drawable);
    }

    @Override // com.facebook.fbui.widget.layout.ImageBlockLayout, android.view.ViewGroup
    public void addView(View view, int i, ViewGroup.LayoutParams layoutParams) {
        C41923Jro c41923Jro;
        if (layoutParams instanceof I08) {
            int iIntValue = ((I08) layoutParams).A00.intValue();
            if (iIntValue == 0) {
                c41923Jro = this.A05;
            } else if (iIntValue == 1) {
                c41923Jro = this.A04;
            } else if (iIntValue == 2) {
                c41923Jro = this.A03;
            }
            View view2 = c41923Jro.A04;
            if (view2 != null) {
                i = indexOfChild(view2);
                removeView(view2);
            }
            c41923Jro.A04 = view;
            c41923Jro.A05 = null;
            c41923Jro.A03 = null;
        }
        super.addView(view, i, layoutParams);
        if (view == this.A0L) {
            int i2 = this.A01;
            A0G(i2, i2);
        }
    }

    @Override // com.facebook.fbui.widget.layout.ImageBlockLayout, p000X.HTS, android.view.ViewGroup
    public boolean checkLayoutParams(ViewGroup.LayoutParams layoutParams) {
        return layoutParams != null && (layoutParams instanceof I08);
    }

    @Override // com.facebook.fbui.widget.layout.ImageBlockLayout, p000X.HTS, android.view.ViewGroup, android.view.View
    public void dispatchDraw(Canvas canvas) {
        super.dispatchDraw(canvas);
        this.A05.A0A(canvas);
        this.A04.A0A(canvas);
        this.A03.A0A(canvas);
    }

    @Override // com.facebook.fbui.widget.layout.ImageBlockLayout, p000X.HTS, android.view.ViewGroup
    public /* bridge */ /* synthetic */ ViewGroup.LayoutParams generateDefaultLayoutParams() {
        return HTS.A0E();
    }

    @Override // com.facebook.fbui.widget.layout.ImageBlockLayout, p000X.HTS, android.view.ViewGroup
    public /* bridge */ /* synthetic */ ViewGroup.LayoutParams generateLayoutParams(AttributeSet attributeSet) {
        return new I08(getContext(), attributeSet);
    }

    @Override // android.view.View
    public void onInitializeAccessibilityNodeInfo(AccessibilityNodeInfo accessibilityNodeInfo) {
        super.onInitializeAccessibilityNodeInfo(accessibilityNodeInfo);
        if (TextUtils.isEmpty(accessibilityNodeInfo.getContentDescription())) {
            StringBuilder sbA0k = AnonymousClass001.A0k();
            AbstractC49542Gf.A08(this.A05.A05(), sbA0k, true);
            AbstractC49542Gf.A08(this.A04.A05(), sbA0k, true);
            AbstractC49542Gf.A08(this.A03.A05(), sbA0k, true);
            if (TextUtils.isEmpty(sbA0k)) {
                return;
            }
            accessibilityNodeInfo.setContentDescription(sbA0k.toString());
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:15:0x0044  */
    /* JADX WARN: Removed duplicated region for block: B:18:0x0055  */
    /* JADX WARN: Removed duplicated region for block: B:20:0x005c  */
    /* JADX WARN: Removed duplicated region for block: B:23:0x0066  */
    @Override // com.facebook.fbui.widget.layout.ImageBlockLayout, p000X.HTS, android.view.View
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void onMeasure(int i, int i2) {
        int i3;
        int iA1W;
        Integer numA01;
        Integer num;
        if (this.A07 || this.A08) {
            C41923Jro c41923Jro = this.A05;
            boolean zA0C = c41923Jro.A0C();
            C41923Jro c41923Jro2 = this.A04;
            boolean zA0C2 = c41923Jro2.A0C();
            C41923Jro c41923Jro3 = this.A03;
            boolean zA0C3 = c41923Jro3.A0C();
            if (this.A07) {
                Integer num2 = this.A06;
                i3 = 2;
                if (num2 == C0RG.A0N) {
                    if (zA0C3) {
                        this.A02 = 1;
                        c41923Jro.A06(1);
                    } else {
                        this.A02 = 2;
                        c41923Jro.A06(2);
                    }
                    this.A00 = 1;
                    c41923Jro2.A06(1);
                    iA1W = zA0C2;
                } else if (num2 == C0RG.A0Y) {
                    this.A02 = 2;
                    c41923Jro.A06(2);
                    if (zA0C3) {
                        i3 = 1;
                    }
                } else {
                    this.A02 = 1;
                    c41923Jro.A06(1);
                    this.A00 = 1;
                    c41923Jro2.A06(1);
                    zA0C3 = false;
                    iA1W = C18O.A1W(num2, C0RG.A0C);
                }
                c41923Jro3.A06(1);
                int iA01 = AbstractC165627oS.A01(zA0C ? 1 : 0);
                c41923Jro.A02 = iA01;
                numA01 = C41923Jro.A01(c41923Jro);
                num = C0RG.A00;
                if (numA01 == num) {
                    c41923Jro.A04.setVisibility(iA01);
                }
                int iA012 = AbstractC165627oS.A01(iA1W);
                c41923Jro2.A02 = iA012;
                if (C41923Jro.A01(c41923Jro2) == num) {
                    c41923Jro2.A04.setVisibility(iA012);
                }
                int i4 = zA0C3 ? 0 : 8;
                c41923Jro3.A02 = i4;
                if (C41923Jro.A01(c41923Jro3) == num) {
                    c41923Jro3.A04.setVisibility(i4);
                }
            } else {
                int i5 = this.A02;
                this.A02 = i5;
                c41923Jro.A06(i5);
                i3 = this.A00;
            }
            this.A00 = i3;
            c41923Jro2.A06(i3);
            iA1W = zA0C2;
            c41923Jro3.A06(1);
            int iA013 = AbstractC165627oS.A01(zA0C ? 1 : 0);
            c41923Jro.A02 = iA013;
            numA01 = C41923Jro.A01(c41923Jro);
            num = C0RG.A00;
            if (numA01 == num) {
            }
            int iA0122 = AbstractC165627oS.A01(iA1W);
            c41923Jro2.A02 = iA0122;
            if (C41923Jro.A01(c41923Jro2) == num) {
            }
            if (zA0C3) {
            }
            c41923Jro3.A02 = i4;
            if (C41923Jro.A01(c41923Jro3) == num) {
            }
        }
        super.onMeasure(i, i2);
    }

    @Override // com.facebook.fbui.widget.layout.ImageBlockLayout, android.view.ViewGroup, android.view.ViewManager
    public void removeView(View view) {
        if (view != null) {
            A00(view);
            super.removeView(view);
        }
    }

    @Override // com.facebook.fbui.widget.layout.ImageBlockLayout, android.view.ViewGroup
    public void removeViewInLayout(View view) {
        if (view != null) {
            A00(view);
            super.removeViewInLayout(view);
        }
    }

    public void setMaxLines(int i, int i2) {
        if (this.A08 && this.A02 == i && this.A00 == i2) {
            return;
        }
        this.A02 = i;
        this.A00 = i2;
        this.A08 = true;
        A01(this);
        requestLayout();
        invalidate();
    }

    public ContentView(Context context) {
        this(context, null);
    }

    @Override // com.facebook.fbui.widget.layout.ImageBlockLayout, p000X.HTS, android.view.ViewGroup
    public /* bridge */ /* synthetic */ ViewGroup.LayoutParams generateLayoutParams(ViewGroup.LayoutParams layoutParams) {
        if (!(layoutParams instanceof I08)) {
            return HTS.A0E();
        }
        return layoutParams;
    }

    public ContentView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, R.attr._name_removed__res_0x7f0402a5);
    }
}
