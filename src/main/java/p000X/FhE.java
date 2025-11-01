package p000X;

import com.facebook.auth.usersession.FbUserSession;
import com.facebook.presence.api.model.Note;
import com.facebook.presence.api.model.NoteWithUserInfo;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.concurrent.locks.ReentrantReadWriteLock;
import redex.C$StoreFenceHelper;

/* loaded from: classes7.dex */
public final class FhE {
    public long A00;
    public FbUserSession A01;
    public C273418w A02;
    public Map A03;
    public ReentrantReadWriteLock A04;

    public final Note A00(long j) {
        ReentrantReadWriteLock.ReadLock lock = this.A04.readLock();
        lock.lock();
        try {
            NoteWithUserInfo noteWithUserInfo = (NoteWithUserInfo) this.A03.get(new GDG(j));
            return noteWithUserInfo != null ? noteWithUserInfo.A00 : null;
        } finally {
            lock.unlock();
        }
    }

    public final NoteWithUserInfo A01(long j) {
        int readHoldCount;
        ReentrantReadWriteLock reentrantReadWriteLock = this.A04;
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
            return (NoteWithUserInfo) this.A03.remove(new GDG(j));
        } finally {
            while (i < readHoldCount) {
                lock.lock();
                i++;
            }
            writeLock.unlock();
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final HMB A02(long j) {
        C35697Gyv c35697Gyv;
        ReentrantReadWriteLock.ReadLock lock = this.A04.readLock();
        lock.lock();
        try {
            if (C065606s.A03(C065606s.A05(AbstractC065506r.A03(C06q.A05, C273418w.A01(this.A02)), this.A00), j) <= 0) {
                List listA17 = ECG.A17(this.A03);
                C31779EtF c31779EtF = new C31779EtF();
                c31779EtF.A00 = listA17;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                c35697Gyv = c31779EtF;
            } else {
                c35697Gyv = C35697Gyv.A00;
            }
            return c35697Gyv;
        } finally {
            lock.unlock();
        }
    }

    public final void A03(NoteWithUserInfo noteWithUserInfo) {
        int readHoldCount;
        C24750yX.A0G(noteWithUserInfo, 0);
        ReentrantReadWriteLock reentrantReadWriteLock = this.A04;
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
            this.A03.put(new GDG(noteWithUserInfo.A00.A06), noteWithUserInfo);
        } finally {
            while (i < readHoldCount) {
                lock.lock();
                i++;
            }
            writeLock.unlock();
        }
    }

    public final boolean A04(List list) {
        boolean z;
        int readHoldCount;
        C24750yX.A0G(list, 0);
        ReentrantReadWriteLock reentrantReadWriteLock = this.A04;
        ReentrantReadWriteLock.ReadLock lock = reentrantReadWriteLock.readLock();
        lock.lock();
        try {
            int size = list.size();
            Map map = this.A03;
            int i = 0;
            if (size != map.size()) {
                z = true;
                break;
            }
            if (!(list instanceof Collection) || !list.isEmpty()) {
                Iterator it = list.iterator();
                while (it.hasNext()) {
                    NoteWithUserInfo noteWithUserInfo = (NoteWithUserInfo) it.next();
                    if (!C24750yX.areEqual(map.get(new GDG(noteWithUserInfo.A00.A06)), noteWithUserInfo)) {
                        z = true;
                        break;
                    }
                }
            }
            z = false;
            lock.unlock();
            ReentrantReadWriteLock.ReadLock lock2 = reentrantReadWriteLock.readLock();
            if (reentrantReadWriteLock.getWriteHoldCount() == 0) {
                readHoldCount = reentrantReadWriteLock.getReadHoldCount();
                for (int i2 = 0; i2 < readHoldCount; i2++) {
                    lock2.unlock();
                }
            } else {
                readHoldCount = 0;
            }
            ReentrantReadWriteLock.WriteLock writeLock = reentrantReadWriteLock.writeLock();
            writeLock.lock();
            try {
                this.A00 = AbstractC065506r.A03(C06q.A05, C273418w.A01(this.A02));
                if (z) {
                    map.clear();
                    Iterator it2 = list.iterator();
                    while (it2.hasNext()) {
                        NoteWithUserInfo noteWithUserInfo2 = (NoteWithUserInfo) it2.next();
                        map.put(new GDG(noteWithUserInfo2.A00.A06), noteWithUserInfo2);
                    }
                }
                return z;
            } finally {
                while (i < readHoldCount) {
                    lock2.lock();
                    i++;
                }
                writeLock.unlock();
            }
        } catch (Throwable th) {
            lock.unlock();
            throw th;
        }
    }
}
