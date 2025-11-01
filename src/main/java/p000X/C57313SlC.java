package p000X;

/* renamed from: X.SlC, reason: case insensitive filesystem */
/* loaded from: classes11.dex */
public final class C57313SlC {
    public TNI A00;
    public C59557TsM A01;
    public C59557TsM A02;
    public boolean A03;

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof C57313SlC) {
                C57313SlC c57313SlC = (C57313SlC) obj;
                if (!C24750yX.areEqual(this.A01, c57313SlC.A01) || !C24750yX.areEqual(this.A02, c57313SlC.A02) || this.A03 != c57313SlC.A03 || !C24750yX.areEqual(this.A00, c57313SlC.A00)) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        return AbstractC56782gY.A01(AnonymousClass002.A03(this.A02, C18N.A06(this.A01)), this.A03) + AnonymousClass001.A00(this.A00);
    }

    public String toString() {
        StringBuilder sbA0k = AnonymousClass001.A0k();
        sbA0k.append("TextSubstitutionValue(original=");
        sbA0k.append((Object) this.A01);
        sbA0k.append(", substitution=");
        sbA0k.append((Object) this.A02);
        sbA0k.append(", isShowingSubstitution=");
        sbA0k.append(this.A03);
        sbA0k.append(", layoutCache=");
        return AnonymousClass001.A0a(this.A00, sbA0k);
    }
}
