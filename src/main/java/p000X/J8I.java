package p000X;

import com.facebook.auth.usersession.FbUserSession;

/* loaded from: classes8.dex */
public final class J8I {
    public FbUserSession A00;
    public String A01;

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj != null && (obj instanceof J8I)) {
                J8I j8i = (J8I) obj;
                if (C24750yX.areEqual(this.A01, j8i.A01)) {
                    FbUserSession fbUserSession = this.A00;
                    FbUserSession fbUserSession2 = j8i.A00;
                    if (fbUserSession != null) {
                        if (!fbUserSession.equals(fbUserSession2)) {
                        }
                    } else if (fbUserSession2 != null) {
                        return false;
                    }
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        return AbstractC165637oT.A06(this, this.A01, this.A00);
    }
}
