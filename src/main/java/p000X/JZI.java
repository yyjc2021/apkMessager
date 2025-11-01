package p000X;

import android.net.Uri;

/* loaded from: classes8.dex */
public final class JZI {
    public final Uri A00;
    public final C41767JnC A01;
    public final String A02;
    public final String A03;

    public JZI(Uri uri, C41767JnC c41767JnC, String str, String str2) {
        this.A02 = str;
        this.A03 = str2;
        this.A00 = uri;
        this.A01 = c41767JnC;
    }

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof JZI) {
                JZI jzi = (JZI) obj;
                if (!C24750yX.areEqual(this.A02, jzi.A02) || !C24750yX.areEqual(this.A03, jzi.A03) || !C24750yX.areEqual(this.A00, jzi.A00) || !C24750yX.areEqual(this.A01, jzi.A01)) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        return (((((C18P.A05(this.A02) * 31) + C18P.A05(this.A03)) * 31) + AnonymousClass001.A00(this.A00)) * 31) + AbstractC93734aB.A02(this.A01);
    }

    public String toString() {
        StringBuilder sbA0k = AnonymousClass001.A0k();
        sbA0k.append("RichResponseMediaSource(displayName=");
        sbA0k.append(this.A02);
        sbA0k.append(", subtitle=");
        sbA0k.append(this.A03);
        sbA0k.append(", uri=");
        sbA0k.append(this.A00);
        sbA0k.append(", favicon=");
        return AnonymousClass001.A0a(this.A01, sbA0k);
    }
}
