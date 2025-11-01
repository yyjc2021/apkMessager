package p000X;

/* renamed from: X.SHo */
/* loaded from: classes11.dex */
public final class C56557SHo extends C0JW implements InterfaceC60070U6f {
    public SU3 A00;
    public String A01;
    public String A02;

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof C56557SHo) {
                C56557SHo c56557SHo = (C56557SHo) obj;
                if (!C24750yX.areEqual(this.A02, c56557SHo.A02) || !C24750yX.areEqual(this.A01, c56557SHo.A01) || this.A00 != c56557SHo.A00) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        return C18N.A07(this.A00, (AbstractC93734aB.A03(this.A02) + C18P.A05(this.A01)) * 31);
    }
}
