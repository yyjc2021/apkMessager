package p000X;

import java.util.List;

/* renamed from: X.5H0, reason: invalid class name */
/* loaded from: classes4.dex */
public final class C5H0 extends AbstractC64712wT {
    public C110695Gz A00;
    public boolean A01;

    public C5H0(C110695Gz c110695Gz, boolean z) {
        this.A00 = c110695Gz;
        this.A01 = z;
    }

    public synchronized C110695Gz A00() {
        return this.A00;
    }

    @Override // p000X.C4FN, p000X.C4LQ
    public boolean BbS() {
        return this.A01;
    }

    @Override // p000X.C4LQ, java.io.Closeable, java.lang.AutoCloseable
    public void close() {
        synchronized (this) {
            C110695Gz c110695Gz = this.A00;
            if (c110695Gz == null) {
                return;
            }
            this.A00 = null;
            synchronized (c110695Gz) {
                C2D2.A04(c110695Gz.A00);
                c110695Gz.A00 = null;
                List list = c110695Gz.A03;
                if (list != null) {
                    C2D2.A05(list);
                }
                c110695Gz.A03 = null;
            }
        }
    }

    @Override // p000X.C4LQ, p000X.C4LF
    public synchronized int getHeight() {
        C110695Gz c110695Gz;
        c110695Gz = this.A00;
        return c110695Gz == null ? 0 : c110695Gz.A04.getHeight();
    }

    @Override // p000X.C4LQ, p000X.C4LF
    public synchronized int getSizeInBytes() {
        C110695Gz c110695Gz;
        c110695Gz = this.A00;
        return c110695Gz == null ? 0 : c110695Gz.A04.getSizeInBytes();
    }

    @Override // p000X.C4LQ, p000X.C4LF
    public synchronized int getWidth() {
        C110695Gz c110695Gz;
        c110695Gz = this.A00;
        return c110695Gz == null ? 0 : c110695Gz.A04.getWidth();
    }

    @Override // p000X.C4LQ
    public synchronized boolean isClosed() {
        return this.A00 == null;
    }
}
