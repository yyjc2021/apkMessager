package p000X;

import com.facebook.auth.usersession.FbUserSession;

/* renamed from: X.Fg6, reason: case insensitive filesystem */
/* loaded from: classes7.dex */
public final class C32962Fg6 {
    public FbUserSession A00;

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj == null || !(obj instanceof C32962Fg6)) {
            return false;
        }
        return ((C32962Fg6) obj).A00.equals(this.A00);
    }

    public int hashCode() {
        return C18N.A07(this.A00, 527) + 17;
    }
}
