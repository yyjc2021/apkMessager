package p000X;

import android.animation.ValueAnimator;

/* renamed from: X.Ts7, reason: case insensitive filesystem */
/* loaded from: classes11.dex */
public final class C59547Ts7 implements UAz {
    public ValueAnimator A00;
    public TNG A01;
    public float A02;

    @Override // p000X.UAz
    public float B7m() {
        return this.A02;
    }

    @Override // p000X.UAz
    public boolean BZr() {
        return this.A00.isPaused();
    }

    @Override // p000X.UAz
    public boolean BbR() {
        return this.A00.isStarted();
    }

    @Override // p000X.UAz
    public void D3b(float f) {
        this.A02 = f;
    }

    @Override // p000X.UAz
    public void cancel() {
        this.A00.cancel();
    }

    @Override // p000X.UAz
    public boolean isRunning() {
        return this.A00.isRunning();
    }

    @Override // p000X.UAz
    public void pause() {
        this.A00.pause();
    }

    @Override // p000X.UAz
    public void resume() {
        this.A00.resume();
    }

    @Override // p000X.UAz
    public void start() {
        C0ID.A00(this.A00);
    }
}
