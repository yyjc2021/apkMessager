package p000X;

import com.facebook.auth.usersession.FbUserSession;
import java.util.Arrays;
import java.util.List;

/* renamed from: X.J8e, reason: case insensitive filesystem */
/* loaded from: classes8.dex */
public final class C40284J8e {
    public int A00;
    public FbUserSession A01;
    public JNQ A02;
    public String A03;
    public List A04;

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj != null && (obj instanceof C40284J8e)) {
                C40284J8e c40284J8e = (C40284J8e) obj;
                if (C24750yX.areEqual(this.A03, c40284J8e.A03)) {
                    FbUserSession fbUserSession = this.A01;
                    FbUserSession fbUserSession2 = c40284J8e.A01;
                    if (fbUserSession != null) {
                        if (fbUserSession.equals(fbUserSession2)) {
                        }
                    } else if (fbUserSession2 != null) {
                        return false;
                    }
                    if (this.A00 == c40284J8e.A00) {
                        List list = this.A04;
                        List list2 = c40284J8e.A04;
                        if (list != null) {
                            if (!list.equals(list2)) {
                                return false;
                            }
                        } else if (list2 != null) {
                            return false;
                        }
                        JNQ jnq = this.A02;
                        JNQ jnq2 = c40284J8e.A02;
                        if (jnq != null) {
                            if (!jnq.equals(jnq2)) {
                                return false;
                            }
                        } else if (jnq2 != null) {
                            return false;
                        }
                    }
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        return Arrays.hashCode(new Object[]{this.A03, this.A01, Integer.valueOf(this.A00), this.A04, this.A02, getClass()});
    }
}
