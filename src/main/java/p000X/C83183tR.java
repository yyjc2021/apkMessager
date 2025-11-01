package p000X;

import com.facebook.secure.strictmodedi.StrictModeDI;

/* renamed from: X.3tR, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes3.dex */
public final class C83183tR extends AbstractC90344Jm {
    public static final long serialVersionUID = 2;
    public final Object _value;

    public C83183tR(Object obj) {
        this._value = obj;
    }

    @Override // p000X.AbstractC38141kx
    public double A04() {
        Object obj = this._value;
        if (obj instanceof Number) {
            return ((Number) obj).doubleValue();
        }
        return 0.0d;
    }

    @Override // p000X.AbstractC38141kx
    public int A09(int i) {
        Object obj = this._value;
        return obj instanceof Number ? AnonymousClass001.A01(obj) : i;
    }

    @Override // p000X.AbstractC38141kx
    public long A0C(long j) {
        Object obj = this._value;
        return obj instanceof Number ? AnonymousClass001.A07(obj) : j;
    }

    @Override // p000X.AbstractC38141kx
    public EnumC56012eo A0I() {
        return EnumC56012eo.POJO;
    }

    @Override // p000X.AbstractC38141kx
    public String A0L() {
        Object obj = this._value;
        return obj == null ? StrictModeDI.empty : obj.toString();
    }

    @Override // p000X.AbstractC38141kx
    public boolean A0f(boolean z) {
        Object obj = this._value;
        return (obj == null || !(obj instanceof Boolean)) ? z : AnonymousClass001.A1U(obj);
    }

    @Override // p000X.AbstractC38141kx
    public byte[] A0g() {
        Object obj = this._value;
        if (obj instanceof byte[]) {
            return (byte[]) obj;
        }
        return null;
    }

    @Override // p000X.AbstractC38141kx
    public boolean equals(Object obj) {
        if (obj != this) {
            if (obj == null || !(obj instanceof C83183tR)) {
                return false;
            }
            Object obj2 = this._value;
            Object obj3 = ((C83183tR) obj)._value;
            if (obj2 != null) {
                return obj2.equals(obj3);
            }
            if (obj3 != null) {
                return false;
            }
        }
        return true;
    }

    @Override // p000X.C45C
    public int hashCode() {
        Object obj = this._value;
        if (obj == null) {
            return 0;
        }
        return obj.hashCode();
    }
}
