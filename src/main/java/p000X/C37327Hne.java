package p000X;

import android.content.Context;
import android.content.res.ColorStateList;
import android.graphics.Color;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.GradientDrawable;
import android.graphics.drawable.RippleDrawable;
import android.text.Layout;
import android.text.TextUtils;
import android.util.StateSet;
import android.view.PointerIcon;
import android.view.View;
import android.view.ViewGroup;
import android.view.accessibility.AccessibilityNodeInfo;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.core.view.accessibility.AccessibilityNodeInfoCompat;
import com.facebook.orca.R$layout.C01932;
import com.google.android.material.tabs.TabLayout;

/* renamed from: X.Hne */
/* loaded from: classes8.dex */
public final class C37327Hne extends LinearLayout {
    public Drawable A00;
    public ImageView A01;
    public TextView A02;
    public JT0 A03;
    public int A04;
    public final /* synthetic */ TabLayout A05;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v22, types: [android.graphics.drawable.RippleDrawable] */
    /* JADX WARN: Type inference failed for: r10v0, types: [X.Hne, android.view.View, android.widget.LinearLayout] */
    public C37327Hne(Context context, TabLayout tabLayout) {
        super(context);
        this.A05 = tabLayout;
        this.A04 = 2;
        TabLayout tabLayout2 = this.A05;
        int i = tabLayout2.A0X;
        GradientDrawable gradientDrawable = null;
        if (i != 0) {
            Drawable drawableA0U = AbstractC36437HSs.A0U(context, i);
            this.A00 = drawableA0U;
            if (drawableA0U != null && drawableA0U.isStateful()) {
                AbstractC36436HSr.A16(this.A00, this);
            }
        } else {
            this.A00 = null;
        }
        GradientDrawable gradientDrawableA0c = AbstractC36435HSq.A0c();
        gradientDrawableA0c.setColor(0);
        ColorStateList colorStateList = tabLayout2.A0G;
        if (colorStateList != null) {
            GradientDrawable gradientDrawableA0c2 = AbstractC36435HSq.A0c();
            gradientDrawableA0c2.setCornerRadius(1.0E-5f);
            gradientDrawableA0c2.setColor(-1);
            int[] iArr = AbstractC40574JJq.A02;
            int iA0B = AbstractC36437HSs.A0B(colorStateList, AbstractC40574JJq.A01);
            int iA06 = AbstractC43351vP.A06(iA0B, Math.min(Color.alpha(iA0B) * 2, 255));
            int[][] iArr2 = {iArr, StateSet.NOTHING};
            int iA0B2 = AbstractC36437HSs.A0B(colorStateList, AbstractC40574JJq.A00);
            ColorStateList colorStateListA0O = AbstractC36438HSt.A0O(iArr2, iA06, AbstractC43351vP.A06(iA0B2, Math.min(Color.alpha(iA0B2) * 2, 255)));
            if (tabLayout2.A0O) {
                gradientDrawableA0c = null;
            } else {
                gradientDrawable = gradientDrawableA0c2;
            }
            gradientDrawableA0c = new RippleDrawable(colorStateListA0O, gradientDrawableA0c, gradientDrawable);
        }
        setBackground(gradientDrawableA0c);
        tabLayout2.invalidate();
        setPaddingRelative(tabLayout.A0A, tabLayout.A0B, tabLayout.A09, tabLayout.A08);
        setGravity(17);
        setOrientation(!tabLayout.A0M ? 1 : 0);
        setClickable(true);
        setPointerIcon(PointerIcon.getSystemIcon(getContext(), 1002));
    }

