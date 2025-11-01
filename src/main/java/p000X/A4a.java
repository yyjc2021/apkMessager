package p000X;

import android.os.Handler;
import android.os.HandlerThread;
import android.os.Looper;
import android.util.LruCache;
import java.util.concurrent.CopyOnWriteArrayList;

/* loaded from: classes5.dex */
public final class A4a {
    public static int A0C;
    public static int A0D;
    public static boolean A0E;
    public static boolean A0F;
    public static final C208439vL A0G = new C208439vL();
    public static final A4a A0H = new A4a();
    public int A00;
    public Handler A01;
    public HandlerThread A02;
    public C48385N1x A03;
    public C48185MvW A04;
    public String A05;
    public volatile int A0A;
    public final Object A07 = new Object();
    public volatile long A0B = -1;
    public final Runnable A09 = new RunnableC21548AQy(this);
    public final CopyOnWriteArrayList A08 = new CopyOnWriteArrayList();
    public final LruCache A06 = new LruCache(100);

    public static final void A00(A4a a4a, long j) {
        if (a4a.A01 == null) {
            synchronized (a4a.A07) {
                if (a4a.A01 == null) {
                    if (a4a.A02 == null) {
                        HandlerThread handlerThread = new HandlerThread("PlaybackMLBackgroundController", 10);
                        AbstractC11190Tg.A00(handlerThread);
                        a4a.A02 = handlerThread;
                        handlerThread.start();
                    }
                    HandlerThread handlerThread2 = a4a.A02;
                    C24750yX.A0F(handlerThread2);
                    Looper looper = handlerThread2.getLooper();
                    a4a.A01 = looper != null ? new Handler(looper) : null;
                }
            }
        }
        Handler handler = a4a.A01;
        if (handler != null) {
            Runnable runnable = a4a.A09;
            handler.removeCallbacks(runnable);
            handler.postDelayed(runnable, j);
        }
    }
}
