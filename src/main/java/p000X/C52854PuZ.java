package p000X;

/* renamed from: X.PuZ, reason: case insensitive filesystem */
/* loaded from: classes10.dex */
public final class C52854PuZ {
    public Class A00;
    public Class A01;

    public boolean equals(Object o) {
        if (!(o instanceof C52854PuZ)) {
            return false;
        }
        C52854PuZ c52854PuZ = (C52854PuZ) o;
        return c52854PuZ.A00.equals(this.A00) && c52854PuZ.A01.equals(this.A01);
    }

    public int hashCode() {
        return AbstractC93744aC.A03(this.A00, this.A01);
    }

    public String toString() {
        return AbstractC10760Rg.A0k(this.A00.getSimpleName(), " with serialization type: ", this.A01.getSimpleName());
    }
}
