package com.facebook.storage.analytics;

import android.os.FileObserver;
import com.facebook.auth.usersession.FbUserSession;
import java.util.Iterator;
import java.util.Map;
import java.util.Set;
import p000X.AbstractC29061Hl;
import p000X.AbstractC44813L6s;
import p000X.AbstractC93734aB;
import p000X.AbstractC93744aC;
import p000X.AnonymousClass001;
import p000X.C18N;
import p000X.C18O;
import p000X.C18P;
import p000X.C24750yX;
import p000X.C273318u;
import p000X.C273418w;
import p000X.C28061Ce;
import p000X.C47851MpM;
import p000X.C47982MrX;
import p000X.C48169MvB;
import p000X.LI8;
import p000X.MTV;
import redex.C$StoreFenceHelper;

/* loaded from: classes9.dex */
public final class FBFileMonitorScheduler {
    public final C273418w A00 = C273318u.A00(131725);
    public final C273418w A01 = AbstractC93734aB.A0b();

    public final void A00() {
        long jA0B = C18N.A0B(AbstractC93744aC.A0L(this.A01), 36592584491271176L);
        FbUserSession fbUserSessionA0K = C18P.A0K();
        C48169MvB c48169MvB = (C48169MvB) AbstractC29061Hl.A06(fbUserSessionA0K, 131726);
        C47851MpM c47851MpM = (C47851MpM) AbstractC29061Hl.A06(fbUserSessionA0K, 131727);
        C47982MrX c47982MrX = (C47982MrX) C273418w.A0D(this.A00);
        C24750yX.A0I(c48169MvB, c47982MrX);
        MTV mtv = new MTV();
        mtv.A02 = c48169MvB;
        mtv.A01 = c47982MrX;
        mtv.A00 = (int) jA0B;
        mtv.A03 = AnonymousClass001.A0w();
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        c47851MpM.A00 = mtv;
        C28061Ce c28061Ce = C48169MvB.A06;
        Set setA0n = AbstractC44813L6s.A0n(c48169MvB.A04);
        if (setA0n != null) {
            Iterator it = setA0n.iterator();
            while (it.hasNext()) {
                String strA0h = AnonymousClass001.A0h(it);
                if (strA0h != null && AnonymousClass001.A1V(strA0h)) {
                    Map map = mtv.A03;
                    if (!map.containsKey(strA0h)) {
                        map.put(strA0h, new LI8(mtv.A01, strA0h, mtv.A00));
                    }
                }
            }
        }
        Iterator itA0u = C18O.A0u(mtv.A03);
        while (itA0u.hasNext()) {
            ((FileObserver) itA0u.next()).startWatching();
        }
    }
}
