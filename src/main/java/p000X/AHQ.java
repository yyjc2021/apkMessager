package p000X;

/* loaded from: classes5.dex */
public final class AHQ implements InterfaceC55820RqG {
    public final Integer A00;

    public AHQ(Integer num) {
        C24750yX.A0G(num, 1);
        this.A00 = num;
    }

    @Override // p000X.InterfaceC55820RqG
    public boolean ANi() {
        return true;
    }

    @Override // p000X.InterfaceC55820RqG
    public C8F8 BLR() {
        return C8F8.A0K;
    }

    public boolean equals(Object obj) {
        return this == obj || (obj != null && C24750yX.A0T(this, obj) && this.A00 == ((AHQ) obj).A00);
    }

    public int hashCode() {
        int iIntValue = this.A00.intValue();
        return (iIntValue != 0 ? "BACK" : "FRONT").hashCode() + iIntValue;
    }
}
