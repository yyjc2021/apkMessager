package p000X;

import redex.C$StoreFenceHelper;

/* renamed from: X.QPo, reason: case insensitive filesystem */
/* loaded from: classes10.dex */
public abstract class AbstractC53582QPo {
    public C53498QKh A00;
    public final RIL A01;
    public final InterfaceC55841Rqo A02;
    public final int A03;

    public AbstractC53582QPo(InterfaceC55769Rp4 interfaceC55769Rp4, InterfaceC55841Rqo interfaceC55841Rqo, int i, long j, long j2, long j3, long j4, long j5) {
        this.A02 = interfaceC55841Rqo;
        this.A03 = i;
        RIL ril = new RIL();
        ril.A05 = interfaceC55769Rp4;
        ril.A03 = j;
        ril.A02 = j2;
        ril.A04 = j3;
        ril.A01 = j4;
        ril.A00 = j5;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        this.A01 = ril;
    }

    /* JADX WARN: Code restructure failed: missing block: B:29:0x00ab, code lost:
    
        if (r3 == r17.B6d()) goto L41;
     */
    /* JADX WARN: Code restructure failed: missing block: B:30:0x00ad, code lost:
    
        r18.A00 = r3;
     */
    /* JADX WARN: Code restructure failed: missing block: B:40:?, code lost:
    
        return 1;
     */
    /* JADX WARN: Code restructure failed: missing block: B:41:?, code lost:
    
        return 0;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public int A00(InterfaceC56108Rw8 interfaceC56108Rw8, C53417QGi c53417QGi) {
        long j;
        long jA00;
        while (true) {
            C53498QKh c53498QKh = this.A00;
            AbstractC116205dI.A02(c53498QKh);
            j = c53498QKh.A03;
            long j2 = c53498QKh.A01;
            long j3 = c53498QKh.A05;
            if (j2 - j <= this.A03) {
                break;
            }
            long jB6d = j3 - interfaceC56108Rw8.B6d();
            if (jB6d >= 0 && jB6d <= 262144) {
                interfaceC56108Rw8.DB5((int) jB6d);
                interfaceC56108Rw8.Cs1();
                InterfaceC55841Rqo interfaceC55841Rqo = this.A02;
                C53681QWo c53681QWoCuJ = interfaceC55841Rqo.CuJ(interfaceC56108Rw8, c53498QKh.A07);
                int i = c53681QWoCuJ.A00;
                if (i == -3) {
                    this.A00 = null;
                    interfaceC55841Rqo.CSh();
                    break;
                }
                if (i == -2) {
                    long j4 = c53681QWoCuJ.A02;
                    long j5 = c53681QWoCuJ.A01;
                    c53498QKh.A04 = j4;
                    c53498QKh.A03 = j5;
                    jA00 = C53498QKh.A00(c53498QKh.A07, j4, c53498QKh.A02, j5, c53498QKh.A01, c53498QKh.A00);
                } else if (i != -1) {
                    j = c53681QWoCuJ.A01;
                    long jB6d2 = j - interfaceC56108Rw8.B6d();
                    if (jB6d2 >= 0 && jB6d2 <= 262144) {
                        interfaceC56108Rw8.DB5((int) jB6d2);
                    }
                } else {
                    long j6 = c53681QWoCuJ.A02;
                    long j7 = c53681QWoCuJ.A01;
                    c53498QKh.A02 = j6;
                    c53498QKh.A01 = j7;
                    jA00 = C53498QKh.A00(c53498QKh.A07, c53498QKh.A04, j6, c53498QKh.A03, j7, c53498QKh.A00);
                }
                c53498QKh.A05 = jA00;
            } else {
                break;
            }
        }
        this.A00 = null;
        this.A02.CSh();
        if (j == interfaceC56108Rw8.B6d()) {
            return 0;
        }
        c53417QGi.A00 = j;
        return 1;
    }

    public final void A01(long j) {
        C53498QKh c53498QKh = this.A00;
        if (c53498QKh == null || c53498QKh.A06 != j) {
            RIL ril = this.A01;
            long jDEw = ril.A05.DEw(j);
            long j2 = ril.A02;
            long j3 = ril.A04;
            long j4 = ril.A01;
            long j5 = ril.A00;
            C53498QKh c53498QKh2 = new C53498QKh();
            c53498QKh2.A06 = j;
            c53498QKh2.A07 = jDEw;
            c53498QKh2.A04 = 0L;
            c53498QKh2.A02 = j2;
            c53498QKh2.A03 = j3;
            c53498QKh2.A01 = j4;
            c53498QKh2.A00 = j5;
            c53498QKh2.A05 = C53498QKh.A00(jDEw, 0L, j2, j3, j4, j5);
            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
            this.A00 = c53498QKh2;
        }
    }
}
