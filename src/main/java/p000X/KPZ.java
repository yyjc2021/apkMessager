package p000X;

/* loaded from: classes8.dex */
public final class KPZ implements InterfaceC44627Kzl {
    public EnumC39756IuP A00;
    public String A01;
    public String A02;
    public String A03;

    @Override // p000X.InterfaceC44627Kzl
    public String BIU() {
        return this.A03;
    }

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof KPZ) {
                KPZ kpz = (KPZ) obj;
                if (!C24750yX.areEqual(this.A03, kpz.A03) || !C24750yX.areEqual(this.A01, kpz.A01) || !C24750yX.areEqual(this.A02, kpz.A02) || this.A00 != kpz.A00) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        return C18N.A07(this.A00, (((AbstractC93734aB.A03(this.A03) + C18P.A05(this.A01)) * 31) + AbstractC93734aB.A04(this.A02)) * 31);
    }

    public String toString() {
        StringBuilder sbA0k = AnonymousClass001.A0k();
        sbA0k.append("SuggestedPrompt(text=");
        sbA0k.append(this.A03);
        sbA0k.append(", pillType=");
        AbstractC36440HSv.A1K(sbA0k, this.A01);
        sbA0k.append(this.A02);
        sbA0k.append(", suggestedPromptType=");
        return AnonymousClass001.A0a(this.A00, sbA0k);
    }
}
