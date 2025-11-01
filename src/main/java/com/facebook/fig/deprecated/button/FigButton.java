package com.facebook.fig.deprecated.button;

import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.TypedArray;
import android.graphics.Canvas;
import android.graphics.PorterDuff;
import android.graphics.Rect;
import android.graphics.Typeface;
import android.graphics.drawable.Drawable;
import android.text.Layout;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.view.Gravity;
import android.view.ViewGroup;
import android.widget.TextView;
import com.facebook.resources.p103ui.FbButton;
import kotlin.Deprecated;
import kotlin.jvm.internal.DefaultConstructorMarker;
import p000X.AbstractC125445vO;
import p000X.AbstractC22355AkG;
import p000X.AbstractC22358AkJ;
import p000X.AbstractC272018e;
import p000X.AbstractC36435HSq;
import p000X.AbstractC36436HSr;
import p000X.AbstractC41551JjT;
import p000X.AbstractC43441vY;
import p000X.AbstractC49292Ff;
import p000X.AbstractC79683n4;
import p000X.AbstractC93734aB;
import p000X.AnonymousClass001;
import p000X.C0DX;
import p000X.C0RU;
import p000X.C18O;
import p000X.C24750yX;
import p000X.C5EU;
import p000X.ECK;

@Deprecated(message = "Use [FDSButton] instead.")
/* loaded from: classes8.dex */
public class FigButton extends FbButton {
    public int A00;
    public int A01;
    public int A02;
    public int A03;
    public ColorStateList A04;
    public Rect A05;
    public Drawable A06;
    public CharSequence A07;
    public boolean A08;
    public int A09;
    public C5EU A0A;
    public boolean A0B;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public FigButton(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet);
        C24750yX.A0G(context, 1);
        this.A05 = AbstractC36435HSq.A0Y();
        A00();
        if (attributeSet != null) {
            TypedArray typedArrayA0H = AbstractC36436HSr.A0H(context, attributeSet, AbstractC43441vY.A1H);
            A01(typedArrayA0H.getInt(0, 32772));
            Drawable drawable = typedArrayA0H.getDrawable(1);
            if (drawable != this.A06) {
                this.A06 = null;
                this.A08 = false;
                if (drawable != null) {
                    this.A06 = drawable.mutate();
                    setCompoundDrawablePadding(this.A01);
                    Drawable drawable2 = this.A06;
                    if (drawable2 != null) {
                        drawable2.setTintList(this.A04);
                        AbstractC36436HSr.A16(drawable2, this);
                    }
                }
                this.A08 = true;
                requestLayout();
                invalidate();
            }
            this.A07 = AbstractC79683n4.A01(context, typedArrayA0H, 2);
            typedArrayA0H.recycle();
        }
    }

    private final void A00() {
        this.A0A = (C5EU) AbstractC272018e.A05(67704);
        this.A0B = !AbstractC49292Ff.A00(AbstractC93734aB.A0B(this));
        setGravity(17);
        setLines(1);
        super.setEllipsize(TextUtils.TruncateAt.END);
        C5EU c5eu = this.A0A;
        if (c5eu == null) {
            C24750yX.A0O("allCapsTransformationMethod");
            throw C0RU.createAndThrow();
        }
        super.setTransformationMethod(c5eu);
        setPadding(0, 0, 0, 0);
        setIncludeFontPadding(false);
        this.A08 = true;
    }

    public final void A01(int i) {
        switch (i) {
            case 257:
            case 258:
            case 260:
            case 513:
            case 514:
            case 516:
            case 1028:
            case 1032:
            case 2052:
            case 2056:
            case 4097:
            case 4098:
            case 4100:
            case 8193:
            case 8194:
            case 8196:
            case 16385:
            case 16386:
            case 16388:
            case 32769:
            case 32770:
            case 32772:
                Context contextA0B = AbstractC93734aB.A0B(this);
                int resourceId = 0;
                ColorStateList colorStateListA00 = null;
                int dimensionPixelSize = 0;
                int dimensionPixelSize2 = 0;
                int dimensionPixelSize3 = 0;
                int dimensionPixelSize4 = 0;
                int dimensionPixelSize5 = 0;
                int dimensionPixelSize6 = 0;
                int[] iArrA00 = AbstractC41551JjT.A00(AbstractC41551JjT.A00, i);
                int i2 = 0;
                do {
                    TypedArray typedArrayObtainStyledAttributes = contextA0B.obtainStyledAttributes(iArrA00[i2], AbstractC43441vY.A1I);
                    C24750yX.A0C(typedArrayObtainStyledAttributes);
                    int indexCount = typedArrayObtainStyledAttributes.getIndexCount();
                    for (int i3 = 0; i3 < indexCount; i3++) {
                        int index = typedArrayObtainStyledAttributes.getIndex(i3);
                        if (index == 7) {
                            dimensionPixelSize5 = typedArrayObtainStyledAttributes.getDimensionPixelSize(index, 0);
                        } else if (index == 5) {
                            dimensionPixelSize4 = typedArrayObtainStyledAttributes.getDimensionPixelSize(index, 0);
                        } else if (index == 9) {
                            dimensionPixelSize6 = typedArrayObtainStyledAttributes.getDimensionPixelSize(index, 0);
                        } else if (index == 2) {
                            dimensionPixelSize2 = typedArrayObtainStyledAttributes.getDimensionPixelSize(index, 0);
                        } else if (index == 3) {
                            dimensionPixelSize3 = typedArrayObtainStyledAttributes.getDimensionPixelSize(index, 0);
                        } else if (index == 0) {
                            resourceId = typedArrayObtainStyledAttributes.getResourceId(index, 0);
                        } else if (index == 8) {
                            colorStateListA00 = AbstractC125445vO.A00(contextA0B, typedArrayObtainStyledAttributes, index);
                        } else if (index == 1) {
                            dimensionPixelSize = typedArrayObtainStyledAttributes.getDimensionPixelSize(index, 0);
                        }
                    }
                    typedArrayObtainStyledAttributes.recycle();
                    i2++;
                } while (i2 < 2);
                this.A08 = false;
                setTypeface(Typeface.create("sans-serif-medium", 0));
                this.A03 = dimensionPixelSize5;
                this.A09 = dimensionPixelSize4;
                setTextSize(0, dimensionPixelSize6);
                this.A01 = dimensionPixelSize2;
                this.A02 = dimensionPixelSize3;
                if (resourceId != 0) {
                    setBackground(contextA0B.getDrawable(resourceId));
                }
                this.A04 = colorStateListA00;
                if (colorStateListA00 != null) {
                    setTextColor(colorStateListA00);
                }
                this.A00 = dimensionPixelSize;
                Drawable drawable = this.A06;
                if (drawable != null) {
                    drawable.setTintList(this.A04);
                    AbstractC36436HSr.A16(drawable, this);
                }
                this.A08 = true;
                requestLayout();
                invalidate();
                return;
            default:
                throw C18O.A0W("Unsupported button type: 0x", Integer.toHexString(i));
        }
    }

    @Override // android.widget.TextView, android.view.View
    public void drawableStateChanged() {
        super.drawableStateChanged();
        Drawable drawable = this.A06;
        if (drawable != null) {
            AbstractC36436HSr.A16(drawable, this);
        }
    }

    @Override // android.widget.TextView
    public int getCompoundPaddingEnd() {
        return this.A09;
    }

    @Override // android.widget.TextView
    public int getCompoundPaddingLeft() {
        if (!this.A0B) {
            return this.A09;
        }
        Drawable drawable = this.A06;
        int i = this.A03;
        return drawable != null ? i + this.A00 + this.A01 : i;
    }

    @Override // android.widget.TextView
    public int getCompoundPaddingRight() {
        if (this.A0B) {
            return this.A09;
        }
        Drawable drawable = this.A06;
        int i = this.A03;
        return drawable != null ? i + this.A00 + this.A01 : i;
    }

    @Override // android.widget.TextView
    public int getCompoundPaddingStart() {
        Drawable drawable = this.A06;
        int i = this.A03;
        return drawable != null ? i + this.A00 + this.A01 : i;
    }

    @Override // android.widget.TextView, android.view.View
    public void onDraw(Canvas canvas) {
        C24750yX.A0G(canvas, 0);
        super.onDraw(canvas);
        Drawable drawable = this.A06;
        if (drawable != null) {
            drawable.draw(canvas);
        }
    }

    @Override // android.widget.TextView, android.view.View
    public void onLayout(boolean z, int i, int i2, int i3, int i4) {
        super.onLayout(z, i, i2, i3, i4);
        Drawable drawable = this.A06;
        if (drawable != null) {
            Layout layout = getLayout();
            String string = layout.getText().toString();
            Rect rectA0Y = AbstractC36435HSq.A0Y();
            layout.getPaint().getTextBounds(string, 0, AbstractC22358AkJ.A06(string), rectA0Y);
            int iWidth = this.A00 + this.A01 + rectA0Y.width();
            rectA0Y.set(0, 0, getWidth(), this.A02);
            Rect rect = this.A05;
            Gravity.apply(17, iWidth, 0, rectA0Y, 0, 0, rect);
            int i5 = this.A02;
            int i6 = this.A00;
            int i7 = (i5 - i6) >> 1;
            int i8 = this.A0B ? rect.left : rect.right - i6;
            drawable.setBounds(i8, i7, i8 + i6, i6 + i7);
        }
    }

    @Override // android.widget.TextView, android.view.View
    public void onMeasure(int i, int i2) {
        int i3;
        int lineCount;
        int iA06 = C0DX.A06(1366988047);
        super.onMeasure(i, AbstractC22355AkG.A00(this.A02));
        CharSequence charSequence = this.A07;
        if (charSequence == null || charSequence.length() == 0 || C24750yX.areEqual(this.A07, getText())) {
            i3 = -1822317469;
        } else {
            Layout layout = getLayout();
            if (layout != null && (lineCount = layout.getLineCount()) > 0 && layout.getEllipsisCount(lineCount - 1) > 0) {
                setText(this.A07);
                measure(i, i2);
            }
            i3 = -1658154995;
        }
        C0DX.A0C(i3, iA06);
    }

    @Override // android.widget.TextView
    public void setAllCaps(boolean z) {
        if (this.A08) {
            throw AnonymousClass001.A0q("setAllCaps");
        }
        super.setAllCaps(z);
    }

    @Override // android.view.View
    @Deprecated(message = "Deprecated in Java")
    public void setBackgroundDrawable(Drawable drawable) {
        if (this.A08) {
            throw AnonymousClass001.A0q("setBackgroundDrawable");
        }
        super.setBackgroundDrawable(drawable);
    }

    @Override // android.view.View
    public void setBackgroundTintList(ColorStateList colorStateList) {
        if (this.A08) {
            throw AnonymousClass001.A0q("setBackgroundTintList");
        }
        super.setBackgroundTintList(colorStateList);
    }

    @Override // android.view.View
    public void setBackgroundTintMode(PorterDuff.Mode mode) {
        if (this.A08) {
            throw AnonymousClass001.A0q("setBackgroundTintMode");
        }
        super.setBackgroundTintMode(mode);
    }

    @Override // android.widget.TextView
    public void setCompoundDrawablePadding(int i) {
        if (this.A08) {
            throw AnonymousClass001.A0q("setCompoundDrawablePadding");
        }
        super.setCompoundDrawablePadding(i);
    }

    @Override // android.widget.TextView
    public void setCompoundDrawableTintMode(PorterDuff.Mode mode) {
        if (this.A08) {
            throw AnonymousClass001.A0q("setCompoundDrawableTintMode");
        }
        super.setCompoundDrawableTintMode(mode);
    }

    @Override // android.widget.TextView
    public void setCompoundDrawables(Drawable drawable, Drawable drawable2, Drawable drawable3, Drawable drawable4) {
        if (this.A08) {
            throw AnonymousClass001.A0q("setCompoundDrawables");
        }
        super.setCompoundDrawables(drawable, drawable2, drawable3, drawable4);
    }

    @Override // android.widget.TextView
    public void setCompoundDrawablesRelative(Drawable drawable, Drawable drawable2, Drawable drawable3, Drawable drawable4) {
        if (this.A08) {
            throw AnonymousClass001.A0q("setCompoundDrawablesRelative");
        }
        super.setCompoundDrawablesRelative(drawable, drawable2, drawable3, drawable4);
    }

    @Override // android.widget.TextView
    public void setCursorVisible(boolean z) {
        if (this.A08) {
            throw AnonymousClass001.A0q("setCursorVisible");
        }
        super.setCursorVisible(z);
    }

    @Override // android.widget.TextView
    public void setEms(int i) {
        if (this.A08) {
            throw AnonymousClass001.A0q("setEms");
        }
        super.setEms(i);
    }

    @Override // android.widget.TextView
    public void setGravity(int i) {
        if (this.A08) {
            throw AnonymousClass001.A0q("setGravity");
        }
        super.setGravity(i);
    }

    @Override // android.widget.TextView
    public void setHeight(int i) {
        if (this.A08) {
            throw AnonymousClass001.A0q("setHeight");
        }
        super.setHeight(i);
    }

    @Override // android.widget.TextView
    public void setHighlightColor(int i) {
        if (this.A08) {
            throw AnonymousClass001.A0q("setHighlightColor");
        }
        super.setHighlightColor(i);
    }

    @Override // android.widget.TextView
    public void setIncludeFontPadding(boolean z) {
        if (this.A08) {
            throw AnonymousClass001.A0q("setIncludeFontPadding");
        }
        super.setIncludeFontPadding(z);
    }

    @Override // android.view.View
    public void setLayoutParams(ViewGroup.LayoutParams layoutParams) {
        super.setLayoutParams(layoutParams);
    }

    @Override // android.widget.TextView
    public void setLines(int i) {
        if (this.A08) {
            throw AnonymousClass001.A0q("setLines");
        }
        super.setLines(i);
    }

    @Override // android.widget.TextView
    public void setMaxHeight(int i) {
        if (this.A08) {
            throw AnonymousClass001.A0q("setMaxHeight");
        }
        super.setMaxHeight(i);
    }

    @Override // android.widget.TextView
    public void setMaxLines(int i) {
        if (this.A08) {
            throw AnonymousClass001.A0q("setMaxLines");
        }
        super.setMaxLines(i);
    }

    @Override // android.widget.TextView
    public void setMaxWidth(int i) {
        if (this.A08) {
            throw AnonymousClass001.A0q("setMaxWidth");
        }
        super.setMaxWidth(i);
    }

    @Override // android.widget.TextView
    public void setMinHeight(int i) {
        if (this.A08) {
            throw AnonymousClass001.A0q("setMinHeight");
        }
        super.setMinHeight(i);
    }

    @Override // android.widget.TextView
    public void setMinLines(int i) {
        if (this.A08) {
            throw AnonymousClass001.A0q("setMinLines");
        }
        super.setMinLines(i);
    }

    @Override // android.widget.TextView
    public void setMinWidth(int i) {
        if (this.A08) {
            throw AnonymousClass001.A0q("setMinWidth");
        }
        super.setMinWidth(i);
    }

    @Override // android.widget.TextView, android.view.View
    public void setPadding(int i, int i2, int i3, int i4) {
        if (this.A08) {
            return;
        }
        super.setPadding(i, i2, i3, i4);
    }

    @Override // android.widget.TextView
    public void setText(CharSequence charSequence, TextView.BufferType bufferType) {
        C24750yX.A0G(bufferType, 1);
        super.setText(charSequence, bufferType);
        this.A07 = null;
        requestLayout();
    }

    @Override // android.widget.TextView
    @Deprecated(message = "Deprecated in Java")
    public void setTextAppearance(Context context, int i) {
        C24750yX.A0G(context, 0);
        if (this.A08) {
            throw AnonymousClass001.A0q("setTextAppearance");
        }
        super.setTextAppearance(context, i);
    }

    @Override // android.widget.TextView
    public void setTextColor(int i) {
        if (this.A08) {
            throw AnonymousClass001.A0q("setTextColor");
        }
        super.setTextColor(i);
    }

    @Override // android.widget.TextView
    public void setTextScaleX(float f) {
        if (this.A08) {
            throw AnonymousClass001.A0q("setTextScaleX");
        }
        super.setTextScaleX(f);
    }

    @Override // android.widget.TextView
    public void setTextSize(int i, float f) {
        if (this.A08) {
            throw AnonymousClass001.A0q("setTextSize");
        }
        super.setTextSize(i, f);
    }

    @Override // android.widget.TextView
    public void setTypeface(Typeface typeface, int i) {
        if (this.A08) {
            return;
        }
        super.setTypeface(typeface, i);
    }

    @Override // android.widget.TextView
    public void setWidth(int i) {
        if (this.A08) {
            throw AnonymousClass001.A0q("setWidth");
        }
        super.setWidth(i);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public FigButton(Context context) {
        super(context);
        C24750yX.A0G(context, 1);
        this.A05 = AbstractC36435HSq.A0Y();
        A00();
    }

    @Override // android.widget.TextView
    public void setTextAppearance(int i) {
        if (!this.A08) {
            super.setTextAppearance(i);
            return;
        }
        throw AnonymousClass001.A0q("setTextAppearance");
    }

    @Override // android.widget.TextView
    public void setTextColor(ColorStateList colorStateList) {
        if (!this.A08) {
            super.setTextColor(colorStateList);
            return;
        }
        throw AnonymousClass001.A0q("setTextColor");
    }

    @Override // android.widget.TextView
    public void setTypeface(Typeface typeface) {
        if (!this.A08) {
            super.setTypeface(typeface);
        }
    }

    public /* synthetic */ FigButton(Context context, AttributeSet attributeSet, int i, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this(context, attributeSet, ECK.A01(i2, i));
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public FigButton(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
        C24750yX.A0G(context, 1);
    }
}
