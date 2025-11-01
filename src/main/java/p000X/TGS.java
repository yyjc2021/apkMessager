package p000X;

/* loaded from: classes11.dex */
public final class TGS {
    public static final long A01 = AbstractC56226RyZ.A0Q(0.5f, 0.5f);
    public long A00;

    public boolean equals(Object obj) {
        return (obj instanceof TGS) && this.A00 == ((TGS) obj).A00;
    }

    public int hashCode() {
        return C18O.A00(this.A00);
    }

    public String toString() {
        return AbstractC10760Rg.A0S("TransformOrigin(packedValue=", ')', this.A00);
    }
}
