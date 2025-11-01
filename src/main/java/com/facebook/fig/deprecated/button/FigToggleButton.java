package com.facebook.fig.deprecated.button;

import android.R;
import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.Resources;
import android.content.res.TypedArray;
import android.graphics.Canvas;
import android.graphics.PorterDuff;
import android.graphics.Typeface;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.StateListDrawable;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.util.SparseIntArray;
import android.widget.TextView;
import com.facebook.common.dextricks.Constants;
import com.facebook.resources.p103ui.FbCheckBox;
import java.util.Arrays;
import kotlin.Deprecated;
import kotlin.jvm.internal.DefaultConstructorMarker;
import p000X.AbstractC125445vO;
import p000X.AbstractC22355AkG;
import p000X.AbstractC36436HSr;
import p000X.AbstractC41551JjT;
import p000X.AbstractC43441vY;
import p000X.AbstractC93734aB;
import p000X.AbstractC93744aC;
import p000X.AnonymousClass001;
import p000X.C0DX;
import p000X.C24750yX;
import p000X.ECK;

@Deprecated(message = "Use FDSButton instead.")
/* loaded from: classes8.dex */
public class FigToggleButton extends FbCheckBox {
    public int A00;
    public int A01;
    public ColorStateList A02;
    public Drawable A03;
    public boolean A04;
    public int A05;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public FigToggleButton(Context context, AttributeSet attributeSet, int i) throws Resources.NotFoundException {
        super(context, attributeSet);
        C24750yX.A0G(context, 1);
        setButtonDrawable((Drawable) null);
        if (attributeSet != null) {
            Context context2 = getContext();
            int[] iArr = AbstractC43441vY.A1P;
            TypedArray typedArrayObtainStyledAttributes = context2.obtainStyledAttributes(attributeSet, iArr, 0, 0);
            C24750yX.A0C(typedArrayObtainStyledAttributes);
            if (typedArrayObtainStyledAttributes.hasValue(0)) {
                A01(typedArrayObtainStyledAttributes.getDrawable(0));
            }
            typedArrayObtainStyledAttributes.recycle();
            TypedArray typedArrayA0H = AbstractC36436HSr.A0H(context, attributeSet, iArr);
            if (!typedArrayA0H.hasValue(1)) {
                throw AnonymousClass001.A0L("The toggleButtonType attribute needs to be set via XML");
            }
            A00(typedArrayA0H.getInt(1, -1));
            A01(typedArrayA0H.getDrawable(0));
            typedArrayA0H.recycle();
        }
    }

    public final void A00(int i) throws Resources.NotFoundException {
        int i2;
        int i3 = i;
        if (i3 != 1025 && i3 != 1026 && i3 != 1028 && i3 != 4097) {
            throw AnonymousClass001.A0P(AbstractC93744aC.A0v("%s doesn't support the supplied type: 0x%X", Arrays.copyOf(AnonymousClass001.A1a(AnonymousClass001.A0X(this), i3), 2)));
        }
        Context contextA0B = AbstractC93734aB.A0B(this);
        int resourceId = 0;
        ColorStateList colorStateListA00 = null;
        int dimensionPixelSize = 0;
        int dimensionPixelSize2 = 0;
        int resourceId2 = 0;
        SparseIntArray sparseIntArray = AbstractC41551JjT.A01;
        int i4 = i & 16776960;
        if (i4 == 1024 || i4 == 4096) {
            i3 = i ^ i4;
            if (i4 == 1024) {
                i2 = Constants.LOAD_RESULT_DEX2OAT_TRY_PERIODIC_PGO_COMP_ATTEMPTED;
            } else if (i4 == 4096) {
                i2 = Constants.LOAD_RESULT_NEED_REOPTIMIZATION;
            }
            i3 |= i2;
        }
        int[] iArr = {sparseIntArray.get(i3 & 255, -1), sparseIntArray.get(i3 & 16776960, -1)};
        int i5 = 0;
        do {
            TypedArray typedArrayObtainStyledAttributes = contextA0B.obtainStyledAttributes(iArr[i5], AbstractC43441vY.A1Q);
            C24750yX.A0C(typedArrayObtainStyledAttributes);
            int indexCount = typedArrayObtainStyledAttributes.getIndexCount();
            for (int i6 = 0; i6 < indexCount; i6++) {
                int index = typedArrayObtainStyledAttributes.getIndex(i6);
                if (index == 3) {
                    dimensionPixelSize2 = typedArrayObtainStyledAttributes.getDimensionPixelSize(index, -1);
                } else if (index == 0) {
                    resourceId = typedArrayObtainStyledAttributes.getResourceId(index, 0);
                } else if (index == 4) {
                    resourceId2 = typedArrayObtainStyledAttributes.getResourceId(index, 0);
                } else if (index == 2) {
                    dimensionPixelSize = typedArrayObtainStyledAttributes.getDimensionPixelSize(index, -1);
                } else if (index == 1) {
                    colorStateListA00 = AbstractC125445vO.A00(contextA0B, typedArrayObtainStyledAttributes, index);
                }
            }
            typedArrayObtainStyledAttributes.recycle();
            i5++;
        } while (i5 < 2);
        this.A04 = false;
        if (resourceId != 0 && resourceId2 != 0) {
            StateListDrawable stateListDrawable = new StateListDrawable();
            stateListDrawable.addState(new int[]{R.attr.state_checked}, contextA0B.getDrawable(resourceId));
            stateListDrawable.addState(new int[0], contextA0B.getDrawable(resourceId2));
            setBackground(stateListDrawable);
        }
        this.A05 = dimensionPixelSize2;
        this.A00 = dimensionPixelSize;
        this.A02 = colorStateListA00;
        int i7 = (dimensionPixelSize2 - dimensionPixelSize) / 2;
        this.A01 = i7;
        Drawable drawable = this.A03;
        if (drawable != null) {
            int i8 = i7 + dimensionPixelSize;
            drawable.setBounds(i7, i7, i8, i8);
            drawable.setTintList(this.A02);
            AbstractC36436HSr.A16(drawable, this);
        }
        this.A04 = true;
        invalidate();
        requestLayout();
    }

