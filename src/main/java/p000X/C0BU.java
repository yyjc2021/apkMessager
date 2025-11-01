package p000X;

/* renamed from: X.0BU */
/* loaded from: classes.dex */
public final class C0BU {
    public final int A00;
    public final Object A01;

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof C0BU) {
                C0BU c0bu = (C0BU) obj;
                if (this.A00 != c0bu.A00 || !C24750yX.areEqual(this.A01, c0bu.A01)) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        return (this.A00 * 31) + AnonymousClass001.A00(this.A01);
    }

    public C0BU(int i, Object obj) {
        this.A00 = i;
        this.A01 = obj;
    }

    public String toString() {
        StringBuilder sbA0k = AnonymousClass001.A0k();
        sbA0k.append("IndexedValue(index=");
        sbA0k.append(this.A00);
        sbA0k.append(", value=");
        return AnonymousClass001.A0a(this.A01, sbA0k);
    }
}
