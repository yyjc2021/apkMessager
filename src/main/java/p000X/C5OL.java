package p000X;

import com.facebook.auth.usersession.FbUserSession;
import com.facebook.presence.DefaultPresenceManager;
import com.facebook.user.model.UserKey;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.Executor;

/* renamed from: X.5OL, reason: invalid class name */
/* loaded from: classes4.dex */
public final class C5OL extends C7M2 {
    public List A00;
    public final C273418w A01;
    public final HOW A02;
    public final InterfaceC112105Nb A03;
    public final Executor A04;
    public final FbUserSession A05;
    public final C145516qp A06;

    public C5OL(FbUserSession fbUserSession, InterfaceC112105Nb interfaceC112105Nb) {
        C24750yX.A0G(fbUserSession, 1);
        C24750yX.A0G(interfaceC112105Nb, 2);
        this.A05 = fbUserSession;
        this.A03 = interfaceC112105Nb;
        this.A01 = C273318u.A00(65924);
        this.A04 = AbstractC29461Jl.A01();
        this.A00 = C17700kr.A00;
        this.A02 = new C187278rV(this, 2);
        this.A06 = new C145516qp(this);
    }

    public static final void A00(C5OL c5ol, List list) {
        Long lValueOf;
        AbstractC145686r6.A00();
        Iterator it = AbstractC12100Xa.A0z(c5ol.A00, list).iterator();
        while (it.hasNext()) {
            long jLongValue = ((Number) it.next()).longValue();
            DefaultPresenceManager defaultPresenceManager = (DefaultPresenceManager) c5ol.A01.A00.get();
            C145516qp c145516qp = c5ol.A06;
            C24750yX.A0G(c145516qp, 1);
            C4G6 c4g6 = defaultPresenceManager.A0q;
            synchronized (c4g6) {
                c4g6.remove(Long.valueOf(jLongValue), c145516qp);
            }
        }
        Iterator it2 = AbstractC12100Xa.A0z(list, c5ol.A00).iterator();
        while (it2.hasNext()) {
            long jLongValue2 = ((Number) it2.next()).longValue();
            C0M4 c0m4 = c5ol.A01.A00;
            DefaultPresenceManager defaultPresenceManager2 = (DefaultPresenceManager) c0m4.get();
            C145516qp c145516qp2 = c5ol.A06;
            C24750yX.A0G(c145516qp2, 1);
            C4G6 c4g62 = defaultPresenceManager2.A0q;
            synchronized (c4g62) {
                lValueOf = Long.valueOf(jLongValue2);
                c4g62.Cjv(lValueOf, c145516qp2);
            }
            DefaultPresenceManager defaultPresenceManager3 = (DefaultPresenceManager) c0m4.get();
            UserKey userKey = (UserKey) defaultPresenceManager3.A0k.A00.get(lValueOf);
            if (userKey != null) {
                defaultPresenceManager3.A7S(userKey);
            }
        }
        c5ol.A00 = list;
    }

    public final C1278960s A0C() {
        Object next;
        C1278960s c1278960s;
        Object obj;
        C51262Oq c51262Oq;
        AbstractC145686r6.A00();
        List list = this.A00;
        ArrayList arrayList = new ArrayList(AnonymousClass177.A1Q(list, 10));
        Iterator it = list.iterator();
        while (it.hasNext()) {
            long jLongValue = ((Number) it.next()).longValue();
            DefaultPresenceManager defaultPresenceManager = (DefaultPresenceManager) this.A01.A00.get();
            if (!DefaultPresenceManager.A0U(defaultPresenceManager) || (obj = defaultPresenceManager.A0k.A00.get(Long.valueOf(jLongValue))) == null || obj.equals(defaultPresenceManager.A0S.A00.get()) || (c51262Oq = (C51262Oq) defaultPresenceManager.A0x.get(obj)) == null) {
                c1278960s = AbstractC142986mN.A00;
            } else {
                long j = c51262Oq.A03;
                c1278960s = new C1278960s(c51262Oq.A08, j != -1 ? 1000 * j : -1L);
            }
            arrayList.add(c1278960s);
        }
        if (!(arrayList instanceof Collection) || !arrayList.isEmpty()) {
            Iterator it2 = arrayList.iterator();
            while (it2.hasNext()) {
                if (((C1278960s) it2.next()).A01) {
                    return AbstractC142986mN.A01;
                }
            }
        }
        Iterator it3 = arrayList.iterator();
        if (it3.hasNext()) {
            next = it3.next();
            if (it3.hasNext()) {
                long j2 = ((C1278960s) next).A00;
                do {
                    Object next2 = it3.next();
                    long j3 = ((C1278960s) next2).A00;
                    if (j2 < j3) {
                        next = next2;
                        j2 = j3;
                    }
                } while (it3.hasNext());
            }
        } else {
            next = null;
        }
        C1278960s c1278960s2 = (C1278960s) next;
        return c1278960s2 == null ? AbstractC142986mN.A00 : c1278960s2;
    }

    @Override // p000X.InterfaceC163107ju
    public void CrH(int i) {
        this.A03.CrH(i);
    }
}
