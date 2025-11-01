package p000X;

import java.io.FilterOutputStream;
import java.io.IOException;

/* loaded from: classes9.dex */
public final class MEt extends FilterOutputStream {
    public long A00;
    public long A01;

    @Override // java.io.FilterOutputStream, java.io.OutputStream
    public void write(int i) throws IOException {
        long j = this.A01;
        long j2 = this.A00;
        if (j >= j2) {
            throw new MF1(j2, 1);
        }
        ((FilterOutputStream) this).out.write(i);
    }

    @Override // java.io.FilterOutputStream, java.io.OutputStream
    public void write(byte[] bArr, int i, int i2) throws IOException {
        long j = this.A00;
        int iMin = (int) Math.min(i2, j - this.A01);
        if (iMin > 0) {
            ((FilterOutputStream) this).out.write(bArr, i, iMin);
            this.A01 += iMin;
        }
        if (iMin >= i2) {
        } else {
            throw new MF1(j, i2 - iMin);
        }
    }
}
