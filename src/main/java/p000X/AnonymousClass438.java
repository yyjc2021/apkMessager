package p000X;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.ObjectAnimator;
import android.graphics.Canvas;
import android.graphics.ColorFilter;
import android.graphics.Paint;
import android.graphics.Rect;
import android.graphics.RectF;
import android.graphics.drawable.Drawable;
import android.util.Property;
import android.view.animation.LinearInterpolator;
import com.facebook.wearable.common.comms.hera.shared.host.HeraHostSharedImplKt;

/* renamed from: X.438 */
/* loaded from: classes3.dex */
public class AnonymousClass438 extends Drawable {
    public float A00;
    public int A01;
    public int A02;
    public ObjectAnimator A03;
    public final Paint A04;
    public final RectF A05 = new RectF();
    public final Property A06;

    public AnonymousClass438() {
        Paint paint = new Paint(1);
        this.A04 = paint;
        this.A02 = HeraHostSharedImplKt.DEFAULT_RECV_VIDEO_INIT_WIDTH;
        this.A00 = 1.0f;
        final Class cls = Float.TYPE;
        this.A06 = new Property(cls) { // from class: X.439
            @Override // android.util.Property
            public /* bridge */ /* synthetic */ Object get(Object obj) {
                AnonymousClass438 anonymousClass438 = (AnonymousClass438) obj;
                C24750yX.A0G(anonymousClass438, 0);
                return Float.valueOf(anonymousClass438.A00);
            }

            @Override // android.util.Property
            public /* bridge */ /* synthetic */ void set(Object obj, Object obj2) {
                AnonymousClass438 anonymousClass438 = (AnonymousClass438) obj;
                float fFloatValue = ((Number) obj2).floatValue();
                C24750yX.A0G(anonymousClass438, 0);
                anonymousClass438.A00 = fFloatValue;
                anonymousClass438.invalidateSelf();
            }
        };
        paint.setStyle(Paint.Style.STROKE);
        A00();
    }

    public void A00() {
        ObjectAnimator objectAnimatorOfFloat = ObjectAnimator.ofFloat(this, (Property<AnonymousClass438, Float>) this.A06, 0.0f, 1.0f);
        this.A03 = objectAnimatorOfFloat;
        if (objectAnimatorOfFloat != null) {
            objectAnimatorOfFloat.setInterpolator(new LinearInterpolator());
            ObjectAnimator objectAnimator = this.A03;
            if (objectAnimator != null) {
                objectAnimator.setDuration(1000L);
                ObjectAnimator objectAnimator2 = this.A03;
                if (objectAnimator2 != null) {
                    objectAnimator2.addListener(new AnimatorListenerAdapter() { // from class: X.43A
                        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
                        public void onAnimationCancel(Animator animator) {
                        }

                        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
                        public void onAnimationEnd(Animator animator) {
                        }
                    });
                    return;
                }
            }
        }
        C24750yX.A0O("progressAnimator");
        throw C0RU.createAndThrow();
    }

    public final void A01(float f) {
        Paint paint = this.A04;
        if (Float.compare(paint.getStrokeWidth(), f) != 0) {
            paint.setStrokeWidth(f);
            invalidateSelf();
        }
    }

    @Override // android.graphics.drawable.Drawable
    public void draw(Canvas canvas) {
        C24750yX.A0G(canvas, 0);
        canvas.drawArc(this.A05, this.A01, this.A02 * this.A00, false, this.A04);
    }

    @Override // android.graphics.drawable.Drawable
    public int getOpacity() {
        return -3;
    }

    @Override // android.graphics.drawable.Drawable
    public void onBoundsChange(Rect rect) {
        C24750yX.A0G(rect, 0);
        super.onBoundsChange(rect);
        float strokeWidth = this.A04.getStrokeWidth() / 2.0f;
        this.A05.set(rect.left + strokeWidth, rect.top + strokeWidth, rect.right - strokeWidth, rect.bottom - strokeWidth);
        invalidateSelf();
    }

    @Override // android.graphics.drawable.Drawable
    public void setAlpha(int i) {
        Paint paint = this.A04;
        if (paint.getAlpha() != i) {
            paint.setAlpha(i);
            invalidateSelf();
        }
    }

    @Override // android.graphics.drawable.Drawable
    public void setColorFilter(ColorFilter colorFilter) {
        throw AnonymousClass001.A0q("Not supported. Call setRingColor.");
    }
}
