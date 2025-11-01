package p000X;

import com.facebook.auth.usersession.FbUserSession;
import java.lang.ref.Reference;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Set;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Future;
import java.util.concurrent.atomic.AtomicInteger;

/* loaded from: classes9.dex */
public final class NLW {
    public static final AtomicInteger A08 = AbstractC36437HSs.A16();
    public final C273418w A00 = AbstractC93734aB.A0W();
    public final C273418w A01 = AbstractC165607oQ.A0O();
    public final C273418w A04 = AbstractC165607oQ.A0L();
    public final C273418w A02 = C273318u.A00(101392);
    public final ExecutorService A07 = (ExecutorService) C272118f.A01(16423);
    public final C273418w A05 = C273518x.A00(67657);
    public final C273418w A03 = C273518x.A00(131493);
    public final Set A06 = AnonymousClass001.A0x();

    private final void A00(FbUserSession fbUserSession, List list, Set set, ExecutorService executorService, boolean z) {
        for (Object obj : set) {
            if (obj != null) {
                if (list != null) {
                    Future futureSubmit = executorService.submit(new OHD(0, this, obj, fbUserSession, z));
                    C24750yX.A0C(futureSubmit);
                    list.add(futureSubmit);
                } else {
                    executorService.submit(new OHD(1, this, obj, fbUserSession, z));
                }
            }
        }
    }

    public final void A01(C48087MtP c48087MtP, FbUserSession fbUserSession, boolean z) throws Throwable {
        boolean z2;
        List listA0t;
        C24750yX.A0G(fbUserSession, 0);
        C273418w.A07(this.A00).A00();
        if (z && c48087MtP != null && ((C84003vK) C273418w.A0D(this.A03)).A00) {
            z2 = true;
            listA0t = c48087MtP.A02;
            C24750yX.A0C(listA0t);
        } else {
            z2 = false;
            listA0t = AnonymousClass001.A0t();
        }
        ExecutorService executorService = this.A07;
        HashSet hashSetA0x = AnonymousClass001.A0x();
        Iterator it = this.A06.iterator();
        while (it.hasNext()) {
            Object obj = ((Reference) it.next()).get();
            if (obj != null) {
                hashSetA0x.add(obj);
            } else {
                it.remove();
            }
        }
        C0M4 c0m4 = this.A05.A00;
        C29561Jx c29561Jx = (C29561Jx) c0m4.get();
        HashSet hashSetA0x2 = AnonymousClass001.A0x();
        hashSetA0x2.addAll(c29561Jx.A01);
        hashSetA0x2.addAll(c29561Jx.A03);
        C29561Jx c29561Jx2 = (C29561Jx) c0m4.get();
        HashSet hashSetA0x3 = AnonymousClass001.A0x();
        hashSetA0x3.addAll(c29561Jx2.A00);
        hashSetA0x3.addAll(c29561Jx2.A02);
        if (z) {
            A00(fbUserSession, null, hashSetA0x3, executorService, z);
        } else {
            hashSetA0x2.addAll(hashSetA0x3);
        }
        hashSetA0x2.size();
        A00(fbUserSession, listA0t, hashSetA0x2, executorService, z);
        A00(fbUserSession, listA0t, hashSetA0x, executorService, z);
        C29561Jx c29561Jx3 = (C29561Jx) c0m4.get();
        c29561Jx3.A03.clear();
        c29561Jx3.A02.clear();
        if (!z2) {
            ((NEY) C273418w.A0D(this.A02)).A01(listA0t);
        }
        hashSetA0x.size();
    }
}