    public final void A01(Drawable drawable) {
        this.A03 = null;
        if (drawable != null) {
            Drawable drawableMutate = drawable.mutate();
            this.A03 = drawableMutate;
            if (drawableMutate != null) {
                int i = this.A01;
                int i2 = this.A00 + i;
                drawableMutate.setBounds(i, i, i2, i2);
                drawableMutate.setTintList(this.A02);
                AbstractC36436HSr.A16(drawableMutate, this);
            }
        }
        requestLayout();
        invalidate();
    }

    @Override // android.widget.CompoundButton, android.widget.TextView, android.view.View
    public void drawableStateChanged() {
        super.drawableStateChanged();
        Drawable drawable = this.A03;
        if (drawable != null) {
            AbstractC36436HSr.A16(drawable, this);
        }
    }

    @Override // android.widget.CompoundButton, android.widget.TextView, android.view.View
    public void onDraw(Canvas canvas) {
        C24750yX.A0G(canvas, 0);
        super.onDraw(canvas);
        Drawable drawable = this.A03;
        if (drawable != null) {
            drawable.draw(canvas);
        }
    }

    @Override // android.widget.TextView, android.view.View
    public void onMeasure(int i, int i2) {
        int iA06 = C0DX.A06(-123713510);
        int iA00 = AbstractC22355AkG.A00(this.A05);
        super.onMeasure(iA00, iA00);
        C0DX.A0C(-1878121844, iA06);
    }

    @Override // android.widget.TextView
    public void setAllCaps(boolean z) {
        if (this.A04) {
            throw AnonymousClass001.A0q("setAllCaps");
        }
        super.setAllCaps(z);
    }

    @Override // android.view.View
    public void setBackground(Drawable drawable) {
        if (this.A04) {
            throw AnonymousClass001.A0q("setBackground");
        }
        super.setBackground(drawable);
    }

    @Override // android.view.View
    public void setBackgroundColor(int i) {
        if (this.A04) {
            throw AnonymousClass001.A0q("setBackgroundColor");
        }
        super.setBackgroundColor(i);
    }

    @Override // android.view.View
    @Deprecated(message = "Deprecated in Java")
    public void setBackgroundDrawable(Drawable drawable) {
        if (this.A04) {
            throw AnonymousClass001.A0q("setBackgroundDrawable");
        }
        super.setBackgroundDrawable(drawable);
    }

    @Override // android.view.View
    public void setBackgroundResource(int i) {
        if (this.A04) {
            throw AnonymousClass001.A0q("setBackgroundResource");
        }
        super.setBackgroundResource(i);
    }

    @Override // android.view.View
    public void setBackgroundTintList(ColorStateList colorStateList) {
        if (this.A04) {
            throw AnonymousClass001.A0q("setBackgroundTintList");
        }
        super.setBackgroundTintList(colorStateList);
    }

    @Override // android.view.View
    public void setBackgroundTintMode(PorterDuff.Mode mode) {
        if (this.A04) {
            throw AnonymousClass001.A0q("setBackgroundTintMode");
        }
        super.setBackgroundTintMode(mode);
    }

    @Override // android.widget.CompoundButton
    public void setButtonDrawable(int i) {
        if (this.A04) {
            throw AnonymousClass001.A0q("setButtonDrawable");
        }
        super.setButtonDrawable(i);
    }

