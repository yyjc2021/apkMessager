package p000X;

/* renamed from: X.JZb */
/* loaded from: classes8.dex */
public final class C40946JZb {
    public final EnumC39756IuP A00;
    public final InterfaceC44198Ksg A01;
    public final String A02;
    public final String A03;
    public final String A04;
    public final String A05;

    public C40946JZb(EnumC39756IuP enumC39756IuP, InterfaceC44198Ksg interfaceC44198Ksg, String str, String str2, String str3, String str4) {
        this.A02 = str;
        this.A04 = str2;
        this.A05 = str3;
        this.A03 = str4;
        this.A01 = interfaceC44198Ksg;
        this.A00 = enumC39756IuP;
    }

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof C40946JZb) {
                C40946JZb c40946JZb = (C40946JZb) obj;
                if (!C24750yX.areEqual(this.A02, c40946JZb.A02) || !C24750yX.areEqual(this.A04, c40946JZb.A04) || !C24750yX.areEqual(this.A05, c40946JZb.A05) || !C24750yX.areEqual(this.A03, c40946JZb.A03) || !C24750yX.areEqual(this.A01, c40946JZb.A01) || this.A00 != c40946JZb.A00) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        return C18N.A07(this.A00, AnonymousClass002.A03(this.A01, ((((((C18P.A05(this.A02) * 31) + C18P.A05(this.A04)) * 31) + C18P.A05(this.A05)) * 31) + AbstractC93734aB.A04(this.A03)) * 31));
    }

    public String toString() {
        StringBuilder sbA0k = AnonymousClass001.A0k();
        sbA0k.append("WriteWithAIContext(initialContent=");
        sbA0k.append(this.A02);
        sbA0k.append(", prefetchedSuggestion=");
        AbstractC36440HSv.A1H(sbA0k, this.A04);
        sbA0k.append(this.A05);
        sbA0k.append(", initialPromptRequestId=");
        sbA0k.append(this.A03);
        sbA0k.append(", requestInput=");
        sbA0k.append(this.A01);
        sbA0k.append(", suggestedPromptType=");
        return AnonymousClass001.A0a(this.A00, sbA0k);
    }
}
