package p000X;

import java.io.IOException;
import java.util.Set;
import java.util.concurrent.atomic.AtomicInteger;

/* loaded from: classes9.dex */
public final class NGX {
    public int A00;
    public int A01;
    public int A02;
    public C3L3 A03;
    public AtomicInteger A04;
    public M21[] A05;
    public Exception A06;
    public boolean A07;

    /* JADX WARN: In static synchronized method top region not synchronized by class const: (r3v0 X.NGX) */
    /* JADX WARN: Removed duplicated region for block: B:12:0x0018 A[Catch: all -> 0x001c, TRY_LEAVE, TryCatch #0 {, blocks: (B:6:0x0006, B:7:0x000e, B:9:0x0012, B:10:0x0014, B:12:0x0018), top: B:18:0x0006 }] */
    /* JADX WARN: Removed duplicated region for block: B:9:0x0012 A[Catch: all -> 0x001c, TryCatch #0 {, blocks: (B:6:0x0006, B:7:0x000e, B:9:0x0012, B:10:0x0014, B:12:0x0018), top: B:18:0x0006 }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final synchronized int A00(NGX ngx, Exception exc, int i) {
        synchronized (ngx) {
            if (i != 1 || exc == null) {
                if (ngx.A02 == 1) {
                    ngx.A02 = i;
                }
                if (ngx.A06 == null) {
                    ngx.A06 = exc;
                }
            } else {
                C18960nH.A0S("DownloadStateHandler", exc, "Result should not be SUCCESS when exception != null");
                i = 2;
                if (ngx.A02 == 1) {
                }
                if (ngx.A06 == null) {
                }
            }
        }
        return i;
    }

    private final synchronized void A01() {
        if (!this.A07) {
            for (M21 m21 : this.A05) {
                m21.A07(this.A03, this.A06, this.A02);
            }
            this.A07 = true;
        }
    }

    public final void A02(AnonymousClass106 anonymousClass106, Exception exc, int i) {
        for (M21 m21 : this.A05) {
            m21.A09(anonymousClass106.A03, i);
        }
        synchronized (this) {
            A00(this, exc, i);
            int iIncrementAndGet = this.A04.incrementAndGet();
            int size = this.A00;
            if (size < 0) {
                size = this.A03.A02.size();
            }
            if (iIncrementAndGet == size) {
                A01();
            }
        }
    }

    public final void A03(IOException iOException, int i, int i2) {
        for (int i3 = 0; i3 < this.A05.length; i3++) {
        }
        synchronized (this) {
            Integer numValueOf = Integer.valueOf(i2);
            Set set = this.A03.A02;
            if (i2 != set.size()) {
                C18960nH.A0O("DownloadStateHandler", "Expected metadata for %d modules, got %d", Integer.valueOf(set.size()), numValueOf);
            }
            this.A00 = i2;
            if (A00(this, iOException, i) != 1) {
                A01();
            }
        }
    }

    public final synchronized void A04(Exception exc, int i) {
        A00(this, exc, i);
        A01();
    }
}
