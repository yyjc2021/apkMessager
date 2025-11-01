package p000X;

import com.facebook.auth.usersession.FbUserSession;
import com.google.common.collect.ImmutableList;
import java.util.Collection;
import java.util.Iterator;

/* loaded from: classes7.dex */
public final class G6u {
    public final boolean A00(FbUserSession fbUserSession, ImmutableList immutableList) {
        C24750yX.A0G(fbUserSession, 0);
        if (C18N.A1X(C1CO.A08(), 36323912811828072L) && immutableList.size() < C18N.A08(C1CO.A08(), 36605387788590734L) && immutableList.size() > 1) {
            if (!(immutableList instanceof Collection) || !immutableList.isEmpty()) {
                Iterator<E> it = immutableList.iterator();
                while (it.hasNext()) {
                    if (!C18N.A0Z(it).A0r.A00(80)) {
                    }
                }
            }
            return true;
        }
        return false;
    }
}
