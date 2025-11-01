package com.facebook.fbui.widget.text;

import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.drawable.BitmapDrawable;
import android.graphics.drawable.Drawable;
import android.text.Layout;
import android.util.AttributeSet;
import android.widget.TextView;
import com.facebook.widget.text.BetterTextView;
import kotlin.Deprecated;
import p000X.AbstractC17300kB;
import p000X.AbstractC36436HSr;
import p000X.AbstractC36437HSs;
import p000X.AbstractC36438HSt;
import p000X.AbstractC43441vY;
import p000X.AnonymousClass001;
import p000X.C0DX;
import p000X.C0RG;
import p000X.C24750yX;

@Deprecated(message = "UI Infra no longer maintains View based UI elements")
/* loaded from: classes8.dex */
public class ImageWithTextView extends BetterTextView {
    public float A00;
    public float A01;
    public int A02;
    public int A03;
    public int A04;
    public Drawable A05;
    public Integer A06;
    public boolean A07;
    public boolean A08;
    public float A09;
    public float A0A;
    public float A0B;
    public float A0C;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ImageWithTextView(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        C24750yX.A0G(context, 1);
        this.A08 = true;
        this.A00 = 1.0f;
        this.A01 = 1.0f;
        this.A06 = C0RG.A0C;
        this.A07 = true;
        A00(context, attributeSet, i);
    }

    private final void A00(Context context, AttributeSet attributeSet, int i) {
        TypedArray typedArrayA0I = AbstractC36436HSr.A0I(context, attributeSet, AbstractC43441vY.A1a, i, 0);
        int resourceId = typedArrayA0I.getResourceId(0, 0);
        if (resourceId != 0) {
            this.A08 = true;
            AbstractC36437HSs.A1H(getContext().getDrawable(resourceId), this);
        }
        this.A04 = typedArrayA0I.getInteger(1, 0);
        typedArrayA0I.recycle();
        setGravity(17);
    }

    public static final void A02(Drawable drawable, ImageWithTextView imageWithTextView) {
        Drawable drawable2 = imageWithTextView.A05;
        if (drawable2 != drawable) {
            AbstractC36437HSs.A1G(drawable2);
            imageWithTextView.A05 = drawable;
            if (drawable == null) {
                imageWithTextView.A03 = 0;
                imageWithTextView.A02 = 0;
                return;
            }
            drawable.setCallback(imageWithTextView);
            AbstractC36438HSt.A16(drawable, imageWithTextView);
            imageWithTextView.A03 = drawable.getIntrinsicWidth();
            int intrinsicHeight = drawable.getIntrinsicHeight();
            imageWithTextView.A02 = intrinsicHeight;
            drawable.setBounds(0, 0, imageWithTextView.A03, intrinsicHeight);
            imageWithTextView.refreshDrawableState();
            A03(imageWithTextView);
        }
    }

    public static final void A03(ImageWithTextView imageWithTextView) {
        float f;
        float f2;
        if (imageWithTextView.A05 != null) {
            CharSequence text = imageWithTextView.getText();
            if (text == null || text.length() == 0) {
                f = imageWithTextView.A03 / 2.0f;
            } else {
                int i = imageWithTextView.A04;
                if (i != 0 && i != 2) {
                    imageWithTextView.A09 = imageWithTextView.A03 / 2.0f;
                    f2 = i == 1 ? imageWithTextView.A02 : 0;
                    imageWithTextView.A0A = f2;
                } else {
                    if (!imageWithTextView.A07 ? i == 2 : i == 0) {
                        i = imageWithTextView.A03;
                    }
                    f = i;
                }
            }
            imageWithTextView.A09 = f;
            f2 = imageWithTextView.A02 / 2.0f;
            imageWithTextView.A0A = f2;
        }
    }

    public final void A04(boolean z) {
        if (this.A08 != z) {
            this.A08 = z;
            requestLayout();
            invalidate();
        }
    }

