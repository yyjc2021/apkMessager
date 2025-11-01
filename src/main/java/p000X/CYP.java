package p000X;

import com.facebook.auth.usersession.FbUserSession;

/* loaded from: classes6.dex */
public final class CYP {
    public int A00;
    public FbUserSession A01;
    public String A02;

    /* JADX WARN: Code restructure failed: missing block: B:13:0x0020, code lost:
    
        if (r1.equals(r0) == false) goto L14;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj != null && (obj instanceof CYP)) {
                CYP cyp = (CYP) obj;
                if (C24750yX.areEqual(this.A02, cyp.A02)) {
                    FbUserSession fbUserSession = this.A01;
                    FbUserSession fbUserSession2 = cyp.A01;
                    if (fbUserSession == null) {
                        if (fbUserSession2 != null) {
                            return false;
                        }
                    }
                    if (this.A00 != cyp.A00) {
                        return false;
                    }
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        return AbstractC165637oT.A07(this, this.A02, this.A01, Integer.valueOf(this.A00));
    }
}
