package p000X;

import android.animation.Animator;
import android.animation.TimeInterpolator;
import android.animation.ValueAnimator;
import android.graphics.PointF;
import android.view.Choreographer;
import dalvik.annotation.optimization.NeverInline;
import java.util.Iterator;
import java.util.Set;
import java.util.concurrent.CopyOnWriteArraySet;

/* renamed from: X.5ME, reason: invalid class name */
/* loaded from: classes4.dex */
public final class C5ME extends ValueAnimator implements Choreographer.FrameCallback {
    public float A00;
    public float A01;
    public float A02;
    public float A03;
    public float A04;
    public int A05;
    public long A06;
    public C111875Me A07;
    public boolean A08;
    public boolean A09;
    public boolean A0A;
    public final Set A0B;
    public final Set A0C;
    public final Set A0D;

    public C5ME(int i) {
        this.A0D = new CopyOnWriteArraySet();
        this.A0B = new CopyOnWriteArraySet();
        this.A0C = new CopyOnWriteArraySet();
    }

    public static void A00(C5ME c5me) {
        if (c5me.A08) {
            Choreographer.getInstance().removeFrameCallback(c5me);
            Choreographer.getInstance().postFrameCallback(c5me);
        }
    }

    public static void A01(C5ME c5me, float f, float f2) {
        float f3;
        float f4;
        if (f > f2) {
            throw C18O.A0T("minFrame (%s) must be <= maxFrame (%s)", new Object[]{Float.valueOf(f), Float.valueOf(f2)});
        }
        C111875Me c111875Me = c5me.A07;
        if (c111875Me == null) {
            f3 = -3.4028235E38f;
            f4 = Float.MAX_VALUE;
        } else {
            f3 = c111875Me.A03;
            f4 = c111875Me.A00;
        }
        PointF pointF = C5NB.A00;
        float fMax = Math.max(f3, Math.min(f4, f));
        float fMax2 = Math.max(f3, Math.min(f4, f2));
        if (fMax == c5me.A03 && fMax2 == c5me.A02) {
            return;
        }
        c5me.A03 = fMax;
        c5me.A02 = fMax2;
        float fMax3 = (int) Math.max(fMax, Math.min(fMax2, c5me.A00));
        if (c5me.A01 != fMax3) {
            c5me.A07(fMax3);
        }
    }

    private void A08(boolean z) {
        Iterator it = this.A0B.iterator();
        while (it.hasNext()) {
            ((Animator.AnimatorListener) it.next()).onAnimationEnd(this, z);
        }
    }

    @NeverInline
    public float A02() {
        C111875Me c111875Me = this.A07;
        if (c111875Me == null) {
            return 0.0f;
        }
        float f = this.A00;
        float f2 = c111875Me.A03;
        return (f - f2) / (c111875Me.A00 - f2);
    }

    public float A03() {
        C111875Me c111875Me = this.A07;
        if (c111875Me == null) {
            return 0.0f;
        }
        float f = this.A02;
        return f == 2.1474836E9f ? c111875Me.A00 : f;
    }

    public float A04() {
        C111875Me c111875Me = this.A07;
        if (c111875Me == null) {
            return 0.0f;
        }
        float f = this.A03;
        return f == -2.1474836E9f ? c111875Me.A03 : f;
    }

    public void A05() {
        Choreographer.getInstance().removeFrameCallback(this);
        this.A08 = false;
        A08(this.A04 < 0.0f);
    }

    public void A06() {
        Iterator it = this.A0D.iterator();
        while (it.hasNext()) {
            ((ValueAnimator.AnimatorUpdateListener) it.next()).onAnimationUpdate(this);
        }
    }

    public void A07(float f) {
        if (this.A01 != f) {
            float fA04 = A04();
            float fA03 = A03();
            PointF pointF = C5NB.A00;
            float fMax = Math.max(fA04, Math.min(fA03, f));
            this.A01 = fMax;
            if (this.A09) {
                fMax = (float) Math.floor(fMax);
            }
            this.A00 = fMax;
            this.A06 = 0L;
            A06();
        }
    }

    @Override // android.animation.Animator
    public void addListener(Animator.AnimatorListener animatorListener) {
        this.A0B.add(animatorListener);
    }

    @Override // android.animation.Animator
    public void addPauseListener(Animator.AnimatorPauseListener animatorPauseListener) {
        this.A0C.add(animatorPauseListener);
    }

    @Override // android.animation.ValueAnimator
    public void addUpdateListener(ValueAnimator.AnimatorUpdateListener animatorUpdateListener) {
        this.A0D.add(animatorUpdateListener);
    }

    @Override // android.animation.ValueAnimator, android.animation.Animator
    public void cancel() {
        Iterator it = this.A0B.iterator();
        while (it.hasNext()) {
            ((Animator.AnimatorListener) it.next()).onAnimationCancel(this);
        }
        A08(AbstractC93754aD.A1S((this.A04 > 0.0f ? 1 : (this.A04 == 0.0f ? 0 : -1))));
        Choreographer.getInstance().removeFrameCallback(this);
        this.A08 = false;
    }

