package p000X;

/* renamed from: X.Ipn, reason: case insensitive filesystem */
/* loaded from: classes8.dex */
public final class C39484Ipn extends AbstractC40108J0x {
    public EnumC39783Iuq A00;
    public String A01;
    public boolean A02;

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof C39484Ipn) {
                C39484Ipn c39484Ipn = (C39484Ipn) obj;
                if (!C24750yX.areEqual(this.A01, c39484Ipn.A01) || this.A00 != c39484Ipn.A00 || this.A02 != c39484Ipn.A02) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        return AbstractC93734aB.A00(AnonymousClass002.A03(this.A00, C18P.A05(this.A01) * 31), this.A02);
    }

    public String toString() {
        StringBuilder sbA0k = AnonymousClass001.A0k();
        sbA0k.append("CanvasCreate(prompt=");
        sbA0k.append(this.A01);
        sbA0k.append(", memuProfileStatus=");
        sbA0k.append(this.A00);
        sbA0k.append(", forceAnimateMode=");
        return AbstractC36440HSv.A0i(sbA0k, this.A02);
    }
}
