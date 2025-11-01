package p000X;

/* loaded from: classes11.dex */
public final class TGT {
    public static final long A01 = 0 << 32;
    public long A00;

    public boolean equals(Object obj) {
        return (obj instanceof TGT) && this.A00 == ((TGT) obj).A00;
    }

    public int hashCode() {
        return C18O.A00(this.A00);
    }

    public String toString() {
        long j = this.A00;
        return AbstractC10760Rg.A0g("TextRange(", ", ", ')', AbstractC56224RyX.A0A(j), AbstractC36437HSs.A07(j));
    }
}
