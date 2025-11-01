package com.meta.foa.widgets;

import android.content.Context;
import android.graphics.drawable.Animatable;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import android.widget.ImageView;
import p000X.C0DX;
import p000X.C24750yX;

/* loaded from: classes8.dex */
public final class AnimatableView extends ImageView {
    public Animatable A00;
    public boolean A01;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AnimatableView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet, 0);
        C24750yX.A0G(context, 1);
    }

    public final void A00() {
        Animatable animatable = this.A00;
        if (animatable != null) {
            animatable.start();
        }
        this.A01 = true;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void A01(Drawable drawable) {
        this.A00 = drawable instanceof Animatable ? (Animatable) drawable : null;
        setImageDrawable(drawable);
    }

    @Override // android.widget.ImageView, android.view.View
    public void onAttachedToWindow() {
        Animatable animatable;
        int iA06 = C0DX.A06(1442231565);
        super.onAttachedToWindow();
        if (this.A01 && (animatable = this.A00) != null && !animatable.isRunning()) {
            Animatable animatable2 = this.A00;
            C24750yX.A0F(animatable2);
            animatable2.start();
        }
        C0DX.A0C(356321390, iA06);
    }

    @Override // android.widget.ImageView, android.view.View
    public void onDetachedFromWindow() {
        int iA06 = C0DX.A06(-609705827);
        super.onDetachedFromWindow();
        Animatable animatable = this.A00;
        if (animatable != null && animatable.isRunning()) {
            Animatable animatable2 = this.A00;
            C24750yX.A0F(animatable2);
            animatable2.stop();
        }
        C0DX.A0C(2135029554, iA06);
    }

    @Override // android.widget.ImageView, android.view.View
    public void setVisibility(int i) {
        Animatable animatable;
        super.setVisibility(i);
        if (getVisibility() != 0) {
            Animatable animatable2 = this.A00;
            if (animatable2 == null || !animatable2.isRunning()) {
                return;
            }
            Animatable animatable3 = this.A00;
            C24750yX.A0F(animatable3);
            animatable3.stop();
            return;
        }
        if (!this.A01 || (animatable = this.A00) == null || animatable.isRunning()) {
            return;
        }
        Animatable animatable4 = this.A00;
        C24750yX.A0F(animatable4);
        animatable4.start();
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AnimatableView(Context context) {
        super(context);
        C24750yX.A0G(context, 1);
    }
}
