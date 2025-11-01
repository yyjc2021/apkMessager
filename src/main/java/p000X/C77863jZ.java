package p000X;

/* renamed from: X.3jZ, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes3.dex */
public final class C77863jZ extends AbstractC90344Jm {
    public static final long serialVersionUID = 2;
    public final boolean _value;
    public static final C77863jZ A01 = new C77863jZ(true);
    public static final C77863jZ A00 = new C77863jZ(false);

    public C77863jZ(boolean z) {
        this._value = z;
    }

    public static C77863jZ A00(boolean z) {
        return z ? A01 : A00;
    }

    @Override // p000X.AbstractC38141kx
    public double A04() {
        return this._value ? 1.0d : 0.0d;
    }

    @Override // p000X.AbstractC38141kx
    public int A09(int i) {
        return this._value ? 1 : 0;
    }

    @Override // p000X.AbstractC38141kx
    public long A0C(long j) {
        return this._value ? 1L : 0L;
    }

    @Override // p000X.AbstractC38141kx
    public EnumC56012eo A0I() {
        return EnumC56012eo.BOOLEAN;
    }

    @Override // p000X.AbstractC38141kx
    public String A0L() {
        return this._value ? "true" : "false";
    }

    @Override // p000X.AbstractC38141kx
    public boolean A0R() {
        return this._value;
    }

    @Override // p000X.AbstractC38141kx
    public boolean A0S() {
        return this._value;
    }

    @Override // p000X.AbstractC38141kx
    public boolean A0f(boolean z) {
        return this._value;
    }

    @Override // p000X.AbstractC38141kx
    public boolean equals(Object obj) {
        return obj == this || (obj != null && (obj instanceof C77863jZ) && this._value == ((C77863jZ) obj)._value);
    }

    @Override // p000X.C45C
    public int hashCode() {
        return this._value ? 3 : 1;
    }

    public Object readResolve() {
        return this._value ? A01 : A00;
    }
}
