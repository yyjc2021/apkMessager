package p000X;

import java.nio.CharBuffer;

/* renamed from: X.0Iw, reason: invalid class name */
/* loaded from: classes.dex */
public final class C0Iw extends C0Kd {
    public final ThreadLocal A01 = new ThreadLocal();
    public final ThreadLocal A02 = new ThreadLocal();
    public boolean A00 = false;

    /* JADX WARN: Code restructure failed: missing block: B:16:0x0048, code lost:
    
        r2.flip();
        r5.A05();
        r3 = r5.A03();
        r1 = false;
     */
    /* JADX WARN: Code restructure failed: missing block: B:18:0x0059, code lost:
    
        if (r5.A06() == false) goto L31;
     */
    /* JADX WARN: Code restructure failed: missing block: B:19:0x005b, code lost:
    
        p000X.C10080Oe.A01(r5);
     */
    /* JADX WARN: Code restructure failed: missing block: B:20:0x0060, code lost:
    
        if (r5.A00 != '\n') goto L32;
     */
    /* JADX WARN: Code restructure failed: missing block: B:21:0x0062, code lost:
    
        r1 = true;
     */
    /* JADX WARN: Code restructure failed: missing block: B:22:0x0064, code lost:
    
        if (r1 == false) goto L36;
     */
    /* JADX WARN: Code restructure failed: missing block: B:23:0x0066, code lost:
    
        p000X.C10080Oe.A02(r5);
     */
    /* JADX WARN: Code restructure failed: missing block: B:24:0x0069, code lost:
    
        return r3;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static long A00(C10080Oe c10080Oe) {
        CharBuffer charBufferAllocate = CharBuffer.allocate(32);
        charBufferAllocate.clear();
        boolean z = true;
        while (true) {
            if (c10080Oe.A06()) {
                C10080Oe.A01(c10080Oe);
                if (!Character.isWhitespace(c10080Oe.A00)) {
                    if (!charBufferAllocate.hasRemaining()) {
                        CharBuffer charBufferAllocate2 = CharBuffer.allocate(charBufferAllocate.capacity() * 2);
                        charBufferAllocate.flip();
                        charBufferAllocate2.put(charBufferAllocate);
                        charBufferAllocate = charBufferAllocate2;
                    }
                    charBufferAllocate.put(c10080Oe.A00);
                    z = false;
                } else {
                    if (z) {
                        throw new C14670dz("Couldn't read string!");
                    }
                    C10080Oe.A02(c10080Oe);
                }
            } else if (z) {
                throw new C14670dz("Couldn't read string because file ended!");
            }
        }
    }

    @Override // p000X.C0Kd
    public /* bridge */ /* synthetic */ AbstractC14600ds A03() {
        return new C09100Iv();
    }

    @Override // p000X.C0Kd
    public /* bridge */ /* synthetic */ boolean A04(AbstractC14600ds abstractC14600ds) {
        C09100Iv c09100Iv = (C09100Iv) abstractC14600ds;
        synchronized (this) {
            AbstractC14690e1.A00(c09100Iv);
            if (this.A00) {
                try {
                    ThreadLocal threadLocal = this.A01;
                    C10080Oe c10080Oe = (C10080Oe) threadLocal.get();
                    if (c10080Oe == null) {
                        c10080Oe = new C10080Oe("/proc/self/io");
                        threadLocal.set(c10080Oe);
                    }
                    c10080Oe.A04();
                    if (c10080Oe.A02) {
                        c09100Iv.rcharBytes = A00(c10080Oe);
                        c09100Iv.wcharBytes = A00(c10080Oe);
                        c09100Iv.syscrCount = A00(c10080Oe);
                        c09100Iv.syscwCount = A00(c10080Oe);
                        c09100Iv.readBytes = A00(c10080Oe);
                        c09100Iv.writeBytes = A00(c10080Oe);
                        c09100Iv.cancelledWriteBytes = A00(c10080Oe);
                        ThreadLocal threadLocal2 = this.A02;
                        C10080Oe c10080Oe2 = (C10080Oe) threadLocal2.get();
                        if (c10080Oe2 == null) {
                            c10080Oe2 = new C10080Oe("/proc/self/stat");
                            threadLocal2.set(c10080Oe2);
                        }
                        c10080Oe2.A04();
                        if (c10080Oe2.A02) {
                            int i = 0;
                            do {
                                c10080Oe2.A05();
                                i++;
                            } while (i < 11);
                            c09100Iv.majorFaults = c10080Oe2.A03();
                            while (i < 41) {
                                c10080Oe2.A05();
                                i++;
                            }
                            c09100Iv.blkIoTicks = c10080Oe2.A03();
                            return true;
                        }
                    }
                } catch (C14670dz e) {
                    AbstractC09940Nm.A00("DiskMetricsCollector", "Unable to parse disk field", e);
                }
            }
            return false;
        }
    }
}
