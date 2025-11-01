package p000X;

import android.content.Context;
import com.facebook.auth.usersession.FbUserSession;

/* renamed from: X.7Ap, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes4.dex */
public abstract class AbstractC152327Ap {
    public C120195lY A00(Context context, FbUserSession fbUserSession) {
        C24750yX.A0G(context, 0);
        return C120185lX.A00.A01(context, C1CL.A02(fbUserSession), ((C120125lQ) this).A00);
    }

    public boolean equals(Object obj) {
        if (!(obj instanceof AbstractC152327Ap)) {
            return false;
        }
        AbstractC152327Ap abstractC152327Ap = (AbstractC152327Ap) obj;
        return hashCode() == abstractC152327Ap.hashCode() && C24750yX.areEqual(((C120125lQ) this).A01, ((C120125lQ) abstractC152327Ap).A01);
    }

    public int hashCode() {
        return ((C120125lQ) this).A01.hashCode();
    }
}
