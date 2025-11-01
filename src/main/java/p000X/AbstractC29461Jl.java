package p000X;

import android.os.Handler;
import android.os.HandlerThread;
import android.os.Looper;
import com.facebook.fury.context.ReqContextTypeResolver;

/* renamed from: X.1Jl */
/* loaded from: classes2.dex */
public abstract class AbstractC29461Jl {
    public static final Looper A00;
    public static final Looper A01;
    public static final Looper A02;
    public static final Looper A03;
    public static final Looper A04;
    public static volatile C29711Km A05;

    static {
        HandlerThread handlerThread = new HandlerThread("SynchronizedData_ReceiveThread", -4);
        AbstractC11190Tg.A00(handlerThread);
        handlerThread.start();
        A01 = handlerThread.getLooper();
        HandlerThread handlerThread2 = new HandlerThread("Surface_Stories_RenderThread", -4);
        AbstractC11190Tg.A00(handlerThread2);
        handlerThread2.start();
        A02 = handlerThread2.getLooper();
        HandlerThread handlerThread3 = new HandlerThread("Surface_Videos_RenderThread", -4);
        AbstractC11190Tg.A00(handlerThread3);
        handlerThread3.start();
        A03 = handlerThread3.getLooper();
        HandlerThread handlerThread4 = new HandlerThread("DataNavigation_CleanupThread", 10);
        AbstractC11190Tg.A00(handlerThread4);
        handlerThread4.start();
        A00 = handlerThread4.getLooper();
        HandlerThread handlerThread5 = new HandlerThread("DataFetch_LoggingThread", 10);
        AbstractC11190Tg.A00(handlerThread5);
        handlerThread5.start();
        A04 = handlerThread5.getLooper();
    }

    public static ExecutorC29481Jn A00() {
        return new ExecutorC29481Jn(new HandlerC29471Jm(A04));
    }

    public static ExecutorC29481Jn A01() {
        return new ExecutorC29481Jn(A02());
    }

    public static C4CM A02() {
        return A03(new HandlerC29471Jm(A01));
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static C4CM A03(C4CM c4cm) {
        if (A05 == null || (c4cm instanceof C45q)) {
            return c4cm;
        }
        if (c4cm instanceof Handler) {
            return new C44521xV((Handler) c4cm, ReqContextTypeResolver.sProvider == null ? 0 : 2);
        }
        return new C4PZ(c4cm);
    }
}
