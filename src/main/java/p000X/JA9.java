package p000X;

import java.util.List;

/* loaded from: classes8.dex */
public final class JA9 {
    public String A00;
    public String A01;
    public String A02;
    public List A03;

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof JA9) {
                JA9 ja9 = (JA9) obj;
                if (!C24750yX.areEqual(this.A02, ja9.A02) || !C24750yX.areEqual(this.A03, ja9.A03) || !C24750yX.areEqual(this.A00, ja9.A00) || !C24750yX.areEqual(this.A01, ja9.A01)) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        return AbstractC93734aB.A05(this.A01, AnonymousClass001.A04(this.A00, AnonymousClass002.A03(this.A03, AbstractC93734aB.A03(this.A02))));
    }

    public String toString() {
        StringBuilder sbA0k = AnonymousClass001.A0k();
        sbA0k.append("UserLoginCredential(userId=");
        sbA0k.append(this.A02);
        sbA0k.append(", credentials=");
        sbA0k.append(this.A03);
        sbA0k.append(", displayName=");
        sbA0k.append(this.A00);
        sbA0k.append(", profilePictureUrl=");
        return AbstractC22360AkL.A0t(this.A01, sbA0k);
    }
}
