package p000X;

import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.messaging.model.threads.ThreadSummary;
import com.facebook.messaging.msys.core.MsysFetchThreadListOperation;
import com.facebook.messaging.threadcapabilities.msys.plugins.inbox.ThreadCapabilitiesMsysInboxImplementation;
import com.facebook.msys.mca.MailboxFeature;
import com.facebook.msys.mca.MailboxFutureImpl;
import com.google.common.collect.ImmutableList;
import com.google.common.util.concurrent.ListenableFuture;
import dalvik.annotation.optimization.NeverInline;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.ConcurrentHashMap;

/* loaded from: classes7.dex */
public final class HEK implements Runnable {
    public static final String __redex_internal_original_name = "ThreadCapabilitiesMsysInboxImplementation$onThreadsUpdated$criticalPathTask$1";
    public final /* synthetic */ ThreadCapabilitiesMsysInboxImplementation A00;
    public final /* synthetic */ Set A01;
    public final /* synthetic */ boolean A02;

    @NeverInline
    public HEK(ThreadCapabilitiesMsysInboxImplementation threadCapabilitiesMsysInboxImplementation, Set set, boolean z) {
        this.A02 = z;
        this.A00 = threadCapabilitiesMsysInboxImplementation;
        this.A01 = set;
    }

    @Override // java.lang.Runnable
    public final void run() {
        Object concurrentHashMap;
        ListenableFuture listenableFutureA01;
        int i;
        boolean z = this.A02;
        ThreadCapabilitiesMsysInboxImplementation threadCapabilitiesMsysInboxImplementation = this.A00;
        Set set = this.A01;
        ImmutableList immutableList = threadCapabilitiesMsysInboxImplementation.A00;
        MsysFetchThreadListOperation msysFetchThreadListOperationA00 = ((C30401Np) C273418w.A0D(threadCapabilitiesMsysInboxImplementation.A04)).A00(EnumC28011By.A0M, EnumC28201Db.A02);
        if (z) {
            if (msysFetchThreadListOperationA00 == null) {
                return;
            }
            concurrentHashMap = AnonymousClass001.A0w();
            ArrayList arrayListA0t = AnonymousClass001.A0t();
            Iterator<E> it = immutableList.iterator();
            while (it.hasNext()) {
                ThreadSummary threadSummaryA0M = C18N.A0M(it);
                ThreadKey threadKeyA0b = AbstractC22352AkD.A0b(threadSummaryA0M);
                if (!set.contains(threadSummaryA0M) && threadKeyA0b.A19()) {
                    AbstractC22356AkH.A1V(Long.valueOf(threadKeyA0b.A01), threadSummaryA0M, arrayListA0t);
                }
            }
            Map mapA08 = C05A.A08(arrayListA0t);
            C112715Pz c112715Pz = (C112715Pz) C273418w.A0D(threadCapabilitiesMsysInboxImplementation.A03);
            List listA0m = AbstractC12100Xa.A0m(mapA08.keySet());
            EDK edkA01 = EDK.A01(mapA08, concurrentHashMap, 58);
            InterfaceExecutorC879147r interfaceExecutorC879147rARm = c112715Pz.mMailboxApiHandleMetaProvider.ARm(0);
            MailboxFutureImpl mailboxFutureImplA06 = AbstractC62092re.A06(interfaceExecutorC879147rARm, edkA01);
            C18P.A1A(mailboxFutureImplA06, interfaceExecutorC879147rARm, new EDN(mailboxFutureImplA06, c112715Pz, listA0m, 55), false);
            listenableFutureA01 = new C2C3(mailboxFutureImplA06);
            i = 65;
        } else {
            if (msysFetchThreadListOperationA00 == null) {
                return;
            }
            concurrentHashMap = new ConcurrentHashMap();
            ArrayList arrayListA0t2 = AnonymousClass001.A0t();
            C4GG c4ggA0e = C18N.A0e(immutableList);
            while (c4ggA0e.hasNext()) {
                ThreadSummary threadSummaryA0M2 = C18N.A0M(c4ggA0e);
                ThreadKey threadKeyA0b2 = AbstractC22352AkD.A0b(threadSummaryA0M2);
                if (!set.contains(threadSummaryA0M2) && threadKeyA0b2.A19()) {
                    MailboxFeature mailboxFeatureA0Z = AbstractC22357AkI.A0Z(threadCapabilitiesMsysInboxImplementation.A03);
                    long j = threadKeyA0b2.A01;
                    EDN edn = new EDN(32, concurrentHashMap, threadKeyA0b2, threadSummaryA0M2);
                    InterfaceExecutorC879147r interfaceExecutorC879147rARm2 = mailboxFeatureA0Z.mMailboxApiHandleMetaProvider.ARm(0);
                    MailboxFutureImpl mailboxFutureImplA062 = AbstractC62092re.A06(interfaceExecutorC879147rARm2, edn);
                    C18P.A1A(mailboxFutureImplA062, interfaceExecutorC879147rARm2, C35681Gye.A00(mailboxFeatureA0Z, mailboxFutureImplA062, 29, j), false);
                    arrayListA0t2.add(new C2C3(mailboxFutureImplA062));
                }
            }
            listenableFutureA01 = C1E6.A01(arrayListA0t2);
            i = 64;
        }
        C273418w.A0J(threadCapabilitiesMsysInboxImplementation.A02, ED8.A00(concurrentHashMap, msysFetchThreadListOperationA00, i), listenableFutureA01);
    }
}
