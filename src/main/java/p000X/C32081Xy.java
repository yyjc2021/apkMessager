package p000X;

import android.os.Handler;
import android.os.HandlerThread;
import dalvik.annotation.optimization.NeverInline;
import java.util.concurrent.atomic.AtomicLong;

/* renamed from: X.1Xy */
/* loaded from: classes2.dex */
public final class C32081Xy {
    public long A00;
    public HandlerThread A01;
    public Handler A02;
    public final AtomicLong A03 = new AtomicLong(0);
    public final String A04;

    public C32081Xy(String str) {
        this.A04 = str;
    }

    public static final Handler A00(C32081Xy c32081Xy) {
        Handler handler;
        synchronized (c32081Xy) {
            if (c32081Xy.A01 == null) {
                HandlerThread handlerThread = new HandlerThread(c32081Xy.A04);
                AbstractC11190Tg.A00(handlerThread);
                c32081Xy.A01 = handlerThread;
                handlerThread.start();
                c32081Xy.A02 = new Handler(handlerThread.getLooper());
            }
            handler = c32081Xy.A02;
        }
        return handler;
    }

    @NeverInline
    public final void A01(Runnable runnable, long j) {
        this.A03.incrementAndGet();
        final HTR htr = new HTR(25, runnable, this);
        Handler handlerA00 = A00(this);
        if (handlerA00 != null) {
            handlerA00.postDelayed(new Runnable() { // from class: X.3WH
                public static final String __redex_internal_original_name = "GatewayClientHandler$sam$java_lang_Runnable$0";

                @Override // java.lang.Runnable
                public final /* synthetic */ void run() {
                    htr.invoke();
                }
            }, j);
        }
    }

    public final boolean A02(Runnable runnable) {
        this.A03.incrementAndGet();
        Handler handlerA00 = A00(this);
        if (handlerA00 != null) {
            return handlerA00.post(new Runnable() { // from class: X.2Nb
                public static final String __redex_internal_original_name = "GatewayClientHandler$post$1";
                public final /* synthetic */ Runnable A01;

                public C2Nb(Runnable runnable2) {
                    runnable = runnable2;
                }

                @Override // java.lang.Runnable
                public final void run() {
                    this.A00.A00++;
                    runnable.run();
                }
            });
        }
        return false;
    }
}
