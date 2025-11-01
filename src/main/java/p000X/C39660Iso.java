package p000X;

/* renamed from: X.Iso, reason: case insensitive filesystem */
/* loaded from: classes8.dex */
public final class C39660Iso extends KL1 {
    public AnonymousClass473 A00;
    public C40347JAq A01;

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof C39660Iso) {
                C39660Iso c39660Iso = (C39660Iso) obj;
                if (!C24750yX.areEqual(this.A00, c39660Iso.A00) || !C24750yX.areEqual(this.A01, c39660Iso.A01)) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        return C18N.A07(this.A01, C18N.A06(this.A00));
    }

    public String toString() {
        StringBuilder sbA0k = AnonymousClass001.A0k();
        sbA0k.append("AiMediaArgs(foaUserSession=");
        AbstractC36440HSv.A1E(sbA0k, this.A00);
        return AnonymousClass001.A0a(this.A01, sbA0k);
    }
}
