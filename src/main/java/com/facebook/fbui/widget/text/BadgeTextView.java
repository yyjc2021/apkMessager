package com.facebook.fbui.widget.text;

import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.Resources;
import android.content.res.TypedArray;
import android.graphics.Canvas;
import android.graphics.Rect;
import android.graphics.Typeface;
import android.graphics.drawable.Drawable;
import android.text.Layout;
import android.text.Spanned;
import android.text.StaticLayout;
import android.text.TextPaint;
import android.text.TextUtils;
import android.text.style.ClickableSpan;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.View;
import com.facebook.orca.R;
import com.facebook.orca.R$style.C01942;
import com.facebook.widget.text.BetterTextView;
import java.util.Locale;
import kotlin.Deprecated;
import kotlin.jvm.internal.DefaultConstructorMarker;
import p000X.AbstractC125445vO;
import p000X.AbstractC165647oU;
import p000X.AbstractC22352AkD;
import p000X.AbstractC36435HSq;
import p000X.AbstractC36436HSr;
import p000X.AbstractC36437HSs;
import p000X.AbstractC36438HSt;
import p000X.AbstractC43441vY;
import p000X.AnonymousClass001;
import p000X.C0DX;
import p000X.C24750yX;

@Deprecated(message = "UI Infra no longer maintains View based UI elements")
/* loaded from: classes8.dex */
public class BadgeTextView extends BetterTextView {
    public int A00;
    public int A01;
    public ColorStateList A02;
    public Rect A03;
    public Drawable A04;
    public CharSequence A05;
    public int A06;
    public int A07;
    public int A08;
    public int A09;
    public Layout A0A;
    public final TextPaint A0B;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public BadgeTextView(Context context, AttributeSet attributeSet, int i) throws Resources.NotFoundException {
        super(context, attributeSet, i);
        C24750yX.A0G(context, 1);
        this.A0B = new TextPaint(1);
        TypedArray typedArrayA0I = AbstractC36436HSr.A0I(context, attributeSet, AbstractC43441vY.A05, i, 0);
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(typedArrayA0I.getResourceId(4, C01942._name_removed__res_0x7f1f002c), AbstractC43441vY.A06);
        C24750yX.A0C(typedArrayObtainStyledAttributes);
        this.A02 = AbstractC125445vO.A00(context, typedArrayObtainStyledAttributes, 2);
        int dimensionPixelSize = typedArrayObtainStyledAttributes.getDimensionPixelSize(0, 15);
        int i2 = typedArrayObtainStyledAttributes.getInt(3, 0);
        float f = typedArrayObtainStyledAttributes.getFloat(4, 0.0f);
        float f2 = typedArrayObtainStyledAttributes.getFloat(5, 0.0f);
        float f3 = typedArrayObtainStyledAttributes.getFloat(6, 0.0f);
        int i3 = typedArrayObtainStyledAttributes.getInt(1, -1);
        typedArrayObtainStyledAttributes.recycle();
        ColorStateList colorStateList = this.A02;
        if (colorStateList != null) {
            this.A0B.setColor(colorStateList.getDefaultColor());
        }
        TextPaint textPaint = this.A0B;
        textPaint.setTextSize(dimensionPixelSize);
        textPaint.setShadowLayer(f3, f, f2, i2);
        if (i3 != -1) {
            textPaint.setTypeface(Typeface.defaultFromStyle(i3));
        }
        Drawable drawable = typedArrayA0I.getDrawable(0);
        this.A04 = drawable;
        if (drawable == null) {
            this.A04 = AbstractC22352AkD.A06(0);
        }
        Rect rectA0Y = AbstractC36435HSq.A0Y();
        this.A03 = rectA0Y;
        Drawable drawable2 = this.A04;
        if (drawable2 != null) {
            drawable2.getPadding(rectA0Y);
            drawable2.setBounds(0, 0, A02(), A00());
        }
        postInvalidate();
        int resourceId = typedArrayA0I.getResourceId(3, 0);
        A03(resourceId > 0 ? getResources().getString(resourceId) : typedArrayA0I.getText(3));
        int dimensionPixelSize2 = typedArrayA0I.getDimensionPixelSize(1, 0);
        if (this.A00 != dimensionPixelSize2) {
            this.A00 = dimensionPixelSize2;
            requestLayout();
            invalidate();
        }
        int dimensionPixelSize3 = typedArrayA0I.getDimensionPixelSize(5, 0);
        if (this.A01 != dimensionPixelSize3) {
            this.A01 = dimensionPixelSize3;
            requestLayout();
            invalidate();
        }
        this.A06 = typedArrayA0I.getInteger(2, 0) == 0 ? 0 : 1;
        this.A07 = typedArrayA0I.getInteger(6, 16);
        typedArrayA0I.recycle();
    }

