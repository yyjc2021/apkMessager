package p000X;

import java.io.EOFException;
import java.io.InterruptedIOException;

/* loaded from: classes10.dex */
public final class QQ2 {
    public int A00;
    public int A01;
    public int A02;
    public int A03;
    public long A04;
    public final int[] A05 = new int[255];
    public final C6OJ A06 = AbstractC50863Ofy.A0R(255);

    public boolean A00(InterfaceC56107Rw7 interfaceC56107Rw7, long j) throws EOFException, InterruptedIOException {
        C6OG c6og = (C6OG) interfaceC56107Rw7;
        long j2 = c6og.A02;
        AbstractC116205dI.A05(AnonymousClass001.A1O((j2 > (j2 + c6og.A01) ? 1 : (j2 == (j2 + c6og.A01) ? 0 : -1))));
        C6OJ c6oj = this.A06;
        c6oj.A0V(4);
        while (true) {
            if (j != -1 && c6og.A02 + 4 >= j) {
                break;
            }
            try {
                if (!interfaceC56107Rw7.Cgr(c6oj.A02, 0, 4, true)) {
                    break;
                }
                c6oj.A0X(0);
                if (c6oj.A0L() == 1332176723) {
                    c6og.A01 = 0;
                    return true;
                }
                c6og.DB6(1, false);
            } catch (EOFException unused) {
            }
        }
        do {
            if (j != -1 && c6og.A02 >= j) {
                break;
            }
        } while (interfaceC56107Rw7.DB0(1) != -1);
        return false;
    }

    public boolean A01(InterfaceC56107Rw7 interfaceC56107Rw7, boolean z) throws C152217Ae, EOFException {
        this.A03 = 0;
        this.A04 = 0L;
        this.A02 = 0;
        this.A01 = 0;
        this.A00 = 0;
        C6OJ c6oj = this.A06;
        c6oj.A0V(27);
        try {
            if (!interfaceC56107Rw7.Cgr(c6oj.A02, 0, 27, z) || c6oj.A0L() != 1332176723) {
                return false;
            }
            if (c6oj.A0B() != 0) {
                if (z) {
                    return false;
                }
                throw C152217Ae.A01("unsupported bit stream revision");
            }
            this.A03 = c6oj.A0B();
            this.A04 = c6oj.A0I();
            c6oj.A0J();
            c6oj.A0J();
            c6oj.A0J();
            int iA0B = c6oj.A0B();
            this.A02 = iA0B;
            this.A01 = iA0B + 27;
            c6oj.A0V(iA0B);
            if (!interfaceC56107Rw7.Cgr(c6oj.A02, 0, iA0B, z)) {
                return false;
            }
            for (int i = 0; i < this.A02; i++) {
                int[] iArr = this.A05;
                int iA0B2 = c6oj.A0B();
                iArr[i] = iA0B2;
                this.A00 += iA0B2;
            }
            return true;
        } catch (EOFException e) {
            if (z) {
                return false;
            }
            throw e;
        }
    }
}
