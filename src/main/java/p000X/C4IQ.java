package p000X;

/* renamed from: X.4IQ, reason: invalid class name */
/* loaded from: classes3.dex */
public abstract class C4IQ extends AbstractC90344Jm {
    public static final long serialVersionUID = 1;

    @Override // p000X.AbstractC38141kx
    public final double A03() {
        return A05();
    }

    @Override // p000X.AbstractC38141kx
    public final double A04() {
        return A05();
    }

    @Override // p000X.AbstractC38141kx
    public final int A06() {
        return A07();
    }

    @Override // p000X.AbstractC38141kx
    public final int A09(int i) {
        return A07();
    }

    @Override // p000X.AbstractC38141kx
    public final long A0A() {
        return A0B();
    }

    @Override // p000X.AbstractC38141kx
    public final long A0C(long j) {
        return A0B();
    }

    @Override // p000X.AbstractC38141kx
    public final EnumC56012eo A0I() {
        return EnumC56012eo.NUMBER;
    }

    /* JADX WARN: Removed duplicated region for block: B:14:? A[RETURN, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public boolean A0h() {
        int iCompareTo;
        if (this instanceof C91994Rk) {
            float f = ((C91994Rk) this)._value;
            if (f >= -9.223372E18f) {
                iCompareTo = (f > 9.223372E18f ? 1 : (f == 9.223372E18f ? 0 : -1));
                if (iCompareTo > 0) {
                    return true;
                }
            }
        } else {
            C92004Rl c92004Rl = (C92004Rl) this;
            if (c92004Rl._value.compareTo(C92004Rl.A02) >= 0) {
                iCompareTo = c92004Rl._value.compareTo(C92004Rl.A01);
                if (iCompareTo > 0) {
                }
            }
        }
        return false;
    }

    public boolean A0i() {
        if (!(this instanceof C91994Rk)) {
            return false;
        }
        float f = ((C91994Rk) this)._value;
        return Float.isNaN(f) || Float.isInfinite(f);
    }
}