    @Override // android.widget.TextView
    public void setCompoundDrawablePadding(int i) {
        if (this.A04) {
            throw AnonymousClass001.A0q("setCompoundDrawablePadding");
        }
        super.setCompoundDrawablePadding(i);
    }

    @Override // android.widget.TextView
    public void setCompoundDrawableTintList(ColorStateList colorStateList) {
        if (this.A04) {
            throw AnonymousClass001.A0q("setCompoundDrawableTintList");
        }
        super.setCompoundDrawableTintList(colorStateList);
    }

    @Override // android.widget.TextView
    public void setCompoundDrawableTintMode(PorterDuff.Mode mode) {
        if (this.A04) {
            throw AnonymousClass001.A0q("setCompoundDrawableTintMode");
        }
        super.setCompoundDrawableTintMode(mode);
    }

    @Override // android.widget.TextView
    public void setCompoundDrawables(Drawable drawable, Drawable drawable2, Drawable drawable3, Drawable drawable4) {
        if (this.A04) {
            throw AnonymousClass001.A0q("setCompoundDrawables");
        }
        super.setCompoundDrawables(drawable, drawable2, drawable3, drawable);
    }

    @Override // android.widget.TextView
    public void setCompoundDrawablesRelative(Drawable drawable, Drawable drawable2, Drawable drawable3, Drawable drawable4) {
        if (this.A04) {
            throw AnonymousClass001.A0q("setCompoundDrawablesRelative");
        }
        super.setCompoundDrawablesRelative(drawable, drawable2, drawable3, drawable4);
    }

    @Override // android.widget.TextView
    public void setCompoundDrawablesRelativeWithIntrinsicBounds(int i, int i2, int i3, int i4) {
        if (this.A04) {
            throw AnonymousClass001.A0q("setCompoundDrawablesRelativeWithIntrinsicBounds");
        }
        super.setCompoundDrawablesRelativeWithIntrinsicBounds(i, i2, i3, i4);
    }

    @Override // android.widget.TextView
    public void setCompoundDrawablesWithIntrinsicBounds(int i, int i2, int i3, int i4) {
        if (this.A04) {
            throw AnonymousClass001.A0q("setCompoundDrawablesWithIntrinsicBounds");
        }
        super.setCompoundDrawablesWithIntrinsicBounds(i, i2, i3, i4);
    }

    @Override // android.widget.TextView
    public void setCursorVisible(boolean z) {
        if (this.A04) {
            throw AnonymousClass001.A0q("setCursorVisible");
        }
        super.setCursorVisible(z);
    }

    @Override // android.widget.TextView
    public void setEllipsize(TextUtils.TruncateAt truncateAt) {
        if (this.A04) {
            throw AnonymousClass001.A0q("setEllipsize");
        }
        super.setEllipsize(truncateAt);
    }

    @Override // android.widget.TextView
    public void setEms(int i) {
        if (this.A04) {
            throw AnonymousClass001.A0q("setEms");
        }
        super.setEms(i);
    }

    @Override // android.widget.TextView
    public void setGravity(int i) {
        if (this.A04) {
            throw AnonymousClass001.A0q("setGravity");
        }
        super.setGravity(i);
    }

    @Override // android.widget.TextView
    public void setHeight(int i) {
        if (this.A04) {
            throw AnonymousClass001.A0q("setHeight");
        }
        super.setHeight(i);
    }

    @Override // android.widget.TextView
    public void setHighlightColor(int i) {
        if (this.A04) {
            throw AnonymousClass001.A0q("setHighlightColor");
        }
        super.setHighlightColor(i);
    }

    @Override // android.widget.TextView
    public void setIncludeFontPadding(boolean z) {
        if (this.A04) {
            throw AnonymousClass001.A0q("setIncludeFontPadding");
        }
        super.setIncludeFontPadding(z);
    }

    @Override // android.widget.TextView
    public void setLines(int i) {
        if (this.A04) {
            throw AnonymousClass001.A0q("setLines");
        }
        super.setLines(i);
    }

    @Override // android.widget.TextView
    public void setMaxHeight(int i) {
        if (this.A04) {
            throw AnonymousClass001.A0q("setMaxHeight");
        }
        super.setMaxHeight(i);
    }

    @Override // android.widget.TextView
    public void setMaxLines(int i) {
        if (this.A04) {
            throw AnonymousClass001.A0q("setMaxLines");
        }
        super.setMaxLines(i);
    }

    @Override // android.widget.TextView
    public void setMaxWidth(int i) {
        if (this.A04) {
            throw AnonymousClass001.A0q("setMaxWidth");
        }
        super.setMaxWidth(i);
    }

