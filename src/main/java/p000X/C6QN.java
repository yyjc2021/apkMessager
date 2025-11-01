package p000X;

import java.nio.ByteBuffer;

/* renamed from: X.6QN, reason: invalid class name */
/* loaded from: classes4.dex */
public final class C6QN extends C4FN {
    public boolean A00;
    public final C55P A01;
    public final ByteBuffer A02;
    public final Sf3 A03;

    public C6QN(C55P c55p, ByteBuffer byteBuffer) {
        this.A02 = byteBuffer;
        this.A01 = c55p;
        this.A03 = c55p.A05[c55p.A00].A03;
    }

    @Override // p000X.C4FN, p000X.C4LQ
    public boolean BbS() {
        return true;
    }

    @Override // p000X.C4LQ, java.io.Closeable, java.lang.AutoCloseable
    public void close() {
        this.A00 = true;
    }

    @Override // p000X.C4LQ, p000X.C4LF
    public int getHeight() {
        return (int) this.A03.A00;
    }

    @Override // p000X.C4LQ, p000X.C4LF
    public int getSizeInBytes() {
        return 0;
    }

    @Override // p000X.C4LQ, p000X.C4LF
    public int getWidth() {
        return (int) this.A03.A01;
    }

    @Override // p000X.C4LQ
    public boolean isClosed() {
        return this.A00;
    }
}
