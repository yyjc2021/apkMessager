package p000X;

import android.content.Context;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.user.model.User;
import java.util.HashSet;

/* renamed from: X.GEs, reason: case insensitive filesystem */
/* loaded from: classes7.dex */
public abstract class AbstractC34249GEs {
    public static final C34219GDc A00(Context context) {
        HashSet hashSetA13 = ECH.A13(context, 0);
        String strA0u = ECH.A0u(context, 2132032980);
        return new C34219GDc(EnumC34131dQ.A6l, ECH.A0v(context, 2132032979), strA0u, AbstractC93764aE.A0e("icon", hashSetA13, hashSetA13), 7, false);
    }

    public static final boolean A01(FbUserSession fbUserSession, User user) {
        boolean zA0Q = C24750yX.A0Q(0, user, fbUserSession);
        if (!user.A0E() && user.A0r.A00(73)) {
            C272118f.A01(147787);
            if (C18N.A1X(C1CO.A08(), 36314665748079253L)) {
                return zA0Q;
            }
        }
        return false;
    }
}
