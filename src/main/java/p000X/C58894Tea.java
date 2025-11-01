package p000X;

import android.view.Choreographer;

/* renamed from: X.Tea */
/* loaded from: classes11.dex */
public final class C58894Tea implements U9P {
    public long A00;
    public long A01;
    public Choreographer.FrameCallback A02;
    public Choreographer A03;
    public C58443TFz A04;
    public boolean A05;

    @Override // p000X.U9P
    public void AOL() {
        this.A05 = false;
        Choreographer choreographer = this.A03;
        Choreographer.FrameCallback frameCallback = this.A02;
        if (frameCallback == null) {
            C24750yX.A0O("frameCallback");
            throw C0RU.createAndThrow();
        }
        choreographer.removeFrameCallback(frameCallback);
    }

    @Override // p000X.U9P
    public void AQN() {
        if (!this.A05) {
            this.A00 = -1L;
        }
        this.A05 = true;
        Choreographer choreographer = this.A03;
        Choreographer.FrameCallback frameCallback = this.A02;
        if (frameCallback == null) {
            C24750yX.A0O("frameCallback");
            throw C0RU.createAndThrow();
        }
        choreographer.postFrameCallback(frameCallback);
    }
}
