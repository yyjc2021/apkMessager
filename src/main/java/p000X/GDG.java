package p000X;

/* loaded from: classes7.dex */
public final class GDG {
    public final long A00;

    public /* synthetic */ GDG(long j) {
        this.A00 = j;
    }

    public boolean equals(Object obj) {
        return (obj instanceof GDG) && this.A00 == ((GDG) obj).A00;
    }

    public int hashCode() {
        return C18O.A00(this.A00);
    }

    public String toString() {
        return AbstractC10760Rg.A0S("OwnerUserId(id=", ')', this.A00);
    }
}
