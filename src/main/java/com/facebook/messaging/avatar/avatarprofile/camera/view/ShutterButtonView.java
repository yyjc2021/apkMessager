package com.facebook.messaging.avatar.avatarprofile.camera.view;

import android.R;
import android.content.Context;
import android.content.res.Resources;
import android.graphics.drawable.GradientDrawable;
import android.graphics.drawable.LayerDrawable;
import android.graphics.drawable.StateListDrawable;
import android.util.AttributeSet;
import android.util.StateSet;
import android.util.TypedValue;
import com.facebook.mig.scheme.interfaces.MigColorScheme;
import com.facebook.resources.p103ui.FbImageButton;
import kotlin.jvm.internal.DefaultConstructorMarker;
import p000X.AbstractC165647oU;
import p000X.AbstractC22355AkG;
import p000X.C24750yX;
import p000X.C2O6;
import p000X.ECK;

/* loaded from: classes8.dex */
public final class ShutterButtonView extends FbImageButton {
    public static final C2O6 A02 = new C2O6(-16777216, -1);
    public final int A00;
    public final int A01;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ShutterButtonView(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        C24750yX.A0G(context, 1);
        Resources resources = getResources();
        this.A00 = (int) TypedValue.applyDimension(1, 6.0f, resources.getDisplayMetrics());
        this.A01 = (int) TypedValue.applyDimension(1, 4.0f, resources.getDisplayMetrics());
    }

    public final void A00(MigColorScheme migColorScheme) {
        C24750yX.A0G(migColorScheme, 0);
        StateListDrawable stateListDrawable = new StateListDrawable();
        int[] iArr = {R.attr.state_pressed};
        GradientDrawable gradientDrawableA09 = AbstractC22355AkG.A09(1);
        gradientDrawableA09.setColor(migColorScheme.CsG(A02));
        stateListDrawable.addState(iArr, gradientDrawableA09);
        int[] iArr2 = StateSet.WILD_CARD;
        GradientDrawable gradientDrawableA092 = AbstractC22355AkG.A09(1);
        int i = this.A00;
        gradientDrawableA092.setStroke(i, migColorScheme.B7P());
        GradientDrawable gradientDrawableA093 = AbstractC22355AkG.A09(1);
        gradientDrawableA093.setColor(migColorScheme.AbH());
        LayerDrawable layerDrawable = new LayerDrawable(new GradientDrawable[]{gradientDrawableA093, gradientDrawableA092});
        int i2 = i + this.A01;
        layerDrawable.setLayerInset(0, i2, i2, i2, i2);
        stateListDrawable.addState(iArr2, layerDrawable);
        setImageDrawable(stateListDrawable);
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public ShutterButtonView(Context context) {
        this(context, null, 0);
        C24750yX.A0G(context, 1);
    }

    public /* synthetic */ ShutterButtonView(Context context, AttributeSet attributeSet, int i, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this(context, AbstractC165647oU.A0H(attributeSet, i2), ECK.A01(i2, i));
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public ShutterButtonView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
        C24750yX.A0G(context, 1);
    }
}
