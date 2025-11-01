package com.facebook.messaging.threadlist.plugins.core.itemsupplier;

import android.content.Context;
import android.content.Intent;
import android.os.Parcelable;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.common.callercontext.CallerContext;
import com.facebook.common.callercontext.CallerContextable;
import com.facebook.common.util.TriState;
import com.facebook.messaging.analytics.perf.MessagingPerformanceLogger;
import com.facebook.messaging.analytics.ttrc.surface.inbox.event.ThreadListItemSupplierGetInboxItemsEnd;
import com.facebook.messaging.analytics.ttrc.surface.inbox.event.ThreadListItemSupplierGetInboxItemsStart;
import com.facebook.messaging.analytics.ttrc.surface.inbox.event.ThreadListLoadCancel;
import com.facebook.messaging.inbox.units.StaticUnitConfig;
import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.messaging.model.threads.ThreadSummary;
import com.facebook.messaging.model.threads.ThreadsCollection;
import com.facebook.messaging.threadlist.multiselect.broadcast.MultiSelectBroadcastReceiver$BulkActionsConfig;
import com.facebook.messaging.threadlist.plugins.core.itemsupplier.ThreadListItemSupplierImplementation;
import com.facebook.mobileconfig.factory.MobileConfigUnsafeContext;
import com.facebook.xapp.messaging.map.HeterogeneousMap;
import com.google.common.collect.ImmutableList;
import com.google.common.collect.ImmutableMap;
import com.google.common.collect.ImmutableSet;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.concurrent.CancellationException;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.TimeUnit;
import kotlin.Deprecated;
import p000X.AbstractC272018e;
import p000X.AbstractC29061Hl;
import p000X.AbstractC37191j6;
import p000X.AbstractC90674Kz;
import p000X.AnonymousClass001;
import p000X.AnonymousClass066;
import p000X.C02M;
import p000X.C0M4;
import p000X.C0RU;
import p000X.C0SN;
import p000X.C18Q;
import p000X.C1BN;
import p000X.C1C7;
import p000X.C1CO;
import p000X.C1ON;
import p000X.C1Y5;
import p000X.C24750yX;
import p000X.C273318u;
import p000X.C273418w;
import p000X.C273518x;
import p000X.C28C;
import p000X.C28E;
import p000X.C28M;
import p000X.C28X;
import p000X.C29R;
import p000X.C30041Ly;
import p000X.C35401fu;
import p000X.C35611gH;
import p000X.C35641gK;
import p000X.C37061is;
import p000X.C37091iv;
import p000X.C37121iz;
import p000X.C37141j1;
import p000X.C37201j7;
import p000X.C37221j9;
import p000X.C37271jE;
import p000X.C37291jG;
import p000X.C37311jI;
import p000X.C3EA;
import p000X.C3SE;
import p000X.C475727j;
import p000X.C477128c;
import p000X.C477228d;
import p000X.C477428f;
import p000X.C478428q;
import p000X.C4BY;
import p000X.C4FM;
import p000X.C4GG;
import p000X.C4LY;
import p000X.C4MP;
import p000X.C56552fx;
import p000X.C61612qq;
import p000X.C62202rq;
import p000X.EnumC28011By;
import p000X.EnumC28201Db;
import p000X.EnumC35341fo;
import p000X.EnumC37081iu;
import p000X.EnumC37101iw;
import p000X.InterfaceC875945w;
import p000X.InterfaceC89254Ef;
import redex.C$StoreFenceHelper;

/* loaded from: classes2.dex */
public final class ThreadListItemSupplierImplementation implements CallerContextable {
    public int A00;
    public C29R A01;
    public C37091iv A02;
    public EnumC37081iu A03;
    public boolean A04;
    public final FbUserSession A05;
    public final C0M4 A06;
    public final C273418w A07;
    public final C273418w A08;
    public final C273418w A09;
    public final C273418w A0A;
    public final C273418w A0B;
    public final C35401fu A0C;
    public final C35611gH A0D;
    public final EnumC28011By A0E;
    public final EnumC28201Db A0F;
    public final C37061is A0G;
    public final C37121iz A0H;
    public final C37311jI A0I;
    public final C37291jG A0J;
    public final Map A0K;
    public final C37141j1 A0L;
    public final C37201j7 A0M;

