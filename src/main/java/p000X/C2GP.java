package p000X;

/* renamed from: X.2GP */
/* loaded from: classes2.dex */
public final class C2GP extends C0JW {
    public final int A00;
    public final C2GN A01;

    public C2GP(C2GN c2gn, int i) {
        this.A00 = i;
        this.A01 = c2gn;
    }

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof C2GP) {
                C2GP c2gp = (C2GP) obj;
                if (this.A00 != c2gp.A00 || this.A01 != c2gp.A01) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        return C18N.A07(this.A01, this.A00 * 31);
    }

    public String toString() {
        StringBuilder sbA0k = AnonymousClass001.A0k();
        sbA0k.append("BadgeImpressionInfo(count=");
        sbA0k.append(this.A00);
        sbA0k.append(", type=");
        return AnonymousClass001.A0a(this.A01, sbA0k);
    }

    public C2GP() {
        this(C2GN.COUNT, 0);
    }
}
