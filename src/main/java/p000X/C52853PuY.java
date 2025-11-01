package p000X;

/* renamed from: X.PuY, reason: case insensitive filesystem */
/* loaded from: classes10.dex */
public final class C52853PuY {
    public Class A00;
    public Class A01;

    public boolean equals(Object o) {
        if (!(o instanceof C52853PuY)) {
            return false;
        }
        C52853PuY c52853PuY = (C52853PuY) o;
        return c52853PuY.A00.equals(this.A00) && c52853PuY.A01.equals(this.A01);
    }

    public int hashCode() {
        return AbstractC93744aC.A03(this.A00, this.A01);
    }

    public String toString() {
        return AbstractC10760Rg.A0k(this.A00.getSimpleName(), " with primitive type: ", this.A01.getSimpleName());
    }
}
