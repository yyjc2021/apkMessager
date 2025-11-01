package p000X;

import com.facebook.auth.usersession.FbUserSession;

/* renamed from: X.9h4, reason: invalid class name */
/* loaded from: classes5.dex */
public final class C9h4 {
    public FbUserSession A00;
    public String A01;

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj != null && (obj instanceof C9h4)) {
                C9h4 c9h4 = (C9h4) obj;
                if (C24750yX.areEqual(this.A01, c9h4.A01)) {
                    FbUserSession fbUserSession = this.A00;
                    FbUserSession fbUserSession2 = c9h4.A00;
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
