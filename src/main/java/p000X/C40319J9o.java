package p000X;

/* renamed from: X.J9o */
/* loaded from: classes8.dex */
public final class C40319J9o {
    public int A00;
    public String A01;
    public String A02;

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof C40319J9o) {
                C40319J9o c40319J9o = (C40319J9o) obj;
                if (!C24750yX.areEqual(this.A01, c40319J9o.A01) || this.A00 != c40319J9o.A00 || !C24750yX.areEqual(this.A02, c40319J9o.A02)) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        return ((AbstractC93734aB.A03(this.A01) + this.A00) * 31) + C18P.A05(this.A02);
    }

    public String toString() {
        StringBuilder sbA0k = AnonymousClass001.A0k();
        sbA0k.append("EmuFlashRequest(prompt=");
        sbA0k.append(this.A01);
        sbA0k.append(", flashSessionId=");
        sbA0k.append(this.A00);
        sbA0k.append(", promptRewriteType=");
        return AbstractC22360AkL.A0t(this.A02, sbA0k);
    }
}
