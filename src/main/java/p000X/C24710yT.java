package p000X;

import java.io.File;

/* renamed from: X.0yT, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes.dex */
public final class C24710yT {
    public C01a A00;
    public File A01;
    public String A02;
    public boolean A03;
    public boolean A04;

    public synchronized File A00() {
        return this.A01;
    }

    public synchronized void A01() {
        File file;
        if (!this.A04) {
            C01l c01lA00 = C01l.A00();
            this.A04 = true;
            if (this.A03 && (file = this.A01) != null) {
                c01lA00.A03.A04(file, true);
                c01lA00.A08();
            }
        }
    }

    public synchronized void A02(long j) {
        long jNanoTime = System.nanoTime() + (j * 1000000);
        while (!this.A03) {
            long jNanoTime2 = jNanoTime - System.nanoTime();
            if (jNanoTime2 <= 0) {
                break;
            } else {
                wait(jNanoTime2);
            }
        }
    }
}
