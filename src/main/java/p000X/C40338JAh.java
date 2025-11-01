package p000X;

/* renamed from: X.JAh */
/* loaded from: classes8.dex */
public final class C40338JAh {
    public String A00;
    public String A01;
    public String A02;
    public String A03;
    public String A04;
    public String A05;
    public String A06;

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof C40338JAh) {
                C40338JAh c40338JAh = (C40338JAh) obj;
                if (!C24750yX.areEqual(this.A05, c40338JAh.A05) || !C24750yX.areEqual(this.A04, c40338JAh.A04) || !C24750yX.areEqual(this.A00, c40338JAh.A00) || !C24750yX.areEqual(this.A01, c40338JAh.A01) || !C24750yX.areEqual(this.A02, c40338JAh.A02) || !C24750yX.areEqual(this.A06, c40338JAh.A06) || !C24750yX.areEqual(this.A03, c40338JAh.A03)) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        return AbstractC93734aB.A05(this.A03, AnonymousClass001.A04(this.A06, AnonymousClass001.A04(this.A02, AnonymousClass001.A04(this.A01, AnonymousClass001.A04(this.A00, AnonymousClass001.A04(this.A04, AbstractC93734aB.A03(this.A05)))))));
    }

    public String toString() {
        StringBuilder sbA0k = AnonymousClass001.A0k();
        sbA0k.append("MetaAiBizAgentAttachment(title=");
        sbA0k.append(this.A05);
        sbA0k.append(", subTitle=");
        AbstractC36440HSv.A1J(sbA0k, this.A04);
        sbA0k.append(this.A00);
        sbA0k.append(AbstractC165597oP.A00(117));
        sbA0k.append(this.A01);
        sbA0k.append(", price=");
        sbA0k.append(this.A02);
        sbA0k.append(", websiteUrl=");
        sbA0k.append(this.A06);
        sbA0k.append(", productId=");
        return AbstractC22360AkL.A0t(this.A03, sbA0k);
    }
}
