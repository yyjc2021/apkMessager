package p000X;

import android.os.Handler;
import android.os.HandlerThread;
import android.os.Looper;
import android.os.SystemClock;
import java.util.UUID;
import java.util.concurrent.Callable;
import java.util.concurrent.FutureTask;

/* renamed from: X.QbC, reason: case insensitive filesystem */
/* loaded from: classes10.dex */
public final class C53786QbC {
    public static final UUID A06 = UUID.randomUUID();
    public Handler A00;
    public UUID A01;
    public final Handler A02;
    public final Handler A03;
    public final HandlerThread A04;
    public final HandlerThread A05;

    public C53786QbC() {
        HandlerThread handlerThreadA0V = AbstractC50864Ofz.A0V("Optic-Task-Handler-Thread");
        this.A05 = handlerThreadA0V;
        Looper looperA0L = AbstractC50863Ofy.A0L(handlerThreadA0V);
        C06D.A02(looperA0L);
        this.A03 = new Handler(looperA0L);
        HandlerThread handlerThreadA0V2 = AbstractC50864Ofz.A0V("Optic-Camera-Handler-Thread");
        this.A04 = handlerThreadA0V2;
        Looper looperA0L2 = AbstractC50863Ofy.A0L(handlerThreadA0V2);
        C06D.A02(looperA0L2);
        this.A02 = new Handler(looperA0L2);
    }

    public synchronized C55241RdD A00(QQJ qqj, String str, Callable callable) {
        C55241RdD c55241RdD;
        UUID uuid = this.A01;
        C06D.A02(uuid);
        c55241RdD = new C55241RdD(this, str, uuid, callable);
        if (qqj != null) {
            c55241RdD.A01(qqj);
        }
        this.A03.postAtTime(c55241RdD, this.A01, SystemClock.uptimeMillis());
        return c55241RdD;
    }

    public synchronized C55241RdD A01(QQJ qqj, Callable callable) {
        C55241RdD c55241RdD;
        UUID uuid = A06;
        c55241RdD = new C55241RdD(this, "load_camera_infos", uuid, callable);
        c55241RdD.A01(qqj);
        this.A03.postAtTime(c55241RdD, uuid, SystemClock.uptimeMillis());
        return c55241RdD;
    }

    public synchronized C55241RdD A02(String str, Callable callable, long j) {
        C55241RdD c55241RdD;
        UUID uuid = this.A01;
        C06D.A02(uuid);
        c55241RdD = new C55241RdD(this, str, uuid, callable);
        this.A03.postAtTime(c55241RdD, this.A01, SystemClock.uptimeMillis() + j);
        return c55241RdD;
    }

    public Object A03(String str, Callable callable) {
        C55241RdD c55241RdD;
        synchronized (this) {
            UUID uuid = this.A01;
            C06D.A02(uuid);
            c55241RdD = new C55241RdD(this, str, uuid, callable);
            this.A02.post(c55241RdD);
        }
        return c55241RdD.get();
    }

    public Object A04(String str, Callable callable) {
        C55241RdD c55241RdD;
        synchronized (this) {
            UUID uuid = this.A01;
            C06D.A02(uuid);
            c55241RdD = new C55241RdD(this, str, uuid, callable);
            this.A02.post(c55241RdD);
        }
        InterfaceC55808Rq2 interfaceC55808Rq2 = (InterfaceC55808Rq2) c55241RdD.get();
        interfaceC55808Rq2.AC6();
        return interfaceC55808Rq2.BAr();
    }

    public synchronized void A05(Runnable runnable, UUID uuid) {
        UUID uuid2 = this.A01;
        if ((uuid2 != null && uuid2.equals(uuid)) || A06.equals(uuid)) {
            Handler handler = this.A00;
            if (handler != null) {
                handler.postAtTime(runnable, uuid, SystemClock.uptimeMillis());
            } else {
                long jUptimeMillis = SystemClock.uptimeMillis();
                synchronized (C53958Qju.class) {
                    C53958Qju.A00.postAtTime(runnable, uuid, jUptimeMillis);
                }
            }
        }
    }

    public void A06(String str) {
        if (!A09()) {
            throw AbstractC50864Ofz.A12(str, " Current thread: ", Thread.currentThread().getName());
        }
    }

    public synchronized void A07(String str, Callable callable) {
        A00(null, str, callable);
    }

    public synchronized void A08(FutureTask futureTask) {
        this.A03.removeCallbacks(futureTask);
    }

    public boolean A09() {
        return AbstractC50863Ofy.A0x(this.A03) == Thread.currentThread();
    }

    public void finalize() throws InterruptedException {
        int iA03 = C0DX.A03(1157831874);
        HandlerThread handlerThread = this.A04;
        handlerThread.quitSafely();
        try {
            handlerThread.join();
        } catch (InterruptedException unused) {
            AnonymousClass001.A16();
        }
        HandlerThread handlerThread2 = this.A05;
        handlerThread2.quitSafely();
        try {
            handlerThread2.join();
        } catch (InterruptedException unused2) {
            AnonymousClass001.A16();
        }
        C0DX.A09(767378324, iA03);
    }
}
