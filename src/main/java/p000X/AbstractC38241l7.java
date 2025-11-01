package p000X;

import java.io.File;
import java.io.FileInputStream;
import java.io.IOException;

/* renamed from: X.1l7, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes2.dex */
public abstract class AbstractC38241l7 {
    public static final FileInputStream A00(final File file) {
        return AbstractC38251l8.A00() ? new FileInputStream(file) { // from class: X.38G
            public long A00;
            public final C48324MzJ A01;

            {
                super(file);
                this.A01 = new C48324MzJ(file, 0);
            }

            @Override // java.io.FileInputStream, java.io.InputStream, java.io.Closeable, java.lang.AutoCloseable
            public void close() throws IOException {
                try {
                    super.close();
                    this.A01.A00(this.A00, true);
                } catch (IOException e) {
                    this.A01.A00(this.A00, false);
                    throw e;
                }
            }

            @Override // java.io.FileInputStream, java.io.InputStream
            public int read(byte[] bArr) throws IOException {
                C24750yX.A0G(bArr, 0);
                try {
                    int i = super.read(bArr);
                    if (i != -1) {
                        this.A00 += i;
                        return i;
                    }
                    this.A01.A00(this.A00, true);
                    return i;
                } catch (IOException e) {
                    this.A01.A00(this.A00, false);
                    throw e;
                }
            }

            @Override // java.io.FileInputStream, java.io.InputStream
            public int read(byte[] bArr, int i, int i2) throws IOException {
                C24750yX.A0G(bArr, 0);
                try {
                    int i3 = super.read(bArr, i, i2);
                    if (i3 != -1) {
                        this.A00 += i3;
                        return i3;
                    }
                    this.A01.A00(this.A00, true);
                    return i3;
                } catch (IOException e) {
                    this.A01.A00(this.A00, false);
                    throw e;
                }
            }

            @Override // java.io.FileInputStream, java.io.InputStream
            public int read() throws IOException {
                try {
                    int i = super.read();
                    if (i != -1) {
                        this.A00++;
                        return i;
                    }
                    this.A01.A00(this.A00, true);
                    return i;
                } catch (IOException e) {
                    this.A01.A00(this.A00, false);
                    throw e;
                }
            }
        } : new FileInputStream(file);
    }
}
