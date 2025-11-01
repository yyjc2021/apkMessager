package p000X;

import dalvik.annotation.optimization.NeverInline;
import java.io.File;
import java.io.IOException;
import java.io.RandomAccessFile;
import java.nio.channels.ClosedChannelException;
import java.nio.channels.FileChannel;
import java.nio.channels.FileLock;
import java.nio.channels.FileLockInterruptionException;
import java.nio.channels.NonWritableChannelException;
import java.nio.channels.OverlappingFileLockException;
import java.util.HashMap;

/* renamed from: X.40X, reason: invalid class name */
/* loaded from: classes3.dex */
public abstract class C40X {
    public final HashMap A00 = new HashMap();

    @NeverInline
    public C40X() {
    }

    public static C40X A00(boolean z) {
        C40X c4ps;
        if (!z) {
            return C40Y.A01();
        }
        synchronized (C4PS.class) {
            c4ps = C4PS.A00;
            if (c4ps == null) {
                c4ps = new C4PS();
                C4PS.A00 = c4ps;
            }
        }
        return c4ps;
    }

    public synchronized C42L A02(Object obj) {
        C42L c42m;
        HashMap map = this.A00;
        c42m = (C42L) map.get(obj);
        if (c42m == null) {
            if (this instanceof C40Y) {
                c42m = new C42M((C40Y) this, obj);
            } else {
                final C4PS c4ps = (C4PS) this;
                final File file = (File) obj;
                try {
                    c42m = new C42L(file) { // from class: X.4ji
                        public FileLock A00;
                        public final FileChannel A01;
                        public final File A02;

                        {
                            super(this.A03, file);
                            if (!file.getParentFile().isDirectory() && !file.getParentFile().mkdirs()) {
                                throw AnonymousClass001.A0H(AnonymousClass001.A0Z(file, "Unable to create parent directories for: ", AnonymousClass001.A0k()));
                            }
                            File fileA01 = AbstractC10760Rg.A01(file.getName(), ".lock", file.getParentFile());
                            this.A02 = fileA01;
                            this.A01 = new RandomAccessFile(fileA01, "rw").getChannel();
                        }

                        @Override // p000X.C42L
                        public String A00() {
                            return "CrossProcessBatchLock";
                        }

                        @Override // p000X.C42L
                        public synchronized void A01() {
                            while (this.A00 == null) {
                                try {
                                    try {
                                        this.A00 = this.A01.lock();
                                    } catch (ClosedChannelException e) {
                                        StringBuilder sbA0k = AnonymousClass001.A0k();
                                        sbA0k.append("File channel is closed prematurely or opened non-writable for: ");
                                        throw C18N.A0r(AnonymousClass001.A0b(super.A02, sbA0k), e);
                                    } catch (FileLockInterruptionException e2) {
                                        C18960nH.A0L("CrossProcessBatchLock", "Interrupted while waiting to lock the file: %s", e2, super.A02);
                                    } catch (IOException | NonWritableChannelException e3) {
                                        throw C18N.A0r("Failed to lock the file due to an IOException!", e3);
                                    }
                                } catch (Throwable th) {
                                    throw th;
                                }
                            }
                        }

                        @Override // p000X.C42L
                        public synchronized void A02() {
                            this.A02.delete();
                        }

                        @Override // p000X.C42L
                        public synchronized void A03() {
                            try {
                                this.A01.close();
                            } catch (IOException e) {
                                C18960nH.A0M("CrossProcessBatchLock", "Failed to close the file channel associated with file: %s", e, super.A02);
                            }
                        }

                        @Override // p000X.C42L
                        public synchronized void A04() {
                            try {
                                FileLock fileLock = this.A00;
                                if (fileLock == null) {
                                    StringBuilder sbA0k = AnonymousClass001.A0k();
                                    sbA0k.append("File lock was never held for: ");
                                    throw AnonymousClass001.A0P(AnonymousClass001.A0b(super.A02, sbA0k));
                                }
                                try {
                                    try {
                                        fileLock.release();
                                        this.A00 = null;
                                    } catch (IOException e) {
                                    }
                                } catch (ClosedChannelException e2) {
                                    StringBuilder sbA0k2 = AnonymousClass001.A0k();
                                    sbA0k2.append("File Channel has been closed prematurely for: ");
                                    throw C18N.A0r(AnonymousClass001.A0b(super.A02, sbA0k2), e2);
                                }
                            } catch (Throwable th) {
                                throw th;
                            }
                        }

                        @Override // p000X.C42L
                        public synchronized boolean A08() {
                            try {
                                if (this.A00 == null) {
                                    try {
                                        this.A00 = this.A01.tryLock();
                                    } catch (ClosedChannelException e) {
                                        StringBuilder sbA0k = AnonymousClass001.A0k();
                                        sbA0k.append("File channel closed prematurely for: ");
                                        throw C18N.A0r(AnonymousClass001.A0b(super.A02, sbA0k), e);
                                    } catch (IOException | OverlappingFileLockException e2) {
                                        C18960nH.A0R("CrossProcessBatchLock", e2, "IOException happens when trying to lock the file.");
                                    }
                                }
                            } finally {
                            }
                            return AnonymousClass001.A1S(this.A00);
                        }

                        @Override // p000X.C42L
                        public synchronized boolean A09() {
                            return !this.A02.exists();
                        }
                    };
                } catch (IOException e) {
                    throw new C98904jj(AnonymousClass001.A0Z(file, "Unexpected error, failed to create file: ", AnonymousClass001.A0k()), e);
                }
            }
            map.put(obj, c42m);
        }
        c42m.A00++;
        return c42m;
    }
}
