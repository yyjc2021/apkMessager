package p000X;

import android.animation.ValueAnimator;
import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.Paint;
import android.graphics.Rect;
import android.util.AttributeSet;

/* loaded from: classes8.dex */
public final class HWA {
    public Paint A00;
    public Rect A01;
    public boolean A02;
    public boolean A03;
    public final ValueAnimator.AnimatorUpdateListener A04 = new C36458HTw(this, 29);
    public final HW9 A05;

    public HWA(Context context, AttributeSet attributeSet, HW9 hw9) {
        this.A00 = AbstractC36435HSq.A0U();
        this.A01 = AbstractC36435HSq.A0Y();
        this.A05 = hw9;
        this.A00 = AbstractC36435HSq.A0V(5);
        this.A01 = AbstractC36435HSq.A0Y();
        TypedArray typedArrayA0H = AbstractC36436HSr.A0H(context, attributeSet, AbstractC43441vY.A2O);
        try {
            this.A03 = typedArrayA0H.getBoolean(1, false);
            this.A02 = typedArrayA0H.getBoolean(0, false);
            int color = typedArrayA0H.getColor(2, -16777216);
            if (this.A00.getColor() != color) {
                this.A00.setColor(color);
                this.A05.A00.invalidate();
            }
        } finally {
            typedArrayA0H.recycle();
        }
    }
}
