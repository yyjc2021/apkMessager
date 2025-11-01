package p000X;

/* renamed from: X.JAm, reason: case insensitive filesystem */
/* loaded from: classes8.dex */
public final class C40343JAm {
    public String A00;
    public String A01;
    public String A02;
    public String A03;
    public String A04;
    public String A05;
    public boolean A06;
    public boolean A07;

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof C40343JAm) {
                C40343JAm c40343JAm = (C40343JAm) obj;
                if (!C24750yX.areEqual(this.A02, c40343JAm.A02) || !C24750yX.areEqual(this.A01, c40343JAm.A01) || !C24750yX.areEqual(this.A04, c40343JAm.A04) || !C24750yX.areEqual(this.A00, c40343JAm.A00) || !C24750yX.areEqual(this.A03, c40343JAm.A03) || !C24750yX.areEqual(this.A05, c40343JAm.A05) || this.A07 != c40343JAm.A07 || this.A06 != c40343JAm.A06) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        return AbstractC93734aB.A00(AbstractC56782gY.A01((((AnonymousClass001.A04(this.A00, AnonymousClass001.A04(this.A04, AnonymousClass001.A04(this.A01, AbstractC93734aB.A03(this.A02)))) + C18P.A05(this.A03)) * 31) + AbstractC93734aB.A04(this.A05)) * 31, this.A07), this.A06);
    }

    public String toString() {
        StringBuilder sbA0k = AnonymousClass001.A0k();
        sbA0k.append("ImagineVideoPromptPiece(id=");
        sbA0k.append(this.A02);
        sbA0k.append(", displayName=");
        sbA0k.append(this.A01);
        sbA0k.append(", longPrompt=");
        sbA0k.append(this.A04);
        sbA0k.append(", description=");
        AbstractC36440HSv.A1J(sbA0k, this.A00);
        sbA0k.append(this.A03);
        sbA0k.append(", videoUrl=");
        sbA0k.append(this.A05);
        sbA0k.append(", isExclusiveSelection=");
        sbA0k.append(this.A07);
        sbA0k.append(", allowMultiSelect=");
        return AbstractC36440HSv.A0i(sbA0k, this.A06);
    }
}