    @Override // android.widget.TextView, android.view.View
    public void drawableStateChanged() {
        super.drawableStateChanged();
        Drawable drawable = this.A05;
        if (drawable == null || !drawable.isStateful()) {
            return;
        }
        drawable.setState(getDrawableState());
    }

    @Override // android.widget.TextView
    public int getCompoundPaddingBottom() {
        int compoundPaddingBottom = super.getCompoundPaddingBottom();
        return (this.A08 && this.A05 != null && this.A04 == 3) ? compoundPaddingBottom + this.A02 + getCompoundDrawablePadding() : compoundPaddingBottom;
    }

    @Override // android.widget.TextView
    public int getCompoundPaddingLeft() {
        int compoundPaddingLeft = super.getCompoundPaddingLeft();
        if (!this.A08 || this.A05 == null) {
            return compoundPaddingLeft;
        }
        boolean z = this.A07;
        int i = this.A04;
        if (z) {
            if (i != 0) {
                return compoundPaddingLeft;
            }
        } else if (i != 2) {
            return compoundPaddingLeft;
        }
        return compoundPaddingLeft + this.A03 + getCompoundDrawablePadding();
    }

    @Override // android.widget.TextView
    public int getCompoundPaddingRight() {
        int compoundPaddingRight = super.getCompoundPaddingRight();
        if (!this.A08 || this.A05 == null) {
            return compoundPaddingRight;
        }
        boolean z = this.A07;
        int i = this.A04;
        if (z) {
            if (i != 2) {
                return compoundPaddingRight;
            }
        } else if (i != 0) {
            return compoundPaddingRight;
        }
        return compoundPaddingRight + this.A03 + getCompoundDrawablePadding();
    }

    @Override // android.widget.TextView
    public int getCompoundPaddingTop() {
        int compoundPaddingTop = super.getCompoundPaddingTop();
        return (this.A08 && this.A05 != null && this.A04 == 1) ? compoundPaddingTop + this.A02 + getCompoundDrawablePadding() : compoundPaddingTop;
    }

    @Override // android.widget.TextView, android.view.View, android.graphics.drawable.Drawable.Callback
    public void invalidateDrawable(Drawable drawable) {
        C24750yX.A0G(drawable, 0);
        if (this.A05 != drawable) {
            super.invalidateDrawable(drawable);
            return;
        }
        this.A03 = drawable.getIntrinsicWidth();
        this.A02 = drawable.getIntrinsicHeight();
        A03(this);
        invalidate();
    }

    @Override // android.widget.TextView, android.view.View
    public void jumpDrawablesToCurrentState() {
        super.jumpDrawablesToCurrentState();
        Drawable drawable = this.A05;
        if (drawable != null) {
            drawable.jumpToCurrentState();
        }
    }

    @Override // com.facebook.widget.text.BetterTextView, android.widget.TextView, android.view.View
    public void onDraw(Canvas canvas) {
        Drawable drawable;
        Bitmap bitmap;
        C24750yX.A0G(canvas, 0);
        super.onDraw(canvas);
        if (!this.A08 || (drawable = this.A05) == null) {
            return;
        }
        if ((drawable instanceof BitmapDrawable) && ((bitmap = ((BitmapDrawable) drawable).getBitmap()) == null || bitmap.isRecycled())) {
            AbstractC17300kB.A01(ImageWithTextView.class, "Drawable in ImageWithTextView was recycled before drawing");
            return;
        }
        float scrollX = getScrollX() + this.A0B;
        float scrollY = getScrollY() + this.A0C;
        int iSave = canvas.save();
        canvas.rotate(0.0f, this.A0B, this.A0C);
        Drawable drawable2 = this.A05;
        if (drawable2 != null) {
            if (this.A00 == 1.0f && this.A01 == 1.0f) {
                canvas.translate(scrollX, scrollY);
                drawable2.draw(canvas);
                canvas.translate(-scrollX, -scrollY);
            } else {
                canvas.translate(scrollX, scrollY);
                canvas.scale(this.A00, this.A01, this.A09, this.A0A);
                drawable2.draw(canvas);
            }
        }
        canvas.restoreToCount(iSave);
    }

