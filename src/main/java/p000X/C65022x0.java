package p000X;

import com.facebook.auth.usersession.FbUserSession;
import com.facebook.config.background.impl.ConfigurationConditionalWorker;
import com.facebook.fbservice.service.OperationResult;
import com.facebook.fbservice.service.ServiceException;
import com.facebook.messaging.badging.logging.ThreadReadStats;
import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.messaging.model.threads.ThreadSummary;
import com.facebook.messaging.model.threads.ThreadsCollection;
import com.facebook.messaging.service.model.FetchThreadListResult;
import com.facebook.mobileconfig.factory.MobileConfigUnsafeContext;
import com.google.common.collect.ImmutableList;
import com.mapbox.mapboxsdk.style.layers.Property;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.Map;

/* renamed from: X.2x0, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes2.dex */
public final class C65022x0 extends AbstractC45222La6 {

    /* renamed from: $t */
    public final int f285$t;
    public final Object A00;
    public final String A01;

    public C65022x0(String str, Object obj, int i) {
        this.f285$t = i;
        this.A00 = obj;
        this.A01 = str;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:128:0x01d2 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:21:0x007b A[Catch: all -> 0x0266, TryCatch #2 {, blocks: (B:12:0x0034, B:14:0x0053, B:16:0x0062, B:19:0x006c, B:21:0x007b, B:23:0x008a, B:25:0x009e, B:28:0x00a8, B:29:0x00aa, B:30:0x00ad, B:32:0x00dc, B:33:0x00e0, B:35:0x00f5, B:37:0x0104, B:40:0x011a, B:42:0x0126, B:44:0x0130, B:45:0x0132, B:47:0x013a, B:51:0x0147, B:53:0x014d, B:55:0x0151, B:56:0x0153, B:58:0x015d, B:60:0x0164, B:62:0x0167, B:64:0x016f, B:65:0x0175, B:75:0x01c4, B:66:0x01a0, B:68:0x01a4, B:48:0x013d, B:50:0x0145, B:69:0x01ab, B:71:0x01b3, B:72:0x01ba, B:74:0x01be, B:76:0x01c8, B:77:0x01d1, B:82:0x01ef, B:83:0x01f0, B:85:0x0203, B:87:0x0212, B:88:0x0215, B:90:0x0222, B:91:0x0225, B:94:0x022d, B:96:0x0242, B:97:0x024f, B:100:0x0265, B:78:0x01d2, B:79:0x01dd, B:81:0x01e3), top: B:130:0x0034, outer: #3, inners: #1 }] */
    /* JADX WARN: Removed duplicated region for block: B:32:0x00dc A[Catch: all -> 0x0266, TryCatch #2 {, blocks: (B:12:0x0034, B:14:0x0053, B:16:0x0062, B:19:0x006c, B:21:0x007b, B:23:0x008a, B:25:0x009e, B:28:0x00a8, B:29:0x00aa, B:30:0x00ad, B:32:0x00dc, B:33:0x00e0, B:35:0x00f5, B:37:0x0104, B:40:0x011a, B:42:0x0126, B:44:0x0130, B:45:0x0132, B:47:0x013a, B:51:0x0147, B:53:0x014d, B:55:0x0151, B:56:0x0153, B:58:0x015d, B:60:0x0164, B:62:0x0167, B:64:0x016f, B:65:0x0175, B:75:0x01c4, B:66:0x01a0, B:68:0x01a4, B:48:0x013d, B:50:0x0145, B:69:0x01ab, B:71:0x01b3, B:72:0x01ba, B:74:0x01be, B:76:0x01c8, B:77:0x01d1, B:82:0x01ef, B:83:0x01f0, B:85:0x0203, B:87:0x0212, B:88:0x0215, B:90:0x0222, B:91:0x0225, B:94:0x022d, B:96:0x0242, B:97:0x024f, B:100:0x0265, B:78:0x01d2, B:79:0x01dd, B:81:0x01e3), top: B:130:0x0034, outer: #3, inners: #1 }] */
    /* JADX WARN: Removed duplicated region for block: B:35:0x00f5 A[Catch: all -> 0x0266, TryCatch #2 {, blocks: (B:12:0x0034, B:14:0x0053, B:16:0x0062, B:19:0x006c, B:21:0x007b, B:23:0x008a, B:25:0x009e, B:28:0x00a8, B:29:0x00aa, B:30:0x00ad, B:32:0x00dc, B:33:0x00e0, B:35:0x00f5, B:37:0x0104, B:40:0x011a, B:42:0x0126, B:44:0x0130, B:45:0x0132, B:47:0x013a, B:51:0x0147, B:53:0x014d, B:55:0x0151, B:56:0x0153, B:58:0x015d, B:60:0x0164, B:62:0x0167, B:64:0x016f, B:65:0x0175, B:75:0x01c4, B:66:0x01a0, B:68:0x01a4, B:48:0x013d, B:50:0x0145, B:69:0x01ab, B:71:0x01b3, B:72:0x01ba, B:74:0x01be, B:76:0x01c8, B:77:0x01d1, B:82:0x01ef, B:83:0x01f0, B:85:0x0203, B:87:0x0212, B:88:0x0215, B:90:0x0222, B:91:0x0225, B:94:0x022d, B:96:0x0242, B:97:0x024f, B:100:0x0265, B:78:0x01d2, B:79:0x01dd, B:81:0x01e3), top: B:130:0x0034, outer: #3, inners: #1 }] */
    /* JADX WARN: Removed duplicated region for block: B:39:0x0119  */
    @Override // p000X.C45I
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public /* bridge */ /* synthetic */ void A02(Object obj) {
        boolean z;
        int iMin;
        int i;
        int iMin2;
        int i2;
        C58322jN c58322jN;
        int i3;
        if (this.f285$t == 0) {
            ConfigurationConditionalWorker configurationConditionalWorker = (ConfigurationConditionalWorker) this.A00;
            C48c c48cA0V = C18P.A0V(configurationConditionalWorker.A04);
            c48cA0V.CkB(((C43I) configurationConditionalWorker.A03.get()).A00(), C18P.A0D(configurationConditionalWorker.A02));
            c48cA0V.commit();
            configurationConditionalWorker.A01.A00.incrementAndGet();
            C35291fi c35291fi = (C35291fi) configurationConditionalWorker.A05.get();
            if (C66202zA.A00 == null) {
                synchronized (C66202zA.class) {
                    if (C66202zA.A00 == null) {
                        C66202zA.A00 = new C66202zA(c35291fi);
                    }
                }
            }
            AbstractC62122ri abstractC62122riA3q = C66202zA.A00.A00.A3q("configuration_conditional_worker");
            if (abstractC62122riA3q.A0C()) {
                abstractC62122riA3q.A09(Property.SYMBOL_Z_ORDER_SOURCE, this.A01);
                abstractC62122riA3q.A0A("app_backgrounded", configurationConditionalWorker.A00.A0I());
                abstractC62122riA3q.A03();
                return;
            }
            return;
        }
        OperationResult operationResult = (OperationResult) obj;
        C24750yX.A0G(operationResult, 0);
        FetchThreadListResult fetchThreadListResult = (FetchThreadListResult) operationResult.A09();
        C117685g6 c117685g6 = (C117685g6) this.A00;
        String str = this.A01;
        synchronized (c117685g6) {
            ThreadsCollection threadsCollection = fetchThreadListResult.A07;
            c117685g6.A01 = threadsCollection;
            if (threadsCollection == null) {
                C117685g6.A01(c117685g6, null, str, null);
            } else if (!C273418w.A0K(c117685g6.A09)) {
                ImmutableList immutableList = threadsCollection.A01;
                C24750yX.A0G(immutableList, 0);
                ArrayList arrayListA0t = AnonymousClass001.A0t();
                ImmutableList.Builder builder = new ImmutableList.Builder();
                ThreadReadStats threadReadStats = new ThreadReadStats();
                C34321dl c34321dl = (C34321dl) C272118f.A01(67956);
                FbUserSession fbUserSession = c117685g6.A02;
                if (c34321dl.A00(fbUserSession)) {
                    C41121qz c41121qz = (C41121qz) C272118f.A01(83029);
                    if (c41121qz.A00()) {
                        z = true;
                        if (!c41121qz.A03()) {
                        }
                        iMin = Math.min(20, immutableList.size());
                        int i4 = 0;
                        for (i = 0; i < iMin; i++) {
                            ThreadSummary threadSummary = (ThreadSummary) immutableList.get(i);
                            C24750yX.A0F(threadSummary);
                            if (C2P5.A0H(threadSummary) && ((C40321pS) C273418w.A0D(c117685g6.A0C)).A02(threadSummary.A0i).A02()) {
                                i4++;
                                if (AbstractC118605iD.A01(threadSummary) && z) {
                                    i4--;
                                }
                            }
                        }
                        int iMin3 = Math.min(C18N.A08(C1CO.A08(), 36595213011192474L), C18N.A08(C1CO.A08(), 36595213011061401L));
                        MobileConfigUnsafeContext mobileConfigUnsafeContext = (MobileConfigUnsafeContext) C1CO.A08();
                        iMin2 = Math.min(mobileConfigUnsafeContext.Ac4(36315249863304798L) ? Math.min(iMin3, 20) : 20, immutableList.size());
                        int i5 = 0;
                        int i6 = 0;
                        int i7 = 0;
                        int i8 = 0;
                        int i9 = 0;
                        boolean z2 = false;
                        for (i2 = 0; i2 < iMin2; i2++) {
                            ThreadSummary threadSummary2 = (ThreadSummary) immutableList.get(i2);
                            C24750yX.A0F(threadSummary2);
                            if (C2P5.A0H(threadSummary2)) {
                                i3 = ((C40321pS) C273418w.A0D(c117685g6.A0C)).A02(threadSummary2.A0i).A02() ? 1 : 0;
                            }
                            arrayListA0t.add(new C118615iE(threadSummary2, i3));
                            if (i3 != 0) {
                                i5++;
                                if (ThreadKey.A0m(threadSummary2.A0i)) {
                                    i9++;
                                }
                                if (ThreadKey.A0Y(threadSummary2.A0i)) {
                                    i7++;
                                } else if (ThreadKey.A0r(threadSummary2.A0i)) {
                                    i6++;
                                }
                                if (AbstractC118605iD.A01(threadSummary2)) {
                                    i8++;
                                    if (z) {
                                        i5--;
                                    }
                                }
                                if (threadSummary2.A0i.A04 == -12) {
                                    i8 += (int) threadSummary2.A0O;
                                    if (z) {
                                        i5--;
                                    }
                                    z2 = true;
                                }
                                if (ThreadKey.A0u(threadSummary2.A0i)) {
                                    threadReadStats.A03++;
                                } else if (threadSummary2.A2X) {
                                    threadReadStats.A01++;
                                }
                                ThreadKey threadKey = threadSummary2.A0i;
                                C24750yX.A0C(threadKey);
                                C118625iF c118625iF = new C118625iF();
                                c118625iF.A07("id", C18O.A0g(threadKey));
                                c118625iF.A07("key", threadKey.A0y());
                                c118625iF.A01(AbstractC77253iK.A00(threadKey), "type");
                                builder.add((Object) c118625iF);
                            } else if (ThreadKey.A0u(threadSummary2.A0i)) {
                                threadReadStats.A02++;
                            } else if (threadSummary2.A2X) {
                                threadReadStats.A00++;
                            }
                        }
                        c58322jN = (C58322jN) AbstractC29061Hl.A06(fbUserSession, 67979);
                        synchronized (c58322jN) {
                            c58322jN.A00 = i5;
                            Map map = c58322jN.A01;
                            map.clear();
                            Iterator it = arrayListA0t.iterator();
                            while (it.hasNext()) {
                                C118615iE c118615iE = (C118615iE) it.next();
                                map.put(c118615iE.A01, c118615iE);
                            }
                        }
                        c117685g6.A0G.Bes(AbstractC10760Rg.A0V("Badging - UnreadInboxItemsCalculator - ", i5));
                        if (C24750yX.areEqual(str, "com.facebook.common.appstate.AppStateManager.USER_ENTERED_APP")) {
                            ((C1RX) C273418w.A0D(c117685g6.A0B)).A0I("app_badge_calculation_end");
                        }
                        if (str != null) {
                            AbstractC18130li.A0G(str, str);
                        }
                        C117685g6.A01(c117685g6, C18N.A0l(i5), str, builder.build());
                        if (str != null) {
                            AbstractC18130li.A0G(str, str);
                        }
                        if (!mobileConfigUnsafeContext.Ac4(36315249863304798L)) {
                            i4 = i5;
                        }
                        C272118f.A01(100190);
                        if (C18N.A1X(C1CO.A08(), 36315249863501408L)) {
                            C18N.A1I(C18P.A0W().edit(), C1DM.A2k, z2);
                        }
                        ((C1OF) C273418w.A0D(c117685g6.A0A)).A0D(threadReadStats, str, i4, i5, i6, i7, i8, i9);
                    }
                }
                z = false;
                iMin = Math.min(20, immutableList.size());
                int i42 = 0;
                while (i < iMin) {
                }
                int iMin32 = Math.min(C18N.A08(C1CO.A08(), 36595213011192474L), C18N.A08(C1CO.A08(), 36595213011061401L));
                MobileConfigUnsafeContext mobileConfigUnsafeContext2 = (MobileConfigUnsafeContext) C1CO.A08();
                iMin2 = Math.min(mobileConfigUnsafeContext2.Ac4(36315249863304798L) ? Math.min(iMin32, 20) : 20, immutableList.size());
                int i52 = 0;
                int i62 = 0;
                int i72 = 0;
                int i82 = 0;
                int i92 = 0;
                boolean z22 = false;
                while (i2 < iMin2) {
                }
                c58322jN = (C58322jN) AbstractC29061Hl.A06(fbUserSession, 67979);
                synchronized (c58322jN) {
                }
            }
        }
    }

    @Override // p000X.AbstractC30612EWe
    public void A05(ServiceException serviceException) {
        if (this.f285$t != 0) {
            C24750yX.A0G(serviceException, 0);
            C18960nH.A0R(AbstractC93724aA.A00(891), serviceException, "Fetch unread thread list [inbox] failed");
            ((C0NX) C273418w.A0D(((C117685g6) this.A00).A0E)).ACl("get_thread_list_operation_failure", 448736534);
        }
    }
}
