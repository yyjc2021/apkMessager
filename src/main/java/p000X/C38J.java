package p000X;

import com.facebook.cipher.jni.EncryptHybrid;
import java.io.FilterOutputStream;
import java.io.IOException;

/* renamed from: X.38J, reason: invalid class name */
/* loaded from: classes2.dex */
public final class C38J extends FilterOutputStream {
    public EncryptHybrid A00;
    public byte[] A01;

    @Override // java.io.FilterOutputStream, java.io.OutputStream, java.io.Closeable, java.lang.AutoCloseable
    public void close() throws IOException {
        ((FilterOutputStream) this).out.write(this.A00.end());
        ((FilterOutputStream) this).out.close();
    }

    @Override // java.io.FilterOutputStream, java.io.OutputStream
    public void write(byte[] bArr, int i, int i2) throws IOException {
        int i3 = i;
        while (i2 > 0) {
            byte[] bArr2 = this.A01;
            int iMin = Math.min(i2, bArr2.length);
            this.A00.write(bArr, i3, bArr2, 0, iMin);
            ((FilterOutputStream) this).out.write(bArr2, 0, iMin);
            i3 += iMin;
            i2 -= iMin;
        }
    }
}
