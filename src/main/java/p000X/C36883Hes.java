package p000X;

import android.animation.ObjectAnimator;
import android.content.Context;
import android.view.View;
import android.widget.ImageView;
import com.facebook.orca.R$drawable.C01892;

/* renamed from: X.Hes, reason: case insensitive filesystem */
/* loaded from: classes8.dex */
public final class C36883Hes extends ImageView {
    public boolean A00;
    public final ObjectAnimator A01;

    public C36883Hes(Context context) {
        super(context);
        float[] fArrA1Y = AbstractC36435HSq.A1Y();
        // fill-array-data instruction
        fArrA1Y[0] = 0.0f;
        fArrA1Y[1] = 360.0f;
        ObjectAnimator duration = ObjectAnimator.ofFloat(this, "rotation", fArrA1Y).setDuration(850L);
        C24750yX.A0C(duration);
        this.A01 = duration;
        duration.setRepeatMode(1);
        duration.setRepeatCount(-1);
        AbstractC36437HSs.A1B(duration);
        AbstractC36436HSr.A0y(context, this, C01892.spinner_large);
    }

    @Override // android.widget.ImageView, android.view.View
    public void onAttachedToWindow() {
        int iA06 = C0DX.A06(1260640904);
        super.onAttachedToWindow();
        if (isShown()) {
            C0ID.A00(this.A01);
        }
        C0DX.A0C(777578769, iA06);
    }

    @Override // android.widget.ImageView, android.view.View
    public void onDetachedFromWindow() {
        int iA06 = C0DX.A06(-1361385964);
        this.A00 = false;
        this.A01.cancel();
        super.onDetachedFromWindow();
        C0DX.A0C(1141284911, iA06);
    }

    @Override // android.widget.ImageView, android.view.View
    public void onMeasure(int i, int i2) {
        super.onMeasure(i, i2);
        if (this.A00) {
            C0ID.A00(this.A01);
            this.A00 = false;
        }
    }

    @Override // android.view.View
    public void onVisibilityChanged(View view, int i) {
        C24750yX.A0G(view, 0);
        super.onVisibilityChanged(view, i);
        if (getWindowToken() != null) {
            if (i != 0 || getVisibility() != 0) {
                this.A01.cancel();
                this.A00 = false;
            } else if (getAnimation() == null) {
                if (getMeasuredWidth() != 0) {
                    C0ID.A00(this.A01);
                } else {
                    this.A00 = true;
                }
            }
        }
    }
}
