package p000X;

import com.facebook.auth.usersession.FbUserSession;
import java.util.List;
import java.util.concurrent.locks.ReentrantReadWriteLock;

/* renamed from: X.FfR */
/* loaded from: classes7.dex */
public final class C32935FfR {
    public long A00;
    public FbUserSession A01;
    public C273418w A02;
    public List A03;
    public List A04;
    public ReentrantReadWriteLock A05;

    public final void A00(BTS bts) {
        int readHoldCount;
        ReentrantReadWriteLock reentrantReadWriteLock = this.A05;
        ReentrantReadWriteLock.ReadLock lock = reentrantReadWriteLock.readLock();
        int i = 0;
        if (reentrantReadWriteLock.getWriteHoldCount() == 0) {
            readHoldCount = reentrantReadWriteLock.getReadHoldCount();
            for (int i2 = 0; i2 < readHoldCount; i2++) {
                lock.unlock();
            }
        } else {
            readHoldCount = 0;
        }
        ReentrantReadWriteLock.WriteLock writeLock = reentrantReadWriteLock.writeLock();
        writeLock.lock();
        try {
            this.A03 = (List) bts.A00;
            this.A04 = (List) bts.A01;
            this.A00 = AbstractC065506r.A03(C06q.A05, C273418w.A01(this.A02));
        } finally {
            while (i < readHoldCount) {
                lock.lock();
                i++;
            }
            writeLock.unlock();
        }
    }
}
