package p000X;

import android.animation.Animator;
import android.animation.TimeInterpolator;

/* renamed from: X.Hgv, reason: case insensitive filesystem */
/* loaded from: classes8.dex */
public final class C37006Hgv extends Animator {
    public C40339JAi A00;
    public C118825ig A01;
    public boolean A02;

    @Override // android.animation.Animator
    public long getDuration() {
        return 0L;
    }

    @Override // android.animation.Animator
    public long getStartDelay() {
        return 0L;
    }

    @Override // android.animation.Animator
    public boolean isRunning() {
        return false;
    }

    @Override // android.animation.Animator
    public Animator setDuration(long j) {
        return this;
    }

    @Override // android.animation.Animator
    public void setInterpolator(TimeInterpolator timeInterpolator) {
    }

    @Override // android.animation.Animator
    public void setStartDelay(long j) {
    }

    @Override // android.animation.Animator
    public void start() {
        if (this.A02) {
            C40339JAi c40339JAi = this.A00;
            c40339JAi.A01(this.A01);
            c40339JAi.A00();
        }
    }
}
