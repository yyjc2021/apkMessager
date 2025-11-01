package p000X;

import com.facebook.auth.usersession.FbUserSession;
import com.facebook.user.model.UserKey;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;

/* renamed from: X.6qe */
/* loaded from: classes4.dex */
public final class C145406qe implements InterfaceC22080AfG {
    public final C273418w A00 = C273518x.A00(65608);
    public final C273418w A02 = C273318u.A00(67607);
    public final C273418w A01 = C273318u.A00(67606);

    /* JADX WARN: Removed duplicated region for block: B:54:0x001b  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final EnumC51172Oe A00(List list, int i) {
        C24750yX.A0G(list, 1);
        if (i == 1 || i == 2) {
            if (!(list instanceof Collection) || !list.isEmpty()) {
                Iterator it = list.iterator();
                while (it.hasNext()) {
                    UserKey userKey = ((C5W0) it.next()).A03;
                    if (userKey != null && ((C46M) this.A00.A00.get()).BcN(userKey)) {
                        return EnumC51172Oe.A01;
                    }
                }
            }
        } else {
            if (i == 7 || i == 8) {
                return EnumC51172Oe.A0f;
            }
            if (i == 15 || i == 16) {
            }
        }
        return EnumC51172Oe.A0T;
    }

    @Override // p000X.InterfaceC22080AfG
    public InterfaceC78183kB BJA(FbUserSession fbUserSession, EnumC51172Oe enumC51172Oe, String str, List list, int i) {
        return (str == null || !(AbstractC18130li.A0Q(str) ^ true)) ? ((C145856rN) this.A02.A00.get()).BJA(fbUserSession, enumC51172Oe, str, list, i) : ((C1732987e) C273418w.A0D(this.A01)).BJA(fbUserSession, enumC51172Oe, str, list, i);
    }
}
