package p000X;

/* loaded from: classes8.dex */
public final class JAR {
    public String A00;
    public String A01;
    public String A02;
    public String A03;
    public boolean A04;

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof JAR) {
                JAR jar = (JAR) obj;
                if (!C24750yX.areEqual(this.A03, jar.A03) || !C24750yX.areEqual(this.A00, jar.A00) || !C24750yX.areEqual(this.A02, jar.A02) || !C24750yX.areEqual(this.A01, jar.A01) || this.A04 != jar.A04) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        return AbstractC93734aB.A00((((AnonymousClass001.A04(this.A00, AbstractC93734aB.A03(this.A03)) + C18P.A05(this.A02)) * 31) + AbstractC93734aB.A04(this.A01)) * 31, this.A04);
    }

    public String toString() {
        StringBuilder sbA0k = AnonymousClass001.A0k();
        sbA0k.append("PersonaCreator(userId=");
        AbstractC36440HSv.A1G(sbA0k, this.A03);
        sbA0k.append(this.A00);
        sbA0k.append(", profileUrl=");
        sbA0k.append(this.A02);
        sbA0k.append(", profilePictureUrl=");
        sbA0k.append(this.A01);
        sbA0k.append(", isVerified=");
        return AbstractC36440HSv.A0i(sbA0k, this.A04);
    }
}
