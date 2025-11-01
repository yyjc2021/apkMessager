package p000X;

import android.view.Choreographer;
import kotlin.jvm.functions.Function1;

/* renamed from: X.Jys, reason: case insensitive filesystem */
/* loaded from: classes8.dex */
public final class ChoreographerFrameCallbackC42173Jys implements Choreographer.FrameCallback {
    public final /* synthetic */ K2I A00;
    public final /* synthetic */ Function1 A01;
    public final /* synthetic */ InterfaceC89104Dm A02;

    public ChoreographerFrameCallbackC42173Jys(K2I k2i, Function1 function1, InterfaceC89104Dm interfaceC89104Dm) {
        this.A02 = interfaceC89104Dm;
        this.A00 = k2i;
        this.A01 = function1;
    }

    @Override // android.view.Choreographer.FrameCallback
    public final void doFrame(long j) {
        Object c0ak;
        InterfaceC89104Dm interfaceC89104Dm = this.A02;
        try {
            c0ak = this.A01.invoke(Long.valueOf(j));
        } catch (Throwable th) {
            c0ak = new C0AK(th);
        }
        interfaceC89104Dm.resumeWith(c0ak);
    }
}
