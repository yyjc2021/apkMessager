package p000X;

import android.view.MotionEvent;

/* loaded from: classes5.dex */
public final class ABN implements InterfaceC21945Ad4 {
    public final /* synthetic */ A2I A00;

    public ABN(A2I a2i) {
        this.A00 = a2i;
    }

    @Override // p000X.InterfaceC21945Ad4
    public final boolean C9m(MotionEvent motionEvent) {
        C8tL c8tL;
        return motionEvent.getAction() == 2 && (c8tL = this.A00.A05) != null && c8tL.A01(motionEvent);
    }
}
