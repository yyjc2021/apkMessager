package p000X;

import java.io.File;
import java.io.IOException;
import java.io.OutputStream;

/* renamed from: X.Qyk, reason: case insensitive filesystem */
/* loaded from: classes10.dex */
public final class C54232Qyk implements InterfaceC55851Rr3 {
    public long A00;
    public long A01;
    public long A02;
    public C6OB A03;
    public PcR A04;
    public File A05;
    public OutputStream A06;
    public final InterfaceC165007nB A07;
    public final boolean A08;
    public final int A09;
    public final long A0A;
    public final long A0B;
    public final C116825eJ A0C;

    /* JADX WARN: Removed duplicated region for block: B:6:0x0010  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public C54232Qyk(InterfaceC165007nB interfaceC165007nB, C116825eJ c116825eJ, int i, long j, long j2, boolean z) {
        boolean z2;
        if (j <= 0) {
            z2 = j == -1;
        }
        AbstractC116205dI.A08(z2, "fragmentSize must be positive or C.LENGTH_UNSET.");
        if (j != -1 && j < 2097152) {
            AbstractC116545dq.A04("CacheDataSinkV2", "fragmentSize is below the minimum recommended value of 2097152. This may cause poor cache performance.");
        }
        this.A07 = interfaceC165007nB;
        this.A0A = j == -1 ? Long.MAX_VALUE : j;
        this.A09 = i;
        this.A0C = c116825eJ;
        this.A08 = z;
        this.A0B = j2;
    }

    private void A00() throws IOException {
        if (this.A06 == null) {
            return;
        }
        try {
            AbstractC115865ce.A01("cacheDataSinkSync");
            this.A06.flush();
            AbstractC115865ce.A00();
            OutputStream outputStream = this.A06;
            if (outputStream != null) {
                try {
                    outputStream.close();
                } catch (IOException unused) {
                }
            }
            this.A06 = null;
            File file = this.A05;
            this.A05 = null;
            this.A07.AH0(file, this.A02);
        } catch (Throwable th) {
            AbstractC115865ce.A00();
            OutputStream outputStream2 = this.A06;
            if (outputStream2 != null) {
                try {
                    outputStream2.close();
                } catch (IOException unused2) {
                }
            }
            this.A06 = null;
            File file2 = this.A05;
            this.A05 = null;
            file2.delete();
            throw th;
        }
    }

    private void A01(C6OB c6ob) {
        PcR pcR;
        long j = c6ob.A03;
        File fileDC8 = this.A07.DC8(c6ob.A08, c6ob.A04 + this.A00, j != -1 ? Math.min(j - this.A00, this.A01) : -1L);
        this.A05 = fileDC8;
        OutputStream outputStreamA0b = AbstractC44810L6p.A0b(fileDC8);
        int i = this.A09;
        if (i > 0) {
            PcR pcR2 = this.A04;
            if (pcR2 == null) {
                PcR pcR3 = new PcR(outputStreamA0b, i);
                this.A04 = pcR3;
                pcR = pcR3;
            } else {
                pcR2.A00(outputStreamA0b);
                pcR = pcR2;
            }
            outputStreamA0b = pcR;
        }
        this.A06 = outputStreamA0b;
        this.A02 = 0L;
    }

    @Override // p000X.InterfaceC55851Rr3
    public void CfE(C6OB c6ob) {
        AbstractC116205dI.A01(c6ob.A08);
        if (c6ob.A03 == -1 && (c6ob.A00 & 2) == 2) {
            this.A03 = null;
            return;
        }
        this.A03 = c6ob;
        this.A01 = ((c6ob.A00 & 4) == 4 || this.A08) ? this.A0A : Long.MAX_VALUE;
        this.A00 = 0L;
        try {
            try {
                AbstractC115865ce.A01("exo-opencachedatasink");
                A01(c6ob);
            } catch (IOException e) {
                throw new PMF(e);
            }
        } finally {
            AbstractC115865ce.A00();
        }
    }

    @Override // p000X.InterfaceC55851Rr3
    public void close() throws PMF {
        if (this.A03 != null) {
            try {
                A00();
            } catch (IOException e) {
                throw new PMF(e);
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:19:0x0039  */
    @Override // p000X.InterfaceC55851Rr3
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void write(byte[] bArr, int i, int i2) throws IOException {
        boolean z;
        boolean z2;
        C6OB c6ob = this.A03;
        if (c6ob != null) {
            try {
                long j = this.A01;
                C116825eJ c116825eJ = this.A0C;
                boolean z3 = this.A08;
                if (z3) {
                    this.A07.AdC(c116825eJ.A06);
                    z = true;
                } else {
                    z = false;
                }
                int i3 = 0;
                if (z) {
                    j = this.A07.BYs(c116825eJ.A06) ? this.A0B : this.A01;
                }
                while (i3 < i2) {
                    if (z3) {
                        this.A07.AdC(c116825eJ.A06);
                        z2 = c116825eJ.A00 > 0;
                    }
                    if (this.A02 >= j) {
                        if (z2) {
                        }
                        A00();
                        A01(c6ob);
                        int iA09 = AbstractC50863Ofy.A09(i2 - i3, j - this.A02);
                        this.A06.write(bArr, i + i3, iA09);
                        i3 += iA09;
                        long j2 = iA09;
                        this.A02 += j2;
                        this.A00 += j2;
                    } else if (!z2) {
                        int iA092 = AbstractC50863Ofy.A09(i2 - i3, j - this.A02);
                        this.A06.write(bArr, i + i3, iA092);
                        i3 += iA092;
                        long j22 = iA092;
                        this.A02 += j22;
                        this.A00 += j22;
                    }
                    this.A07.A6V(c116825eJ.A06);
                    A00();
                    A01(c6ob);
                    int iA0922 = AbstractC50863Ofy.A09(i2 - i3, j - this.A02);
                    this.A06.write(bArr, i + i3, iA0922);
                    i3 += iA0922;
                    long j222 = iA0922;
                    this.A02 += j222;
                    this.A00 += j222;
                }
            } catch (IOException e) {
                throw new PMF(e);
            }
        }
    }
}
