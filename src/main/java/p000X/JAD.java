package p000X;

/* loaded from: classes8.dex */
public final class JAD {
    public AnonymousClass473 A00;
    public AbstractC189058vW A01;
    public InterfaceC44187KsV A02;
    public boolean A03;

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof JAD) {
                JAD jad = (JAD) obj;
                if (!C24750yX.areEqual(this.A00, jad.A00) || !C24750yX.areEqual(this.A02, jad.A02) || !C24750yX.areEqual(this.A01, jad.A01) || this.A03 != jad.A03) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        return AbstractC93734aB.A00((AnonymousClass002.A03(this.A02, C18N.A06(this.A00)) + AnonymousClass001.A00(this.A01)) * 31, this.A03);
    }

    public String toString() {
        StringBuilder sbA0k = AnonymousClass001.A0k();
        sbA0k.append("WidgetFullViewArgs(foaUserSession=");
        AbstractC36440HSv.A1E(sbA0k, this.A00);
        sbA0k.append(this.A02);
        sbA0k.append(", logger=");
        sbA0k.append(this.A01);
        sbA0k.append(", isFullScreen=");
        return AbstractC36440HSv.A0i(sbA0k, this.A03);
    }
}
