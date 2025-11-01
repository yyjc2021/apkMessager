package p000X;

import sun.misc.Unsafe;

/* loaded from: classes10.dex */
public final class PNH extends QS7 {
    public PNH(Unsafe unsafe) {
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

    /* JADX WARN: Failed to inline method: X.Qou.A0L(java.lang.Object, long, boolean):void */
    /* JADX WARN: Failed to inline method: X.Qou.A0M(java.lang.Object, long, boolean):void */
    /* JADX WARN: Unknown register number '(r5v0 'z' boolean)' in method call: X.Qou.A0L(java.lang.Object, long, boolean):void */
    /* JADX WARN: Unknown register number '(r5v0 'z' boolean)' in method call: X.Qou.A0M(java.lang.Object, long, boolean):void */
    @Override // p000X.QS7
    public final void A05(Object obj, long j, boolean z) {
        if (C54095Qou.A01) {
            C54095Qou.A0L(obj, j, z);
        } else {
            C54095Qou.A0M(obj, j, z);
        }
    }

    @Override // p000X.QS7
    public final boolean A06(Object obj, long j) {
        return C54095Qou.A01 ? C54095Qou.A0S(obj, j) : C54095Qou.A0T(obj, j);
    }
}
