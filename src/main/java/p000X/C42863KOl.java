package p000X;

/* renamed from: X.KOl */
/* loaded from: classes8.dex */
public final class C42863KOl implements InterfaceC44494Kxb {
    public final String A00;
    public final String A01;
    public final String A02;
    public final String A03;

    public C42863KOl(String str, String str2, String str3, String str4) {
        AbstractC165637oT.A1P(str, str2, str4);
        this.A01 = str;
        this.A03 = str2;
        this.A02 = str3;
        this.A00 = str4;
    }

    @Override // p000X.InterfaceC44494Kxb
    public String AgR() {
        return "reel";
    }

    @Override // p000X.InterfaceC44494Kxb
    public boolean Ar2() {
        return true;
    }

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof C42863KOl) {
                C42863KOl c42863KOl = (C42863KOl) obj;
                if (!C24750yX.areEqual(this.A01, c42863KOl.A01) || !C24750yX.areEqual(this.A03, c42863KOl.A03) || !C24750yX.areEqual(this.A02, c42863KOl.A02) || !C24750yX.areEqual(this.A00, c42863KOl.A00)) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        return AbstractC93734aB.A05(this.A00, AnonymousClass001.A04(this.A02, AnonymousClass001.A04(this.A03, AbstractC93734aB.A03(this.A01))));
    }

    public String toString() {
        return AbstractC10760Rg.A17("ReelSectionContent(contentUrl=", this.A01, ", thumbnailUrl=", this.A03, ", creator=", this.A02, ", avatarUrl=", this.A00);
    }
}
