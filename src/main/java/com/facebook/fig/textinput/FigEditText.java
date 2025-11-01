package com.facebook.fig.textinput;

import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.TypedArray;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.InsetDrawable;
import android.text.Editable;
import android.text.TextPaint;
import android.text.TextUtils;
import android.util.AttributeSet;
import com.facebook.orca.R$drawable.C01903;
import com.facebook.orca.R$style.C01942;
import com.facebook.resources.p103ui.FbEditText;
import com.facebook.wearable.common.comms.hera.shared.engine.consts.ConstantsKt;
import kotlin.Deprecated;
import kotlin.jvm.internal.DefaultConstructorMarker;
import p000X.AbstractC10760Rg;
import p000X.AbstractC125445vO;
import p000X.AbstractC22358AkJ;
import p000X.AbstractC36435HSq;
import p000X.AbstractC36436HSr;
import p000X.AbstractC36440HSv;
import p000X.AbstractC43441vY;
import p000X.AbstractC49292Ff;
import p000X.AbstractC93734aB;
import p000X.C24750yX;
import p000X.ECK;

@Deprecated(message = "Use FDSTextInput instead.")
/* loaded from: classes8.dex */
public class FigEditText extends FbEditText {
    public int A00;
    public int A01;
    public int A02;
    public int A03;
    public int A04;
    public int A05;
    public int A06;
    public int A07;
    public ColorStateList A08;
    public Drawable A09;
    public boolean A0A;
    public int A0B;
    public int A0C;
    public int A0D;
    public int A0E;
    public ColorStateList A0F;
    public ColorStateList A0G;
    public ColorStateList A0H;
    public ColorStateList A0I;
    public ColorStateList A0J;
    public Drawable A0K;
    public CharSequence A0L;
    public final TextPaint A0M;
    public final Rect A0N;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public FigEditText(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet);
        C24750yX.A0G(context, 1);
        this.A0M = new TextPaint(1);
        this.A0N = AbstractC36435HSq.A0Y();
        Context contextA0B = AbstractC93734aB.A0B(this);
        this.A0A = !AbstractC49292Ff.A00(contextA0B);
        TextPaint textPaint = this.A0M;
        textPaint.setTextAlign(Paint.Align.LEFT);
        AbstractC36435HSq.A1R(textPaint);
        if (attributeSet != null) {
            TypedArray typedArrayA0H = AbstractC36436HSr.A0H(contextA0B, attributeSet, AbstractC43441vY.A1J);
            try {
                A08(typedArrayA0H.getInt(1, 0));
                A07(typedArrayA0H.getInt(0, 0));
                Drawable drawable = typedArrayA0H.getDrawable(3);
                if (drawable != null) {
                    this.A09 = drawable;
                    drawable.setTintList(this.A08);
                    Drawable drawable2 = this.A09;
                    if (drawable2 != null) {
                        AbstractC36436HSr.A16(drawable2, this);
                    }
                } else {
                    this.A09 = null;
                }
                A02();
            } finally {
                typedArrayA0H.recycle();
            }
        }
    }

    private final String A00() {
        if (this.A00 <= 0) {
            return null;
        }
        Editable text = getText();
        return AbstractC10760Rg.A0A('/', text == null ? 0 : AbstractC22358AkJ.A06(text.toString()), this.A00);
    }

    /* JADX WARN: Removed duplicated region for block: B:19:0x002c  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private final void A01() {
        ColorStateList colorStateList;
        if (this.A0K != null) {
            if (this.A00 <= 0) {
                colorStateList = this.A0G;
            } else {
                Editable text = getText();
                if ((text == null ? 0 : AbstractC22358AkJ.A06(text.toString())) > this.A00) {
                    colorStateList = this.A0H;
                }
            }
            if (this.A0F != colorStateList) {
                this.A0F = colorStateList;
                Drawable drawable = this.A0K;
                if (drawable != null) {
                    drawable.setTintList(colorStateList);
                }
            }
        }
    }

    private final void A02() {
        int iHeight;
        int i;
        int i2;
        int i3 = this.A09 == null ? this.A05 : this.A02 + this.A03 + this.A01;
        int i4 = this.A0D;
        int i5 = this.A0C;
        if (this.A00 > 0) {
            Rect rectA0Y = AbstractC36435HSq.A0Y();
            this.A0M.getTextBounds(ConstantsKt.CAMERA_ID_BACK, 0, 1, rectA0Y);
            iHeight = this.A07 + rectA0Y.height() + this.A06;
        } else {
            iHeight = this.A04;
        }
        Drawable drawable = this.A0K;
        if (drawable != null) {
            boolean z = this.A0A;
            if (z) {
                i = i3;
                i2 = this.A0C;
            } else {
                i = this.A0C;
                i2 = i3;
            }
            setBackground(new InsetDrawable(drawable, i, this.A0D, i2, iHeight));
            Rect rectA0Y2 = AbstractC36435HSq.A0Y();
            Drawable drawable2 = this.A0K;
            if (drawable2 != null) {
                drawable2.getPadding(rectA0Y2);
            }
            i3 += z ? rectA0Y2.left : rectA0Y2.right;
            i5 += z ? rectA0Y2.right : rectA0Y2.left;
            i4 += rectA0Y2.top;
            iHeight += rectA0Y2.bottom;
        }
        setPaddingRelative(i3, i4, i5, iHeight);
    }

    /* JADX WARN: Removed duplicated region for block: B:16:0x0031  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private final void A03() {
        ColorStateList colorStateList;
        if (this.A00 <= 0) {
            colorStateList = this.A0I;
        } else {
            Editable text = getText();
            if ((text == null ? 0 : AbstractC22358AkJ.A06(text.toString())) > this.A00) {
                colorStateList = this.A0J;
            }
        }
        if (colorStateList != null) {
            int colorForState = colorStateList.getColorForState(getDrawableState(), -1);
            if (Integer.valueOf(colorForState) != null) {
                this.A0M.setColor(colorForState);
            }
        }
    }

    private final void A06(CharSequence charSequence) {
        if (charSequence == null || charSequence.length() == 0) {
            this.A0L = null;
            return;
        }
        if (getWidth() > 0) {
            charSequence = TextUtils.ellipsize(charSequence, this.A0M, AbstractC36440HSv.A07(this, getWidth()), TextUtils.TruncateAt.END);
        }
        this.A0M.getTextBounds(charSequence.toString(), 0, AbstractC22358AkJ.A06(charSequence.toString()), this.A0N);
        this.A0L = charSequence;
        A03();
    }

    public final void A07(int i) {
        if (this.A00 != i) {
            this.A00 = i;
            if (i > 0) {
                A06(A00());
            }
            A01();
            A02();
            requestLayout();
            invalidate();
        }
    }

    public final void A08(int i) {
        int i2 = C01942._name_removed__res_0x7f1f01a0;
        if (i == 1) {
            i2 = C01942._name_removed__res_0x7f1f019f;
        }
        Context context = getContext();
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(i2, AbstractC43441vY.A1K);
        C24750yX.A0C(typedArrayObtainStyledAttributes);
        try {
            setTextSize(0, typedArrayObtainStyledAttributes.getDimension(0, -1.0f));
            setTextColor(AbstractC125445vO.A00(context, typedArrayObtainStyledAttributes, 1));
            setHintTextColor(AbstractC125445vO.A00(context, typedArrayObtainStyledAttributes, 2));
            this.A08 = AbstractC125445vO.A00(context, typedArrayObtainStyledAttributes, 7);
            this.A03 = typedArrayObtainStyledAttributes.getDimensionPixelSize(11, 0);
            this.A02 = typedArrayObtainStyledAttributes.getDimensionPixelSize(9, 0);
            this.A0B = typedArrayObtainStyledAttributes.getDimensionPixelSize(10, 0);
            this.A01 = typedArrayObtainStyledAttributes.getDimensionPixelSize(8, 0);
            this.A07 = typedArrayObtainStyledAttributes.getDimensionPixelSize(15, 0);
            this.A06 = typedArrayObtainStyledAttributes.getDimensionPixelSize(14, 0);
            this.A0M.setTextSize(typedArrayObtainStyledAttributes.getDimension(18, 0.0f));
            this.A0I = AbstractC125445vO.A00(context, typedArrayObtainStyledAttributes, 16);
            this.A0J = AbstractC125445vO.A00(context, typedArrayObtainStyledAttributes, 17);
            this.A05 = typedArrayObtainStyledAttributes.getDimensionPixelOffset(13, 0);
            this.A0D = typedArrayObtainStyledAttributes.getDimensionPixelOffset(3, 0);
            this.A0C = typedArrayObtainStyledAttributes.getDimensionPixelOffset(12, 0);
            this.A04 = typedArrayObtainStyledAttributes.getDimensionPixelOffset(4, 0);
            this.A0G = AbstractC125445vO.A00(context, typedArrayObtainStyledAttributes, 5);
            this.A0H = AbstractC125445vO.A00(context, typedArrayObtainStyledAttributes, 6);
            if (i == 1) {
                this.A0K = null;
                setBackground(null);
                this.A0F = null;
            } else {
                Drawable drawable = context.getDrawable(C01903.fbui_edit_text);
                this.A0K = drawable;
                if (drawable != null) {
                    this.A0K = drawable;
                }
            }
            typedArrayObtainStyledAttributes.recycle();
            if (this.A00 > 0) {
                A06(A00());
            }
            A01();
            Drawable drawable2 = this.A09;
            if (drawable2 != null) {
                drawable2.setTintList(this.A08);
                AbstractC36436HSr.A16(drawable2, this);
            }
            A02();
        } catch (Throwable th) {
            typedArrayObtainStyledAttributes.recycle();
            throw th;
        }
    }

    @Override // android.widget.TextView, android.view.View
    public void drawableStateChanged() {
        super.drawableStateChanged();
        A03();
        Drawable drawable = this.A09;
        if (drawable != null) {
            AbstractC36436HSr.A16(drawable, this);
        }
    }

    @Override // android.widget.TextView, android.view.View
    public void onDraw(Canvas canvas) {
        C24750yX.A0G(canvas, 0);
        super.onDraw(canvas);
        Drawable drawable = this.A09;
        if (drawable != null) {
            int measuredWidth = (this.A0A ? this.A02 : (getMeasuredWidth() - this.A02) - this.A03) + getScrollX();
            int i = this.A0B;
            int i2 = this.A03;
            drawable.setBounds(measuredWidth, i, measuredWidth + i2, i2 + i);
            drawable.draw(canvas);
        }
        if (this.A00 > 0) {
            canvas.drawText(String.valueOf(this.A0L), (this.A0A ? (getWidth() - getPaddingEnd()) - this.A0N.width() : getPaddingEnd()) + getScrollX(), this.A0E, this.A0M);
        }
    }

    @Override // com.facebook.resources.p103ui.FbEditText, android.widget.TextView, android.view.View
    public void onLayout(boolean z, int i, int i2, int i3, int i4) {
        super.onLayout(z, i, i2, i3, i4);
        if (this.A00 > 0) {
            A06(A00());
        }
        if (this.A00 > 0) {
            this.A0E = getMeasuredHeight() - this.A06;
        }
    }

    @Override // android.widget.TextView
    public void onTextChanged(CharSequence charSequence, int i, int i2, int i3) {
        C24750yX.A0G(charSequence, 0);
        super.onTextChanged(charSequence, i, i2, i3);
        if (this.A00 > 0) {
            A06(A00());
            A01();
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public FigEditText(Context context) {
        super(context);
        C24750yX.A0G(context, 1);
        this.A0M = new TextPaint(1);
        this.A0N = AbstractC36435HSq.A0Y();
        this.A0A = !AbstractC49292Ff.A00(AbstractC93734aB.A0B(this));
        TextPaint textPaint = this.A0M;
        textPaint.setTextAlign(Paint.Align.LEFT);
        AbstractC36435HSq.A1R(textPaint);
    }

    public /* synthetic */ FigEditText(Context context, AttributeSet attributeSet, int i, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this(context, attributeSet, ECK.A01(i2, i));
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public FigEditText(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
        C24750yX.A0G(context, 1);
    }
}
