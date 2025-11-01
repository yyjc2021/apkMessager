package p000X;

/* renamed from: X.IpZ, reason: case insensitive filesystem */
/* loaded from: classes8.dex */
public final class C39470IpZ extends AbstractC40104J0t {
    public EnumC39783Iuq A00;
    public String A01;

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof C39470IpZ) {
                C39470IpZ c39470IpZ = (C39470IpZ) obj;
                if (!C24750yX.areEqual(this.A01, c39470IpZ.A01) || this.A00 != c39470IpZ.A00) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        return C18N.A07(this.A00, C18P.A05(this.A01) * 31);
    }

    public String toString() {
        StringBuilder sbA0k = AnonymousClass001.A0k();
        sbA0k.append("CanvasCreate(prompt=");
        sbA0k.append(this.A01);
        sbA0k.append(", memuProfileStatus=");
        return AnonymousClass001.A0a(this.A00, sbA0k);
    }
}
