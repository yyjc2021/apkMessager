package com.facebook.fbui.widget.text;

import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.TypedArray;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.LayerDrawable;
import android.util.AttributeSet;
import android.view.accessibility.AccessibilityNodeInfo;
import kotlin.Deprecated;
import kotlin.jvm.internal.DefaultConstructorMarker;
import p000X.AbstractC125445vO;
import p000X.AbstractC165647oU;
import p000X.AbstractC36436HSr;
import p000X.AbstractC43441vY;
import p000X.C24750yX;
import p000X.ECK;

@Deprecated(message = "UI Infra no longer maintains View based UI elements")
/* loaded from: classes8.dex */
public class GlyphWithTextView extends ImageWithTextView {
    public ColorStateList A00;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public GlyphWithTextView(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        C24750yX.A0G(context, 1);
        TypedArray typedArrayA0I = AbstractC36436HSr.A0I(context, attributeSet, AbstractC43441vY.A1T, i, 0);
        if (typedArrayA0I.hasValue(0)) {
            ColorStateList colorStateListA00 = AbstractC125445vO.A00(context, typedArrayA0I, 0);
            if (!C24750yX.areEqual(this.A00, colorStateListA00)) {
                this.A00 = colorStateListA00;
                refreshDrawableState();
                invalidate();
            }
        }
        typedArrayA0I.recycle();
    }

    private final void A00(Drawable drawable) {
        if (!(drawable instanceof LayerDrawable)) {
            ColorStateList colorStateList = this.A00;
            drawable.mutate().setColorFilter(colorStateList != null ? new PorterDuffColorFilter(colorStateList.getColorForState(getDrawableState(), 0), PorterDuff.Mode.SRC_IN) : null);
            return;
        }
        LayerDrawable layerDrawable = (LayerDrawable) drawable;
        int numberOfLayers = layerDrawable.getNumberOfLayers();
        for (int i = 0; i < numberOfLayers; i++) {
            Drawable drawable2 = layerDrawable.getDrawable(i);
            C24750yX.A0C(drawable2);
            A00(drawable2);
        }
    }

    @Override // com.facebook.fbui.widget.text.ImageWithTextView, android.widget.TextView, android.view.View
    public void drawableStateChanged() {
        super.drawableStateChanged();
        Drawable drawable = this.A05;
        if (drawable != null) {
            A00(drawable);
        }
    }

    @Override // android.view.View
    public void onInitializeAccessibilityNodeInfo(AccessibilityNodeInfo accessibilityNodeInfo) {
        C24750yX.A0G(accessibilityNodeInfo, 0);
        super.onInitializeAccessibilityNodeInfo(accessibilityNodeInfo);
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public GlyphWithTextView(Context context) {
        this(context, null, 0);
        C24750yX.A0G(context, 1);
    }

    public /* synthetic */ GlyphWithTextView(Context context, AttributeSet attributeSet, int i, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this(context, AbstractC165647oU.A0H(attributeSet, i2), ECK.A01(i2, i));
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public GlyphWithTextView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
        C24750yX.A0G(context, 1);
    }
}
