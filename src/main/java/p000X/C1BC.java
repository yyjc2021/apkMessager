package p000X;

import android.os.Handler;
import android.os.HandlerThread;
import android.os.Looper;
import java.lang.ref.WeakReference;
import java.util.concurrent.ConcurrentLinkedQueue;

/* renamed from: X.1BC */
/* loaded from: classes2.dex */
public final class C1BC {
    public static final ConcurrentLinkedQueue A03 = new ConcurrentLinkedQueue();
    public final C4ER A01 = new C4ER() { // from class: X.1BD
        public /* synthetic */ C1BD() {
        }

        @Override // p000X.C4ER
        public final HandlerThread AIn(String str, int i, boolean z) {
            return new HandlerThread(str, i, z) { // from class: X.1BJ
                public static final String __redex_internal_original_name = "FbHandlerThreadFactory$FbHandlerThread";
                public C80303o5 A00;
                public boolean A01;
                public final boolean A02;

                public C1BJ(String str2, int i2, boolean z2) {
                    super(str2, i2);
                    this.A02 = z2;
                    C1BC.A03.add(new WeakReference(this));
                }

                @Override // android.os.HandlerThread
                public void onLooperPrepared() {
                    C80313o6 c80313o6A00;
                    AbstractC24410xi.A00();
                    Looper looper = getLooper();
                    if (looper != null) {
                        C0M4 c0m4 = this.A03.A00;
                        if (c0m4.get() != null) {
                            this.A00 = new C80303o5((C77933ji) c0m4.get());
                            synchronized (C80313o6.class) {
                                c80313o6A00 = C80313o6.A04.A00(looper);
                            }
                            c80313o6A00.A00(this.A00);
                        }
                    }
                }

                @Override // android.os.HandlerThread, java.lang.Thread, java.lang.Runnable
                public void run() {
                    try {
                        super.run();
                        if (this.A02) {
                            C117015ee.A00("Combined handler exited", AbstractC10760Rg.A0Z("Handler: ", getName()), null);
                        }
                    } finally {
                        C80303o5 c80303o5 = this.A00;
                        if (c80303o5 != null) {
                            long j = 0;
                            C80303o5.A00(c80303o5, "exitLooper", j, j);
                        }
                    }
                }

                @Override // java.lang.Thread
                public synchronized void start() {
                    if (!this.A02 || !this.A01) {
                        super.start();
                        this.A01 = true;
                    }
                }
            };
        }
    };
    public final C0M4 A02 = new C271818c(16459);
    public final C0M4 A00 = new C271818c(16387);

    public Handler A00(EnumC275419y enumC275419y, String str) {
        HandlerThread handlerThreadA02 = A02(str, enumC275419y.androidThreadPriority);
        handlerThreadA02.start();
        return new Handler(handlerThreadA02.getLooper());
    }

    public HandlerThread A01(String str) {
        return A02(str, EnumC275419y.A06.androidThreadPriority);
    }

    public HandlerThread A02(String str, int i) {
        return ((C1BI) this.A02.get()).A00(this.A01, str, i);
    }
}
