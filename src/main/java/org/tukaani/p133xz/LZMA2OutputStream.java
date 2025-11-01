package org.tukaani.p133xz;

import java.io.DataOutputStream;
import java.io.IOException;
import org.tukaani.p133xz.lzma.LZMAEncoder;
import org.tukaani.p133xz.p134lz.LZEncoder;
import org.tukaani.p133xz.rangecoder.RangeEncoder;
import p000X.AbstractC11210Tj;
import p000X.AnonymousClass002;
import p000X.C0Th;

/* loaded from: classes.dex */
public final class LZMA2OutputStream extends AbstractC11210Tj {
    public int A00;
    public int A01;
    public DataOutputStream A02;
    public IOException A03;
    public AbstractC11210Tj A04;
    public LZEncoder A05;
    public LZMAEncoder A06;
    public RangeEncoder A07;
    public boolean A08;
    public boolean A09;
    public boolean A0A;
    public boolean A0B;

    static {
        try {
            Class.forName("org.tukaani.xz.LZMA2OutputStream");
        } catch (ClassNotFoundException e) {
            throw AnonymousClass002.A0A(e);
        }
    }

    private void A00() throws IOException {
        int i;
        RangeEncoder rangeEncoder = this.A07;
        int i2 = 0;
        do {
            RangeEncoder.A01(rangeEncoder);
            i2++;
        } while (i2 < 5);
        int i3 = rangeEncoder.A01;
        LZMAEncoder lZMAEncoder = this.A06;
        int i4 = lZMAEncoder.A04;
        if (i3 + 2 < i4) {
            if (this.A0A) {
                i = 192;
                if (this.A08) {
                    i = 224;
                }
            } else {
                i = 128;
                if (this.A0B) {
                    i = 160;
                }
            }
            int i5 = i4 - 1;
            DataOutputStream dataOutputStream = this.A02;
            dataOutputStream.writeByte(i | (i5 >>> 16));
            dataOutputStream.writeShort(i5);
            dataOutputStream.writeShort(i3 - 1);
            if (this.A0A) {
                dataOutputStream.writeByte(this.A01);
            }
            RangeEncoder rangeEncoder2 = this.A07;
            this.A04.write(rangeEncoder2.A05, 0, rangeEncoder2.A01);
            this.A0A = false;
            this.A0B = false;
            this.A08 = false;
        } else {
            lZMAEncoder.A05();
            i4 = lZMAEncoder.A04;
            int i6 = i4;
            while (true) {
                int i7 = 1;
                if (i6 <= 0) {
                    break;
                }
                int iMin = Math.min(i6, 65536);
                DataOutputStream dataOutputStream2 = this.A02;
                if (!this.A08) {
                    i7 = 2;
                }
                dataOutputStream2.writeByte(i7);
                dataOutputStream2.writeShort(iMin - 1);
                LZEncoder lZEncoder = this.A05;
                this.A04.write(lZEncoder.A08, (lZEncoder.A02 + 1) - i6, iMin);
                i6 -= iMin;
                this.A08 = false;
            }
            this.A0B = true;
        }
        this.A00 -= i4;
        lZMAEncoder.A04 = 0;
        rangeEncoder.A04 = 0L;
        rangeEncoder.A03 = -1;
        rangeEncoder.A00 = (byte) 0;
        rangeEncoder.A02 = 1;
        rangeEncoder.A01 = 0;
    }

    private void A01() throws IOException {
        IOException iOException = this.A03;
        if (iOException != null) {
            throw iOException;
        }
        LZEncoder lZEncoder = this.A05;
        lZEncoder.A01 = lZEncoder.A03 - 1;
        lZEncoder.A04 = true;
        LZEncoder.A03(lZEncoder);
        while (this.A00 > 0) {
            try {
                this.A06.A07();
                A00();
            } catch (IOException e) {
                this.A03 = e;
                throw e;
            }
        }
        this.A04.write(0);
        this.A09 = true;
    }

    @Override // p000X.AbstractC11210Tj
    public void A02() throws IOException {
        if (this.A09) {
            return;
        }
        A01();
        try {
            this.A04.A02();
            this.A09 = true;
        } catch (IOException e) {
            this.A03 = e;
            throw e;
        }
    }

    @Override // java.io.OutputStream, java.io.Closeable, java.lang.AutoCloseable
    public void close() throws IOException {
        if (this.A04 != null) {
            if (!this.A09) {
                try {
                    A01();
                } catch (IOException unused) {
                }
            }
            try {
                this.A04.close();
            } catch (IOException e) {
                if (this.A03 == null) {
                    this.A03 = e;
                }
            }
            this.A04 = null;
        }
        IOException iOException = this.A03;
        if (iOException != null) {
            throw iOException;
        }
    }

    @Override // java.io.OutputStream, java.io.Flushable
    public void flush() throws IOException {
        IOException iOException = this.A03;
        if (iOException != null) {
            throw iOException;
        }
        if (this.A09) {
            throw new C0Th("Stream finished or closed");
        }
        try {
            LZEncoder lZEncoder = this.A05;
            lZEncoder.A01 = lZEncoder.A03 - 1;
            LZEncoder.A03(lZEncoder);
            while (this.A00 > 0) {
                this.A06.A07();
                A00();
            }
            this.A04.flush();
        } catch (IOException e) {
            this.A03 = e;
            throw e;
        }
    }

    @Override // java.io.OutputStream
    public void write(byte[] bArr, int i, int i2) throws IOException {
        int i3;
        if (i < 0 || i2 < 0 || (i3 = i + i2) < 0 || i3 > bArr.length) {
            throw new IndexOutOfBoundsException();
        }
        IOException iOException = this.A03;
        if (iOException != null) {
            throw iOException;
        }
        if (this.A09) {
            throw new C0Th("Stream finished or closed");
        }
        while (i2 > 0) {
            try {
                LZEncoder lZEncoder = this.A05;
                int i4 = i2;
                int i5 = lZEncoder.A02;
                byte[] bArr2 = lZEncoder.A08;
                int length = bArr2.length;
                int i6 = lZEncoder.A05;
                if (i5 >= length - i6) {
                    int i7 = ((i5 + 1) - lZEncoder.A06) & (-16);
                    System.arraycopy(bArr2, i7, bArr2, 0, lZEncoder.A03 - i7);
                    lZEncoder.A02 -= i7;
                    lZEncoder.A01 -= i7;
                    lZEncoder.A03 -= i7;
                }
                int i8 = lZEncoder.A03;
                int i9 = length - i8;
                if (i2 > i9) {
                    i4 = i9;
                }
                System.arraycopy(bArr, i, bArr2, i8, i4);
                int i10 = lZEncoder.A03 + i4;
                lZEncoder.A03 = i10;
                if (i10 >= i6) {
                    lZEncoder.A01 = i10 - i6;
                }
                LZEncoder.A03(lZEncoder);
                i += i4;
                i2 -= i4;
                this.A00 += i4;
                if (this.A06.A07()) {
                    A00();
                }
            } catch (IOException e) {
                this.A03 = e;
                throw e;
            }
        }
    }

    @Override // java.io.OutputStream
    public void write(int i) throws IOException {
        AnonymousClass002.A0F(this, i);
    }
}
