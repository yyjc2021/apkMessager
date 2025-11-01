package p000X;

import java.io.File;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;

/* renamed from: X.1kz, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes2.dex */
public class C38161kz extends File implements C4CW {
    public void A00(byte[] bArr) {
        C24750yX.A0G(bArr, 0);
        OutputStream outputStreamBP7 = BP7();
        try {
            outputStreamBP7.write(bArr);
            outputStreamBP7.close();
        } finally {
        }
    }

    @Override // p000X.C4CW
    public void AH3() {
    }

    @Override // p000X.C4CW
    public OutputStream BP7() {
        return AbstractC38251l8.A00() ? new FileOutputStream(this) { // from class: X.38I
            public long A00;
            public final C48324MzJ A01;

            {
                super(this, false);
                this.A01 = new C48324MzJ(this, 1);
            }

            @Override // java.io.FileOutputStream, java.io.OutputStream, java.io.Closeable, java.lang.AutoCloseable
            public void close() throws IOException {
                try {
                    super.close();
                    this.A01.A00(this.A00, true);
                } catch (IOException e) {
                    this.A01.A00(this.A00, false);
                    throw e;
                }
            }

            @Override // java.io.OutputStream, java.io.Flushable
            public void flush() {
            }

            @Override // java.io.FileOutputStream, java.io.OutputStream
            public void write(byte[] bArr) throws IOException {
                C24750yX.A0G(bArr, 0);
                try {
                    super.write(bArr);
                    this.A00 += bArr.length;
                } catch (IOException e) {
                    this.A01.A00(this.A00, false);
                    throw e;
                }
            }

            @Override // java.io.FileOutputStream, java.io.OutputStream
            public void write(int i) throws IOException {
                try {
                    super.write(i);
                    this.A00++;
                } catch (IOException e) {
                    this.A01.A00(this.A00, false);
                    throw e;
                }
            }

            @Override // java.io.FileOutputStream, java.io.OutputStream
            public void write(byte[] bArr, int i, int i2) throws IOException {
                C24750yX.A0G(bArr, 0);
                try {
                    super.write(bArr, i, i2);
                    this.A00 += i2;
                } catch (IOException e) {
                    this.A01.A00(this.A00, false);
                    throw e;
                }
            }
        } : new FileOutputStream((File) this, false);
    }

    @Override // p000X.C4CW
    public void DMJ(InputStream inputStream) throws IOException {
        OutputStream outputStreamBP7 = BP7();
        try {
            AbstractC38271lA.A00(inputStream, outputStreamBP7);
            outputStreamBP7.close();
        } finally {
        }
    }
}
