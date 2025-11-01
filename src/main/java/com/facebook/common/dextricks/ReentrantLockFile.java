package com.facebook.common.dextricks;

import java.io.Closeable;
import java.io.File;
import java.io.IOException;
import java.nio.channels.FileChannel;
import java.nio.channels.FileLock;
import p000X.AnonymousClass001;
import p000X.C0RU;

/* loaded from: classes.dex */
public final class ReentrantLockFile implements Closeable {
    public static final int ACQUIRE_SHARED = 1;
    public static final boolean LOCK_DEBUG = false;
    public static final ReentrantLockFile sListHead = new ReentrantLockFile();
    public final File lockFileName;
    public FileChannel mChannel;
    public int mLockFlags;
    public final Lock mLockHandle;
    public boolean mLockInProgress;
    public Thread mLockOwner;
    public int mLockShareCount;
    public ReentrantLockFile mNext;
    public ReentrantLockFile mPrev;
    public int mReferenceCount;
    public FileLock mTheLock;

    public final class Lock implements Closeable {
        public Lock() {
        }

        @Override // java.io.Closeable, java.lang.AutoCloseable
        public void close() {
            ReentrantLockFile.this.release();
        }

        public ReentrantLockFile getReentrantLockFile() {
            return ReentrantLockFile.this;
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:20:0x0029, code lost:
    
        if (r10.mLockOwner == java.lang.Thread.currentThread()) goto L21;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public synchronized Lock tryAcquire(int i) {
        Lock lock;
        FileChannel fileChannel = this.mChannel;
        if (fileChannel == null) {
            throw AnonymousClass001.A0P("cannot acquire closed lock");
        }
        boolean z = (i & 1) != 0;
        if (!this.mLockInProgress) {
            int i2 = this.mLockShareCount;
            if (i2 > 0) {
                boolean z2 = (this.mLockFlags & 1) != 0;
                if (z) {
                    if (!z2) {
                    }
                    this.mLockShareCount = i2 + 1;
                    lock = this.mLockHandle;
                    return lock;
                }
                if (!z2) {
                }
            } else {
                try {
                    FileLock fileLockTryLock = fileChannel.tryLock(0L, Long.MAX_VALUE, z);
                    if (fileLockTryLock != null) {
                        addrefLocked();
                        claimLock(i, fileLockTryLock);
                        lock = this.mLockHandle;
                        return lock;
                    }
                } catch (IOException e) {
                    String message = e.getMessage();
                    if (message == null || (!message.contains(": EAGAIN (") && !message.contains(": errno 11 ("))) {
                        throw AnonymousClass001.A0U(e);
                    }
                }
            }
        }
        return null;
    }

    private void addrefLocked() {
        if (this.mChannel == null) {
            throw AnonymousClass001.A0P("cannot add reference to dead lock");
        }
        this.mReferenceCount++;
    }

    private void claimLock(int i, FileLock fileLock) {
        if ((i & 1) == 0) {
            this.mLockOwner = Thread.currentThread();
        }
        this.mTheLock = fileLock;
        this.mLockFlags = i;
        this.mLockShareCount = 1;
    }

    /* JADX WARN: Code restructure failed: missing block: B:16:0x0020, code lost:
    
        r2 = null;
     */
    /* JADX WARN: Code restructure failed: missing block: B:17:0x0021, code lost:
    
        r1 = new java.io.RandomAccessFile(r4, "rw");
     */
    /* JADX WARN: Code restructure failed: missing block: B:18:0x0028, code lost:
    
        r0 = r1.getChannel();
     */
    /* JADX WARN: Code restructure failed: missing block: B:19:0x002c, code lost:
    
        r1 = new com.facebook.common.dextricks.ReentrantLockFile(r4, r0);
     */
    /* JADX WARN: Code restructure failed: missing block: B:20:0x0031, code lost:
    
        r1.mPrev = r3;
        r1.mNext = r3.mNext;
        r3.mNext = r1;
        r1.mNext.mPrev = r1;
     */
    /* JADX WARN: Code restructure failed: missing block: B:23:0x003f, code lost:
    
        r3 = th;
     */
    /* JADX WARN: Code restructure failed: missing block: B:25:0x0041, code lost:
    
        r3 = th;
     */
    /* JADX WARN: Code restructure failed: missing block: B:26:0x0042, code lost:
    
        r0 = null;
        r2 = r1;
     */
    /* JADX WARN: Code restructure failed: missing block: B:27:0x0045, code lost:
    
        r3 = th;
     */
    /* JADX WARN: Code restructure failed: missing block: B:28:0x0046, code lost:
    
        r0 = null;
     */
    /* JADX WARN: Code restructure failed: missing block: B:29:0x0047, code lost:
    
        com.facebook.common.dextricks.C0096Fs.safeClose(r2);
        com.facebook.common.dextricks.C0096Fs.safeClose(r0);
     */
    /* JADX WARN: Code restructure failed: missing block: B:30:0x004d, code lost:
    
        throw r3;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static synchronized ReentrantLockFile open(File file) {
        ReentrantLockFile reentrantLockFile;
        File absoluteFile = file.getAbsoluteFile();
        reentrantLockFile = sListHead;
        while (true) {
            reentrantLockFile = reentrantLockFile.mNext;
            ReentrantLockFile reentrantLockFile2 = sListHead;
            if (reentrantLockFile == reentrantLockFile2) {
                break;
            }
            if (absoluteFile.equals(reentrantLockFile.lockFileName)) {
                synchronized (reentrantLockFile) {
                    try {
                        reentrantLockFile.addrefLocked();
                    } catch (Throwable th) {
                        throw th;
                    }
                }
                break;
            }
        }
        return reentrantLockFile;
    }

    public Lock acquireInterruptubly(int i) throws Throwable {
        boolean z = false;
        boolean z2 = (i & 1) != 0;
        assertMonitorLockNotHeld();
        try {
            synchronized (this) {
                boolean z3 = false;
                while (tryAcquire(i) == null) {
                    try {
                        if (!this.mLockInProgress && this.mLockShareCount == 0) {
                            if (!z3) {
                                addrefLocked();
                            }
                            this.mLockInProgress = true;
                            try {
                                try {
                                    try {
                                        FileLock fileLockLock = this.mChannel.lock(0L, Long.MAX_VALUE, z2);
                                        if (fileLockLock == null) {
                                            synchronized (this) {
                                                try {
                                                    this.mLockInProgress = false;
                                                    notifyAll();
                                                } finally {
                                                }
                                            }
                                            close();
                                        }
                                        try {
                                            synchronized (this) {
                                                try {
                                                    claimLock(i, fileLockLock);
                                                    this.mLockInProgress = false;
                                                    notifyAll();
                                                    return this.mLockHandle;
                                                } catch (Throwable th) {
                                                    th = th;
                                                    z = true;
                                                }
                                            }
                                        } catch (Throwable th2) {
                                            th = th2;
                                        }
                                        throw th;
                                    } catch (Throwable th3) {
                                        synchronized (this) {
                                            try {
                                                this.mLockInProgress = false;
                                                notifyAll();
                                                close();
                                                throw th3;
                                            } finally {
                                            }
                                        }
                                    }
                                } catch (Throwable th4) {
                                    th = th4;
                                    close();
                                    throw th;
                                }
                            } catch (IOException e) {
                                throw AnonymousClass001.A0U(e);
                            }
                        }
                        if (!z3) {
                            addrefLocked();
                            z3 = true;
                        }
                        wait();
                    } catch (Throwable th5) {
                        th = th5;
                        while (true) {
                        }
                    }
                }
                Lock lock = this.mLockHandle;
                if (z3) {
                    close();
                }
                return lock;
            }
        } catch (Throwable th6) {
            th = th6;
            if (!z) {
                throw th;
            }
        }
    }

    public void donateLock(Thread thread) {
        Mlog.assertThat(this.mLockOwner == Thread.currentThread(), "caller must own lock exclusively", new Object[0]);
        this.mLockOwner = thread;
    }

    public Thread getExclusiveOwner() {
        return this.mLockOwner;
    }

    public void stealLock() {
        Mlog.assertThat(AnonymousClass001.A1S(this.mLockOwner), "cannot steal unowned lock", new Object[0]);
        this.mLockOwner = Thread.currentThread();
    }

    public ReentrantLockFile(File file, FileChannel fileChannel) {
        this.lockFileName = file;
        this.mChannel = fileChannel;
        this.mReferenceCount = 1;
        this.mLockHandle = new Lock();
    }

    private void assertMonitorLockNotHeld() {
        boolean z = !Thread.holdsLock(this);
        Object[] objArr = new Object[0];
        if (z) {
            return;
        }
        Mlog.assertThat(z, "lock order violation", objArr);
        throw C0RU.createAndThrow();
    }

    public Lock acquire(int i) {
        try {
            return acquireInterruptubly(i);
        } catch (InterruptedException unused) {
            AnonymousClass001.A16();
            return null;
        }
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public void close() {
        assertMonitorLockNotHeld();
        synchronized (this) {
            if (this.mChannel != null) {
                int i = this.mReferenceCount;
                if (i <= 1) {
                    synchronized (ReentrantLockFile.class) {
                        synchronized (this) {
                            int i2 = this.mReferenceCount - 1;
                            this.mReferenceCount = i2;
                            if (i2 == 0) {
                                ReentrantLockFile reentrantLockFile = this.mPrev;
                                reentrantLockFile.mNext = this.mNext;
                                this.mNext.mPrev = reentrantLockFile;
                                this.mPrev = null;
                                this.mNext = null;
                                C0096Fs.safeClose(this.mChannel);
                                this.mChannel = null;
                            }
                        }
                    }
                    return;
                }
                this.mReferenceCount = i - 1;
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:16:0x0028 A[Catch: all -> 0x0054, TryCatch #0 {, blocks: (B:4:0x0004, B:7:0x000c, B:9:0x0012, B:11:0x0018, B:14:0x0022, B:16:0x0028, B:18:0x002d, B:20:0x0036, B:21:0x003f, B:28:0x004f, B:29:0x0053, B:25:0x0046), top: B:33:0x0004, inners: #1 }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void release() {
        boolean z;
        assertMonitorLockNotHeld();
        synchronized (this) {
            int i = this.mLockShareCount;
            z = true;
            boolean z2 = i > 0;
            String str = "lock release balance";
            Object[] objArr = new Object[0];
            if (z2) {
                if ((this.mLockFlags & 1) == 0) {
                    z2 = false;
                    if (this.mLockOwner == Thread.currentThread()) {
                    }
                    str = "lock thread affinity";
                    objArr = new Object[0];
                    if (z2) {
                        int i2 = i - 1;
                        this.mLockShareCount = i2;
                        if (i2 == 0) {
                            try {
                                this.mTheLock.release();
                                this.mLockOwner = null;
                                this.mTheLock = null;
                                this.mLockFlags = 0;
                                notifyAll();
                            } catch (IOException e) {
                                throw AnonymousClass001.A0U(e);
                            }
                        } else {
                            z = false;
                        }
                    }
                }
                z2 = true;
                str = "lock thread affinity";
                objArr = new Object[0];
                if (z2) {
                }
            }
            Mlog.assertThat(z2, str, objArr);
            throw C0RU.createAndThrow();
        }
        if (z) {
            close();
        }
    }

    public ReentrantLockFile() {
        this.lockFileName = null;
        this.mLockHandle = null;
        this.mNext = this;
        this.mPrev = this;
    }
}
