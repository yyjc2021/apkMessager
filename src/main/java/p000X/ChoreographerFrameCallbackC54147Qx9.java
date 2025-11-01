package p000X;

import android.view.Choreographer;

/* renamed from: X.Qx9 */
/* loaded from: classes10.dex */
public final class ChoreographerFrameCallbackC54147Qx9 implements Choreographer.FrameCallback {
    public final /* synthetic */ C54457R6q A00;

    public ChoreographerFrameCallbackC54147Qx9(C54457R6q c54457R6q) {
        this.A00 = c54457R6q;
    }

    @Override // android.view.Choreographer.FrameCallback
    public void doFrame(long j) {
        C54457R6q c54457R6q = this.A00;
        if (c54457R6q.A07) {
            Choreographer choreographer = c54457R6q.A04;
            if (choreographer != null) {
                choreographer.removeFrameCallback(c54457R6q.A01);
            }
            c54457R6q.A05 = null;
            c54457R6q.A07 = false;
            return;
        }
        InterfaceC55686Rmn interfaceC55686Rmn = c54457R6q.A05;
        Long l = c54457R6q.A06;
        if (l == null || interfaceC55686Rmn == null) {
            Choreographer choreographer2 = c54457R6q.A04;
            if (choreographer2 != null) {
                choreographer2.removeFrameCallback(c54457R6q.A01);
                return;
            }
            return;
        }
        if (c54457R6q.A00 > j) {
            C54457R6q.A00(c54457R6q);
            return;
        }
        long jLongValue = l.longValue();
        c54457R6q.A00 = jLongValue * ((j / jLongValue) + 1);
        interfaceC55686Rmn.Cpw();
    }
}
