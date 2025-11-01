package p000X;

/* renamed from: X.Iss, reason: case insensitive filesystem */
/* loaded from: classes8.dex */
public final class C39664Iss extends KL1 {
    public JXL A00;
    public AnonymousClass473 A01;
    public C40953JZi A02;

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof C39664Iss) {
                C39664Iss c39664Iss = (C39664Iss) obj;
                if (!C24750yX.areEqual(this.A01, c39664Iss.A01) || !C24750yX.areEqual(this.A02, c39664Iss.A02) || !C24750yX.areEqual(this.A00, c39664Iss.A00)) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        return C18N.A07(this.A00, AnonymousClass002.A03(this.A02, C18N.A06(this.A01)));
    }

    public String toString() {
        StringBuilder sbA0k = AnonymousClass001.A0k();
        sbA0k.append("AiLookupArgs(foaUserSession=");
        AbstractC36440HSv.A1E(sbA0k, this.A01);
        sbA0k.append(this.A02);
        sbA0k.append(", callbacks=");
        return AnonymousClass001.A0a(this.A00, sbA0k);
    }
}
