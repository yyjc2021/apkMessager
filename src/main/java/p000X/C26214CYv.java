package p000X;

/* renamed from: X.CYv */
/* loaded from: classes6.dex */
public final class C26214CYv {
    public long A00;
    public String A01;

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof C26214CYv) {
                C26214CYv c26214CYv = (C26214CYv) obj;
                if (this.A00 != c26214CYv.A00 || !C24750yX.areEqual(this.A01, c26214CYv.A01)) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        return AbstractC93734aB.A05(this.A01, AbstractC22358AkJ.A03(this.A00));
    }

    public String toString() {
        StringBuilder sbA0k = AnonymousClass001.A0k();
        sbA0k.append("GenerateOneTimeCodeResponse(sessionId=");
        sbA0k.append(this.A00);
        sbA0k.append(", code=");
        return AbstractC22360AkL.A0t(this.A01, sbA0k);
    }
}
