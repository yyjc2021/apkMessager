package p000X;

import com.facebook.auth.usersession.FbUserSession;
import com.facebook.presence.DefaultPresenceManager;
import com.facebook.user.model.UserKey;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.Executor;

/* renamed from: X.624 */
/* loaded from: classes4.dex */
public final class AnonymousClass624 extends C7M2 {
    public FbUserSession A00;
    public C273418w A01;
    public C9TX A02;
    public HOW A03;
    public InterfaceC112105Nb A04;
    public List A05;
    public Executor A06;

    public static final void A00(AnonymousClass624 anonymousClass624, List list) {
        AbstractC156327Us.A00();
        Iterator it = AbstractC12100Xa.A0z(anonymousClass624.A05, AbstractC12100Xa.A0x(list)).iterator();
        while (it.hasNext()) {
            long jA07 = AnonymousClass001.A07(it.next());
            ((C46M) C273418w.A0D(anonymousClass624.A01)).CpB(anonymousClass624.A02, AbstractC93744aC.A0P(jA07));
        }
        Iterator it2 = AbstractC12100Xa.A0z(list, AbstractC12100Xa.A0x(anonymousClass624.A05)).iterator();
        while (it2.hasNext()) {
            UserKey userKeyA0P = AbstractC93744aC.A0P(AnonymousClass001.A07(it2.next()));
            ((C46M) C273418w.A0D(anonymousClass624.A01)).A6w(anonymousClass624.A02, userKeyA0P);
            C46M c46m = (C46M) C273418w.A0D(anonymousClass624.A01);
            C24750yX.A0F(userKeyA0P);
            c46m.A7S(userKeyA0P);
        }
        anonymousClass624.A05 = list;
    }

    public final C1278960s A0C() {
        Object next;
        AbstractC156327Us.A00();
        List list = this.A05;
        ArrayList arrayListA1R = AnonymousClass177.A1R(list);
        Iterator it = list.iterator();
        while (it.hasNext()) {
            C56K c56kB6u = ((DefaultPresenceManager) ((C46M) C273418w.A0D(this.A01))).B6u(AbstractC93744aC.A0P(AnonymousClass001.A07(it.next())), -1);
            arrayListA1R.add(new C1278960s(C18O.A1W(c56kB6u.A06, C0RG.A00), c56kB6u.A03));
        }
        if (!(arrayListA1R instanceof Collection) || !arrayListA1R.isEmpty()) {
            Iterator it2 = arrayListA1R.iterator();
            while (it2.hasNext()) {
                if (((C1278960s) it2.next()).A01) {
                    return AbstractC142986mN.A01;
                }
            }
        }
        Iterator it3 = arrayListA1R.iterator();
        if (it3.hasNext()) {
            next = it3.next();
            if (it3.hasNext()) {
                long j = ((C1278960s) next).A00;
                do {
                    Object next2 = it3.next();
                    long j2 = ((C1278960s) next2).A00;
                    if (j < j2) {
                        next = next2;
                        j = j2;
                    }
                } while (it3.hasNext());
            }
        } else {
            next = null;
        }
        C1278960s c1278960s = (C1278960s) next;
        return c1278960s == null ? AbstractC142986mN.A00 : c1278960s;
    }

    @Override // p000X.InterfaceC163107ju
    public void CrH(int i) {
        this.A04.CrH(i);
    }
}
