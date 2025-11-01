package p000X;

/* loaded from: classes11.dex */
public final class Sl1 {
    public int A00;
    public Integer A01;

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof Sl1) {
                Sl1 sl1 = (Sl1) obj;
                if (this.A00 != sl1.A00 || !C24750yX.areEqual(this.A01, sl1.A01)) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        return (this.A00 * 31) + AnonymousClass001.A00(this.A01);
    }

    public String toString() {
        StringBuilder sbA0k = AnonymousClass001.A0k();
        sbA0k.append("ObjectLocation(group=");
        sbA0k.append(this.A00);
        sbA0k.append(", dataOffset=");
        return AnonymousClass001.A0a(this.A01, sbA0k);
    }
}
