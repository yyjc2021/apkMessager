package p000X;

import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.model.threads.ThreadSummary;
import com.facebook.user.model.User;
import java.util.Iterator;
import java.util.Set;
import java.util.concurrent.CopyOnWriteArraySet;

/* renamed from: X.8IH */
/* loaded from: classes5.dex */
public final class C8IH {
    public Boolean A00;
    public final C273418w A01;
    public final C273418w A02;
    public final C273418w A03;
    public final Set A04;
    public final FbUserSession A05;

    public C8IH(FbUserSession fbUserSession) {
        C24750yX.A0G(fbUserSession, 1);
        this.A05 = fbUserSession;
        this.A03 = AbstractC29061Hl.A02(fbUserSession, 65713);
        this.A02 = C273318u.A00(66265);
        this.A01 = AbstractC29061Hl.A02(fbUserSession, 67894);
        this.A04 = new CopyOnWriteArraySet();
    }

    public void A00(boolean z) {
        this.A00 = Boolean.valueOf(!z);
        Iterator it = this.A04.iterator();
        while (it.hasNext()) {
            ((InterfaceC21967AdQ) it.next()).C7S(A01());
        }
    }

    public boolean A01() {
        ThreadSummary threadSummary = ((C40531pn) ((C49W) this.A03.A00.get())).A06;
        User user = (User) this.A02.A00.get();
        return (AbstractC125395vI.A03(threadSummary, user != null ? user.A17 : null) && !C18O.A1Y(this.A00, true)) || C24750yX.areEqual(this.A00, false);
    }

    public boolean A02() {
        if (!((C8IE) C273418w.A0D(this.A01)).A0D) {
            return false;
        }
        ThreadSummary threadSummary = AbstractC165637oT.A0m(this.A03).A06;
        User user = (User) C273418w.A0D(this.A02);
        return AbstractC125395vI.A01(threadSummary, user != null ? user.A17 : null) && this.A00 == null;
    }
}
