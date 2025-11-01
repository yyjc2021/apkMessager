package p000X;

import java.io.OutputStream;

/* loaded from: classes9.dex */
public final class MF3 extends OutputStream {
    public L78 A00;

    public String toString() {
        StringBuilder sbA0k = AnonymousClass001.A0k();
        sbA0k.append("Funnels.asOutputStream(");
        sbA0k.append(this.A00);
        return AnonymousClass001.A0e(")", sbA0k);
    }

    @Override // java.io.OutputStream
    public void write(int b) {
        this.A00.A04((byte) b);
    }

    @Override // java.io.OutputStream
    public void write(byte[] bytes, int off, int len) {
        this.A00.A06(bytes, off, len);
    }

    @Override // java.io.OutputStream
    public void write(byte[] bytes) {
        this.A00.A02(bytes);
    }
}
