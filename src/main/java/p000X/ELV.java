package p000X;

/* loaded from: classes7.dex */
public final class ELV implements InterfaceC36423HSd {
    public final String A00;

    public ELV(String str) {
        this.A00 = str;
    }

    @Override // p000X.C4BU
    public String AxF() {
        return this.A00;
    }

    public boolean equals(Object obj) {
        if (obj instanceof InterfaceC36423HSd) {
            return C24750yX.areEqual(this.A00, ((C4BU) obj).AxF());
        }
        return false;
    }

    public int hashCode() {
        return this.A00.hashCode();
    }
}