    private final int A00() {
        Layout layout;
        Rect rect;
        CharSequence charSequence = this.A05;
        if (charSequence == null || charSequence.length() == 0 || (layout = this.A0A) == null || (rect = this.A03) == null) {
            return 0;
        }
        return layout.getLineBottom(0) + rect.top + rect.bottom;
    }

    private final int A02() {
        Layout layout;
        Rect rect;
        CharSequence charSequence = this.A05;
        if (charSequence == null || charSequence.length() == 0 || (layout = this.A0A) == null || (rect = this.A03) == null) {
            return 0;
        }
        return ((int) layout.getLineWidth(0)) + rect.left + rect.right;
    }

    public final void A03(CharSequence charSequence) {
        if (C24750yX.areEqual(this.A05, charSequence)) {
            return;
        }
        this.A05 = charSequence;
        this.A0A = null;
        invalidate();
        requestLayout();
    }

    @Override // android.widget.TextView, android.view.View
    public void drawableStateChanged() {
        super.drawableStateChanged();
        int[] drawableState = getDrawableState();
        ColorStateList colorStateList = this.A02;
        if (colorStateList != null && colorStateList.isStateful()) {
            this.A0B.setColor(colorStateList.getColorForState(drawableState, 0));
        }
        Drawable drawable = this.A04;
        if (drawable != null) {
            AbstractC36436HSr.A16(drawable, this);
        }
    }

    @Override // android.widget.TextView
    public int getCompoundPaddingLeft() {
        int compoundPaddingLeft = super.getCompoundPaddingLeft();
        int iA02 = A02();
        return (TextUtils.getLayoutDirectionFromLocale(Locale.getDefault()) == 0 || iA02 <= 0) ? compoundPaddingLeft : compoundPaddingLeft + iA02 + this.A00;
    }

    @Override // android.widget.TextView
    public int getCompoundPaddingRight() {
        int compoundPaddingRight = super.getCompoundPaddingRight();
        int iA02 = A02();
        return (TextUtils.getLayoutDirectionFromLocale(Locale.getDefault()) != 0 || iA02 <= 0) ? compoundPaddingRight : compoundPaddingRight + iA02 + this.A00;
    }

