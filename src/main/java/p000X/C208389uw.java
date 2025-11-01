package p000X;

import com.facebook.auth.usersession.FbUserSession;
import java.util.Iterator;
import java.util.List;

/* renamed from: X.9uw */
/* loaded from: classes5.dex */
public final class C208389uw {
    public final C51012Nm A00(FbUserSession fbUserSession, long j) {
        Object next;
        Iterator it = ((List) ((C50962Nh) C1C7.A05(fbUserSession, 68548)).A00.getValue()).iterator();
        while (true) {
            if (!it.hasNext()) {
                next = null;
                break;
            }
            next = it.next();
            C51012Nm c51012Nm = (C51012Nm) next;
            C21j c21j = c51012Nm.A04;
            if (c21j == C21j.A0O || (c21j == C21j.A0N && C18N.A1X(C1CO.A03(), 72339781980982162L))) {
                if (c51012Nm.A05 == EnumC79923nS.A06 && c51012Nm.A03 == j) {
                    AbstractC272018e.A05(68547);
                    if (!((InterfaceC056402f) new C182778iv(fbUserSession).A01.getValue()).contains(AbstractC204179mc.A00(c21j.toString(), String.valueOf(j)))) {
                        break;
                    }
                }
            }
        }
        return (C51012Nm) next;
    }
}
