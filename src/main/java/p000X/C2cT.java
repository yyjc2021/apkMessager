package p000X;

import android.graphics.Bitmap;

/* renamed from: X.2cT, reason: invalid class name */
/* loaded from: classes2.dex */
public final class C2cT extends C2D5 {
    public C2cT(C2D2 c2d2, InterfaceC75343ct interfaceC75343ct, int i, int i2) {
        super(c2d2, interfaceC75343ct, i, i2);
    }

    public void finalize() {
        int i;
        int iA03 = C0DX.A03(-1279816483);
        if (isClosed()) {
            i = 1607473772;
        } else {
            AbstractC17300kB.A0B("DefaultCloseableStaticBitmap", "finalize: %s %x still open.", AnonymousClass001.A1a(AnonymousClass001.A0X(this), System.identityHashCode(this)));
            try {
                close();
                i = -190469964;
            } catch (Throwable th) {
                C0DX.A09(1979675685, iA03);
                throw th;
            }
        }
        C0DX.A09(i, iA03);
    }

    public C2cT(Bitmap bitmap, C4AP c4ap, InterfaceC75343ct interfaceC75343ct) {
        super(bitmap, c4ap, interfaceC75343ct);
    }
}
