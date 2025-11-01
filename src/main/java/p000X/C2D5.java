package p000X;

import android.graphics.Bitmap;

/* renamed from: X.2D5, reason: invalid class name */
/* loaded from: classes2.dex */
public class C2D5 extends C4FN implements C4LQ {
    public static boolean A05;
    public C2D2 A00;
    public final int A01;
    public final int A02;
    public final InterfaceC75343ct A03;
    public volatile Bitmap A04;

    public C2D5(C2D2 c2d2, InterfaceC75343ct interfaceC75343ct, int i, int i2) {
        C2D2 c2d2A08 = c2d2.A08();
        if (c2d2A08 == null) {
            C0CO.A02(c2d2A08);
            throw C0RU.createAndThrow();
        }
        this.A00 = c2d2A08;
        this.A04 = (Bitmap) c2d2A08.A09();
        this.A03 = interfaceC75343ct;
        this.A02 = i;
        this.A01 = i2;
    }

    public synchronized C2D2 A00() {
        return C2D2.A02(this.A00);
    }

    @Override // p000X.C4FN, p000X.C4LQ, p000X.C4LF
    public InterfaceC75343ct B8L() {
        return this.A03;
    }

    @Override // p000X.C4LQ, java.io.Closeable, java.lang.AutoCloseable
    public void close() {
        C2D2 c2d2;
        synchronized (this) {
            c2d2 = this.A00;
            this.A00 = null;
            this.A04 = null;
        }
        if (c2d2 != null) {
            c2d2.close();
        }
    }

    @Override // p000X.C4LQ, p000X.C4LF
    public int getHeight() {
        int i;
        if (this.A02 % 180 != 0 || (i = this.A01) == 5 || i == 7) {
            Bitmap bitmap = this.A04;
            if (bitmap != null) {
                return bitmap.getWidth();
            }
            return 0;
        }
        Bitmap bitmap2 = this.A04;
        if (bitmap2 != null) {
            return bitmap2.getHeight();
        }
        return 0;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v0, types: [android.graphics.Bitmap] */
    /* JADX WARN: Type inference failed for: r0v3, types: [int] */
    @Override // p000X.C4LQ, p000X.C4LF
    public int getSizeInBytes() {
        Bitmap allocationByteCount = this.A04;
        if (allocationByteCount == 0) {
            return 0;
        }
        try {
            allocationByteCount = allocationByteCount.getAllocationByteCount();
            return allocationByteCount;
        } catch (NullPointerException unused) {
            return allocationByteCount.getByteCount();
        }
    }

    @Override // p000X.C4LQ, p000X.C4LF
    public int getWidth() {
        int i;
        if (this.A02 % 180 != 0 || (i = this.A01) == 5 || i == 7) {
            Bitmap bitmap = this.A04;
            if (bitmap != null) {
                return bitmap.getHeight();
            }
            return 0;
        }
        Bitmap bitmap2 = this.A04;
        if (bitmap2 != null) {
            return bitmap2.getWidth();
        }
        return 0;
    }

    @Override // p000X.C4LQ
    public synchronized boolean isClosed() {
        return this.A00 == null;
    }

    public C2D5(Bitmap bitmap, C4AP c4ap, InterfaceC75343ct interfaceC75343ct) {
        C0CO.A02(bitmap);
        this.A04 = bitmap;
        Bitmap bitmap2 = this.A04;
        C0CO.A02(c4ap);
        this.A00 = C2D2.A00(C2D2.A05, c4ap, bitmap2);
        this.A03 = interfaceC75343ct;
        this.A02 = 0;
        this.A01 = 0;
    }
}
