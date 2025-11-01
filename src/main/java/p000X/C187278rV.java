package p000X;

import android.os.Handler;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.mobileconfig.factory.MobileConfigUnsafeContext;
import com.facebook.msys.mca.MailboxFutureImpl;
import com.facebook.xapp.messaging.capability.vector.Capabilities;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.ScheduledFuture;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicReference;
import kotlin.jvm.functions.Function1;

/* renamed from: X.8rV */
/* loaded from: classes5.dex */
public final class C187278rV implements HOW {

    /* renamed from: $t */
    public final int f485$t;
    public final Object A00;

    public C187278rV(Object obj, int i) {
        this.f485$t = i;
        this.A00 = obj;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v40, types: [X.6Bf] */
    /* JADX WARN: Type inference failed for: r1v13, types: [X.0kr] */
    /* JADX WARN: Type inference failed for: r1v14, types: [java.util.List] */
    /* JADX WARN: Type inference failed for: r1v16, types: [java.util.AbstractCollection, java.util.ArrayList] */
    /* JADX WARN: Type inference failed for: r1v18, types: [X.6Cy] */
    /* JADX WARN: Type inference failed for: r2v8, types: [X.7jO] */
    @Override // p000X.HOW
    public /* bridge */ /* synthetic */ void CHP(Object obj) {
        C5Nu c5Nu;
        AtomicReference atomicReference;
        Object obj2;
        C5OJ c5oj;
        ?? arrayList;
        List listA0C;
        C112415Ol c112415Ol;
        InterfaceC165077nI interfaceC165077nI;
        String strB31;
        ?? r2;
        switch (this.f485$t) {
            case 0:
                C112255Nq c112255Nq = (C112255Nq) obj;
                C24750yX.A0G(c112255Nq, 0);
                AnonymousClass782 anonymousClass782 = (AnonymousClass782) this.A00;
                C5O7 c5o7 = (C5O7) c112255Nq.A00.A04;
                if (c5o7 == null || (obj2 = c5o7.A04) == null || ((ECS) obj2).mResultSet.getCount() != 0) {
                    return;
                }
                C272118f.A01(100097);
                ThreadKey threadKey = anonymousClass782.A04;
                if (C41201r9.A05(threadKey)) {
                    ((C2S9) AbstractC29061Hl.A04(anonymousClass782.A02, anonymousClass782.A03, 65705)).A01(new C187208rO(anonymousClass782, 15), Integer.valueOf(ThreadKey.A00(threadKey.A06)), threadKey.A0x());
                    return;
                } else {
                    ((Handler) AbstractC272018e.A05(16396)).post(new RunnableC21502APe(anonymousClass782));
                    return;
                }
            case 1:
                final C112255Nq c112255Nq2 = (C112255Nq) obj;
                C24750yX.A0G(c112255Nq2, 0);
                final C78E c78e = (C78E) this.A00;
                final FbUserSession fbUserSession = c78e.A01;
                ScheduledFuture scheduledFuture = c78e.A00;
                if (scheduledFuture == null || scheduledFuture.getDelay(TimeUnit.MILLISECONDS) > 0) {
                    ScheduledFuture scheduledFuture2 = c78e.A00;
                    if (scheduledFuture2 != null) {
                        scheduledFuture2.cancel(false);
                    }
                    ScheduledExecutorService scheduledExecutorService = c78e.A08;
                    Runnable runnable = new Runnable() { // from class: X.78F
                        public static final String __redex_internal_original_name = "ProactiveWarningMsysThreadViewLifecycleHandler$onThreadUpdate$1";

                        @Override // java.lang.Runnable
                        public final void run() {
                            C78E c78e2 = c78e;
                            if (c78e2.A09.getAndSet(true)) {
                                return;
                            }
                            C168527uN c168527uN = (C168527uN) c78e2.A02.A00.get();
                            FbUserSession fbUserSession2 = fbUserSession;
                            C168537uO c168537uOA00 = c168527uN.A00(fbUserSession2, c78e2.A07.A00, c112255Nq2);
                            if (c168537uOA00 != null) {
                                C142886mD c142886mD = (C142886mD) c78e2.A04.A00.get();
                                C168547uP c168547uP = (C168547uP) AbstractC272018e.A09(c142886mD.A00.A00.A00, 132719);
                                ThreadKey threadKey2 = c168537uOA00.A01;
                                C24750yX.A0C(threadKey2);
                                Capabilities capabilitiesA00 = c168537uOA00.A00();
                                C24750yX.A0C(capabilitiesA00);
                                if (capabilitiesA00.A00(285) && c168547uP.A03(fbUserSession2, threadKey2, true)) {
                                    C27248CrM c27248CrM = new C27248CrM(fbUserSession2);
                                    long j = threadKey2.A01;
                                    C22667ApT c22667ApT = new C22667ApT(34, c168537uOA00, c142886mD, fbUserSession2);
                                    CB5 cb5 = c27248CrM.A01;
                                    InterfaceExecutorC879147r interfaceExecutorC879147rA0P = C18N.A0P(cb5, 0);
                                    MailboxFutureImpl mailboxFutureImplA04 = AbstractC62092re.A04(interfaceExecutorC879147rA0P);
                                    C18P.A1A(mailboxFutureImplA04, interfaceExecutorC879147rA0P, new Rz1(mailboxFutureImplA04, cb5, 21, j), false);
                                    mailboxFutureImplA04.addResultCallback(new C187358rd((Function1) c22667ApT, 27));
                                } else {
                                    C142886mD.A01(fbUserSession2, c142886mD, c168537uOA00);
                                }
                                if (c78e2.A0A.getAndSet(false)) {
                                    c78e2.A06.Cp8(c78e2.A05);
                                }
                            }
                        }
                    };
                    c78e.A03.A00.get();
                    c78e.A00 = scheduledExecutorService.schedule(runnable, ((MobileConfigUnsafeContext) C1CO.A08()).AxI(36599134316204908L), TimeUnit.MILLISECONDS);
                    return;
                }
                return;
            case 2:
                final C112255Nq c112255Nq3 = (C112255Nq) obj;
                C24750yX.A0G(c112255Nq3, 0);
                final C5OL c5ol = (C5OL) this.A00;
                c5ol.A04.execute(new Runnable() { // from class: X.6r7
                    public static final String __redex_internal_original_name = "ClientPkPresenceDataSource$threadObserver$1$1";

                    @Override // java.lang.Runnable
                    public final void run() {
                        C5OL c5ol2 = c5ol;
                        C112255Nq c112255Nq4 = c112255Nq3;
                        AbstractC145686r6.A00();
                        C5O7 c5o72 = (C5O7) c112255Nq4.A00.A04;
                        if (c5o72 == null) {
                            C5OL.A00(c5ol2, C17700kr.A00);
                            return;
                        }
                        Object obj3 = c5o72.A02;
                        C24750yX.A0G(obj3, 0);
                        AbstractC145686r6.A00();
                        ArrayList arrayList2 = new ArrayList();
                        ECS ecs = (ECS) obj3;
                        int count = ecs.mResultSet.getCount();
                        for (int i = 0; i < count; i++) {
                            Integer nullableInteger = ecs.mResultSet.getNullableInteger(i, 8);
                            if (nullableInteger != null && nullableInteger.intValue() == 0) {
                                arrayList2.add(Long.valueOf(ecs.mResultSet.getLong(i, 26)));
                            }
                        }
                        C5OL.A00(c5ol2, arrayList2);
                        c5ol2.A09(c5ol2.A0C());
                    }
                });
                return;
            case 3:
                C24750yX.A0G(obj, 0);
                c5Nu = (C5Nu) this.A00;
                atomicReference = c5Nu.A04;
                break;
            case 4:
                C24750yX.A0G(obj, 0);
                c5Nu = (C5Nu) this.A00;
                atomicReference = c5Nu.A05;
                break;
            case 5:
                ((C5O0) this.A00).A04.DG3(obj);
                return;
            case 6:
                C112255Nq c112255Nq4 = (C112255Nq) obj;
                C24750yX.A0G(c112255Nq4, 0);
                c5oj = (C5OJ) this.A00;
                C5O7 c5o72 = (C5O7) c112255Nq4.A00.A04;
                c5oj.A00 = (c5o72 == null || (r2 = c5o72.A04) == 0 || ((ECS) r2).mResultSet.getCount() <= 0) ? Capabilities.A02 : ((C130706Cy) c5oj.A04.A00.get()).A00(r2, C17700kr.A00);
                if (c5oj.A02.isEmpty()) {
                    return;
                }
                if (c5o72 == null || (c112415Ol = c5o72.A06) == null || (interfaceC165077nI = c112415Ol.A04) == null) {
                    arrayList = C17700kr.A00;
                } else {
                    C09710Mg c09710Mg = new C09710Mg(interfaceC165077nI.getCount() - 1, 0, -1);
                    arrayList = new ArrayList(AnonymousClass177.A1Q(c09710Mg, 10));
                    Iterator it = c09710Mg.iterator();
                    while (it.hasNext()) {
                        int iA00 = ((AbstractC09700Me) it).A00();
                        C81W c81w = new C81W();
                        String strAzS = interfaceC165077nI.AzS(iA00);
                        C24750yX.A0C(strAzS);
                        c81w.A08 = strAzS;
                        Long lAwl = interfaceC165077nI.Awl(iA00);
                        if (lAwl == null || (strB31 = lAwl.toString()) == null) {
                            strB31 = interfaceC165077nI.B31(iA00);
                        }
                        c81w.A0A = strB31;
                        arrayList.add(new C81X(c81w));
                    }
                }
                c5oj.A01 = arrayList;
                listA0C = c5oj.A08.A0C(arrayList);
                C5OJ.A00(c5oj, listA0C);
                return;
            default:
                c5oj = (C5OJ) this.A00;
                listA0C = c5oj.A08.A0C(c5oj.A01);
                C5OJ.A00(c5oj, listA0C);
                return;
        }
        atomicReference.set(obj);
        C5Nu.A00(c5Nu);
    }
}
