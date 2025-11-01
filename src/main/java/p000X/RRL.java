package p000X;

import android.os.Looper;

/* loaded from: classes10.dex */
public final class RRL implements Runnable {
    public static final String __redex_internal_original_name = "HandlerUtils$DefaultIdleUiSurfaceHandler$2";
    public final /* synthetic */ HandlerC120415lx A00;
    public final /* synthetic */ Runnable A01;

    public RRL(HandlerC120415lx handlerC120415lx, Runnable runnable) {
        this.A00 = handlerC120415lx;
        this.A01 = runnable;
    }

    @Override // java.lang.Runnable
    public void run() {
        Looper.myQueue().addIdleHandler(new C54142Qq5(this.A00, this.A01));
    }
}
