package p000X;

import android.os.Handler;
import android.os.SystemClock;
import com.facebook.fury.context.ReqContextTypeResolver;
import dalvik.annotation.optimization.NeverInline;

/* renamed from: X.24Q */
/* loaded from: classes2.dex */
public final class C24Q implements C4C8 {
    public final C0M4 A00;

    @NeverInline
    public C24Q(Handler handler) {
        this.A00 = new C62772sl(handler, 0);
    }

    @Override // p000X.C4C8
    public void Chn(Runnable runnable) {
        ((Handler) this.A00.get()).postAtTime(C0w1.A01(runnable, "HandlerBackgroundHandler", ReqContextTypeResolver.resolveName("handler_background_handler")), runnable, SystemClock.uptimeMillis());
    }

    @Override // p000X.C4C8
    public void Chs(Runnable runnable, long j) {
        ((Handler) this.A00.get()).postAtTime(C0w1.A01(runnable, "HandlerBackgroundHandler", ReqContextTypeResolver.resolveName("handler_background_handler")), runnable, j);
    }

    @Override // p000X.C4C8
    public void Cht(Runnable runnable, long j) {
        ((Handler) this.A00.get()).postAtTime(C0w1.A01(runnable, "HandlerBackgroundHandler", ReqContextTypeResolver.resolveName("handler_background_handler")), runnable, SystemClock.uptimeMillis() + j);
    }

    @Override // p000X.C4C8
    public void CoO(Runnable runnable) {
        ((Handler) this.A00.get()).removeCallbacksAndMessages(runnable);
    }

    @Override // p000X.C4C8
    public void CoP() {
        ((Handler) this.A00.get()).removeCallbacksAndMessages(null);
    }

    public C24Q() {
        this.A00 = new C271918d(16418);
    }
}
