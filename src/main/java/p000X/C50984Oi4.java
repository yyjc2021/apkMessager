package p000X;

import android.os.Handler;
import com.facebook.video.heroplayer.setting.HeroPlayerSetting;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.atomic.AtomicReference;
import java.util.concurrent.locks.ReentrantLock;

/* renamed from: X.Oi4, reason: case insensitive filesystem */
/* loaded from: classes10.dex */
public final class C50984Oi4 {
    public C125335vC A00;
    public boolean A01;
    public final C82513sD A02;
    public final C50987Oi7 A03;
    public final InterfaceC55813Rq9 A04;
    public final AtomicInteger A05 = AbstractC50863Ofy.A18(1);
    public final AtomicReference A06;
    public final Handler A07;
    public final HeroPlayerSetting A08;
    public final Runnable A09;
    public final Runnable A0A;
    public final ReentrantLock A0B;
    public volatile int A0C;

    public C50984Oi4(Handler handler, C82513sD c82513sD, C50905Ogl c50905Ogl, InterfaceC55813Rq9 interfaceC55813Rq9, HeroPlayerSetting heroPlayerSetting) {
        this.A07 = handler;
        this.A02 = c82513sD;
        AtomicReference atomicReferenceA19 = AbstractC50863Ofy.A19(EnumC51010OiU.A08);
        this.A06 = atomicReferenceA19;
        this.A03 = new C50987Oi7(c50905Ogl, atomicReferenceA19);
        this.A08 = heroPlayerSetting;
        this.A04 = interfaceC55813Rq9;
        this.A0B = new ReentrantLock();
        this.A0A = new RunnableC50985Oi5(this);
        this.A09 = new RunnableC50986Oi6(this);
    }

    public final void A00() {
        if (this.A01) {
            if (this.A08.offloadGrootAudioFocus) {
                this.A07.post(this.A09);
                return;
            }
            try {
                ReentrantLock reentrantLock = this.A0B;
                boolean zTryLock = reentrantLock.tryLock(1L, TimeUnit.SECONDS);
                try {
                    this.A09.run();
                } finally {
                    if (zTryLock) {
                        reentrantLock.unlock();
                    }
                }
            } catch (InterruptedException unused) {
            }
        }
    }

    public final void A01() {
        if (this.A01) {
            return;
        }
        if (this.A08.offloadGrootAudioFocus) {
            this.A07.post(this.A0A);
            return;
        }
        ReentrantLock reentrantLock = this.A0B;
        reentrantLock.lock();
        try {
            this.A0A.run();
        } finally {
            reentrantLock.unlock();
        }
    }
}
