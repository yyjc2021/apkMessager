package p000X;

import java.io.IOException;

/* renamed from: X.35c, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes2.dex */
public abstract class AbstractC676735c extends C38T {
    public long A00;

    private void A00() {
        if (this instanceof C676535a) {
            C676535a c676535a = (C676535a) this;
            c676535a.A00.A00(((AbstractC676735c) c676535a).A00, true);
        }
    }

    private void A01(IOException iOException) throws IOException {
        if (this instanceof C676535a) {
            C676535a c676535a = (C676535a) this;
            c676535a.A00.A00(((AbstractC676735c) c676535a).A00, false);
            throw iOException;
        }
        C676635b c676635b = (C676635b) this;
        c676635b.A00 = true;
        c676635b.A02.A01.markerEnd(42991645, c676635b.A01, (short) 3);
        throw iOException;
    }

    @Override // p000X.C38T, java.io.InputStream, java.io.Closeable, java.lang.AutoCloseable
    public void close() {
        try {
            super.close();
            A00();
        } catch (IOException e) {
            A01(e);
            throw C0RU.createAndThrow();
        }
    }

    @Override // java.io.InputStream
    public int read(byte[] bArr) throws IOException {
        C24750yX.A0G(bArr, 0);
        try {
            int i = super.A00.read(bArr);
            if (i != -1) {
                this.A00 += i;
                return i;
            }
            A00();
            return i;
        } catch (IOException e) {
            A01(e);
            throw C0RU.createAndThrow();
        }
    }

    @Override // p000X.C38T, java.io.InputStream
    public int read(byte[] bArr, int i, int i2) throws IOException {
        C24750yX.A0G(bArr, 0);
        try {
            int i3 = super.read(bArr, i, i2);
            if (i3 != -1) {
                this.A00 += i3;
                return i3;
            }
            A00();
            return i3;
        } catch (IOException e) {
            A01(e);
            throw C0RU.createAndThrow();
        }
    }

    @Override // java.io.InputStream
    public int read() throws IOException {
        try {
            int i = super.A00.read();
            if (i != -1) {
                this.A00++;
                return i;
            }
            A00();
            return i;
        } catch (IOException e) {
            A01(e);
            throw C0RU.createAndThrow();
        }
    }
}