    @Override // com.facebook.widget.text.BetterTextView, android.widget.TextView, android.view.View
    public void onMeasure(int i, int i2) {
        float f;
        float f2;
        int i3;
        int iA06 = C0DX.A06(55814491);
        super.onMeasure(i, i2);
        if (this.A08) {
            this.A07 = AnonymousClass001.A1O(getLayoutDirection());
            int paddingTop = getPaddingTop();
            int paddingBottom = getPaddingBottom();
            int paddingLeft = getPaddingLeft();
            int paddingRight = getPaddingRight();
            Layout layout = getLayout();
            C24750yX.A0C(layout);
            int i4 = this.A04;
            if (i4 == 0 || i4 == 2) {
                int i5 = this.A02 + paddingTop + paddingBottom;
                int measuredWidth = getMeasuredWidth();
                setMeasuredDimension(measuredWidth, Math.max(i5, getMeasuredHeight()));
                float compoundDrawablePadding = this.A03 + getCompoundDrawablePadding() + layout.getLineWidth(0);
                float f3 = measuredWidth;
                float f4 = paddingLeft;
                float f5 = paddingRight;
                int iIntValue = this.A06.intValue();
                if (iIntValue == 0) {
                    setGravity(8388627);
                    f = -f4;
                } else if (iIntValue != 1) {
                    setGravity(17);
                    f = (((f3 - compoundDrawablePadding) - f4) - f5) / 2.0f;
                } else {
                    setGravity(8388629);
                    f = (f3 - compoundDrawablePadding) - f4;
                }
                boolean z = this.A07;
                int i6 = this.A04;
                this.A0B = (!z ? i6 == 2 : i6 == 0) ? ((f3 - f) - this.A03) - f5 : f + f4;
                f2 = ((((r2 - paddingTop) - paddingBottom) - this.A02) / 2.0f) + paddingTop;
            } else {
                int iMax = Math.max((this.A03 + paddingLeft) - paddingRight, getMeasuredWidth());
                int measuredHeight = getMeasuredHeight();
                setMeasuredDimension(iMax, measuredHeight);
                int compoundDrawablePadding2 = getCompoundDrawablePadding();
                float lineBottom = layout.getLineBottom(0);
                int i7 = this.A02;
                this.A0B = ((((iMax - paddingLeft) - paddingRight) - this.A03) / 2.0f) + paddingLeft;
                float f6 = measuredHeight;
                float f7 = f6 - ((compoundDrawablePadding2 + i7) + lineBottom);
                float f8 = paddingTop;
                float f9 = paddingBottom;
                float f10 = ((f7 - f8) - f9) / 2.0f;
                f2 = this.A04 == 1 ? f10 + f8 : ((f6 - f10) - i7) - f9;
            }
            this.A0C = f2;
            i3 = -39834095;
        } else {
            i3 = -379645937;
        }
        C0DX.A0C(i3, iA06);
    }

    @Override // android.widget.TextView
    public void setText(CharSequence charSequence, TextView.BufferType bufferType) {
        C24750yX.A0G(bufferType, 1);
        super.setText(charSequence, bufferType);
        A03(this);
    }

    @Override // android.widget.TextView, android.view.View
    public boolean verifyDrawable(Drawable drawable) {
        C24750yX.A0G(drawable, 0);
        return drawable == this.A05 || super.verifyDrawable(drawable);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ImageWithTextView(Context context) {
        super(context);
        C24750yX.A0G(context, 1);
        this.A08 = true;
        this.A00 = 1.0f;
        this.A01 = 1.0f;
        this.A06 = C0RG.A0C;
        this.A07 = true;
        setGravity(17);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ImageWithTextView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        C24750yX.A0G(context, 1);
        this.A08 = true;
        this.A00 = 1.0f;
        this.A01 = 1.0f;
        this.A06 = C0RG.A0C;
        this.A07 = true;
        A00(context, attributeSet, 0);
    }
}
