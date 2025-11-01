package p000X;

import android.os.Handler;
import android.os.HandlerThread;

/* renamed from: X.1KR */
/* loaded from: classes2.dex */
public final class C1KR {
    public Handler A00;
    public HandlerThread A01;
    public final C0M4 A02;

    public C1KR(int i) {
    }

    public final Handler A00() {
        Handler handler = this.A00;
        if (handler != null) {
            return handler;
        }
        HandlerThread handlerThread = new HandlerThread("BaseDependencyManager", 10);
        AbstractC11190Tg.A00(handlerThread);
        this.A01 = handlerThread;
        handlerThread.start();
        Handler handler2 = new Handler(this.A01.getLooper());
        this.A00 = handler2;
        return handler2;
    }

    public C1KU A01() {
        C0NH c0nh = (C0NH) C272118f.A01(65727);
        C1KU c1ku = C1KU.A04;
        if (c1ku == null) {
            c1ku = new C1KU(c0nh);
            C1KU.A04 = c1ku;
        }
        if (!c1ku.A03) {
            c1ku.A00 = c0nh;
            c1ku.A03 = true;
        }
        return c1ku;
    }

    public C1KR() {
        this.A02 = new C271918d(16568);
    }
}