    public ThreadListItemSupplierImplementation(Context context, FbUserSession fbUserSession, AbstractC90674Kz abstractC90674Kz, C35611gH c35611gH, C35641gK c35641gK) {
        C24750yX.A0G(c35611gH, 1);
        C24750yX.A0G(c35641gK, 2);
        C24750yX.A0G(fbUserSession, 3);
        C24750yX.A0G(context, 4);
        C24750yX.A0G(abstractC90674Kz, 5);
        this.A05 = fbUserSession;
        this.A0G = ((C61612qq) AbstractC272018e.A05(16932)).A03(context, fbUserSession);
        this.A0B = C273318u.A00(68255);
        this.A09 = C273518x.A00(66918);
        this.A07 = C273518x.A00(67424);
        this.A0A = C273518x.A00(163937);
        this.A08 = C273518x.A00(67225);
        EnumC37081iu enumC37081iu = EnumC37081iu.A05;
        this.A03 = enumC37081iu;
        this.A02 = C37091iv.A04;
        this.A0K = new HashMap();
        C37121iz c37121iz = (C37121iz) C1C7.A01(null, null, fbUserSession, 68238);
        this.A0H = c37121iz;
        c37121iz.A00.set(enumC37081iu);
        this.A06 = AbstractC29061Hl.A02(fbUserSession, 68242);
        C61612qq c61612qq = (C61612qq) AbstractC272018e.A05(210);
        C4LY c4ly = new C4LY() { // from class: X.1j0
            @Override // p000X.C4LY
            public void COe(C28E c28e, String str) {
                ThreadListItemSupplierImplementation threadListItemSupplierImplementation = this.A00;
                C37061is c37061is = threadListItemSupplierImplementation.A0G;
                EnumC28201Db enumC28201Db = threadListItemSupplierImplementation.A0F;
                threadListItemSupplierImplementation.A07.A00.get();
                c37061is.A0A(c28e.A00(enumC28201Db, str));
            }
        };
        AbstractC272018e.A0F(c61612qq);
        try {
            C37141j1 c37141j1 = new C37141j1(context, fbUserSession, c4ly);
            AbstractC272018e.A0D();
            this.A0L = c37141j1;
            this.A0D = c35611gH;
            this.A0F = c35641gK.A01();
            this.A04 = c35641gK.A07;
            EnumC28011By enumC28011ByA00 = c35641gK.A00();
            this.A0E = enumC28011ByA00;
            C4MP c4mp = (C4MP) AbstractC272018e.A05(211);
            EnumC28011By enumC28011By = this.A0E;
            AbstractC37191j6 abstractC37191j6 = AbstractC37191j6.$redex_init_class;
            EnumC35341fo enumC35341fo = enumC28011By.ordinal() != 4 ? EnumC35341fo.A0A : EnumC35341fo.A03;
            AbstractC272018e.A0F(c4mp);
            C37201j7 c37201j7 = new C37201j7(context, fbUserSession, enumC35341fo);
            AbstractC272018e.A0D();
            this.A0M = c37201j7;
            this.A0J = new C37291jG((C37271jE) C1Y5.A00("com_facebook_messaging_threadlist_plugins_interfaces_threadmetadataloader_ThreadMetadataLoaderInterfaceSpec", "Inbox", new Object[]{context, fbUserSession, new InterfaceC89254Ef() { // from class: X.1jD
                @Override // p000X.InterfaceC89254Ef
                public void CFT(String str, List list) {
                    C24750yX.A0G(list, 1);
                    ThreadListItemSupplierImplementation threadListItemSupplierImplementation = this.A00;
                    AnonymousClass499 anonymousClass499A00 = threadListItemSupplierImplementation.A0J.A00(str);
                    if (anonymousClass499A00 != null) {
                        HashMap map = new HashMap();
                        C4GG it = threadListItemSupplierImplementation.A02.A02.A01.iterator();
                        C24750yX.A0C(it);
                        while (it.hasNext()) {
                            ThreadSummary threadSummary = (ThreadSummary) it.next();
                            map.put(threadSummary.A0i, threadSummary);
                        }
                        for (Object obj : list) {
                            ThreadSummary threadSummary2 = (ThreadSummary) map.get(obj);
                            if (threadSummary2 != null) {
                                Map map2 = threadListItemSupplierImplementation.A0K;
                                HeterogeneousMap heterogeneousMap = (HeterogeneousMap) map2.get(obj);
                                Parcelable.Creator creator = HeterogeneousMap.CREATOR;
                                C35821gg c35821ggA00 = heterogeneousMap == null ? C35811gf.A00() : C35811gf.A01(heterogeneousMap);
                                C4BY c4byB07 = anonymousClass499A00.B07(threadSummary2);
                                AnonymousClass289 anonymousClass289Auy = anonymousClass499A00.Auy();
                                C24750yX.A0G(anonymousClass289Auy, 0);
                                if (c4byB07 != null) {
                                    c35821ggA00.A01(anonymousClass289Auy, c4byB07);
                                } else {
                                    Map c06a = c35821ggA00.A00;
                                    if (c06a == null) {
                                        Map map3 = c35821ggA00.A01;
                                        c06a = new C06A(map3.size());
                                        c06a.putAll(map3);
                                        c35821ggA00.A00 = c06a;
                                    }
                                    c06a.remove(anonymousClass289Auy.A01);
                                }
                                map2.put(obj, c35821ggA00.A00());
                            }
                        }
                        threadListItemSupplierImplementation.A0D.A00("THREAD_LIST", AbstractC10760Rg.A0Z("threadMetadata changed, finderKey:", str));
                    }
                }
            }, enumC28011ByA00}));
            C37061is c37061is = this.A0G;
            c37061is.A09(this.A0E);
            EnumC28201Db enumC28201Db = this.A0F;
            C24750yX.A0G(enumC28201Db, 0);
            if (c37061is.A06 != enumC28201Db) {
                c37061is.A06 = enumC28201Db;
                C37061is.A08(c37061is, false);
            }
            c37061is.A03 = new C62202rq(fbUserSession, this, 0);
            c37061is.A07 = new C4FM() { // from class: X.1jH
                @Override // p000X.C4FM
                public final void Bt1(CancellationException cancellationException) {
                    ThreadListItemSupplierImplementation threadListItemSupplierImplementation = this.A00;
                    EnumC37081iu enumC37081iu2 = threadListItemSupplierImplementation.A02.A02.A02 ? EnumC37081iu.A05 : EnumC37081iu.A04;
                    threadListItemSupplierImplementation.A03 = enumC37081iu2;
                    threadListItemSupplierImplementation.A0H.A00.set(enumC37081iu2);
                    threadListItemSupplierImplementation.A0D.A00("THREAD_LIST", "thread list loading cancelled");
                    InterfaceC875945w interfaceC875945wA00 = C1ON.A00();
                    String strValueOf = String.valueOf(threadListItemSupplierImplementation.A03);
                    String str = threadListItemSupplierImplementation.A02.A02.A00;
                    C24750yX.A0G(strValueOf, 1);
                    ThreadListLoadCancel threadListLoadCancel = new ThreadListLoadCancel("thread_list_load_cancel");
                    threadListLoadCancel.A01 = strValueOf;
                    threadListLoadCancel.A00 = str;
                    C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                    interfaceC875945wA00.Cjl(threadListLoadCancel);
                }
            };
            C37311jI c37311jI = (C37311jI) abstractC90674Kz.A00(68240);
            this.A0I = c37311jI;
            this.A0C = (C35401fu) abstractC90674Kz.A00(69568);
            c37311jI.A00 = new C3SE(this, 1);
        } catch (Throwable th) {
            AbstractC272018e.A0D();
            throw th;
        }
    }