    /* JADX WARN: Removed duplicated region for block: B:61:0x007f  */
    /* JADX WARN: Removed duplicated region for block: B:69:0x009d  */
    /* JADX WARN: Removed duplicated region for block: B:72:0x00a4  */
    /* JADX WARN: Removed duplicated region for block: B:75:0x00ab  */
    /* JADX WARN: Removed duplicated region for block: B:79:0x00b7  */
    /* JADX WARN: Removed duplicated region for block: B:89:? A[RETURN, SYNTHETIC] */
    @Override // com.facebook.widget.text.BetterTextView, android.widget.TextView, android.view.View
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void onDraw(Canvas canvas) {
        CharSequence charSequence;
        boolean zA1O;
        int i;
        Drawable drawable;
        Rect rect;
        Layout layout;
        int i2;
        int i3;
        C24750yX.A0G(canvas, 0);
        super.onDraw(canvas);
        if (this.A0A == null || (charSequence = this.A05) == null || charSequence.length() == 0) {
            return;
        }
        int lineWidth = (int) getLayout().getLineWidth(0);
        int iA02 = A02();
        int iA00 = A00();
        int width = getWidth();
        int height = getHeight();
        this.A08 = 0;
        int i4 = height - iA00;
        int paddingTop = i4 / 2;
        this.A09 = paddingTop;
        int i5 = this.A07 & 112;
        if (i5 != 48) {
            if (i5 == 80) {
                paddingTop = AbstractC36436HSr.A0B(this, i4);
            }
            this.A09 = paddingTop + this.A01;
            int compoundPaddingLeft = super.getCompoundPaddingLeft();
            int compoundPaddingRight = super.getCompoundPaddingRight();
            int i6 = compoundPaddingLeft + compoundPaddingRight;
            canvas.translate(getScrollX(), getScrollY());
            int iA0F = AbstractC36437HSs.A0F(this, getGravity()) & 7;
            zA1O = AnonymousClass001.A1O(TextUtils.getLayoutDirectionFromLocale(Locale.getDefault()));
            int i7 = this.A06;
            if (!zA1O) {
                if (i7 != 0) {
                    i = (width - compoundPaddingRight) - iA02;
                } else {
                    if (iA0F != 3) {
                        if (iA0F != 5) {
                            int i8 = this.A00;
                            int i9 = (((width - i6) - lineWidth) - iA02) - i8;
                            i2 = lineWidth + compoundPaddingLeft + i8;
                            i3 = i9 / 2;
                        }
                        i = (width - compoundPaddingRight) - iA02;
                    } else {
                        i2 = lineWidth + compoundPaddingLeft;
                        i3 = this.A00;
                    }
                    i = i2 + i3;
                }
                canvas.translate(i, this.A09);
                drawable = this.A04;
                if (drawable != null) {
                    drawable.draw(canvas);
                }
                rect = this.A03;
                if (rect != null) {
                    AbstractC36438HSt.A14(canvas, rect);
                }
                layout = this.A0A;
                if (layout == null) {
                    layout.draw(canvas);
                    return;
                }
                return;
            }
            if (i7 == 0 && iA0F != 3) {
                if (iA0F != 5) {
                    compoundPaddingLeft = AbstractC36435HSq.A0G(((width - i6) - lineWidth) - iA02, this.A00, compoundPaddingLeft);
                } else {
                    i = (((width - lineWidth) - compoundPaddingRight) - iA02) - this.A00;
                }
            }
            this.A08 = compoundPaddingLeft;
            i = compoundPaddingLeft;
            canvas.translate(i, this.A09);
            drawable = this.A04;
            if (drawable != null) {
            }
            rect = this.A03;
            if (rect != null) {
            }
            layout = this.A0A;
            if (layout == null) {
            }
            this.A08 = i;
            canvas.translate(i, this.A09);
            drawable = this.A04;
            if (drawable != null) {
            }
            rect = this.A03;
            if (rect != null) {
            }
            layout = this.A0A;
            if (layout == null) {
            }
        } else {
            paddingTop = getPaddingTop();
        }
        this.A09 = paddingTop;
        this.A09 = paddingTop + this.A01;
        int compoundPaddingLeft2 = super.getCompoundPaddingLeft();
        int compoundPaddingRight2 = super.getCompoundPaddingRight();
        int i62 = compoundPaddingLeft2 + compoundPaddingRight2;
        canvas.translate(getScrollX(), getScrollY());
        int iA0F2 = AbstractC36437HSs.A0F(this, getGravity()) & 7;
        zA1O = AnonymousClass001.A1O(TextUtils.getLayoutDirectionFromLocale(Locale.getDefault()));
        int i72 = this.A06;
        if (!zA1O) {
        }
        this.A08 = i;
        canvas.translate(i, this.A09);
        drawable = this.A04;
        if (drawable != null) {
        }
        rect = this.A03;
        if (rect != null) {
        }
        layout = this.A0A;
        if (layout == null) {
        }
    }

