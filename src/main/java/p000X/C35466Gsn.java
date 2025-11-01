package p000X;

import android.content.Context;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.common.callercontext.CallerContext;
import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.msys.mca.MailboxFutureImpl;
import com.google.common.collect.ImmutableList;
import com.google.common.util.concurrent.ListenableFuture;
import com.google.common.util.concurrent.SettableFuture;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.concurrent.Executor;
import redex.C$StoreFenceHelper;

/* renamed from: X.Gsn, reason: case insensitive filesystem */
/* loaded from: classes7.dex */
public final class C35466Gsn implements InterfaceC36318HNt {
    public final Context A00;
    public final FbUserSession A01;
    public final C273418w A02 = ECG.A0L();

    public C35466Gsn(FbUserSession fbUserSession, Context context) {
        this.A00 = context;
        this.A01 = fbUserSession;
    }

    @Override // p000X.InterfaceC36318HNt
    public ListenableFuture BSh(CallerContext callerContext, ImmutableList immutableList, Executor executor, boolean z) {
        String strA00;
        ListenableFuture listenableFutureA0o;
        ListenableFuture listenableFutureA0o2;
        int iA04 = AbstractC93754aD.A04(immutableList, executor, 0);
        C0QV c0qvA11 = AbstractC12100Xa.A11(immutableList);
        int iA00 = C03S.A00(AnonymousClass177.A1Q(c0qvA11, 10));
        if (iA00 < 16) {
            iA00 = 16;
        }
        LinkedHashMap linkedHashMap = new LinkedHashMap(iA00);
        Iterator it = c0qvA11.iterator();
        while (it.hasNext()) {
            C0BU c0bu = (C0BU) it.next();
            C18N.A1N(AbstractC165617oR.A0j((ThreadKey) c0bu.A01), linkedHashMap, c0bu.A00);
        }
        LinkedHashMap linkedHashMapA10 = C18N.A10();
        Iterator<E> it2 = immutableList.iterator();
        while (true) {
            boolean zHasNext = it2.hasNext();
            strA00 = AnonymousClass000.A00(234);
            if (!zHasNext) {
                break;
            }
            Object next = it2.next();
            if (ThreadKey.A0a((ThreadKey) next)) {
                strA00 = "community";
            }
            ((List) AbstractC22361AkM.A0n(strA00, linkedHashMapA10)).add(next);
        }
        List list = (List) linkedHashMapA10.get("community");
        if (list != null) {
            int iA002 = C03S.A00(AnonymousClass177.A1Q(list, 10));
            if (iA002 < 16) {
                iA002 = 16;
            }
            LinkedHashMap linkedHashMap2 = new LinkedHashMap(iA002);
            for (Object obj : list) {
                linkedHashMap2.put(AbstractC165607oQ.A12((ThreadKey) obj), obj);
            }
            ArrayList arrayListA1S = AnonymousClass177.A1S(list);
            Iterator it3 = list.iterator();
            while (it3.hasNext()) {
                C18N.A1R(arrayListA1S, ECF.A0m(it3).A04);
            }
            SettableFuture settableFutureA0f = C18N.A0f();
            C52742Wq c52742Wq = (C52742Wq) AbstractC29061Hl.A04(this.A00, this.A01, 65699);
            EDN edn = new EDN(30, linkedHashMap2, settableFutureA0f, this);
            InterfaceExecutorC879147r interfaceExecutorC879147rA0P = C18N.A0P(c52742Wq, 0);
            MailboxFutureImpl mailboxFutureImplA06 = AbstractC62092re.A06(interfaceExecutorC879147rA0P, edn);
            C18P.A1A(mailboxFutureImplA06, interfaceExecutorC879147rA0P, new EDN(c52742Wq, mailboxFutureImplA06, arrayListA1S, 7), false);
            listenableFutureA0o = C2AA.A02(ECW.A01(C36244HKu.A00, 51), settableFutureA0f, executor);
        } else {
            listenableFutureA0o = ECH.A0o();
        }
        Collection collection = (Collection) linkedHashMapA10.get(strA00);
        if (collection != null) {
            FWz fWz = (FWz) AbstractC29061Hl.A04(this.A00, this.A01, 99301);
            ImmutableList immutableListA0d = C18N.A0d(collection);
            C33751Fv0 c33751Fv0 = fWz.A02;
            C0M4 c0m4 = fWz.A01;
            Object objA01 = C272118f.A01(67386);
            C2BG c2bg = C2BG.A00;
            CallerContext.A0B("OpFetchThreadSummaries");
            AbstractC22360AkL.A0x(1, iA04, c33751Fv0, c0m4, objA01);
            C24750yX.A0G(c2bg, 6);
            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
            ListenableFuture listenableFutureA00 = C33751Fv0.A00(callerContext, c33751Fv0, immutableListA0d);
            if (!c2bg.equals(c2bg)) {
                listenableFutureA00 = AbstractC33076FjY.A00(c2bg, listenableFutureA00);
            }
            listenableFutureA0o2 = AbstractC48372Be.A00(c0m4, listenableFutureA00, "OpFetchThreadSummaries failed", "OpFetchThreadSummaries failed", new C36188HIk(objA01, iA04));
        } else {
            listenableFutureA0o2 = ECH.A0o();
        }
        return C2AA.A00(new EL1(new C22538AnI(44, C18N.A0f(), linkedHashMap), 11), C1E6.A02(listenableFutureA0o, listenableFutureA0o2), executor);
    }
}