    /* JADX WARN: Removed duplicated region for block: B:16:0x0041  */
    @Override // android.view.Choreographer.FrameCallback
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void doFrame(long j) {
        boolean z;
        A00(this);
        C111875Me c111875Me = this.A07;
        if (c111875Me == null || !this.A08) {
            return;
        }
        long j2 = this.A06;
        long j3 = j2 != 0 ? j - j2 : 0L;
        float f = 1.0E9f / c111875Me.A01;
        float f2 = this.A04;
        float fAbs = j3 / (f / Math.abs(f2));
        float f3 = this.A01;
        if (f2 < 0.0f) {
            fAbs = -fAbs;
        }
        float f4 = f3 + fAbs;
        float fA04 = A04();
        float fA03 = A03();
        PointF pointF = C5NB.A00;
        if (f4 >= fA04) {
            z = f4 <= fA03;
        }
        float fMax = Math.max(fA04, Math.min(fA03, f4));
        float fFloor = fMax;
        this.A01 = fMax;
        boolean z2 = this.A09;
        if (z2) {
            fFloor = (float) Math.floor(fMax);
        }
        this.A00 = fFloor;
        this.A06 = j;
        if (!z2 || fMax != f3) {
            A06();
        }
        if (!z) {
            if (getRepeatCount() == -1 || this.A05 < getRepeatCount()) {
                Iterator it = this.A0B.iterator();
                while (it.hasNext()) {
                    ((Animator.AnimatorListener) it.next()).onAnimationRepeat(this);
                }
                this.A05++;
                if (getRepeatMode() == 2) {
                    this.A0A = !this.A0A;
                    this.A04 = -this.A04;
                } else {
                    float fA032 = this.A04 < 0.0f ? A03() : A04();
                    this.A01 = fA032;
                    this.A00 = fA032;
                }
                this.A06 = j;
            } else {
                float fA042 = this.A04 < 0.0f ? A04() : A03();
                this.A01 = fA042;
                this.A00 = fA042;
                Choreographer.getInstance().removeFrameCallback(this);
                this.A08 = false;
                A08(this.A04 < 0.0f);
            }
        }
        if (this.A07 != null) {
            float f5 = this.A00;
            float f6 = this.A03;
            if (f5 < f6 || f5 > this.A02) {
                throw AnonymousClass001.A0P(String.format("Frame must be [%f,%f]. It is %f", Float.valueOf(f6), Float.valueOf(this.A02), Float.valueOf(f5)));
            }
        }
    }

    @Override // android.animation.ValueAnimator
    public float getAnimatedFraction() {
        float fA03;
        float fA04;
        if (this.A07 == null) {
            return 0.0f;
        }
        if (this.A04 < 0.0f) {
            fA03 = A03();
            fA04 = this.A00;
        } else {
            fA03 = this.A00;
            fA04 = A04();
        }
        return (fA03 - fA04) / (A03() - A04());
    }

    @Override // android.animation.ValueAnimator
    public Object getAnimatedValue() {
        return Float.valueOf(A02());
    }

    @Override // android.animation.ValueAnimator, android.animation.Animator
    public long getDuration() {
        C111875Me c111875Me = this.A07;
        if (c111875Me == null) {
            return 0L;
        }
        return (long) c111875Me.A00();
    }

    @Override // android.animation.ValueAnimator, android.animation.Animator
    public long getStartDelay() {
        throw AnonymousClass001.A0q("LottieAnimator does not support getStartDelay.");
    }

    @Override // android.animation.ValueAnimator, android.animation.Animator
    public boolean isRunning() {
        return this.A08;
    }

    @Override // android.animation.Animator
    public void removeAllListeners() {
        this.A0B.clear();
    }

    @Override // android.animation.ValueAnimator
    public void removeAllUpdateListeners() {
        this.A0D.clear();
    }

    @Override // android.animation.Animator
    public void removeListener(Animator.AnimatorListener animatorListener) {
        this.A0B.remove(animatorListener);
    }

    @Override // android.animation.Animator
    public void removePauseListener(Animator.AnimatorPauseListener animatorPauseListener) {
        this.A0C.remove(animatorPauseListener);
    }

    @Override // android.animation.ValueAnimator
    public void removeUpdateListener(ValueAnimator.AnimatorUpdateListener animatorUpdateListener) {
        this.A0D.remove(animatorUpdateListener);
    }

    @Override // android.animation.ValueAnimator, android.animation.Animator
    public /* bridge */ /* synthetic */ Animator setDuration(long j) {
        setDuration(j);
        throw C0RU.createAndThrow();
    }

    @Override // android.animation.ValueAnimator, android.animation.Animator
    public void setInterpolator(TimeInterpolator timeInterpolator) {
        throw AnonymousClass001.A0q("LottieAnimator does not support setInterpolator.");
    }

    @Override // android.animation.ValueAnimator
    public void setRepeatMode(int i) {
        super.setRepeatMode(i);
        if (i == 2 || !this.A0A) {
            return;
        }
        this.A0A = false;
        this.A04 = -this.A04;
    }

    @Override // android.animation.ValueAnimator, android.animation.Animator
    public void setStartDelay(long j) {
        throw AnonymousClass001.A0q("LottieAnimator does not support setStartDelay.");
    }

    public C5ME() {
        this(0);
        this.A04 = 1.0f;
        this.A0A = false;
        this.A06 = 0L;
        this.A01 = 0.0f;
        this.A00 = 0.0f;
        this.A05 = 0;
        this.A03 = -2.1474836E9f;
        this.A02 = 2.1474836E9f;
        this.A08 = false;
        this.A09 = false;
    }

    @Override // android.animation.ValueAnimator, android.animation.Animator
    public ValueAnimator setDuration(long j) {
        throw AnonymousClass001.A0q("LottieAnimator does not support setDuration.");
    }
}
