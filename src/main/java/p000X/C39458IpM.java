package p000X;

/* renamed from: X.IpM */
/* loaded from: classes8.dex */
public final class C39458IpM extends JSK {
    public final int A00;
    public final EnumC56818SXa A01;
    public final String A02;
    public final String A03;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C39458IpM(EnumC56818SXa enumC56818SXa, String str, String str2, int i) {
        super(str, str, true);
        C24750yX.A0G(str2, 3);
        this.A03 = str;
        this.A01 = enumC56818SXa;
        this.A02 = str2;
        this.A00 = i;
    }

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof C39458IpM) {
                C39458IpM c39458IpM = (C39458IpM) obj;
                if (!C24750yX.areEqual(this.A03, c39458IpM.A03) || this.A01 != c39458IpM.A01 || !C24750yX.areEqual(this.A02, c39458IpM.A02) || this.A00 != c39458IpM.A00) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        return AnonymousClass001.A04(this.A02, (AbstractC93734aB.A03(this.A03) + AnonymousClass001.A00(this.A01)) * 31) + this.A00;
    }

    public String toString() {
        StringBuilder sbA0k = AnonymousClass001.A0k();
        sbA0k.append("AiHomeSectionHeaderItem(sectionId=");
        sbA0k.append(this.A03);
        sbA0k.append(", sectionTitle=");
        sbA0k.append(this.A01);
        sbA0k.append(", name=");
        sbA0k.append(this.A02);
        sbA0k.append(", itemsCount=");
        return AbstractC36440HSv.A0h(sbA0k, this.A00);
    }
}
