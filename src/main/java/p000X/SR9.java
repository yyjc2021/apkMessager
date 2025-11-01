package p000X;

/* loaded from: classes11.dex */
public final class SR9 extends AbstractC56859SZb {
    public long A00;

    public boolean equals(Object obj) {
        return obj == this || ((obj instanceof AbstractC56859SZb) && this.A00 == ((SR9) ((AbstractC56859SZb) obj)).A00);
    }

    public int hashCode() {
        return 1000003 ^ C18O.A00(this.A00);
    }

    public String toString() {
        return AbstractC10760Rg.A0X("LogResponse{nextRequestWaitMillis=", this.A00, "}");
    }
}
