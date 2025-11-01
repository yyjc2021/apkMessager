package p000X;

import androidx.compose.runtime.MutableState;

/* loaded from: classes8.dex */
public final class K2F implements UBY {
    public MutableState A00;
    public String A01;

    @Override // p000X.UBY
    public int AcH(InterfaceC60178UCi interfaceC60178UCi) {
        return ((JA1) this.A00.getValue()).A00;
    }

    @Override // p000X.UBY
    public int Avu(InterfaceC60178UCi interfaceC60178UCi, EnumC56738STv enumC56738STv) {
        return ((JA1) this.A00.getValue()).A01;
    }

    @Override // p000X.UBY
    public int BB4(InterfaceC60178UCi interfaceC60178UCi, EnumC56738STv enumC56738STv) {
        return ((JA1) this.A00.getValue()).A02;
    }

    @Override // p000X.UBY
    public int BKG(InterfaceC60178UCi interfaceC60178UCi) {
        return ((JA1) this.A00.getValue()).A03;
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof K2F) {
            return C24750yX.areEqual(this.A00.getValue(), ((K2F) obj).A00.getValue());
        }
        return false;
    }

    public int hashCode() {
        return this.A01.hashCode();
    }

    public String toString() {
        StringBuilder sbA0k = AnonymousClass001.A0k();
        sbA0k.append(this.A01);
        sbA0k.append("(left=");
        sbA0k.append(((JA1) this.A00.getValue()).A01);
        sbA0k.append(", top=");
        sbA0k.append(((JA1) this.A00.getValue()).A03);
        sbA0k.append(", right=");
        sbA0k.append(((JA1) this.A00.getValue()).A02);
        sbA0k.append(", bottom=");
        return AbstractC36440HSv.A0h(sbA0k, ((JA1) this.A00.getValue()).A00);
    }
}
