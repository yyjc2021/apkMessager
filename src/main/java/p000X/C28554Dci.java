package p000X;

/* renamed from: X.Dci, reason: case insensitive filesystem */
/* loaded from: classes6.dex */
public final class C28554Dci implements InterfaceC44173KsH {
    public int A00;
    public EnumC39904Iwn A01;
    public String A02;
    public String A03;

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof C28554Dci) {
                C28554Dci c28554Dci = (C28554Dci) obj;
                if (!C24750yX.areEqual(this.A02, c28554Dci.A02) || !C24750yX.areEqual(this.A03, c28554Dci.A03) || this.A01 != c28554Dci.A01 || this.A00 != c28554Dci.A00) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        return AnonymousClass002.A03(this.A01, AnonymousClass001.A04(this.A03, AbstractC93734aB.A03(this.A02))) + this.A00;
    }

    public String toString() {
        StringBuilder sbA0k = AnonymousClass001.A0k();
        sbA0k.append("SuggestionPillClicked(id=");
        sbA0k.append(this.A02);
        sbA0k.append(", title=");
        sbA0k.append(this.A03);
        sbA0k.append(", type=");
        sbA0k.append(this.A01);
        sbA0k.append(", pillIndex=");
        sbA0k.append(this.A00);
        return C18P.A0o(sbA0k);
    }
}
