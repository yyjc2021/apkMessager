package p000X;

import com.facebook.auth.usersession.FbUserSession;

/* renamed from: X.9h7, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes5.dex */
public final class C201409h7 {
    public FbUserSession A00;
    public C137236bs A01;
    public String A02;

    /* JADX WARN: Code restructure failed: missing block: B:13:0x0020, code lost:
    
        if (r1.equals(r0) == false) goto L14;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj != null && (obj instanceof C201409h7)) {
                C201409h7 c201409h7 = (C201409h7) obj;
                if (C24750yX.areEqual(this.A02, c201409h7.A02)) {
                    FbUserSession fbUserSession = this.A00;
                    FbUserSession fbUserSession2 = c201409h7.A00;
                    if (fbUserSession == null) {
                        if (fbUserSession2 != null) {
                            return false;
                        }
                    }
                    C137236bs c137236bs = this.A01;
                    C137236bs c137236bs2 = c201409h7.A01;
                    if (c137236bs != null) {
                        if (!c137236bs.equals(c137236bs2)) {
                            return false;
                        }
                    } else if (c137236bs2 != null) {
                        return false;
                    }
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        return AbstractC165637oT.A07(this, this.A02, this.A00, this.A01);
    }
}
