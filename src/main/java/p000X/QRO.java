package p000X;

import sun.misc.Unsafe;

/* loaded from: classes10.dex */
public abstract class QRO {
    public final Unsafe A00;

    public QRO(Unsafe unsafe) {
        this.A00 = unsafe;
    }

    public abstract double A00(Object obj, long j);

    public abstract float A01(Object obj, long j);

    public abstract void A02(Object obj, long j, double d);

    public abstract void A03(Object obj, long j, float f);
}
