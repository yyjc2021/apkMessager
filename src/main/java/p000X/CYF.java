package p000X;

import com.facebook.auth.usersession.FbUserSession;

/* loaded from: classes6.dex */
public final class CYF {
    public FbUserSession A00;
    public String A01;

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj != null && (obj instanceof CYF)) {
                CYF cyf = (CYF) obj;
                if (C24750yX.areEqual(this.A01, cyf.A01)) {
                    FbUserSession fbUserSession = this.A00;
                    FbUserSession fbUserSession2 = cyf.A00;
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
        return AbstractC165637oT.A07(this, this.A01, this.A00, null);
    }
}
