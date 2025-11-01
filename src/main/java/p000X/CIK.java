package p000X;

/* loaded from: classes6.dex */
public final class CIK extends CQH {
    public Boolean A00;
    public boolean A01;

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof CIK) {
                CIK cik = (CIK) obj;
                if (!C24750yX.areEqual(this.A00, cik.A00) || this.A01 != cik.A01) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        return AbstractC93734aB.A00(AnonymousClass001.A00(this.A00) * 31, this.A01);
    }

    public String toString() {
        StringBuilder sbA0k = AnonymousClass001.A0k();
        sbA0k.append("Completed(microphonePermissionGranted=");
        sbA0k.append(this.A00);
        sbA0k.append(", voiceSelectorShown=");
        sbA0k.append(this.A01);
        return C18P.A0o(sbA0k);
    }
}
