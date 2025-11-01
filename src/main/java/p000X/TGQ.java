package p000X;

/* loaded from: classes11.dex */
public final class TGQ {
    public final String A00;

    public TGQ(String str) {
        this.A00 = str;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof TGQ) {
            return this.A00.equals(((TGQ) obj).A00);
        }
        return false;
    }

    public int hashCode() {
        return this.A00.hashCode() ^ 1000003;
    }

    public String toString() {
        return AbstractC10760Rg.A0k("Encoding{name=\"", this.A00, "\"}");
    }
}
