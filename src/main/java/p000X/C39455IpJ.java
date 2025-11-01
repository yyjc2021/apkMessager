package p000X;

/* renamed from: X.IpJ */
/* loaded from: classes8.dex */
public final class C39455IpJ extends JSK {
    public EnumC56818SXa A00;
    public Integer A01;
    public String A02;
    public String A03;
    public String A04;
    public String A05;
    public boolean A06;

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof C39455IpJ) {
                C39455IpJ c39455IpJ = (C39455IpJ) obj;
                if (!C24750yX.areEqual(this.A04, c39455IpJ.A04) || !C24750yX.areEqual(this.A03, c39455IpJ.A03) || this.A06 != c39455IpJ.A06 || !C24750yX.areEqual(this.A02, c39455IpJ.A02) || !C24750yX.areEqual(this.A05, c39455IpJ.A05) || this.A00 != c39455IpJ.A00 || !C24750yX.areEqual(this.A01, c39455IpJ.A01)) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        return ((AnonymousClass001.A04(this.A05, (AbstractC56782gY.A01(AnonymousClass001.A04(this.A03, AbstractC93734aB.A03(this.A04)), this.A06) + C18P.A05(this.A02)) * 31) + AnonymousClass001.A00(this.A00)) * 31) + AbstractC93734aB.A02(this.A01);
    }

    public String toString() {
        StringBuilder sbA0k = AnonymousClass001.A0k();
        sbA0k.append("AiHomeSceneItem(sceneId=");
        AbstractC36440HSv.A1G(sbA0k, this.A04);
        sbA0k.append(this.A03);
        sbA0k.append(", isInFirstColumn=");
        sbA0k.append(this.A06);
        sbA0k.append(", imageUrl=");
        sbA0k.append(this.A02);
        sbA0k.append(", sectionId=");
        sbA0k.append(this.A05);
        sbA0k.append(", sectionTitle=");
        sbA0k.append(this.A00);
        sbA0k.append(", indexInSection=");
        return AnonymousClass001.A0a(this.A01, sbA0k);
    }
}
