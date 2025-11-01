package p000X;

import java.nio.ByteBuffer;

/* renamed from: X.2bT, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes2.dex */
public final class C54292bT implements InterfaceC76753fy {
    public C2D2 A00;
    public final int A01;

    /* JADX WARN: Removed duplicated region for block: B:6:0x0012  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public C54292bT(C2D2 c2d2, int i) {
        boolean z;
        if (i >= 0) {
            z = i <= ((C4JE) c2d2.A09()).getSize();
        }
        C0CO.A01(Boolean.valueOf(z));
        this.A00 = c2d2.A07();
        this.A01 = i;
    }

    private final synchronized void A00() {
        if (isClosed()) {
            throw new C74473bD();
        }
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public synchronized void close() {
        C2D2.A04(this.A00);
        this.A00 = null;
    }

    @Override // p000X.InterfaceC76753fy
    public synchronized ByteBuffer getByteBuffer() {
        C2D2 c2d2;
        c2d2 = this.A00;
        if (c2d2 == null) {
            C0CO.A02(c2d2);
            throw C0RU.createAndThrow();
        }
        return ((C4JE) c2d2.A09()).getByteBuffer();
    }

    @Override // p000X.InterfaceC76753fy
    public synchronized long getNativePtr() {
        C2D2 c2d2;
        A00();
        c2d2 = this.A00;
        if (c2d2 == null) {
            C0CO.A02(c2d2);
            throw C0RU.createAndThrow();
        }
        return ((C4JE) c2d2.A09()).getNativePtr();
    }

    @Override // p000X.InterfaceC76753fy
    public synchronized boolean isClosed() {
        return !C2D2.A06(this.A00);
    }

    @Override // p000X.InterfaceC76753fy
    public synchronized byte read(int i) {
        C2D2 c2d2;
        A00();
        C0CO.A01(Boolean.valueOf(i >= 0));
        C0CO.A01(Boolean.valueOf(i < this.A01));
        c2d2 = this.A00;
        if (c2d2 == null) {
            C0CO.A02(c2d2);
            throw C0RU.createAndThrow();
        }
        return ((C4JE) c2d2.A09()).read(i);
    }

    @Override // p000X.InterfaceC76753fy
    public synchronized int size() {
        A00();
        return this.A01;
    }

    @Override // p000X.InterfaceC76753fy
    public synchronized int read(int i, byte[] bArr, int i2, int i3) {
        C2D2 c2d2;
        A00();
        boolean z = false;
        if (i + i3 <= this.A01) {
            z = true;
        }
        C0CO.A01(Boolean.valueOf(z));
        c2d2 = this.A00;
        if (c2d2 != null) {
        } else {
            C0CO.A02(c2d2);
            throw C0RU.createAndThrow();
        }
        return ((C4JE) c2d2.A09()).read(i, bArr, i2, i3);
    }
}
