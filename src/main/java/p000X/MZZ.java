package p000X;

import androidx.lifecycle.Observer;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.locks.ReentrantLock;

/* loaded from: classes9.dex */
public final class MZZ {
    public C46927MWq A00;
    public List A01;
    public ScheduledExecutorService A02;
    public ReentrantLock A03;
    public volatile EnumC40006IyV A04;
    public volatile boolean A05;

    public void A00() {
        ReentrantLock reentrantLock = this.A03;
        reentrantLock.lock();
        try {
            if (this.A04 == null && !this.A05) {
                this.A05 = true;
                this.A00.A00(new Ni6(this));
            }
        } finally {
            reentrantLock.unlock();
        }
    }

    public synchronized void A01(EnumC40006IyV enumC40006IyV) {
        if (this.A04 != enumC40006IyV) {
            this.A04 = enumC40006IyV;
            Iterator it = this.A01.iterator();
            while (it.hasNext()) {
                this.A02.execute(new RunnableC50054OAs((Observer) it.next(), enumC40006IyV));
            }
        }
    }

    public void A02(OW6 ow6) {
        C24750yX.A0G(ow6, 0);
        ReentrantLock reentrantLock = this.A03;
        reentrantLock.lock();
        try {
            if (this.A04 == null) {
                this.A00.A00(new Ni7(this, ow6));
            } else {
                EnumC40006IyV enumC40006IyV = this.A04;
                if (enumC40006IyV != null) {
                    ow6.CXf(enumC40006IyV);
                }
            }
        } finally {
            reentrantLock.unlock();
        }
    }
}
