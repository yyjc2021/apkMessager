package p000X;

import java.io.IOException;

/* renamed from: X.LAd, reason: case insensitive filesystem */
/* loaded from: classes9.dex */
public abstract class AbstractC44885LAd extends LAB {
    public long A00;

    public void A00() {
    }

    public abstract void A01(IOException iOException);

    @Override // p000X.LAB, java.io.OutputStream, java.io.Closeable, java.lang.AutoCloseable
    public void close() {
        try {
            super.close();
            A00();
        } catch (IOException e) {
            A01(e);
            throw null;
        }
    }

    @Override // p000X.LAB, java.io.OutputStream, java.io.Flushable
    public void flush() {
        try {
            super.flush();
        } catch (IOException e) {
            A01(e);
            throw null;
        }
    }

    @Override // p000X.LAB, java.io.OutputStream
    public void write(byte[] bArr) {
        C24750yX.A0G(bArr, 0);
        try {
            super.write(bArr);
            this.A00 += bArr.length;
        } catch (IOException e) {
            A01(e);
            throw null;
        }
    }

    @Override // p000X.LAB, java.io.OutputStream
    public void write(byte[] bArr, int i, int i2) {
        C24750yX.A0G(bArr, 0);
        try {
            super.write(bArr, i, i2);
            this.A00 += i2;
        } catch (IOException e) {
            A01(e);
            throw null;
        }
    }

    @Override // p000X.LAB, java.io.OutputStream
    public void write(int i) {
        try {
            super.write(i);
            this.A00++;
        } catch (IOException e) {
            A01(e);
            throw null;
        }
    }
}