    @Override // com.facebook.widget.text.BetterTextView, android.widget.TextView, android.view.View
    public void onMeasure(int i, int i2) {
        int i3;
        int iA06 = C0DX.A06(520870904);
        CharSequence charSequence = this.A05;
        if (charSequence == null || charSequence.length() == 0) {
            super.onMeasure(i, i2);
            i3 = -1478945658;
        } else {
            int size = View.MeasureSpec.getSize(i);
            if (size == 0 || View.MeasureSpec.getMode(i) == 0) {
                size = Integer.MAX_VALUE;
            }
            this.A0A = new StaticLayout(this.A05, this.A0B, size, Layout.Alignment.ALIGN_NORMAL, 1.0f, 0.0f, true);
            Drawable drawable = this.A04;
            if (drawable != null) {
                drawable.setBounds(0, 0, A02(), A00());
            }
            super.onMeasure(i, i2);
            int iMax = Math.max(getMeasuredHeight(), A00());
            if (iMax < View.MeasureSpec.getSize(i2)) {
                setMeasuredDimension(getMeasuredWidth(), iMax);
            }
            i3 = -648066588;
        }
        C0DX.A0C(i3, iA06);
    }

    @Override // com.facebook.widget.text.BetterTextView, android.widget.TextView, android.view.View
    public boolean onTouchEvent(MotionEvent motionEvent) {
        boolean zOnTouchEvent;
        int i;
        int iA05 = C0DX.A05(2056102130);
        C24750yX.A0G(motionEvent, 0);
        if (this.A0A == null) {
            zOnTouchEvent = super.onTouchEvent(motionEvent);
            i = 563398155;
        } else if (this.A05 instanceof Spanned) {
            int action = motionEvent.getAction();
            zOnTouchEvent = true;
            if (action == 1 || action == 0) {
                int iA0K = (AbstractC36435HSq.A0K(motionEvent) - getPaddingLeft()) + getScrollX();
                int iA0L = (AbstractC36435HSq.A0L(motionEvent) - getPaddingTop()) + getScrollY();
                int i2 = iA0K - this.A08;
                int i3 = iA0L - this.A09;
                if (i2 < 0 || i2 > A02() || i3 < 0 || i3 > A00()) {
                    zOnTouchEvent = super.onTouchEvent(motionEvent);
                    i = -1525408081;
                } else {
                    Layout layout = this.A0A;
                    if (layout == null) {
                        zOnTouchEvent = super.onTouchEvent(motionEvent);
                        i = 984001864;
                    } else {
                        int offsetForHorizontal = layout.getOffsetForHorizontal(layout.getLineForVertical(iA0L), i2);
                        CharSequence charSequence = this.A05;
                        C24750yX.A0K(charSequence, "null cannot be cast to non-null type android.text.Spanned");
                        ClickableSpan[] clickableSpanArr = (ClickableSpan[]) ((Spanned) charSequence).getSpans(offsetForHorizontal, offsetForHorizontal, ClickableSpan.class);
                        if (clickableSpanArr.length != 0) {
                            if (action == 1) {
                                clickableSpanArr[0].onClick(this);
                            }
                            i = 1229019035;
                        } else {
                            zOnTouchEvent = super.onTouchEvent(motionEvent);
                            i = -137918202;
                        }
                    }
                }
            } else {
                zOnTouchEvent = super.onTouchEvent(motionEvent);
                i = 1613342457;
            }
        } else {
            zOnTouchEvent = super.onTouchEvent(motionEvent);
            i = 1783956658;
        }
        C0DX.A0B(i, iA05);
        return zOnTouchEvent;
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public BadgeTextView(Context context) {
        this(context, null, R.attr._name_removed__res_0x7f0400b6);
        C24750yX.A0G(context, 1);
    }

    public /* synthetic */ BadgeTextView(Context context, AttributeSet attributeSet, int i, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this(context, AbstractC165647oU.A0H(attributeSet, i2), (i2 & 4) != 0 ? R.attr._name_removed__res_0x7f0400b6 : i);
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public BadgeTextView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, R.attr._name_removed__res_0x7f0400b6);
        C24750yX.A0G(context, 1);
    }
}
