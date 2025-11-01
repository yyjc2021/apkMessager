package p000X;

import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import java.lang.reflect.Field;
import java.util.List;
import java.util.concurrent.atomic.AtomicBoolean;

/* renamed from: X.0Np, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes.dex */
public final class C09970Np implements Handler.Callback {
    public static Field A04;
    public Handler.Callback A00;
    public final Handler A01;
    public final String A02;
    public final AtomicBoolean A03 = new AtomicBoolean(false);

    static {
        try {
            Field declaredField = Handler.class.getDeclaredField("mCallback");
            A04 = declaredField;
            declaredField.setAccessible(true);
        } catch (Error | Exception unused) {
        }
    }

    public void A00(Message message) {
        Handler.Callback callback = this.A00;
        if (callback == null || !callback.handleMessage(message)) {
            this.A01.handleMessage(message);
        }
    }

    @Override // android.os.Handler.Callback
    public boolean handleMessage(Message message) {
        List<C0LE> list = AbstractC057302p.A00;
        boolean z = false;
        if (!list.isEmpty()) {
            for (C0LE c0le : list) {
                String str = this.A02;
                if (c0le.CEw(message, this, str) && !z) {
                    c0le.A3d(message, this, str);
                    z = true;
                }
            }
            if (z) {
                return true;
            }
        }
        Handler.Callback callback = this.A00;
        if (callback != null) {
            return callback.handleMessage(message);
        }
        return false;
    }

    public C09970Np(Handler handler, String str) {
        this.A02 = str;
        this.A01 = handler;
        Runnable runnable = new Runnable() { // from class: X.0Nq
            public static final String __redex_internal_original_name = "HandlerInterceptor$InstallCallbackRunnable";

            /*  JADX ERROR: JadxRuntimeException in pass: RegionMakerVisitor
                jadx.core.utils.exceptions.JadxRuntimeException: Can't find top splitter block for handler:B:41:0x005a
                	at jadx.core.utils.BlockUtils.getTopSplitterForHandler(BlockUtils.java:1178)
                	at jadx.core.dex.visitors.regions.maker.ExcHandlersRegionMaker.collectHandlerRegions(ExcHandlersRegionMaker.java:53)
                	at jadx.core.dex.visitors.regions.maker.ExcHandlersRegionMaker.process(ExcHandlersRegionMaker.java:38)
                	at jadx.core.dex.visitors.regions.RegionMakerVisitor.visit(RegionMakerVisitor.java:27)
                */
            @Override // java.lang.Runnable
            public void run() {
                /*
                    r5 = this;
                    r4 = 1
                    java.lang.reflect.Field r3 = p000X.C09970Np.A04     // Catch: java.lang.Throwable -> L34 java.lang.Throwable -> L4c
                    if (r3 != 0) goto L15
                    X.0Np r1 = r5.A00
                    java.util.concurrent.atomic.AtomicBoolean r0 = r1.A03
                    r0.set(r4)
                    monitor-enter(r1)
                    r1.notify()     // Catch: java.lang.Throwable -> L12
                    monitor-exit(r1)     // Catch: java.lang.Throwable -> L12
                    return
                L12:
                    r3 = move-exception
                    monitor-exit(r1)     // Catch: java.lang.Throwable -> L12
                    throw r3
                L15:
                    X.0Np r2 = r5.A00     // Catch: java.lang.Throwable -> L34 java.lang.Throwable -> L34 java.lang.Throwable -> L4c
                    android.os.Handler r1 = r2.A01     // Catch: java.lang.Throwable -> L34 java.lang.Throwable -> L34 java.lang.Throwable -> L4c
                    java.lang.Object r0 = r3.get(r1)     // Catch: java.lang.Throwable -> L34 java.lang.Throwable -> L34 java.lang.Throwable -> L4c
                    if (r0 == 0) goto L23
                    android.os.Handler$Callback r0 = (android.os.Handler.Callback) r0     // Catch: java.lang.Throwable -> L34 java.lang.Throwable -> L34 java.lang.Throwable -> L4c
                    r2.A00 = r0     // Catch: java.lang.Throwable -> L34 java.lang.Throwable -> L34 java.lang.Throwable -> L4c
                L23:
                    r3.set(r1, r2)     // Catch: java.lang.Throwable -> L34 java.lang.Throwable -> L34 java.lang.Throwable -> L4c
                    java.util.concurrent.atomic.AtomicBoolean r0 = r2.A03
                    r0.set(r4)
                    monitor-enter(r2)
                    r2.notify()     // Catch: java.lang.Throwable -> L31
                    monitor-exit(r2)     // Catch: java.lang.Throwable -> L31
                    return
                L31:
                    r3 = move-exception
                    monitor-exit(r2)     // Catch: java.lang.Throwable -> L31
                    throw r3
                L34:
                    r2 = move-exception
                    java.lang.String r1 = "HandlerInterceptor"
                    java.lang.String r0 = "Install Handler Callback failed"
                    p000X.C18960nH.A0H(r1, r0, r2)     // Catch: java.lang.Throwable -> L4c
                    X.0Np r1 = r5.A00
                    java.util.concurrent.atomic.AtomicBoolean r0 = r1.A03
                    r0.set(r4)
                    monitor-enter(r1)
                    r1.notify()     // Catch: java.lang.Throwable -> L49
                    monitor-exit(r1)     // Catch: java.lang.Throwable -> L49
                    return
                L49:
                    r3 = move-exception
                    monitor-exit(r1)     // Catch: java.lang.Throwable -> L49
                    throw r3
                L4c:
                    r3 = move-exception
                    X.0Np r1 = r5.A00
                    java.util.concurrent.atomic.AtomicBoolean r0 = r1.A03
                    r0.set(r4)
                    monitor-enter(r1)
                    r1.notify()     // Catch: java.lang.Throwable -> L5a
                L58:
                    monitor-exit(r1)     // Catch: java.lang.Throwable -> L5a
                    goto L5c
                L5a:
                    r3 = move-exception
                    goto L58
                L5c:
                    throw r3
                */
                throw new UnsupportedOperationException("Method not decompiled: p000X.RunnableC09980Nq.run():void");
            }
        };
        if (handler.getLooper() == Looper.myLooper()) {
            runnable.run();
        } else {
            new Handler(handler.getLooper()).post(runnable);
        }
    }
}
