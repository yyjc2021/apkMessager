package p000X;

import com.facebook.auth.usersession.FbUserSession;

/* renamed from: X.9hF, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes5.dex */
public final class C201469hF {
    public FbUserSession A00;
    public C5NW A01;
    public C142566lf A02;
    public String A03;

    /* JADX WARN: Code restructure failed: missing block: B:13:0x0020, code lost:
    
        if (r1.equals(r0) == false) goto L14;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj != null && (obj instanceof C201469hF)) {
                C201469hF c201469hF = (C201469hF) obj;
                if (C24750yX.areEqual(this.A03, c201469hF.A03)) {
                    FbUserSession fbUserSession = this.A00;
                    FbUserSession fbUserSession2 = c201469hF.A00;
                    if (fbUserSession == null) {
                        if (fbUserSession2 != null) {
                            return false;
                        }
                    }
                    C142566lf c142566lf = this.A02;
                    C142566lf c142566lf2 = c201469hF.A02;
                    if (c142566lf != null) {
                        if (!c142566lf.equals(c142566lf2)) {
                            return false;
                        }
                    } else if (c142566lf2 != null) {
                        return false;
                    }
                    C5NW c5nw = this.A01;
                    C5NW c5nw2 = c201469hF.A01;
                    if (c5nw != null) {
                        if (!c5nw.equals(c5nw2)) {
                            return false;
                        }
                    } else if (c5nw2 != null) {
                        return false;
                    }
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        return AbstractC165637oT.A08(this, this.A03, this.A00, this.A02, this.A01);
    }
}