    public final ImmutableList A00(Context context) {
        C24750yX.A0G(context, 0);
        C02M.A05("ThreadListItemSupplierImplementation.getInboxItems", -1493952973);
        try {
            C0M4 c0m4 = this.A09.A00;
            MessagingPerformanceLogger messagingPerformanceLogger = (MessagingPerformanceLogger) c0m4.get();
            if (messagingPerformanceLogger.A0b) {
                messagingPerformanceLogger.A0i("ThreadListItemSupplier_getInboxItems_begin");
            }
            ThreadsCollection threadsCollection = this.A02.A02;
            C37311jI c37311jI = this.A0I;
            boolean z = c37311jI.A01;
            InterfaceC875945w interfaceC875945wA00 = C1ON.A00();
            String str = threadsCollection.A00;
            interfaceC875945wA00.Cjl(new ThreadListItemSupplierGetInboxItemsStart(str));
            try {
                C37201j7 c37201j7 = this.A0M;
                ThreadsCollection threadsCollection2 = this.A02.A02;
                EnumC37081iu enumC37081iu = this.A03;
                ImmutableMap immutableMapCopyOf = ImmutableMap.copyOf(this.A0K);
                C24750yX.A0C(immutableMapCopyOf);
                C0SN c0sn = c37311jI.A02;
                ImmutableSet immutableSetA08 = ImmutableSet.A08(c0sn);
                C24750yX.A0C(immutableSetA08);
                C24750yX.A0G(enumC37081iu, 1);
                ImmutableList.Builder builder = ImmutableList.builder();
                ImmutableList immutableList = threadsCollection2.A01;
                C477128c c477128cA01 = ((C28X) c37201j7.A01.A00.get()).A01(c37201j7.A00, immutableList);
                C4GG it = immutableList.iterator();
                C24750yX.A0C(it);
                while (it.hasNext()) {
                    ThreadSummary threadSummary = (ThreadSummary) it.next();
                    StaticUnitConfig staticUnitConfig = threadSummary.A2X ? C37201j7.A05 : c477128cA01.apply(threadSummary) ? C37201j7.A06 : C37201j7.A07;
                    ThreadKey threadKey = threadSummary.A0i;
                    HeterogeneousMap heterogeneousMap = (HeterogeneousMap) immutableMapCopyOf.get(threadKey);
                    C37221j9 c37221j9 = c37201j7.A04;
                    if (heterogeneousMap == null) {
                        heterogeneousMap = C4BY.A00;
                    }
                    builder.add((Object) c37221j9.A03(z ? immutableSetA08.contains(threadKey) ? TriState.YES : TriState.NO : TriState.UNSET, staticUnitConfig, threadSummary, heterogeneousMap));
                }
                C477428f c477428fA00 = ((C477228d) c37201j7.A02.A00.get()).A00(C37201j7.A07, enumC37081iu);
                if (c477428fA00 != null) {
                    builder.add((Object) c477428fA00);
                }
                ImmutableList immutableListBuild = builder.build();
                C24750yX.A0C(immutableListBuild);
                MessagingPerformanceLogger messagingPerformanceLogger2 = (MessagingPerformanceLogger) c0m4.get();
                if (messagingPerformanceLogger2.A0b) {
                    messagingPerformanceLogger2.A0i("ThreadListItemSupplier_getInboxItems_end");
                }
                if (z) {
                    ImmutableList immutableList2 = threadsCollection.A01;
                    ImmutableSet immutableSetA082 = ImmutableSet.A08(c0sn);
                    C24750yX.A0C(immutableSetA082);
                    MultiSelectBroadcastReceiver$BulkActionsConfig multiSelectBroadcastReceiver$BulkActionsConfigA00 = C3EA.A00(immutableList2, immutableSetA082);
                    Intent intentA08 = AnonymousClass001.A08("INBOX_MULTI_SELECT_THREAD_SELECTED");
                    intentA08.putExtra("multi_select_bulk_actions_config", multiSelectBroadcastReceiver$BulkActionsConfigA00);
                    C1BN.A0D(context);
                    C18Q.A0K(context, intentA08);
                }
                C1ON.A00().Cjl(new ThreadListItemSupplierGetInboxItemsEnd(str));
                C02M.A00(237889658);
                return immutableListBuild;
            } catch (Throwable th) {
                ((MessagingPerformanceLogger) c0m4.get()).A0i("ThreadListItemSupplier_getInboxItems_end");
                if (z) {
                    MultiSelectBroadcastReceiver$BulkActionsConfig multiSelectBroadcastReceiver$BulkActionsConfigA002 = C3EA.A00(threadsCollection.A01, C37311jI.A00(c37311jI));
                    Intent intentA082 = AnonymousClass001.A08("INBOX_MULTI_SELECT_THREAD_SELECTED");
                    intentA082.putExtra("multi_select_bulk_actions_config", multiSelectBroadcastReceiver$BulkActionsConfigA002);
                    C1BN.A0D(context);
                    C18Q.A0K(context, intentA082);
                }
                C1ON.A00().Cjl(new ThreadListItemSupplierGetInboxItemsEnd(str));
                throw th;
            }
        } catch (Throwable th2) {
            C02M.A00(1820073147);
            throw th2;
        }
    }

