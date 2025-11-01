package p000X;

import android.content.Context;
import android.os.Build;
import com.facebook.runtimepermissions.RequestPermissionsConfig;
import java.util.concurrent.locks.ReentrantReadWriteLock;

/* loaded from: classes7.dex */
public final class FhF {
    public Context A00;
    public C273418w A01;
    public InterfaceC165107nL A02;
    public Boolean A03;
    public Boolean A04;
    public ReentrantReadWriteLock A05;

    public final void A00() {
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
            this.A03 = null;
            this.A04 = null;
        } finally {
            while (i < readHoldCount) {
                lock.lock();
                i++;
            }
            writeLock.unlock();
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:46:0x0038 A[DONT_GENERATE, LOOP:1: B:45:0x0036->B:46:0x0038, LOOP_END] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void A01(boolean z, boolean z2) {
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
        Boolean bool = null;
        try {
            if (z) {
                this.A03 = AnonymousClass001.A0K();
                if (z2) {
                }
            } else {
                bool = false;
                this.A03 = bool;
            }
            this.A04 = bool;
        } finally {
            while (i < readHoldCount) {
                lock.lock();
                i++;
            }
            writeLock.unlock();
        }
    }

    public final void A02(boolean z, boolean z2) {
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
            if (z) {
                Boolean boolA0K = AnonymousClass001.A0K();
                this.A03 = boolA0K;
                this.A04 = boolA0K;
            } else {
                this.A04 = false;
                if (z2) {
                    this.A03 = null;
                }
            }
            while (i < readHoldCount) {
                lock.lock();
                i++;
            }
            writeLock.unlock();
        } catch (Throwable th) {
            while (i < readHoldCount) {
                lock.lock();
                i++;
            }
            writeLock.unlock();
            throw th;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:35:0x006a  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final boolean A03() {
        ReentrantReadWriteLock reentrantReadWriteLock = this.A05;
        reentrantReadWriteLock.readLock().lock();
        if (this.A03 == null) {
            AnonymousClass001.A1M(reentrantReadWriteLock);
            reentrantReadWriteLock.writeLock().lock();
            if (this.A03 == null) {
                AbstractC93754aD.A14(this.A00);
                if (!this.A02.BRi(((GE8) C273418w.A0D(this.A01)).A05())) {
                    if (this.A02.BRi(((GE8) C273418w.A0D(this.A01)).A00())) {
                        this.A03 = AnonymousClass001.A0K();
                    } else {
                        Boolean boolA0g = C18N.A0g();
                        this.A03 = boolA0g;
                        this.A04 = boolA0g;
                    }
                }
            }
            reentrantReadWriteLock.readLock().lock();
            reentrantReadWriteLock.writeLock().unlock();
        }
        Boolean bool = this.A03;
        if (bool == null) {
            throw AnonymousClass001.A0O();
        }
        boolean zBooleanValue = bool.booleanValue();
        AnonymousClass001.A1M(reentrantReadWriteLock);
        return zBooleanValue;
    }

    /* JADX WARN: Removed duplicated region for block: B:51:0x008d  */
    /* JADX WARN: Removed duplicated region for block: B:58:0x00af  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final boolean A04() {
        boolean zA0K;
        InterfaceC165107nL interfaceC165107nL;
        String[] strArr;
        RequestPermissionsConfig requestPermissionsConfigA0U;
        FDK fdk;
        ReentrantReadWriteLock reentrantReadWriteLock = this.A05;
        reentrantReadWriteLock.readLock().lock();
        if (this.A04 == null) {
            AnonymousClass001.A1M(reentrantReadWriteLock);
            reentrantReadWriteLock.writeLock().lock();
            if (this.A04 == null) {
                AbstractC93754aD.A14(this.A00);
                if (this.A02.BRi(((GE8) C273418w.A0D(this.A01)).A00())) {
                    zA0K = AnonymousClass001.A0K();
                    this.A03 = zA0K;
                    this.A04 = zA0K;
                } else {
                    if (Build.VERSION.SDK_INT >= 33) {
                        if (!AnonymousClass001.A1O(((GE8) C273418w.A0D(this.A01)).A01().length)) {
                            if (this.A02.BRi(((GE8) C273418w.A0D(this.A01)).A01())) {
                                interfaceC165107nL = this.A02;
                                strArr = new String[]{"android.permission.READ_MEDIA_VIDEO", "android.permission.ACCESS_MEDIA_LOCATION"};
                                requestPermissionsConfigA0U = ECJ.A0U();
                                fdk = new FDK(0);
                            } else {
                                if (((GE8) C273418w.A0D(this.A01)).A02().length != 0) {
                                    if (this.A02.BRi(((GE8) C273418w.A0D(this.A01)).A02())) {
                                        interfaceC165107nL = this.A02;
                                        strArr = new String[]{"android.permission.READ_MEDIA_IMAGES", "android.permission.ACCESS_MEDIA_LOCATION"};
                                        requestPermissionsConfigA0U = ECJ.A0U();
                                        fdk = new FDK(1);
                                    }
                                }
                                if (!this.A02.BRi(((GE8) C273418w.A0D(this.A01)).A00())) {
                                }
                                this.A04 = zA0K;
                            }
                            interfaceC165107nL.AHe(requestPermissionsConfigA0U, fdk, strArr);
                            if (!this.A02.BRi(((GE8) C273418w.A0D(this.A01)).A00())) {
                            }
                            this.A04 = zA0K;
                        }
                    }
                    zA0K = false;
                    this.A04 = zA0K;
                }
            }
            reentrantReadWriteLock.readLock().lock();
            reentrantReadWriteLock.writeLock().unlock();
        }
        Boolean bool = this.A04;
        if (bool == null) {
            throw AnonymousClass001.A0O();
        }
        boolean zBooleanValue = bool.booleanValue();
        AnonymousClass001.A1M(reentrantReadWriteLock);
        return zBooleanValue;
    }
}
