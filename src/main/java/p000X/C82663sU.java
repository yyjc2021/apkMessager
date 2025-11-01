package p000X;

/* renamed from: X.3sU, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes3.dex */
public final class C82663sU {
    public final Object A00;
    public final Object A01;

    public C82663sU(Object obj, Object obj2) {
        this.A00 = obj;
        this.A01 = obj2;
    }

    public boolean equals(Object obj) {
        if (!(obj instanceof C82663sU)) {
            return false;
        }
        C82663sU c82663sU = (C82663sU) obj;
        return C0FU.A00(c82663sU.A00, this.A00) && C0FU.A00(c82663sU.A01, this.A01);
    }

    public int hashCode() {
        int iA00 = AnonymousClass001.A00(this.A00);
        Object obj = this.A01;
        return iA00 ^ (obj != null ? obj.hashCode() : 0);
    }

    public String toString() {
        StringBuilder sbA0k = AnonymousClass001.A0k();
        sbA0k.append("Pair{");
        sbA0k.append(this.A00);
        sbA0k.append(" ");
        sbA0k.append(this.A01);
        return AnonymousClass001.A0e("}", sbA0k);
    }
}
