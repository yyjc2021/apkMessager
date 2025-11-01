package p000X;

import java.nio.ByteBuffer;

/* renamed from: X.3PX, reason: invalid class name */
/* loaded from: classes2.dex */
public final class C3PX implements InterfaceC76753fy {
    public int A00;
    public C0NH A01;
    public C2D2 A02;

    /* JADX WARN: In static synchronized method top region not synchronized by class const: (r1v0 X.3PX) */
    public static final synchronized C54292bT A00(C3PX c3px) {
        C54292bT c54292bT;
        synchronized (c3px) {
            if (c3px.A02 == null || (!C2D2.A06(r0))) {
                throw new C74473bD();
            }
            C2D2 c2d2 = c3px.A02;
            C24750yX.A0F(c2d2);
            c54292bT = (C54292bT) c2d2.A09();
        }
        return c54292bT;
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public void close() {
        C2D2.A04(this.A02);
        this.A02 = null;
    }

    @Override // p000X.InterfaceC76753fy
    public ByteBuffer getByteBuffer() {
        C54292bT c54292bT;
        C2D2 c2d2 = this.A02;
        if (c2d2 == null || (c54292bT = (C54292bT) c2d2.A09()) == null) {
            return null;
        }
        return c54292bT.getByteBuffer();
    }

    @Override // p000X.InterfaceC76753fy
    public long getNativePtr() {
        return A00(this).getNativePtr();
    }

    @Override // p000X.InterfaceC76753fy
    public boolean isClosed() {
        return !C2D2.A06(this.A02);
    }

    @Override // p000X.InterfaceC76753fy
    public byte read(int i) {
        return A00(this).read(i);
    }

    @Override // p000X.InterfaceC76753fy
    public int size() {
        A00(this);
        return this.A00;
    }

    @Override // p000X.InterfaceC76753fy
    public int read(int i, byte[] bArr, int i2, int i3) {
        return A00(this).read(i, bArr, i2, i3);
    }
}
