package p000X;

/* loaded from: classes8.dex */
public final class KPN implements InterfaceC44194Ksc {
    public final int A00;

    public KPN(int i) {
        this.A00 = i;
    }

    public boolean equals(Object obj) {
        return this == obj || ((obj instanceof KPN) && this.A00 == ((KPN) obj).A00);
    }

    public int hashCode() {
        return this.A00;
    }

    public String toString() {
        return AbstractC36439HSu.A0r("ShowLoadingDialog(textResId=", this.A00);
    }
}
