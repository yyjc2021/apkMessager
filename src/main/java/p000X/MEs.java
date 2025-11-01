package p000X;

import java.io.FilterOutputStream;
import java.io.IOException;

/* loaded from: classes9.dex */
public final class MEs extends FilterOutputStream {
    public long A00;
    public C69663Gv A01;

    @Override // java.io.FilterOutputStream, java.io.OutputStream
    public void write(int i) throws IOException {
        ((FilterOutputStream) this).out.write(i);
        this.A00++;
    }

    @Override // java.io.FilterOutputStream, java.io.OutputStream
    public void write(byte[] bArr, int i, int i2) throws IOException {
        ((FilterOutputStream) this).out.write(bArr, i, i2);
        this.A00 += i2;
    }
}
