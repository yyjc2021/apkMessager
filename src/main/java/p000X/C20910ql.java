package p000X;

import java.io.File;
import java.util.concurrent.locks.Condition;
import java.util.concurrent.locks.Lock;
import java.util.concurrent.locks.ReentrantLock;

/* renamed from: X.0ql, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes.dex */
public final class C20910ql {
    public static final C20900qk A09 = new C20900qk();
    public int A00;
    public long A01;
    public long A02;
    public final long A03;
    public final C20900qk A04;
    public final File A05;
    public final Condition A06;
    public final Lock A07;
    public final boolean A08;

    public C20910ql(File file, long j, long j2, boolean z) {
        C20900qk c20900qk = A09;
        ReentrantLock reentrantLock = new ReentrantLock();
        this.A07 = reentrantLock;
        this.A06 = reentrantLock.newCondition();
        this.A03 = j2;
        this.A01 = j;
        this.A05 = AnonymousClass001.A0F(file, "cache");
        this.A08 = z;
        this.A04 = c20900qk;
    }

    public static String A00(String str) {
        int iIndexOf = str.indexOf(61);
        return (iIndexOf == -1 || iIndexOf == str.length() + (-1)) ? "" : AnonymousClass001.A0W(iIndexOf, str);
    }

    public void A01(int i) {
        Lock lock = this.A07;
        lock.lock();
        try {
            if (this.A02 == 0 || this.A00 == 1) {
                this.A02 = System.currentTimeMillis();
                this.A00 = i;
            }
            this.A06.signalAll();
        } finally {
            lock.unlock();
        }
    }
}
