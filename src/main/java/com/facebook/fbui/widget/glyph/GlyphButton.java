package com.facebook.fbui.widget.glyph;

import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.TypedArray;
import android.graphics.ColorFilter;
import android.util.AttributeSet;
import com.facebook.resources.p103ui.FbImageButton;
import kotlin.jvm.internal.DefaultConstructorMarker;
import p000X.AbstractC125445vO;
import p000X.AbstractC165647oU;
import p000X.AbstractC43441vY;
import p000X.C24750yX;
import p000X.C45801zo;
import p000X.C45811zp;

/* loaded from: classes8.dex */
public class GlyphButton extends FbImageButton {
    public ColorStateList A00;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public GlyphButton(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        C24750yX.A0G(context, 1);
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, AbstractC43441vY.A1T, i, 0);
        C24750yX.A0C(typedArrayObtainStyledAttributes);
        if (typedArrayObtainStyledAttributes.hasValue(0)) {
            this.A00 = AbstractC125445vO.A00(context, typedArrayObtainStyledAttributes, 0);
            refreshDrawableState();
            invalidate();
        }
        typedArrayObtainStyledAttributes.recycle();
    }

    public final void A02(int i) {
        this.A00 = ColorStateList.valueOf(i);
        refreshDrawableState();
        invalidate();
    }

    @Override // android.widget.ImageView, android.view.View
    public void drawableStateChanged() {
        ColorFilter colorFilterA00;
        super.drawableStateChanged();
        ColorStateList colorStateList = this.A00;
        if (colorStateList != null) {
            C45811zp c45811zp = C45801zo.A03;
            colorFilterA00 = C45811zp.A00(colorStateList.getColorForState(getDrawableState(), 0));
        } else {
            colorFilterA00 = null;
        }
        setColorFilter(colorFilterA00);
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public GlyphButton(Context context) {
        this(context, null);
        C24750yX.A0G(context, 1);
    }

    public /* synthetic */ GlyphButton(Context context, AttributeSet attributeSet, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this(context, AbstractC165647oU.A0H(attributeSet, i));
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public GlyphButton(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
        C24750yX.A0G(context, 1);
    }
}
