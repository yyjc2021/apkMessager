package p000X;

import android.view.Choreographer;

/* renamed from: X.Jyr */
/* loaded from: classes8.dex */
public final class ChoreographerFrameCallbackC42172Jyr implements Choreographer.FrameCallback {
    public AbstractC37238Hl8 A00;

    @Override // android.view.Choreographer.FrameCallback
    public void doFrame(long j) {
        AbstractC37238Hl8 abstractC37238Hl8 = this.A00;
        AbstractC37238Hl8.A01(abstractC37238Hl8, j);
        abstractC37238Hl8.invalidate();
        Choreographer.getInstance().postFrameCallback(this);
    }
}
