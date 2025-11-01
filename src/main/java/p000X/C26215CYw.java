package p000X;

/* renamed from: X.CYw, reason: case insensitive filesystem */
/* loaded from: classes6.dex */
public final class C26215CYw {
    public String A00;
    public boolean A01;

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof C26215CYw) {
                C26215CYw c26215CYw = (C26215CYw) obj;
                if (this.A01 != c26215CYw.A01 || !C24750yX.areEqual(this.A00, c26215CYw.A00)) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        return AbstractC93734aB.A06(this.A01) + C18P.A05(this.A00);
    }

    public String toString() {
        StringBuilder sbA0k = AnonymousClass001.A0k();
        sbA0k.append("ShouldGenerateOneTimeCodeResponse(shouldGenerateCode=");
        sbA0k.append(this.A01);
        sbA0k.append(", requestId=");
        return AbstractC22360AkL.A0t(this.A00, sbA0k);
    }
}
