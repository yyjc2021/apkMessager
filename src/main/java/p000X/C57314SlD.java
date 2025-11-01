package p000X;

/* renamed from: X.SlD, reason: case insensitive filesystem */
/* loaded from: classes11.dex */
public final class C57314SlD {
    public TUU A00;
    public String A01;
    public String A02;
    public boolean A03;

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof C57314SlD) {
                C57314SlD c57314SlD = (C57314SlD) obj;
                if (!C24750yX.areEqual(this.A01, c57314SlD.A01) || !C24750yX.areEqual(this.A02, c57314SlD.A02) || this.A03 != c57314SlD.A03 || !C24750yX.areEqual(this.A00, c57314SlD.A00)) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        return AbstractC56782gY.A01(AnonymousClass001.A04(this.A02, AbstractC93734aB.A03(this.A01)), this.A03) + AnonymousClass001.A00(this.A00);
    }

    public String toString() {
        StringBuilder sbA0k = AnonymousClass001.A0k();
        sbA0k.append("TextSubstitution(layoutCache=");
        sbA0k.append(this.A00);
        sbA0k.append(", isShowingSubstitution=");
        return AbstractC36440HSv.A0i(sbA0k, this.A03);
    }
}
