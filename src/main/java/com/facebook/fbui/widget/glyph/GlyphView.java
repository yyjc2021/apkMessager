package com.facebook.fbui.widget.glyph;

import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.TypedArray;
import android.graphics.ColorFilter;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import android.view.ViewGroup;
import com.facebook.widget.FbImageView;
import kotlin.Deprecated;
import kotlin.jvm.internal.DefaultConstructorMarker;
import p000X.AbstractC125445vO;
import p000X.AbstractC43441vY;
import p000X.AnonymousClass001;
import p000X.C0DX;
import p000X.C24750yX;
import p000X.C45801zo;
import p000X.C45811zp;

@Deprecated(message = "UI Infra no longer maintains View based UI elements")
/* loaded from: classes4.dex */
public class GlyphView extends FbImageView {
    public ColorStateList A00;

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public GlyphView(Context context) {
        this(context, null);
        C24750yX.A0G(context, 1);
    }

    public final void A00(int i) {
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

    @Override // com.facebook.widget.FbImageView, android.widget.ImageView, android.view.View
    public void onAttachedToWindow() {
        int iA06 = C0DX.A06(1823592136);
        super.onAttachedToWindow();
        Drawable drawable = getDrawable();
        if (drawable != null) {
            drawable.setVisible(true, false);
        }
        C0DX.A0C(1079797529, iA06);
    }

    @Override // com.facebook.widget.FbImageView, android.widget.ImageView, android.view.View
    public void onDetachedFromWindow() {
        int iA06 = C0DX.A06(-1892025191);
        super.onDetachedFromWindow();
        Drawable drawable = getDrawable();
        if (drawable != null) {
            drawable.setVisible(false, false);
        }
        C0DX.A0C(-1746210879, iA06);
    }

    @Override // com.facebook.widget.FbImageView, android.view.View
    public void onFinishTemporaryDetach() {
        super.onFinishTemporaryDetach();
        Drawable drawable = getDrawable();
        if (drawable != null) {
            drawable.setVisible(true, false);
        }
    }

    @Override // android.view.View
    public void onLayout(boolean z, int i, int i2, int i3, int i4) {
        super.onLayout(z, i, i2, i3, i4);
    }

    @Override // com.facebook.widget.FbImageView, android.view.View
    public void onStartTemporaryDetach() {
        super.onStartTemporaryDetach();
        Drawable drawable = getDrawable();
        if (drawable != null) {
            drawable.setVisible(false, false);
        }
    }

    @Override // android.view.View
    public void setLayoutParams(ViewGroup.LayoutParams layoutParams) {
        C24750yX.A0G(layoutParams, 0);
        super.setLayoutParams(layoutParams);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public GlyphView(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet);
        C24750yX.A0G(context, 1);
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, AbstractC43441vY.A1T, i, 0);
        C24750yX.A0C(typedArrayObtainStyledAttributes);
        int resourceId = typedArrayObtainStyledAttributes.getResourceId(1, 0);
        if (resourceId > 0) {
            if (getDrawable() == null) {
                setImageDrawable(context.getDrawable(resourceId));
            } else {
                throw AnonymousClass001.A0T("XML should not specify both android:src and fb:source. Please only use fb:source");
            }
        }
        if (typedArrayObtainStyledAttributes.hasValue(0)) {
            this.A00 = AbstractC125445vO.A00(context, typedArrayObtainStyledAttributes, 0);
            refreshDrawableState();
            invalidate();
        }
        typedArrayObtainStyledAttributes.recycle();
    }

    public /* synthetic */ GlyphView(Context context, AttributeSet attributeSet, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this(context, (i & 2) != 0 ? null : attributeSet);
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public GlyphView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
        C24750yX.A0G(context, 1);
    }
}
