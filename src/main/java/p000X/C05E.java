package p000X;

import android.os.Environment;
import android.os.StatFs;
import android.os.SystemClock;
import dalvik.annotation.optimization.NeverInline;
import java.io.File;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.locks.Lock;
import java.util.concurrent.locks.ReentrantLock;

/* renamed from: X.05E */
/* loaded from: classes.dex */
public final class C05E {
    public static C05E A07;
    public static final long A08 = TimeUnit.MINUTES.toMillis(2);
    public long A00;
    public volatile File A04;
    public volatile File A05;
    public volatile StatFs A03 = null;
    public volatile StatFs A02 = null;
    public volatile boolean A06 = false;
    public final Lock A01 = new ReentrantLock();

    public static StatFs A00(StatFs statFs, File file) {
        if (file != null && file.exists()) {
            try {
                if (statFs == null) {
                    return new StatFs(file.getAbsolutePath());
                }
                statFs.restat(file.getAbsolutePath());
                return statFs;
            } catch (IllegalArgumentException unused) {
            } catch (Throwable th) {
                AbstractC17230jx.A00(th);
                throw C0RU.createAndThrow();
            }
        }
        return null;
    }

    public static synchronized C05E A01() {
        C05E c05e;
        c05e = A07;
        if (c05e == null) {
            c05e = new C05E();
            A07 = c05e;
        }
        return c05e;
    }

    private void A02() {
        if (this.A06) {
            return;
        }
        Lock lock = this.A01;
        lock.lock();
        try {
            if (!this.A06) {
                this.A05 = Environment.getDataDirectory();
                this.A04 = Environment.getExternalStorageDirectory();
                A04();
                this.A06 = true;
            }
        } finally {
            lock.unlock();
        }
    }

    private void A03() {
        Lock lock = this.A01;
        if (lock.tryLock()) {
            try {
                if (SystemClock.uptimeMillis() - this.A00 > A08) {
                    A04();
                }
            } finally {
                lock.unlock();
            }
        }
    }

    private void A04() {
        this.A03 = A00(this.A03, this.A05);
        this.A02 = A00(this.A02, this.A04);
        this.A00 = SystemClock.uptimeMillis();
    }

    public void A08() {
        Lock lock = this.A01;
        if (lock.tryLock()) {
            try {
                A02();
                A04();
            } finally {
                lock.unlock();
            }
        }
    }

    public long A05() {
        A02();
        A03();
        StatFs statFs = this.A03;
        if (statFs != null) {
            return statFs.getBlockSizeLong() * statFs.getFreeBlocksLong();
        }
        return -1L;
    }

    @NeverInline
    public long A06() {
        A02();
        A03();
        StatFs statFs = this.A03;
        if (statFs != null) {
            return statFs.getBlockSizeLong() * statFs.getBlockCountLong();
        }
        return -1L;
    }

    public long A07(Integer num) {
        A02();
        A03();
        StatFs statFs = num == C0RG.A00 ? this.A03 : this.A02;
        if (statFs != null) {
            return statFs.getBlockSizeLong() * statFs.getAvailableBlocksLong();
        }
        return 0L;
    }

    public boolean A09(Integer num, long j) {
        A02();
        long jA07 = A07(num);
        return jA07 <= 0 || jA07 < j;
    }
}
