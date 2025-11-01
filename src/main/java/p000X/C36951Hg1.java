package p000X;

import android.animation.ValueAnimator;
import android.view.animation.AnimationUtils;
import dalvik.annotation.optimization.NeverInline;

/* renamed from: X.Hg1, reason: case insensitive filesystem */
/* loaded from: classes8.dex */
public class C36951Hg1 extends ValueAnimator {
    public long A00;
    public long A01;
    public long A02;
    public long A03;
    public long A04;
    public long A05;
    public long A06;
    public final C36896Hf6 A07;

    @NeverInline
    public C36951Hg1() {
        C36896Hf6 c36896Hf6 = new C36896Hf6(this, 3);
        this.A07 = c36896Hf6;
        this.A06 = -1L;
        this.A02 = -1L;
        this.A04 = -1L;
        super.addListener(c36896Hf6);
        super.addUpdateListener(new C36458HTw(this, 0));
    }

    public static final void A01(C36951Hg1 c36951Hg1) {
        c36951Hg1.A06 = -1L;
        c36951Hg1.A04 = -1L;
        c36951Hg1.A05 = 0L;
        c36951Hg1.A02 = -1L;
        c36951Hg1.A00 = 0L;
        super.setStartDelay(c36951Hg1.A03);
        c36951Hg1.A01 = 0L;
    }

    @Override // android.animation.ValueAnimator
    public long getCurrentPlayTime() {
        long j;
        if (this.A06 == -1) {
            j = this.A05;
            if (j == -1) {
                return 0L;
            }
        } else {
            if (isPaused() && this.A04 > this.A02) {
                return this.A05;
            }
            long jCurrentAnimationTimeMillis = AnimationUtils.currentAnimationTimeMillis();
            long j2 = this.A01;
            if (j2 == 0) {
                long j3 = (this.A05 + jCurrentAnimationTimeMillis) - this.A06;
                boolean zIsPaused = isPaused();
                long jCurrentAnimationTimeMillis2 = this.A00;
                if (zIsPaused) {
                    jCurrentAnimationTimeMillis2 = (jCurrentAnimationTimeMillis2 + AnimationUtils.currentAnimationTimeMillis()) - this.A02;
                }
                j = j3 - jCurrentAnimationTimeMillis2;
            } else {
                j = this.A03 + j2;
            }
            long duration = this.A03 + getDuration();
            if (j > duration) {
                return duration;
            }
        }
        return j;
    }

    @Override // android.animation.ValueAnimator, android.animation.Animator
    public long getStartDelay() {
        return this.A03;
    }

    @Override // android.animation.ValueAnimator, android.animation.Animator
    public long getTotalDuration() {
        return this.A03 + getDuration();
    }

    @Override // android.animation.ValueAnimator, android.animation.Animator
    public void pause() {
        boolean zIsPaused = isPaused();
        super.pause();
        if (zIsPaused || !isPaused()) {
            return;
        }
        this.A02 = AnimationUtils.currentAnimationTimeMillis();
    }

    @Override // android.animation.ValueAnimator, android.animation.Animator
    public void resume() {
        boolean zIsPaused = isPaused();
        super.resume();
        if (!zIsPaused || isPaused()) {
            return;
        }
        this.A00 += AnimationUtils.currentAnimationTimeMillis() - this.A02;
        this.A02 = -1L;
    }

    @Override // android.animation.ValueAnimator
    public void setCurrentPlayTime(long j) {
        long jA04 = AbstractC066207a.A04(j, 0L, this.A03 + getDuration());
        this.A04 = AnimationUtils.currentAnimationTimeMillis();
        this.A05 = jA04;
        long j2 = this.A03;
        if (jA04 >= j2) {
            super.setStartDelay(0L);
            super.setCurrentPlayTime(jA04 - j2);
            return;
        }
        super.setStartDelay(j2 - jA04);
        if (isPaused()) {
            super.setCurrentPlayTime(0L);
        } else if (this.A01 > 0) {
            C0ID.A00(this);
        }
    }

    @Override // android.animation.ValueAnimator, android.animation.Animator
    public void setStartDelay(long j) {
        super.setStartDelay(j);
        this.A03 = j;
    }

    @Override // android.animation.ValueAnimator, android.animation.Animator
    public void start() {
        super.start();
        this.A06 = AnimationUtils.currentAnimationTimeMillis();
        this.A02 = -1L;
        this.A00 = 0L;
        this.A01 = 0L;
    }
}