    @Deprecated(message = "")
    public final void A01() {
        EnumC28201Db enumC28201Db = this.A0F;
        CallerContext callerContextA0A = CallerContext.A0A(ThreadListItemSupplierImplementation.class, "messages", "thread_list_load_more");
        C24750yX.A0G(enumC28201Db, 2);
        this.A0G.A0A(new C28M(callerContextA0A, enumC28201Db, EnumC37101iw.A02, (int) ((MobileConfigUnsafeContext) C1CO.A08()).AxI(36595213011192474L), false, true, false));
    }

    public final void A02() {
        C28E c28e;
        C02M.A05("ThreadListItemSupplierImplementation.onSubscribe", -1533284174);
        try {
            this.A00 = 0;
            this.A0L.A00();
            this.A0J.A01();
            if (this.A02 == C37091iv.A04) {
                C28C c28c = (C28C) this.A0B.A00.get();
                c28c.A04 = false;
                ((C30041Ly) c28c.A00.A00.get()).A03(c28c.A02);
                ((ScheduledExecutorService) c28c.A01.A00.get()).schedule(c28c.A03, 2L, TimeUnit.SECONDS);
            }
            if (this.A0E == EnumC28011By.A09) {
                c28e = C28E.A03;
            } else if (this.A04) {
                this.A04 = false;
                c28e = C28E.A05;
            } else {
                c28e = C28E.A07;
            }
            C37061is c37061is = this.A0G;
            EnumC28201Db enumC28201Db = this.A0F;
            this.A07.A00.get();
            c37061is.A0A(c28e.A00(enumC28201Db, "ThreadListItemSupplierImplementation"));
            C02M.A00(-961959675);
        } catch (Throwable th) {
            C02M.A00(-2141217106);
            throw th;
        }
    }

