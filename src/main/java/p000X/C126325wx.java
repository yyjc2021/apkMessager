package p000X;

import com.facebook.auth.usersession.FbUserSession;
import com.facebook.auth.usersession.manager.FbUserSessionImpl;
import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.user.model.User;
import com.google.common.base.Objects;
import java.util.Iterator;

/* renamed from: X.5wx */
/* loaded from: classes4.dex */
public final class C126325wx {
    public final C273418w A01 = C273518x.A00(68228);
    public final C273418w A00 = C273518x.A00(67762);

    public static final String A00(AbstractC38141kx abstractC38141kx) {
        C24750yX.A0G(abstractC38141kx, 0);
        return C0FA.A0J(abstractC38141kx.A0G("message"), null);
    }

    public static final boolean A01(AbstractC38141kx abstractC38141kx, String str) {
        String strA0r;
        return (!abstractC38141kx.A0d(str) || (strA0r = AbstractC93754aD.A0r(abstractC38141kx, str)) == null || strA0r.length() == 0) ? false : true;
    }

    public final ThreadKey A02(FbUserSession fbUserSession, AbstractC38141kx abstractC38141kx) throws NumberFormatException {
        Object next;
        C24750yX.A0G(fbUserSession, 1);
        if (A01(abstractC38141kx, "gti")) {
            String strA0r = AbstractC93754aD.A0r(abstractC38141kx, "gti");
            return ThreadKey.A0A(strA0r != null ? Long.parseLong(strA0r) : 0L);
        }
        Iterator it = C7W8.A00.iterator();
        while (true) {
            if (!it.hasNext()) {
                next = null;
                break;
            }
            next = it.next();
            if (A01(abstractC38141kx, (String) next)) {
                break;
            }
        }
        String str = (String) next;
        if (str == null) {
            return null;
        }
        long j = Long.parseLong(((FbUserSessionImpl) fbUserSession).A02);
        String strA0r2 = AbstractC93754aD.A0r(abstractC38141kx, str);
        long j2 = strA0r2 != null ? Long.parseLong(strA0r2) : 0L;
        return ((C34781ei) C273418w.A0D(this.A00)).A1T(String.valueOf(j2)) ? ThreadKey.A0K(j2, j) : ThreadKey.A0N(j2, j);
    }

    public final boolean A03(FbUserSession fbUserSession, AbstractC38141kx abstractC38141kx, String str) {
        C24750yX.A0G(fbUserSession, 0);
        User user = (User) AbstractC272018e.A05(66265);
        if (user == null) {
            return false;
        }
        String strA0J = C0FA.A0J(abstractC38141kx.A0G("adm_id"), null);
        Object objA05 = AbstractC272018e.A05(66266);
        C0M4 c0m4 = this.A01.A00;
        c0m4.get();
        boolean z = C469524r.A01(fbUserSession) && (Objects.equal(objA05, strA0J) || Objects.equal(objA05, str));
        boolean zEqual = Objects.equal(str, user.A17);
        c0m4.get();
        return C469524r.A01(fbUserSession) && !zEqual && z;
    }
}