    @Override // android.widget.TextView
    public void setMinHeight(int i) {
        if (this.A04) {
            throw AnonymousClass001.A0q("setMinHeight");
        }
        super.setMinHeight(i);
    }

    @Override // android.widget.TextView
    public void setMinLines(int i) {
        if (this.A04) {
            throw AnonymousClass001.A0q("setMinLines");
        }
        super.setMinLines(i);
    }

    @Override // android.widget.TextView
    public void setMinWidth(int i) {
        if (this.A04) {
            throw AnonymousClass001.A0q("setMinWidth");
        }
        super.setMinWidth(i);
    }

    @Override // android.widget.TextView, android.view.View
    public void setPadding(int i, int i2, int i3, int i4) {
        if (this.A04) {
            return;
        }
        super.setPadding(i, i2, i3, i4);
    }

    @Override // android.widget.TextView
    public void setText(CharSequence charSequence, TextView.BufferType bufferType) {
        C24750yX.A0G(bufferType, 1);
        super.setText("", bufferType);
    }

    @Override // android.widget.TextView
    public void setTextAppearance(Context context, int i) {
        C24750yX.A0G(context, 0);
        if (this.A04) {
            throw AnonymousClass001.A0q("setTextAppearance");
        }
        super.setTextAppearance(context, i);
    }

    @Override // android.widget.TextView
    public void setTextColor(int i) {
        if (this.A04) {
            throw AnonymousClass001.A0q("setTextColor");
        }
        super.setTextColor(i);
    }

    @Override // android.widget.TextView
    public void setTextScaleX(float f) {
        if (this.A04) {
            throw AnonymousClass001.A0q("setTextScaleX");
        }
        super.setTextScaleX(f);
    }

    @Override // android.widget.TextView
    public void setTextSize(int i, float f) {
        if (this.A04) {
            throw AnonymousClass001.A0q("setTextSize");
        }
        super.setTextSize(i, f);
    }

    @Override // android.widget.TextView
    public void setTypeface(Typeface typeface, int i) {
        if (this.A04) {
            return;
        }
        super.setTypeface(typeface, i);
    }

    @Override // android.widget.TextView
    public void setWidth(int i) {
        if (this.A04) {
            throw AnonymousClass001.A0q("setWidth");
        }
        super.setWidth(i);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public FigToggleButton(Context context) {
        super(context);
        C24750yX.A0G(context, 1);
        setButtonDrawable((Drawable) null);
    }

    @Override // android.widget.CompoundButton
    public void setButtonDrawable(Drawable drawable) {
        if (!this.A04) {
        } else {
            throw AnonymousClass001.A0q("setButtonDrawable");
        }
    }

    @Override // android.widget.TextView
    public void setCompoundDrawablesRelativeWithIntrinsicBounds(Drawable drawable, Drawable drawable2, Drawable drawable3, Drawable drawable4) {
        if (!this.A04) {
            super.setCompoundDrawablesRelativeWithIntrinsicBounds(drawable, drawable2, drawable3, drawable4);
            return;
        }
        throw AnonymousClass001.A0q("setCompoundDrawablesRelativeWithIntrinsicBounds");
    }

    @Override // android.widget.TextView
    public void setCompoundDrawablesWithIntrinsicBounds(Drawable drawable, Drawable drawable2, Drawable drawable3, Drawable drawable4) {
        if (!this.A04) {
            super.setCompoundDrawablesWithIntrinsicBounds(drawable, drawable2, drawable3, drawable4);
            return;
        }
        throw AnonymousClass001.A0q("setCompoundDrawablesWithIntrinsicBounds");
    }

    @Override // android.widget.TextView
    public void setTextAppearance(int i) {
        if (!this.A04) {
            super.setTextAppearance(i);
            return;
        }
        throw AnonymousClass001.A0q("setTextAppearance");
    }

    @Override // android.widget.TextView
    public void setTextColor(ColorStateList colorStateList) {
        if (!this.A04) {
            super.setTextColor(colorStateList);
            return;
        }
        throw AnonymousClass001.A0q("setTextColor");
    }

    @Override // android.widget.TextView
    public void setTextSize(float f) {
        if (!this.A04) {
            super.setTextSize(f);
            return;
        }
        throw AnonymousClass001.A0q("setTextSize");
    }

    @Override // android.widget.TextView
    public void setTypeface(Typeface typeface) {
        if (!this.A04) {
            super.setTypeface(typeface);
        }
    }

    public /* synthetic */ FigToggleButton(Context context, AttributeSet attributeSet, int i, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this(context, attributeSet, ECK.A01(i2, i));
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public FigToggleButton(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
        C24750yX.A0G(context, 1);
    }
}
