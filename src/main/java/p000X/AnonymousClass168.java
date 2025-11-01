package p000X;

import android.util.Pair;
import java.util.concurrent.CountDownLatch;
import java.util.concurrent.locks.ReentrantLock;

/* renamed from: X.168, reason: invalid class name */
/* loaded from: classes.dex */
public final class AnonymousClass168 implements C0K1 {
    public C11T A00;
    public C0DL A01;
    public ReentrantLock A02;
    public boolean A03;

    @Override // p000X.C0K1
    public synchronized C0DL Av8() {
        C0DL c0dl;
        try {
            ReentrantLock reentrantLock = this.A02;
            reentrantLock.lock();
            c0dl = this.A01;
            reentrantLock.unlock();
        } catch (Throwable th) {
            this.A02.unlock();
            throw th;
        }
        return c0dl;
    }

    @Override // p000X.C0K1
    public synchronized boolean DHQ(C0DL c0dl) {
        ReentrantLock reentrantLock = this.A02;
        reentrantLock.lock();
        if (this.A01.equals(c0dl)) {
            return false;
        }
        CountDownLatch countDownLatch = new CountDownLatch(1);
        AnonymousClass167 anonymousClass167 = new AnonymousClass167(c0dl, this, countDownLatch);
        C11S c11sAQE = this.A00.AQE();
        c11sAQE.CkG("/settings/mqtt/id/connection_key", (String) ((Pair) c0dl).first);
        c11sAQE.CkG("/settings/mqtt/id/connection_secret", (String) ((Pair) c0dl).second);
        c11sAQE.AGy(anonymousClass167);
        try {
            AnonymousClass002.A0I(countDownLatch);
        } catch (InterruptedException e) {
            C18960nH.A0H("MqttDeviceAuthCredentials", "Interrupted while waiting for latch", e);
        }
        try {
            return this.A03;
        } finally {
            reentrantLock.unlock();
        }
    }

    @Override // p000X.C0K1
    public synchronized void clear() {
        DHQ(C0DL.A00);
    }

    @Override // p000X.C0K1
    public void AFR() {
    }

    @Override // p000X.C0K1
    public String Aev() {
        return "device_auth";
    }

    @Override // p000X.C0K1
    public String Afu() {
        return "";
    }

    @Override // p000X.C0K1
    public void Cxc(String str) {
    }
}
