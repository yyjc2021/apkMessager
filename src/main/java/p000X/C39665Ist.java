package p000X;

/* renamed from: X.Ist, reason: case insensitive filesystem */
/* loaded from: classes8.dex */
public final class C39665Ist extends KL1 {
    public AnonymousClass473 A00;
    public J92 A01;
    public InterfaceC44496Kxd A02;

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof C39665Ist) {
                C39665Ist c39665Ist = (C39665Ist) obj;
                if (!C24750yX.areEqual(this.A00, c39665Ist.A00) || !C24750yX.areEqual(this.A01, c39665Ist.A01) || !C24750yX.areEqual(this.A02, c39665Ist.A02)) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        return AnonymousClass002.A03(this.A01, C18N.A06(this.A00)) + AnonymousClass001.A00(this.A02);
    }

    public String toString() {
        StringBuilder sbA0k = AnonymousClass001.A0k();
        sbA0k.append("MetaAIAppInstallArgs(foaUserSession=");
        AbstractC36440HSv.A1E(sbA0k, this.A00);
        sbA0k.append(this.A01);
        sbA0k.append(", callback=");
        return AnonymousClass001.A0a(this.A02, sbA0k);
    }
}
