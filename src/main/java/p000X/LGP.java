package p000X;

/* loaded from: classes9.dex */
public final class LGP {
    public final long A00;

    public LGP(long j) {
        this.A00 = j;
    }

    public boolean equals(Object obj) {
        return this == obj || ((obj instanceof LGP) && this.A00 == ((LGP) obj).A00);
    }

    public int hashCode() {
        return C18O.A00(this.A00);
    }

    public String toString() {
        return AbstractC10760Rg.A0S("RenderSummary(createdAt=", ')', this.A00);
    }
}
