package p000X;

import com.facebook.auth.usersession.FbUserSession;
import java.util.Collection;
import java.util.Iterator;
import java.util.Map;
import java.util.Set;

/* loaded from: classes6.dex */
public abstract class D9O {
    public static final boolean A00(FbUserSession fbUserSession, CharSequence charSequence, String str) {
        C24750yX.A0G(charSequence, 2);
        return A01(fbUserSession, str) && !A03(str, charSequence);
    }

    public static final boolean A01(FbUserSession fbUserSession, String str) {
        return C18N.A1X(C1CO.A0B(fbUserSession, 0), 36324419617969706L) && str != null;
    }

    public static final boolean A02(FbUserSession fbUserSession, String str, Map map) {
        if (!A01(fbUserSession, str)) {
            return !map.isEmpty();
        }
        Set setEntrySet = map.entrySet();
        if ((setEntrySet instanceof Collection) && setEntrySet.isEmpty()) {
            return false;
        }
        Iterator it = setEntrySet.iterator();
        while (it.hasNext()) {
            if (A03(str, ((C27378Ctr) C18P.A0g(it)).A07)) {
                return true;
            }
        }
        return false;
    }

    public static final boolean A03(String str, CharSequence charSequence) {
        if (str == null) {
            return false;
        }
        return AbstractC18130li.A0V(C24750yX.A04(charSequence.toString()), AbstractC93734aB.A1B(((C1D3) C272118f.A01(16469)).A04(), str), false);
    }
}
