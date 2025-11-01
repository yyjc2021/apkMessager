package p000X;

/* loaded from: classes9.dex */
public final class MZJ {
    public C48643NDz A00;
    public C46905MVr A01;

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof MZJ) {
                MZJ mzj = (MZJ) obj;
                if (!C24750yX.areEqual(this.A00, mzj.A00) || !C24750yX.areEqual(this.A01, mzj.A01)) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        return C18N.A07(this.A01, AnonymousClass001.A00(this.A00) * 31);
    }

    public String toString() {
        StringBuilder sbA0k = AnonymousClass001.A0k();
        sbA0k.append("CardPttRequest(authTicket=");
        sbA0k.append(this.A00);
        sbA0k.append(", pttRequestParam=");
        return AnonymousClass001.A0a(this.A01, sbA0k);
    }
}
