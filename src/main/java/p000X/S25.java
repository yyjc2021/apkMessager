package p000X;

import android.view.Choreographer;

/* loaded from: classes11.dex */
public final class S25 implements InterfaceC19040nP {
    public boolean A02;
    public final Choreographer A03;
    public final InterfaceC09610Ls A04;
    public long A00 = -1;
    public long A01 = -1;
    public final Choreographer.FrameCallback A05 = new ChoreographerFrameCallbackC56304Rzw(this, 3);

    public S25(Choreographer choreographer, InterfaceC09610Ls interfaceC09610Ls) {
        this.A03 = choreographer;
        this.A04 = interfaceC09610Ls;
    }

    @Override // p000X.InterfaceC19040nP
    public void disable() {
        this.A02 = false;
        this.A03.removeFrameCallback(this.A05);
    }

    @Override // p000X.InterfaceC19040nP
    public void enable() {
        if (!this.A02) {
            this.A00 = -1L;
        }
        this.A02 = true;
        this.A03.postFrameCallback(this.A05);
    }
}
