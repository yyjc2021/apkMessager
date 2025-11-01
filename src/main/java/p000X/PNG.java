package p000X;

import sun.misc.Unsafe;

/* loaded from: classes10.dex */
public final class PNG extends QS7 {
    public PNG(Unsafe unsafe) {
        super(unsafe);
    }

    @Override // p000X.QS7
    public final double A00(Object obj, long j) {
        return Double.longBitsToDouble(this.A00.getLong(obj, j));
    }

    @Override // p000X.QS7
    public final float A01(Object obj, long j) {
        return Float.intBitsToFloat(this.A00.getInt(obj, j));
    }

    @Override // p000X.QS7
    public final void A02(Object obj, long j, byte b) {
        if (C54095Qou.A01) {
            C54095Qou.A0B(obj, j, b);
        } else {
            C54095Qou.A0C(obj, j, b);
        }
    }

    @Override // p000X.QS7
    public final void A03(Object obj, long j, double d) {
        this.A00.putLong(obj, j, Double.doubleToLongBits(d));
    }

    @Override // p000X.QS7
    public final void A04(Object obj, long j, float f) {
        this.A00.putInt(obj, j, Float.floatToIntBits(f));
    }

    @Override // p000X.QS7
    public final void A05(Object obj, long j, boolean z) {
        if (C54095Qou.A01) {
            C54095Qou.A0B(obj, j, z ? (byte) 1 : (byte) 0);
        } else {
            C54095Qou.A0C(obj, j, z ? (byte) 1 : (byte) 0);
        }
    }

    @Override // p000X.QS7
    public final boolean A06(Object obj, long j) {
        return C54095Qou.A01 ? C54095Qou.A0S(obj, j) : C54095Qou.A0T(obj, j);
    }
}
