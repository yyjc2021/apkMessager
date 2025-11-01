package p000X;

/* loaded from: classes7.dex */
public final class FGM extends AbstractC32584FQi {
    public long A00;
    public String A01;
    public String A02;

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof FGM) {
                FGM fgm = (FGM) obj;
                if (!C24750yX.areEqual(this.A01, fgm.A01) || !C24750yX.areEqual(this.A02, fgm.A02) || this.A00 != fgm.A00) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        return AnonymousClass001.A04(this.A02, AbstractC93734aB.A03(this.A01)) + C18O.A00(this.A00);
    }
}
