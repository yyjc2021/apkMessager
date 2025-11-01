package p000X;

import androidx.compose.runtime.MutableState;

/* loaded from: classes8.dex */
public final class K2G implements UBY {
    public int A00;
    public MutableState A01;
    public MutableState A02;
    public String A03;

    public final void A00(C0A1 c0a1) {
        int i = this.A00;
        C08290Eo c08290Eo = c0a1.A00;
        this.A01.D60(c08290Eo.A0C(i));
        this.A02.D60(Boolean.valueOf(c08290Eo.A0J(i)));
    }

    @Override // p000X.UBY
    public int AcH(InterfaceC60178UCi interfaceC60178UCi) {
        return ((C0PO) this.A01.getValue()).A00;
    }

    @Override // p000X.UBY
    public int Avu(InterfaceC60178UCi interfaceC60178UCi, EnumC56738STv enumC56738STv) {
        return ((C0PO) this.A01.getValue()).A01;
    }

    @Override // p000X.UBY
    public int BB4(InterfaceC60178UCi interfaceC60178UCi, EnumC56738STv enumC56738STv) {
        return ((C0PO) this.A01.getValue()).A02;
    }

    @Override // p000X.UBY
    public int BKG(InterfaceC60178UCi interfaceC60178UCi) {
        return ((C0PO) this.A01.getValue()).A03;
    }

    public boolean equals(Object obj) {
        return this == obj || ((obj instanceof K2G) && this.A00 == ((K2G) obj).A00);
    }

    public int hashCode() {
        return this.A00;
    }

    public String toString() {
        StringBuilder sbA0k = AnonymousClass001.A0k();
        sbA0k.append(this.A03);
        sbA0k.append('(');
        sbA0k.append(((C0PO) this.A01.getValue()).A01);
        sbA0k.append(", ");
        sbA0k.append(((C0PO) this.A01.getValue()).A03);
        sbA0k.append(", ");
        sbA0k.append(((C0PO) this.A01.getValue()).A02);
        sbA0k.append(", ");
        return AbstractC36440HSv.A0h(sbA0k, ((C0PO) this.A01.getValue()).A00);
    }
}
