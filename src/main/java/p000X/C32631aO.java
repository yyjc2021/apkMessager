package p000X;

/* renamed from: X.1aO, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes2.dex */
public final class C32631aO {
    public final int A00;
    public final int A01;
    public final Class A02;

    public C32631aO(Class cls, int i, int i2) {
        this.A02 = cls;
        this.A01 = i;
        this.A00 = i2;
    }

    public boolean equals(Object obj) {
        if (!(obj instanceof C32631aO)) {
            return false;
        }
        C32631aO c32631aO = (C32631aO) obj;
        return this.A02 == c32631aO.A02 && this.A01 == c32631aO.A01 && this.A00 == c32631aO.A00;
    }

    public int hashCode() {
        return ((((this.A02.hashCode() ^ 1000003) * 1000003) ^ this.A01) * 1000003) ^ this.A00;
    }

    public String toString() {
        StringBuilder sbA0o = AnonymousClass001.A0o("Dependency{anInterface=");
        sbA0o.append(this.A02);
        sbA0o.append(", type=");
        sbA0o.append(this.A01 == 1 ? "required" : "set");
        sbA0o.append(", injection=");
        sbA0o.append(this.A00 != 0 ? "provider" : "direct");
        return C18O.A0n(sbA0o);
    }
}