    public final void A03() {
        C02M.A05("ThreadListItemSupplierImplementation.onUnsubscribe", -206065584);
        try {
            this.A0L.A01();
            this.A0J.A02();
            ((C28C) this.A0B.A00.get()).A00();
            this.A0G.AEA();
            C56552fx c56552fx = (C56552fx) this.A06.get();
            C475727j c475727j = c56552fx.A00;
            if (c475727j != null) {
                c475727j.A00(true);
                c56552fx.A00 = null;
            }
            C02M.A00(-1121339940);
        } catch (Throwable th) {
            C02M.A00(1025632851);
            throw th;
        }
    }

    public final void A04(C478428q c478428q) {
        C24750yX.A0G(c478428q, 0);
        C37091iv c37091iv = this.A02;
        if (c37091iv != C37091iv.A04) {
            c478428q.A03(c37091iv);
            EnumC28011By enumC28011By = this.A0G.A05;
            if (enumC28011By == null) {
                AnonymousClass066.A00(enumC28011By);
                throw C0RU.createAndThrow();
            }
            c478428q.A03(enumC28011By);
            String str = this.A02.A02.A00;
            if (str != null) {
                c478428q.A04(str, "data_instance_key");
            }
        }
        C29R c29r = this.A01;
        if (c29r != null) {
            c478428q.A03(c29r);
        }
    }
}
