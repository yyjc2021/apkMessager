package p000X;

import java.io.DataOutputStream;
import java.io.IOException;

/* renamed from: X.0TC, reason: invalid class name */
/* loaded from: classes.dex */
public final class C0TC extends AbstractC11210Tj {
    public int A00;
    public DataOutputStream A01;
    public IOException A02;
    public AbstractC11210Tj A03;
    public boolean A04;
    public boolean A05;
    public byte[] A06;

    private void A00() throws IOException {
        DataOutputStream dataOutputStream = this.A01;
        dataOutputStream.writeByte(this.A04 ? 1 : 2);
        dataOutputStream.writeShort(this.A00 - 1);
        dataOutputStream.write(this.A06, 0, this.A00);
        this.A00 = 0;
        this.A04 = false;
    }

    private void A01() throws IOException {
        IOException iOException = this.A02;
        if (iOException != null) {
            throw iOException;
        }
        if (this.A05) {
            throw new C0Th("Stream finished or closed");
        }
        try {
            if (this.A00 > 0) {
                A00();
            }
            this.A03.write(0);
        } catch (IOException e) {
            this.A02 = e;
            throw e;
        }
    }

    @Override // p000X.AbstractC11210Tj
    public void A02() throws IOException {
        if (this.A05) {
            return;
        }
        A01();
        try {
            this.A03.A02();
            this.A05 = true;
        } catch (IOException e) {
            this.A02 = e;
            throw e;
        }
    }

    @Override // java.io.OutputStream, java.io.Closeable, java.lang.AutoCloseable
    public void close() throws IOException {
        if (this.A03 != null) {
            if (!this.A05) {
                try {
                    A01();
                } catch (IOException unused) {
                }
            }
            try {
                this.A03.close();
            } catch (IOException e) {
                if (this.A02 == null) {
                    this.A02 = e;
                }
            }
            this.A03 = null;
        }
        IOException iOException = this.A02;
        if (iOException != null) {
            throw iOException;
        }
    }

    @Override // java.io.OutputStream, java.io.Flushable
    public void flush() throws IOException {
        IOException iOException = this.A02;
        if (iOException != null) {
            throw iOException;
        }
        if (this.A05) {
            throw new C0Th("Stream finished or closed");
        }
        try {
            if (this.A00 > 0) {
                A00();
            }
            this.A03.flush();
        } catch (IOException e) {
            this.A02 = e;
            throw e;
        }
    }

    @Override // java.io.OutputStream
    public void write(byte[] bArr, int i, int i2) throws IOException {
        int i3;
        if (i < 0 || i2 < 0 || (i3 = i + i2) < 0 || i3 > bArr.length) {
            throw new IndexOutOfBoundsException();
        }
        IOException iOException = this.A02;
        if (iOException != null) {
            throw iOException;
        }
        if (this.A05) {
            throw new C0Th("Stream finished or closed");
        }
        while (i2 > 0) {
            try {
                byte[] bArr2 = this.A06;
                int length = bArr2.length;
                int i4 = this.A00;
                int iMin = Math.min(length - i4, i2);
                System.arraycopy(bArr, i, bArr2, i4, iMin);
                i2 -= iMin;
                int i5 = this.A00 + iMin;
                this.A00 = i5;
                if (i5 == length) {
                    A00();
                }
            } catch (IOException e) {
                this.A02 = e;
                throw e;
            }
        }
    }

    @Override // java.io.OutputStream
    public void write(int i) throws IOException {
        AnonymousClass002.A0F(this, i);
    }
}
