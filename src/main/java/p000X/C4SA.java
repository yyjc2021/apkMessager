package p000X;

import dalvik.annotation.optimization.NeverInline;
import java.io.OutputStream;

/* renamed from: X.4SA, reason: invalid class name */
/* loaded from: classes3.dex */
public final class C4SA extends OutputStream {
    public int A00 = 0;

    @NeverInline
    public C4SA() {
    }

    @Override // java.io.OutputStream
    public void write(int i) {
        this.A00++;
    }

    @Override // java.io.OutputStream
    public void write(byte[] bArr, int i, int i2) {
        this.A00 += i2;
    }

    @Override // java.io.OutputStream
    public void write(byte[] bArr) {
        this.A00 += bArr.length;
    }
}
