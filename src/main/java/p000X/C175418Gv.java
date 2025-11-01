package p000X;

import android.view.Choreographer;

/* renamed from: X.8Gv, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes5.dex */
public final class C175418Gv {
    public long A00;
    public C175428Gw A01;
    public boolean A02;
    public final Choreographer.FrameCallback A03;
    public final Choreographer A04;

    public C175418Gv(Choreographer choreographer) {
        this.A04 = choreographer;
        this.A03 = new ChoreographerFrameCallbackC56260RzC(this, 2);
    }

    public C175418Gv() {
    }
}
