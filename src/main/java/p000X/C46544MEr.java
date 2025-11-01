package p000X;

import com.facebook.cipher.jni.DecryptHybrid;
import java.io.FilterInputStream;
import java.io.IOException;
import java.io.InputStream;

/* renamed from: X.MEr, reason: case insensitive filesystem */
/* loaded from: classes9.dex */
public final class C46544MEr extends FilterInputStream {
    public boolean A00;
    public final DecryptHybrid A01;

    public C46544MEr(DecryptHybrid decryptHybrid, InputStream inputStream) {
        super(new C46540MEm(inputStream));
        this.A01 = decryptHybrid;
    }

    private void A00() throws IOException {
        if (this.A00) {
            return;
        }
        C46540MEm c46540MEm = (C46540MEm) ((FilterInputStream) this).in;
        DecryptHybrid decryptHybrid = this.A01;
        if (c46540MEm.A00 != c46540MEm.A02) {
            throw AnonymousClass001.A0H("Not enough tail data");
        }
        boolean zEnd = decryptHybrid.end(c46540MEm.A03);
        this.A00 = true;
        if (!zEnd) {
            throw new C38O();
        }
    }

    @Override // java.io.FilterInputStream, java.io.InputStream, java.io.Closeable, java.lang.AutoCloseable
    public void close() throws IOException {
        ((FilterInputStream) this).in.close();
        A00();
    }

    @Override // java.io.FilterInputStream, java.io.InputStream
    public int read(byte[] bArr, int i, int i2) throws IOException {
        int i3 = ((FilterInputStream) this).in.read(bArr, i, i2);
        if (i3 < 0) {
            A00();
            return i3;
        }
        this.A01.read(bArr, i, bArr, i, i3);
        return i3;
    }

    @Override // java.io.FilterInputStream, java.io.InputStream
    public int read() {
        throw AnonymousClass001.A0p();
    }
}
