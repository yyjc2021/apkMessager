package p000X;

/* renamed from: X.2N6 */
/* loaded from: classes2.dex */
public abstract class C2N6 {
    public static final int A00(double d, int i) {
        return (i * 31) + C18O.A00(Double.doubleToLongBits(d));
    }

    public static final int A01(int i, long j) {
        return (i * 31) + ((int) (j ^ (j >>> 32)));
    }

    public static final int A02(int i, boolean z) {
        return (i * 31) + (z ? 1231 : 1237);
    }

    public static final int A03(Object obj) {
        return A04(obj, 1);
    }

    public static final int A04(Object obj, int i) {
        return (i * 31) + (obj != null ? obj.hashCode() : 0);
    }

    public static final int A05(boolean z) {
        return (z ? 1231 : 1237) + 31;
    }

    public static final void A06(Object obj) {
        if (obj == null) {
            throw new NullPointerException();
        }
    }

    public static final void A07(Object obj, String str) {
        if (obj == null) {
            throw AnonymousClass001.A0R(AbstractC10760Rg.A0Z(str, AbstractC44809L6o.A00(74)));
        }
    }
}
