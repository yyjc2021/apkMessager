package p000X;

/* renamed from: X.NeP */
/* loaded from: classes9.dex */
public final class C48978NeP implements InterfaceC161947hw {
    public final C273418w A00 = C273518x.A00(49511);

    @Override // p000X.InterfaceC161947hw
    public C2R7 AVk(String str, long j) {
        boolean zA1T;
        long j2;
        long j3;
        long j4;
        long j5;
        Object objA0D = C273418w.A0D(this.A00);
        C111265Jo c111265Jo = (C111265Jo) objA0D;
        synchronized (objA0D) {
            zA1T = AnonymousClass001.A1T(c111265Jo.A08);
        }
        if (!zA1T || str == null) {
            return null;
        }
        C2R7 c2r7A0H = ECF.A0H(C18M.A00(2225));
        c2r7A0H.A01 = j;
        synchronized (objA0D) {
            try {
                if (c111265Jo.A08 == null) {
                    c2r7A0H.A0D(C18M.A00(73), c111265Jo.A00);
                    c2r7A0H.A0D("bytes_downloaded_cell", c111265Jo.A02);
                    c2r7A0H.A0D("bytes_downloaded_metered", c111265Jo.A01);
                    c2r7A0H.A0D("bytes_prefetched", c111265Jo.A03);
                    c2r7A0H.A0D("bytes_prefetched_wifi", c111265Jo.A05);
                    c2r7A0H.A0D("bytes_prefetched_cell", c111265Jo.A04);
                    C111265Jo.A01(c111265Jo);
                    C111265Jo.A00(c111265Jo);
                    C111275Jp c111275Jp = c111265Jo.A0H;
                    Object obj = c111275Jp.A05;
                    synchronized (obj) {
                        try {
                            long j6 = c111275Jp.A02;
                            j2 = j6 - c111275Jp.A03;
                            c111275Jp.A03 = j6;
                        } catch (Throwable th) {
                            throw th;
                        }
                    }
                    c2r7A0H.A0B("time_spent", j2 / 1000.0d);
                    C111275Jp c111275Jp2 = c111265Jo.A0I;
                    Object obj2 = c111275Jp2.A05;
                    synchronized (obj2) {
                        try {
                            long j7 = c111275Jp2.A02;
                            j3 = j7 - c111275Jp2.A03;
                            c111275Jp2.A03 = j7;
                        } catch (Throwable th2) {
                            throw th2;
                        }
                    }
                    c2r7A0H.A0B("time_spent_in_cell", j3 / 1000.0d);
                    synchronized (obj) {
                        long j8 = c111275Jp.A00;
                        j4 = j8 - c111275Jp.A01;
                        c111275Jp.A01 = j8;
                    }
                    c2r7A0H.A0D("bytes_watched", j4);
                    synchronized (obj2) {
                        long j9 = c111275Jp2.A00;
                        j5 = j9 - c111275Jp2.A01;
                        c111275Jp2.A01 = j9;
                    }
                    c2r7A0H.A0D("bytes_watched_in_cell", j5);
                }
            } catch (Throwable th3) {
                throw th3;
            }
        }
        return c2r7A0H;
    }
}
