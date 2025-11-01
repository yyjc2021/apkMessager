package p000X;

import java.io.IOException;
import java.io.OutputStream;

/* renamed from: X.0Ti, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes.dex */
public final class C11200Ti extends AbstractC11210Tj {
    public int A00;
    public long A01;
    public long A02;
    public OutputStream A03;
    public C11180Tf A04;
    public AbstractC11210Tj A05;
    public AbstractC11120Sy A06;

    private void A00() throws C0Th {
        long j = this.A04.A00;
        if (j < 0 || j > this.A01 || this.A02 < 0) {
            throw new C0Th("XZ Stream has grown too big");
        }
    }

    @Override // p000X.AbstractC11210Tj
    public void A02() throws IOException {
        this.A05.A02();
        A00();
        for (long j = this.A04.A00; (3 & j) != 0; j++) {
            this.A03.write(0);
        }
        OutputStream outputStream = this.A03;
        C0Sr c0Sr = (C0Sr) this.A06;
        long j2 = c0Sr.A00 ^ (-1);
        c0Sr.A00 = -1L;
        byte[] bArr = new byte[8];
        int i = 0;
        do {
            bArr[i] = (byte) (j2 >> (i * 8));
            i++;
        } while (i < 8);
        outputStream.write(bArr);
    }

    @Override // java.io.OutputStream, java.io.Flushable
    public void flush() throws IOException {
        this.A05.flush();
        A00();
    }

    @Override // java.io.OutputStream
    public void write(byte[] bArr, int i, int i2) throws IOException {
        this.A05.write(bArr, i, i2);
        C0Sr c0Sr = (C0Sr) this.A06;
        int i3 = i2 + i;
        while (i < i3) {
            long[] jArr = C0Sr.A01;
            byte b = bArr[i];
            long j = c0Sr.A00;
            c0Sr.A00 = (j >>> 8) ^ jArr[(b ^ ((int) j)) & 255];
            i++;
        }
        this.A02 += i2;
        A00();
    }

    @Override // java.io.OutputStream
    public void write(int i) throws IOException {
        AnonymousClass002.A0F(this, i);
    }
}