    /* JADX WARN: Removed duplicated region for block: B:114:0x00d6  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void A00() {
        boolean z;
        JT0 jt0 = this.A03;
        if (this.A01 == null) {
            ImageView imageView = (ImageView) ECH.A06(this).inflate(C01932._name_removed__res_0x7f1e0198, (ViewGroup) this, false);
            this.A01 = imageView;
            addView(imageView, 0);
        }
        if (this.A02 == null) {
            TextView textView = (TextView) ECF.A0C(ECH.A06(this), this, C01932._name_removed__res_0x7f1e0199);
            this.A02 = textView;
            addView(textView);
            this.A04 = this.A02.getMaxLines();
        }
        TextView textView2 = this.A02;
        TabLayout tabLayout = this.A05;
        textView2.setTextAppearance(tabLayout.A0D);
        ColorStateList colorStateList = tabLayout.A0H;
        if (colorStateList != null) {
            this.A02.setTextColor(colorStateList);
        }
        TextView textView3 = this.A02;
        ImageView imageView2 = this.A01;
        JT0 jt02 = this.A03;
        CharSequence charSequence = jt02 != null ? jt02.A03 : null;
        if (imageView2 != null) {
            imageView2.setVisibility(8);
            imageView2.setImageDrawable(null);
        }
        boolean zIsEmpty = TextUtils.isEmpty(charSequence);
        if (textView3 != null) {
            if (zIsEmpty) {
                textView3.setVisibility(8);
                textView3.setText((CharSequence) null);
            } else {
                textView3.setText(charSequence);
                textView3.setVisibility(0);
                setVisibility(0);
            }
        }
        if (imageView2 != null) {
            ViewGroup.MarginLayoutParams marginLayoutParamsA0i = AbstractC36435HSq.A0i(imageView2);
            int iA00 = (zIsEmpty || imageView2.getVisibility() != 0) ? 0 : (int) AbstractC41119JcU.A00(getContext(), 8);
            if (tabLayout.A0M) {
                if (iA00 != marginLayoutParamsA0i.getMarginEnd()) {
                    marginLayoutParamsA0i.setMarginEnd(iA00);
                    marginLayoutParamsA0i.bottomMargin = 0;
                    imageView2.setLayoutParams(marginLayoutParamsA0i);
                    imageView2.requestLayout();
                }
            } else if (iA00 != marginLayoutParamsA0i.bottomMargin) {
                marginLayoutParamsA0i.bottomMargin = iA00;
                marginLayoutParamsA0i.setMarginEnd(0);
                imageView2.setLayoutParams(marginLayoutParamsA0i);
                imageView2.requestLayout();
            }
        }
        if (zIsEmpty) {
            charSequence = null;
        }
        setTooltipText(charSequence);
        ImageView imageView3 = this.A01;
        if (imageView3 != null) {
            imageView3.addOnLayoutChangeListener(new ViewOnLayoutChangeListenerC36505HWd(imageView3, this, 4));
        }
        TextView textView4 = this.A02;
        if (textView4 != null) {
            textView4.addOnLayoutChangeListener(new ViewOnLayoutChangeListenerC36505HWd(textView4, this, 4));
        }
        if (jt0 == null) {
            z = false;
        } else {
            if (!TextUtils.isEmpty(null)) {
                setContentDescription(null);
            }
            TabLayout tabLayout2 = jt0.A02;
            if (tabLayout2 == null) {
                throw AnonymousClass001.A0L("Tab not attached to a TabLayout");
            }
            JT0 jt03 = tabLayout2.A0L;
            int i = jt03 != null ? jt03.A00 : -1;
            z = true;
            if (i != jt0.A00) {
            }
        }
        setSelected(z);
    }

    @Override // android.view.ViewGroup, android.view.View
    public void drawableStateChanged() {
        super.drawableStateChanged();
        int[] drawableState = getDrawableState();
        Drawable drawable = this.A00;
        if (drawable != null && drawable.isStateful() && drawable.setState(drawableState)) {
            invalidate();
            this.A05.invalidate();
        }
    }

    @Override // android.view.View
    public void onInitializeAccessibilityNodeInfo(AccessibilityNodeInfo accessibilityNodeInfo) {
        super.onInitializeAccessibilityNodeInfo(accessibilityNodeInfo);
        AccessibilityNodeInfoCompat accessibilityNodeInfoCompat = new AccessibilityNodeInfoCompat(accessibilityNodeInfo);
        accessibilityNodeInfoCompat.A0H(C11760Vo.A00(0, 1, this.A03.A00, 1, false, isSelected()));
        if (isSelected()) {
            AbstractC36437HSs.A1L(accessibilityNodeInfoCompat);
        }
        accessibilityNodeInfoCompat.A0F(getResources().getString(2132024503));
    }

    @Override // android.widget.LinearLayout, android.view.View
    public void onMeasure(int i, int i2) {
        Layout layout;
        int size = View.MeasureSpec.getSize(i);
        int mode = View.MeasureSpec.getMode(i);
        TabLayout tabLayout = this.A05;
        int i3 = tabLayout.A07;
        if (i3 > 0 && (mode == 0 || size > i3)) {
            i = AbstractC36436HSr.A06(i3);
        }
        super.onMeasure(i, i2);
        if (this.A02 != null) {
            float f = tabLayout.A01;
            int i4 = this.A04;
            ImageView imageView = this.A01;
            if (imageView == null || imageView.getVisibility() != 0) {
                TextView textView = this.A02;
                if (textView != null && textView.getLineCount() > 1) {
                    f = tabLayout.A00;
                }
            } else {
                i4 = 1;
            }
            float textSize = this.A02.getTextSize();
            int lineCount = this.A02.getLineCount();
            int maxLines = this.A02.getMaxLines();
            if (f != textSize || (maxLines >= 0 && i4 != maxLines)) {
                if (tabLayout.A03 != 1 || f <= textSize || lineCount != 1 || ((layout = this.A02.getLayout()) != null && layout.getLineWidth(0) * (f / layout.getPaint().getTextSize()) <= AbstractC36438HSt.A0J(this, getMeasuredWidth()))) {
                    this.A02.setTextSize(0, f);
                    this.A02.setMaxLines(i4);
                    super.onMeasure(i, i2);
                }
            }
        }
    }

    @Override // android.view.View
    public boolean performClick() {
        boolean zPerformClick = super.performClick();
        if (this.A03 == null) {
            return zPerformClick;
        }
        if (!zPerformClick) {
            playSoundEffect(0);
        }
        JT0 jt0 = this.A03;
        TabLayout tabLayout = jt0.A02;
        if (tabLayout == null) {
            throw AnonymousClass001.A0L("Tab not attached to a TabLayout");
        }
        tabLayout.A07(jt0, true);
        return true;
    }

    @Override // android.view.View
    public void setSelected(boolean z) {
        isSelected();
        super.setSelected(z);
        TextView textView = this.A02;
        if (textView != null) {
            textView.setSelected(z);
        }
        ImageView imageView = this.A01;
        if (imageView != null) {
            imageView.setSelected(z);
        }
    }
}
