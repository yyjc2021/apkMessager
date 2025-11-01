package com.facebook.messaging.msys.threadlist.plugins.core.itemsupplier;

import android.content.Context;
import android.content.Intent;
import android.os.Parcelable;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.common.util.TriState;
import com.facebook.distribgw.client.regionhint.DGWRegionHintManager;
import com.facebook.fbservice.results.DataFetchDisposition;
import com.facebook.messaging.inbox.units.StaticUnitConfig;
import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.messaging.model.threads.ThreadParticipant;
import com.facebook.messaging.model.threads.ThreadSummary;
import com.facebook.messaging.model.threads.ThreadsCollection;
import com.facebook.messaging.msys.threadlist.plugins.core.itemsupplier.ThreadListItemSupplierImplementation;
import com.facebook.messaging.threadlist.multiselect.broadcast.MultiSelectBroadcastReceiver$BulkActionsConfig;
import com.facebook.mobileconfig.factory.MobileConfigUnsafeContext;
import com.facebook.msys.mca.MailboxCallback;
import com.facebook.msys.mca.MailboxFeature;
import com.facebook.msys.mca.MailboxFutureImpl;
import com.facebook.orcaslim.mca.MailboxOrcaSlim$ThreadListObserverCallback;
import com.facebook.user.model.User;
import com.facebook.user.model.UserKey;
import com.facebook.xapp.messaging.map.HeterogeneousMap;
import com.google.common.collect.ImmutableList;
import com.google.common.collect.ImmutableSet;
import com.google.common.util.concurrent.SettableFuture;
import dalvik.annotation.optimization.NeverInline;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Map;
import java.util.concurrent.Executor;
import java.util.concurrent.atomic.AtomicBoolean;
import p000X.AbstractC10760Rg;
import p000X.AbstractC12100Xa;
import p000X.AbstractC16250gj;
import p000X.AbstractC272018e;
import p000X.AbstractC29061Hl;
import p000X.AbstractC35771gZ;
import p000X.AbstractC57242hM;
import p000X.AbstractC62092re;
import p000X.AbstractC63092tJ;
import p000X.AbstractC65732yL;
import p000X.AbstractC68963Du;
import p000X.AbstractC90674Kz;
import p000X.AnonymousClass001;
import p000X.AnonymousClass177;
import p000X.AnonymousClass223;
import p000X.AnonymousClass289;
import p000X.C02M;
import p000X.C03R;
import p000X.C0RG;
import p000X.C0RU;
import p000X.C1070751e;
import p000X.C114295Yt;
import p000X.C18960nH;
import p000X.C18N;
import p000X.C18O;
import p000X.C18P;
import p000X.C18Q;
import p000X.C19p;
import p000X.C1BN;
import p000X.C1CN;
import p000X.C1CO;
import p000X.C1E6;
import p000X.C1OI;
import p000X.C1TG;
import p000X.C1Tk;
import p000X.C1Uz;
import p000X.C1Y5;
import p000X.C22949AuM;
import p000X.C24750yX;
import p000X.C272118f;
import p000X.C273418w;
import p000X.C28231Dh;
import p000X.C28261Dk;
import p000X.C28X;
import p000X.C2NH;
import p000X.C2P5;
import p000X.C2RD;
import p000X.C2S9;
import p000X.C30260EFn;
import p000X.C30591Op;
import p000X.C35331fn;
import p000X.C35401fu;
import p000X.C35611gH;
import p000X.C35641gK;
import p000X.C35701gQ;
import p000X.C35811gf;
import p000X.C35821gg;
import p000X.C36711iD;
import p000X.C37091iv;
import p000X.C37221j9;
import p000X.C37271jE;
import p000X.C37291jG;
import p000X.C37311jI;
import p000X.C37771kB;
import p000X.C3B0;
import p000X.C3EA;
import p000X.C3MG;
import p000X.C3SE;
import p000X.C41121qz;
import p000X.C475527g;
import p000X.C477128c;
import p000X.C477428f;
import p000X.C478428q;
import p000X.C48332Ba;
import p000X.C49Y;
import p000X.C4GJ;
import p000X.C59020Tgr;
import p000X.C59028Tgz;
import p000X.C59084Thx;
import p000X.C5LG;
import p000X.C5Q4;
import p000X.C62232rt;
import p000X.C62602sU;
import p000X.C64182vV;
import p000X.C672032n;
import p000X.C71843Rt;
import p000X.C71953Sg;
import p000X.CBN;
import p000X.EnumC28011By;
import p000X.EnumC28201Db;
import p000X.EnumC37101iw;
import p000X.HNC;
import p000X.InterfaceC17960lN;
import p000X.InterfaceC76223ei;
import p000X.InterfaceC89254Ef;
import p000X.InterfaceC90234Iy;
import p000X.InterfaceExecutorC879147r;
import p000X.NsQ;

/* loaded from: classes2.dex */
public final class ThreadListItemSupplierImplementation {
    public static final StaticUnitConfig A0h = new StaticUnitConfig(C0RG.A0j, "1674434246165228", AbstractC35771gZ.A00("1674434246165228"), false);
    public static final StaticUnitConfig A0i = new StaticUnitConfig(C0RG.A01, "1553637598292592", AbstractC35771gZ.A00("1553637598292592"), false);
    public int A00;
    public int A01;
    public int A02;
    public int A03;
    public Context A04;
    public FbUserSession A05;
    public AbstractC90674Kz A06;
    public C273418w A07;
    public C273418w A08;
    public C273418w A09;
    public C273418w A0A;
    public C273418w A0B;
    public C273418w A0C;
    public C273418w A0D;
    public C273418w A0E;
    public C273418w A0F;
    public C273418w A0G;
    public C273418w A0H;
    public C273418w A0I;
    public C273418w A0J;
    public C273418w A0K;
    public C35401fu A0L;
    public C35611gH A0M;
    public C35641gK A0N;
    public C114295Yt A0O;
    public C3B0 A0P;
    public C37221j9 A0Q;
    public C37311jI A0R;
    public C37291jG A0S;
    public InterfaceC76223ei A0T;
    public MailboxOrcaSlim$ThreadListObserverCallback A0U;
    public C1Uz A0V;
    public C30260EFn A0W;
    public ImmutableList A0X;
    public String A0Y;
    public Map A0Z;
    public AtomicBoolean A0a;
    public boolean A0b;
    public boolean A0c;
    public boolean A0d;
    public int A0e;
    public long A0f;
    public boolean A0g;

    private final int A00() {
        EnumC28201Db enumC28201DbA01 = this.A0N.A01();
        AbstractC68963Du abstractC68963Du = AbstractC68963Du.$redex_init_class;
        switch (enumC28201DbA01.ordinal()) {
            case 5:
                return 16;
            case 6:
                return 26;
            case 7:
                return 27;
            case 8:
                return 1;
            case 9:
                return 43;
            case 10:
                return 6;
            case 11:
                return 9;
            case 12:
                return AbstractC57242hM.A00(this.A05);
            case 13:
            case 14:
            case 15:
            default:
                return 0;
            case 16:
                return 25;
            case 17:
                return 2;
            case 18:
                return 39;
            case 19:
                return 40;
            case 20:
                return 41;
            case 21:
                return 42;
        }
    }

    private final C1OI A01() {
        return (C1OI) this.A0H.A00.get();
    }

    private final String A02() {
        EnumC28011By enumC28011ByA00 = this.A0N.A00();
        if (enumC28011ByA00 == EnumC28011By.A0L || enumC28011ByA00 == EnumC28011By.A0A || enumC28011ByA00 == EnumC28011By.A0e) {
            enumC28011ByA00 = EnumC28011By.A0M;
        }
        String str = enumC28011ByA00 == EnumC28011By.A09 ? "" : enumC28011ByA00.dbName;
        C24750yX.A0C(str);
        return str;
    }

    private final C03R A03() {
        C672032n c672032n;
        C35641gK c35641gK = this.A0N;
        return (c35641gK.A00() != EnumC28011By.A0A || (c672032n = (C672032n) c35641gK.A02().A00(C672032n.A02)) == null) ? new C03R(null, null) : C18N.A17(c672032n.A00, c672032n.A01);
    }

    private final void A04() {
        int i;
        C02M.A05("ThreadListItemSupplierImplementation.loadBeforeFromRemoteWithMinThread", -522398874);
        try {
            if (A0D()) {
                Integer numA02 = this.A0N.A00().A02();
                if (numA02 != null) {
                    ((CBN) C273418w.A0D(this.A0D)).A00(new C64182vV(this, 15), A00(), numA02.intValue());
                }
                i = -1336272629;
            } else {
                A01().A0I("load_thread_range_info_v2");
                Integer numA022 = this.A0N.A00().A02();
                if (numA022 != null) {
                    ((C37771kB) this.A0E.A00.get()).A03(new C64182vV(this, 16), numA022.intValue());
                }
                i = -1507044557;
            }
            C02M.A00(i);
        } catch (Throwable th) {
            C02M.A00(-191707377);
            throw th;
        }
    }

    public static final void A05(ThreadListItemSupplierImplementation threadListItemSupplierImplementation) {
        threadListItemSupplierImplementation.A0c = false;
        C03R c03rA03 = threadListItemSupplierImplementation.A03();
        ArrayList arrayList = (ArrayList) c03rA03.first;
        ArrayList arrayList2 = (ArrayList) c03rA03.second;
        C114295Yt c114295Yt = threadListItemSupplierImplementation.A0O;
        String strA02 = threadListItemSupplierImplementation.A02();
        C35641gK c35641gK = threadListItemSupplierImplementation.A0N;
        EnumC28011By enumC28011ByA00 = c35641gK.A00();
        Integer numA02 = enumC28011ByA00.A02();
        Long lA0b = numA02 != null ? C18O.A0b(numA02) : null;
        boolean z = !C18O.A1W(enumC28011ByA00, EnumC28011By.A0N);
        boolean zA1W = C18O.A1W(c35641gK.A01(), EnumC28201Db.A07);
        Integer numValueOf = Integer.valueOf(threadListItemSupplierImplementation.A00());
        int i = threadListItemSupplierImplementation.A03;
        boolean zA0B = threadListItemSupplierImplementation.A0B();
        AnonymousClass223 anonymousClass223 = (AnonymousClass223) C273418w.A0D(threadListItemSupplierImplementation.A08);
        FbUserSession fbUserSession = threadListItemSupplierImplementation.A05;
        C24750yX.A0G(fbUserSession, 0);
        C273418w.A0G(anonymousClass223.A01);
        c114295Yt.A00(new C71843Rt(threadListItemSupplierImplementation, 1), numValueOf, lA0b, strA02, arrayList, arrayList2, (Executor) ((C1CN) C273418w.A0D(threadListItemSupplierImplementation.A0I)).A01.getValue(), i, z, false, true, zA1W, true, true, zA0B, true, C5LG.A00(fbUserSession), threadListItemSupplierImplementation.A0C());
    }

    public static final void A06(ThreadListItemSupplierImplementation threadListItemSupplierImplementation) {
        threadListItemSupplierImplementation.A0b = false;
        int i = threadListItemSupplierImplementation.A02;
        if (i == 4) {
            C18960nH.A0F("MsysThreadListItemSupplierImplementation", "[LoadMoreIndicatorDebug] maybeLoadRemoteLoadMoreState: Skipped because already FULLY_LOADED");
            return;
        }
        C18960nH.A0F("MsysThreadListItemSupplierImplementation", AbstractC10760Rg.A0V("[LoadMoreIndicatorDebug] maybeLoadRemoteLoadMoreState: Requesting remote range, currentState=", i));
        MailboxFeature mailboxFeature = (MailboxFeature) C273418w.A0D(threadListItemSupplierImplementation.A0E);
        Integer numA02 = threadListItemSupplierImplementation.A0N.A00().A02();
        int iA00 = threadListItemSupplierImplementation.A00();
        C64182vV c64182vV = new C64182vV(threadListItemSupplierImplementation, 18);
        InterfaceExecutorC879147r interfaceExecutorC879147rA0P = C18N.A0P(mailboxFeature, 0);
        C1070751e c1070751eA07 = AbstractC62092re.A07(interfaceExecutorC879147rA0P);
        int iA002 = AbstractC62092re.A00(c64182vV, c1070751eA07, "loadOrcaThreadListRemoteRange");
        C18N.A1U(C18P.A1V(c1070751eA07, interfaceExecutorC879147rA0P, new C59028Tgz(c1070751eA07, numA02, mailboxFeature, iA00, iA002, 0), false), iA002);
    }

    public static final void A07(ThreadListItemSupplierImplementation threadListItemSupplierImplementation, long j, long j2) {
        threadListItemSupplierImplementation.A01().A0I("thread_ranges_query");
        Integer numA02 = threadListItemSupplierImplementation.A0N.A00().A02();
        if (numA02 != null) {
            int iIntValue = numA02.intValue();
            C2S9 c2s9 = (C2S9) C273418w.A0D(threadListItemSupplierImplementation.A0C);
            Integer numValueOf = Integer.valueOf(iIntValue);
            Long lValueOf = Long.valueOf(j);
            Long lValueOf2 = Long.valueOf(j2);
            C71953Sg c71953Sg = new C71953Sg(0);
            InterfaceExecutorC879147r interfaceExecutorC879147rARm = c2s9.mMailboxApiHandleMetaProvider.ARm(0);
            MailboxFutureImpl mailboxFutureImplA06 = AbstractC62092re.A06(interfaceExecutorC879147rARm, c71953Sg);
            if (interfaceExecutorC879147rARm.CtE(new NsQ(c2s9, mailboxFutureImplA06, numValueOf, lValueOf, null, lValueOf2, null, 0))) {
                return;
            }
            mailboxFutureImplA06.cancel(false);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:32:0x00a1  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final void A08(ThreadListItemSupplierImplementation threadListItemSupplierImplementation, long j, long j2) {
        int i;
        boolean z;
        InterfaceExecutorC879147r interfaceExecutorC879147rA0P;
        MailboxFutureImpl mailboxFutureImplA04;
        MailboxCallback c59084Thx;
        C35641gK c35641gK = threadListItemSupplierImplementation.A0N;
        EnumC28201Db enumC28201DbA01 = c35641gK.A01();
        EnumC28201Db enumC28201Db = EnumC28201Db.A07;
        Integer numA02 = c35641gK.A00().A02();
        if (enumC28201DbA01 == enumC28201Db) {
            if (numA02 == null) {
                return;
            }
            int iIntValue = numA02.intValue();
            CBN cbn = (CBN) C273418w.A0D(threadListItemSupplierImplementation.A0D);
            long j3 = iIntValue;
            int iA00 = AbstractC57242hM.A00(threadListItemSupplierImplementation.A05);
            Long lValueOf = Long.valueOf(j);
            Long lValueOf2 = Long.valueOf(j2);
            z = false;
            interfaceExecutorC879147rA0P = cbn.mMailboxApiHandleMetaProvider.ARm(0);
            mailboxFutureImplA04 = AbstractC62092re.A04(interfaceExecutorC879147rA0P);
            c59084Thx = new C59020Tgr(cbn, mailboxFutureImplA04, lValueOf, lValueOf2, iA00, j3);
        } else {
            if (numA02 == null) {
                return;
            }
            int iIntValue2 = numA02.intValue();
            CBN cbn2 = (CBN) C273418w.A0D(threadListItemSupplierImplementation.A0D);
            long j4 = iIntValue2;
            int iA002 = threadListItemSupplierImplementation.A00();
            Long lValueOf3 = Long.valueOf(j);
            Long lValueOf4 = Long.valueOf(j2);
            EnumC28201Db enumC28201DbA012 = threadListItemSupplierImplementation.A0N.A01();
            if (enumC28201DbA012 == EnumC28201Db.A0A || enumC28201DbA012 == enumC28201Db || enumC28201DbA012 == EnumC28201Db.A0D || enumC28201DbA012 == EnumC28201Db.A0C || enumC28201DbA012 == EnumC28201Db.A0P || enumC28201DbA012 == EnumC28201Db.A0G || enumC28201DbA012 == EnumC28201Db.A0F || enumC28201DbA012 == EnumC28201Db.A0H || enumC28201DbA012 == EnumC28201Db.A0E || enumC28201DbA012 == EnumC28201Db.A05) {
                i = 20;
                Integer numValueOf = Integer.valueOf(i);
                z = false;
                interfaceExecutorC879147rA0P = C18N.A0P(cbn2, 0);
                mailboxFutureImplA04 = AbstractC62092re.A04(interfaceExecutorC879147rA0P);
                c59084Thx = new C59084Thx(cbn2, mailboxFutureImplA04, lValueOf3, Long.MIN_VALUE, 0, lValueOf4, numValueOf, numValueOf, iA002, j4);
            } else {
                i = 10;
                if (enumC28201DbA012 == EnumC28201Db.A0B) {
                }
                Integer numValueOf2 = Integer.valueOf(i);
                z = false;
                interfaceExecutorC879147rA0P = C18N.A0P(cbn2, 0);
                mailboxFutureImplA04 = AbstractC62092re.A04(interfaceExecutorC879147rA0P);
                c59084Thx = new C59084Thx(cbn2, mailboxFutureImplA04, lValueOf3, Long.MIN_VALUE, 0, lValueOf4, numValueOf2, numValueOf2, iA002, j4);
            }
        }
        if (interfaceExecutorC879147rA0P.CtE(c59084Thx)) {
            return;
        }
        mailboxFutureImplA04.cancel(z);
    }

    /* JADX WARN: Removed duplicated region for block: B:43:0x0198 A[Catch: all -> 0x01dd, TryCatch #1 {all -> 0x01dd, blocks: (B:3:0x004e, B:6:0x0055, B:8:0x005d, B:12:0x00a2, B:16:0x00bb, B:17:0x00c9, B:19:0x00cd, B:21:0x00db, B:22:0x00e0, B:24:0x0102, B:25:0x010f, B:27:0x0115, B:29:0x011d, B:39:0x0181, B:57:0x01dc, B:41:0x0189, B:43:0x0198, B:44:0x019a, B:52:0x01c2, B:53:0x01c4, B:51:0x01aa, B:31:0x0139, B:33:0x0148, B:34:0x0155, B:36:0x015b, B:38:0x0163, B:9:0x008f, B:11:0x0093), top: B:63:0x004e }] */
    /* JADX WARN: Removed duplicated region for block: B:46:0x019e  */
    /* JADX WARN: Removed duplicated region for block: B:47:0x019f  */
    /* JADX WARN: Removed duplicated region for block: B:9:0x008f A[Catch: all -> 0x01dd, TryCatch #1 {all -> 0x01dd, blocks: (B:3:0x004e, B:6:0x0055, B:8:0x005d, B:12:0x00a2, B:16:0x00bb, B:17:0x00c9, B:19:0x00cd, B:21:0x00db, B:22:0x00e0, B:24:0x0102, B:25:0x010f, B:27:0x0115, B:29:0x011d, B:39:0x0181, B:57:0x01dc, B:41:0x0189, B:43:0x0198, B:44:0x019a, B:52:0x01c2, B:53:0x01c4, B:51:0x01aa, B:31:0x0139, B:33:0x0148, B:34:0x0155, B:36:0x015b, B:38:0x0163, B:9:0x008f, B:11:0x0093), top: B:63:0x004e }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final void A09(ThreadListItemSupplierImplementation threadListItemSupplierImplementation, List list, int i) {
        C37291jG c37291jG;
        C37091iv c37091iv;
        int i2 = threadListItemSupplierImplementation.A00;
        StringBuilder sb = new StringBuilder();
        sb.append("[LoadMoreIndicatorDebug] onThreadListReady: threadListSize=");
        sb.append(list.size());
        sb.append(", incomingState=");
        sb.append(i);
        sb.append(", prevLegacyState=");
        sb.append(i2);
        sb.append(", localState=");
        sb.append(threadListItemSupplierImplementation.A01);
        sb.append(", remoteState=");
        sb.append(threadListItemSupplierImplementation.A02);
        C18960nH.A0F("MsysThreadListItemSupplierImplementation", sb.toString());
        C02M.A05("OrcaThreadListObserverCallback", -396783594);
        try {
            if (threadListItemSupplierImplementation.A0g) {
                int size = list.size();
                int i3 = threadListItemSupplierImplementation.A0e;
                if (size > i3) {
                    C18960nH.A0F("MsysThreadListItemSupplierImplementation", AbstractC10760Rg.A0C(i3, list.size(), "[LoadMoreIndicatorDebug] onThreadListReady: Load more completed, old size=", ", new size="));
                    C1OI c1oiA01 = threadListItemSupplierImplementation.A01();
                    int i4 = threadListItemSupplierImplementation.A0e;
                    int size2 = list.size();
                    c1oiA01.A0P("thread_count_before_fetch", i4);
                    c1oiA01.A0P("thread_count_after_fetch", size2);
                    C1OI c1oiA012 = threadListItemSupplierImplementation.A01();
                    c1oiA012.A04.execute(new C2NH(c1oiA012));
                    threadListItemSupplierImplementation.A0g = false;
                } else if (threadListItemSupplierImplementation.A0g) {
                    C18960nH.A0F("MsysThreadListItemSupplierImplementation", AbstractC10760Rg.A0C(threadListItemSupplierImplementation.A0e, list.size(), "[LoadMoreIndicatorDebug] onThreadListReady: loadMoreRequested=true but thread count did not increase! old size=", ", new size="));
                }
            }
            threadListItemSupplierImplementation.A0a.set(true);
            threadListItemSupplierImplementation.A0X = ImmutableList.copyOf((Collection) list);
            threadListItemSupplierImplementation.A0e = list.size();
            if (threadListItemSupplierImplementation.A00 != i && i == 4) {
                C18960nH.A0F("MsysThreadListItemSupplierImplementation", "[LoadMoreIndicatorDebug] onThreadListReady: State transitioning to FULLY_LOADED - indicator should be dismissed");
                threadListItemSupplierImplementation.A01().A0e(false, C0RG.A00);
            }
            threadListItemSupplierImplementation.A00 = i;
            if (i2 != i) {
                C18960nH.A0F("MsysThreadListItemSupplierImplementation", AbstractC10760Rg.A0C(i2, i, "[LoadMoreIndicatorDebug] onThreadListReady: Legacy state transitioned from ", " to "));
                if (i == 3) {
                    C18960nH.A0F("MsysThreadListItemSupplierImplementation", "[LoadMoreIndicatorDebug] State changed to IS_LOADING_MORE_REMOTE - indicator will show loading spinner");
                }
            }
            threadListItemSupplierImplementation.A0M.A00("MSYS_THREAD_LIST", AbstractC65732yL.A00(C0RG.A0N));
            C36711iD c36711iD = (C36711iD) AbstractC272018e.A05(68092);
            FbUserSession fbUserSession = threadListItemSupplierImplementation.A05;
            int i5 = 0;
            if (!c36711iD.A02(fbUserSession)) {
                try {
                    C272118f.A01(163937);
                    EnumC28201Db enumC28201DbA01 = threadListItemSupplierImplementation.A0N.A01();
                    C24750yX.A0C(enumC28201DbA01);
                    if (C35701gQ.A00(fbUserSession, enumC28201DbA01)) {
                        C2RD c2rd = (C2RD) C272118f.A01(67225);
                        for (Object obj : list) {
                            int i6 = i5 + 1;
                            if (i5 < 0) {
                                AbstractC16250gj.A1L();
                                throw C0RU.createAndThrow();
                            }
                            ThreadSummary threadSummary = (ThreadSummary) obj;
                            c2rd.A07(fbUserSession, enumC28201DbA01, String.valueOf(threadSummary.A0i.A0w()), i5, threadSummary.A0O, threadListItemSupplierImplementation.A0L.A01, C2P5.A0H(threadSummary));
                            i5 = i6;
                        }
                    }
                    ThreadSummary threadSummary2 = (ThreadSummary) AbstractC12100Xa.A0V(threadListItemSupplierImplementation.A0X);
                    if (threadSummary2 == null) {
                    }
                    c37291jG = threadListItemSupplierImplementation.A0S;
                    if (c37291jG != null) {
                    }
                    ((AbstractC63092tJ) threadListItemSupplierImplementation.A0G.A00.get()).A0J("thread_list");
                    C02M.A00(1041890231);
                } catch (Throwable th) {
                    throw th;
                }
            }
            C3MG c3mg = (C3MG) AbstractC272018e.A05(69162);
            for (Object obj2 : list) {
                int i7 = i5 + 1;
                if (i5 < 0) {
                    AbstractC16250gj.A1L();
                    throw C0RU.createAndThrow();
                }
                String str = threadListItemSupplierImplementation.A0Y;
                EnumC28201Db enumC28201DbA012 = threadListItemSupplierImplementation.A0N.A01();
                C24750yX.A0C(enumC28201DbA012);
                c3mg.A03(fbUserSession, enumC28201DbA012, str, C18O.A0g(((ThreadSummary) obj2).A0i), i5);
                i5 = i7;
            }
            ThreadSummary threadSummary22 = (ThreadSummary) AbstractC12100Xa.A0V(threadListItemSupplierImplementation.A0X);
            long j = threadSummary22 == null ? threadSummary22.A0N : Long.MAX_VALUE;
            c37291jG = threadListItemSupplierImplementation.A0S;
            if (c37291jG != null) {
                if (j == Long.MAX_VALUE) {
                    c37091iv = C37091iv.A04;
                } else {
                    C37091iv c37091iv2 = C37091iv.A04;
                    Parcelable.Creator creator = ThreadsCollection.CREATOR;
                    ThreadsCollection threadsCollection = new ThreadsCollection(threadListItemSupplierImplementation.A0X, false);
                    EnumC37101iw enumC37101iw = EnumC37101iw.A03;
                    DataFetchDisposition dataFetchDisposition = DataFetchDisposition.A0H;
                    C24750yX.A0D(dataFetchDisposition);
                    c37091iv = new C37091iv(dataFetchDisposition, threadsCollection, enumC37101iw, j);
                }
                c37291jG.A03(c37091iv);
            }
            ((AbstractC63092tJ) threadListItemSupplierImplementation.A0G.A00.get()).A0J("thread_list");
            C02M.A00(1041890231);
        } catch (Throwable th2) {
            ((AbstractC63092tJ) threadListItemSupplierImplementation.A0G.A00.get()).A0J("thread_list");
            C02M.A00(1942908541);
            throw th2;
        }
    }

    private final boolean A0A() {
        EnumC28201Db enumC28201DbA01 = this.A0N.A01();
        return enumC28201DbA01 == EnumC28201Db.A0A || enumC28201DbA01 == EnumC28201Db.A07 || enumC28201DbA01 == EnumC28201Db.A0D || enumC28201DbA01 == EnumC28201Db.A0C || enumC28201DbA01 == EnumC28201Db.A0P || enumC28201DbA01 == EnumC28201Db.A0B || enumC28201DbA01 == EnumC28201Db.A05;
    }

    private final boolean A0B() {
        C35641gK c35641gK = this.A0N;
        EnumC28201Db enumC28201DbA01 = c35641gK.A01();
        if (enumC28201DbA01 == EnumC28201Db.A0P) {
            return true;
        }
        EnumC28011By enumC28011ByA00 = c35641gK.A00();
        if (enumC28011ByA00 == EnumC28011By.A09) {
            C272118f.A01(67967);
            if (C18N.A1X(C1CO.A0A(this.A05), 36324140446602492L)) {
                return true;
            }
        }
        return enumC28011ByA00 == EnumC28011By.A0M && enumC28201DbA01 == EnumC28201Db.A02 && C18N.A1X(C1CO.A03(), 72343059039397337L);
    }

    private final boolean A0C() {
        C35641gK c35641gK = this.A0N;
        if (c35641gK.A00() != EnumC28011By.A0M || c35641gK.A01() != EnumC28201Db.A02) {
            return false;
        }
        C272118f.A01(68545);
        return C1Tk.A01(this.A05);
    }

    private final boolean A0D() {
        EnumC28201Db enumC28201DbA01;
        return A0A() || (enumC28201DbA01 = this.A0N.A01()) == EnumC28201Db.A0L || enumC28201DbA01 == EnumC28201Db.A0B || enumC28201DbA01 == EnumC28201Db.A05 || enumC28201DbA01 == EnumC28201Db.A03 || enumC28201DbA01 == EnumC28201Db.A04 || enumC28201DbA01 == EnumC28201Db.A0G || enumC28201DbA01 == EnumC28201Db.A0F || enumC28201DbA01 == EnumC28201Db.A0H || enumC28201DbA01 == EnumC28201Db.A0E;
    }

    /* JADX WARN: Removed duplicated region for block: B:39:0x0074 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final boolean A0E(FbUserSession fbUserSession, C35641gK c35641gK) {
        EnumC28011By enumC28011ByA00;
        C24750yX.A0G(c35641gK, 0);
        C24750yX.A0G(fbUserSession, 1);
        C272118f.A01(67424);
        if (!((MobileConfigUnsafeContext) C1CO.A03()).Ac4(72343059039397337L) && (enumC28011ByA00 = c35641gK.A00()) != EnumC28011By.A09 && enumC28011ByA00 != EnumC28011By.A0V && enumC28011ByA00 != EnumC28011By.A0T && enumC28011ByA00 != EnumC28011By.A0O && enumC28011ByA00 != EnumC28011By.A0N && enumC28011ByA00 != EnumC28011By.A0d && enumC28011ByA00 != EnumC28011By.A0L && enumC28011ByA00 != EnumC28011By.A0A && enumC28011ByA00 != EnumC28011By.A0e && enumC28011ByA00 != EnumC28011By.A0R && enumC28011ByA00 != EnumC28011By.A0F) {
            if (enumC28011ByA00 == EnumC28011By.A0M && ((Boolean) AbstractC272018e.A05(98344)).booleanValue()) {
                EnumC28201Db enumC28201DbA01 = c35641gK.A01();
                C24750yX.A0C(enumC28201DbA01);
                if (!C35331fn.A05.contains(enumC28201DbA01)) {
                }
            } else if (!((C35701gQ) C272118f.A01(163937)).A06(fbUserSession, c35641gK)) {
                return false;
            }
        }
        return true;
    }

    public final ImmutableList A0F() {
        String str;
        String strA0i;
        String strA0V;
        StaticUnitConfig staticUnitConfig;
        Integer num;
        TriState triState;
        HeterogeneousMap heterogeneousMap;
        C02M.A05("ThreadListItemSupplierImplementation.getInboxItems", -1022577347);
        try {
            ImmutableList.Builder builder = ImmutableList.builder();
            C477128c c477128cA01 = ((C28X) this.A09.A00.get()).A01(this.A05, this.A0X);
            LinkedHashSet linkedHashSet = new LinkedHashSet();
            Parcelable.Creator creator = HeterogeneousMap.CREATOR;
            C35821gg c35821ggA00 = C35811gf.A00();
            AnonymousClass289 anonymousClass289 = C22949AuM.A01;
            C35641gK c35641gK = this.A0N;
            EnumC28201Db enumC28201DbA01 = c35641gK.A01();
            C24750yX.A0C(enumC28201DbA01);
            c35821ggA00.A01(anonymousClass289, new C22949AuM(enumC28201DbA01));
            HeterogeneousMap heterogeneousMapA00 = c35821ggA00.A00();
            Iterator<E> it = this.A0X.iterator();
            while (it.hasNext()) {
                ThreadSummary threadSummary = (ThreadSummary) it.next();
                if (c35641gK.A00() == EnumC28011By.A0M && (heterogeneousMap = (HeterogeneousMap) this.A0Z.get(threadSummary.A0i)) != null) {
                    heterogeneousMapA00 = heterogeneousMap;
                }
                C37221j9 c37221j9 = this.A0Q;
                StaticUnitConfig staticUnitConfig2 = c477128cA01.apply(threadSummary) ? A0h : A0i;
                C24750yX.A0F(threadSummary);
                ThreadKey threadKey = threadSummary.A0i;
                C24750yX.A0C(threadKey);
                C37311jI c37311jI = this.A0R;
                if (c37311jI.A01) {
                    ImmutableSet immutableSetA08 = ImmutableSet.A08(c37311jI.A02);
                    C24750yX.A0C(immutableSetA08);
                    triState = immutableSetA08.contains(threadKey) ? TriState.YES : TriState.NO;
                } else {
                    triState = TriState.UNSET;
                }
                builder.add((Object) c37221j9.A03(triState, staticUnitConfig2, threadSummary, heterogeneousMapA00));
                if (((MobileConfigUnsafeContext) C1CO.A03()).Ac4(72343059039397337L)) {
                    ImmutableList immutableList = threadSummary.A1B;
                    C24750yX.A0C(immutableList);
                    Iterator<E> it2 = immutableList.iterator();
                    while (it2.hasNext()) {
                        String str2 = ((ThreadParticipant) it2.next()).A05.A0G.f3830id;
                        C24750yX.A0C(str2);
                        linkedHashSet.add(Long.valueOf(Long.parseLong(str2)));
                    }
                }
            }
            StringBuilder sb = new StringBuilder();
            sb.append("[LoadMoreDebug] createMoreThreadsItem: localState=");
            sb.append(this.A01);
            sb.append(", remoteState=");
            sb.append(this.A02);
            sb.append(", legacyState=");
            sb.append(this.A00);
            sb.append(", threadCount=");
            sb.append(this.A0X.size());
            C18960nH.A0F("MsysThreadListItemSupplierImplementation", sb.toString());
            if (((MobileConfigUnsafeContext) C1CO.A03()).Ac4(72343059039397337L)) {
                int i = this.A01;
                if (i != 1 && this.A02 == 3) {
                    strA0i = AbstractC10760Rg.A0i("[LoadMoreDebug] Showing LOADING spinner - localState=", ", remoteState=IS_LOADING_MORE_REMOTE", i);
                    C18960nH.A0F("MsysThreadListItemSupplierImplementation", strA0i);
                    staticUnitConfig = A0i;
                    num = C0RG.A0C;
                    builder.add((Object) new C477428f(staticUnitConfig, num, ""));
                } else if (this.A02 == 4 && i == 5) {
                    strA0V = "[LoadMoreDebug] DISMISSING indicator - localState=LOCAL_LOADED_REMOTE_UNKNOWN, remoteState=FULLY_LOADED,";
                    C18960nH.A0F("MsysThreadListItemSupplierImplementation", strA0V);
                } else {
                    str = "[LoadMoreDebug] Showing AUTO indicator - did not match LOADING or DISMISS conditions";
                    C18960nH.A0F("MsysThreadListItemSupplierImplementation", str);
                    staticUnitConfig = A0i;
                    num = C0RG.A00;
                    builder.add((Object) new C477428f(staticUnitConfig, num, ""));
                }
            } else {
                int i2 = this.A00;
                if (i2 != 1 && i2 != 2) {
                    if (i2 == 3) {
                        strA0i = "[LoadMoreDebug] Legacy path: Showing LOADING spinner";
                        C18960nH.A0F("MsysThreadListItemSupplierImplementation", strA0i);
                        staticUnitConfig = A0i;
                        num = C0RG.A0C;
                        builder.add((Object) new C477428f(staticUnitConfig, num, ""));
                    } else if (i2 != 5) {
                        strA0V = AbstractC10760Rg.A0V("[LoadMoreDebug] Legacy path: DISMISSING indicator - state=", i2);
                        C18960nH.A0F("MsysThreadListItemSupplierImplementation", strA0V);
                    }
                }
                str = "[LoadMoreDebug] Legacy path: Showing AUTO indicator";
                C18960nH.A0F("MsysThreadListItemSupplierImplementation", str);
                staticUnitConfig = A0i;
                num = C0RG.A00;
                builder.add((Object) new C477428f(staticUnitConfig, num, ""));
            }
            if (((MobileConfigUnsafeContext) C1CO.A03()).Ac4(72343059039397337L)) {
                final C3B0 c3b0 = this.A0P;
                ArrayList arrayList = new ArrayList(AbstractC12100Xa.A0m(linkedHashSet));
                C48332Ba c48332Ba = (C48332Ba) c3b0.A01.A00.get();
                ArrayList arrayList2 = new ArrayList(AnonymousClass177.A1Q(arrayList, 10));
                Iterator it3 = arrayList.iterator();
                while (it3.hasNext()) {
                    arrayList2.add(UserKey.A00(Long.valueOf(((Number) it3.next()).longValue())));
                }
                ImmutableList immutableListA01 = c48332Ba.A01(ImmutableList.copyOf((Collection) arrayList2));
                C24750yX.A0C(immutableListA01);
                ArrayList arrayList3 = new ArrayList(AnonymousClass177.A1Q(immutableListA01, 10));
                Iterator<E> it4 = immutableListA01.iterator();
                while (it4.hasNext()) {
                    String str3 = ((User) it4.next()).A0n.f3830id;
                    C24750yX.A0C(str3);
                    arrayList3.add(Long.valueOf(Long.parseLong(str3)));
                }
                arrayList.removeAll(arrayList3);
                if (!arrayList.isEmpty()) {
                    ((C475527g) c3b0.A00.A00.get()).A07(new HNC() { // from class: X.3Rp
                        @Override // p000X.HNC
                        public final void Bwj(ImmutableList immutableList2) {
                            C24750yX.A0G(immutableList2, 0);
                            ((C48332Ba) C273418w.A0D(c3b0.A01)).A03(immutableList2);
                            immutableList2.size();
                        }
                    }, ImmutableList.copyOf((Collection) arrayList));
                }
            }
            C37311jI c37311jI2 = this.A0R;
            if (c37311jI2.A01) {
                ImmutableList immutableList2 = this.A0X;
                if (this.A0N.A00() != EnumC28011By.A0M) {
                    Context context = this.A04;
                    C24750yX.A0G(context, 0);
                    Intent intent = new Intent("FOLDER_MULTI_SELECT_THREAD_SELECTED");
                    InterfaceC90234Iy interfaceC90234Iy = (InterfaceC90234Iy) AbstractC272018e.A08(context, null, 65552);
                    FbUserSession fbUserSession = C19p.A07;
                    C1BN.A06(interfaceC90234Iy);
                    ((C49Y) C28231Dh.A01(context, 65619)).Cur(intent);
                } else {
                    Context context2 = this.A04;
                    ImmutableSet immutableSetA082 = ImmutableSet.A08(c37311jI2.A02);
                    C24750yX.A0C(immutableSetA082);
                    MultiSelectBroadcastReceiver$BulkActionsConfig multiSelectBroadcastReceiver$BulkActionsConfigA00 = C3EA.A00(immutableList2, immutableSetA082);
                    C24750yX.A0G(context2, 0);
                    Intent intentA08 = AnonymousClass001.A08("INBOX_MULTI_SELECT_THREAD_SELECTED");
                    intentA08.putExtra("multi_select_bulk_actions_config", multiSelectBroadcastReceiver$BulkActionsConfigA00);
                    C1BN.A0D(context2);
                    C18Q.A0K(context2, intentA08);
                }
            }
            ImmutableList immutableListBuild = builder.build();
            C24750yX.A0C(immutableListBuild);
            C02M.A00(-645788614);
            return immutableListBuild;
        } catch (Throwable th) {
            C02M.A00(-326614521);
            throw th;
        }
    }

    @NeverInline
    public final void A0G() {
        C1Uz c1Uz;
        this.A0d = false;
        if (((MobileConfigUnsafeContext) C1CO.A03()).Ac4(72343059039397337L) || (c1Uz = this.A0V) == null) {
            return;
        }
        c1Uz.A02();
    }

    public final void A0H() {
        this.A0d = true;
        if (!C18N.A1X(C1CO.A03(), 72343059039397337L)) {
            C1Uz c1Uz = this.A0V;
            if (c1Uz != null) {
                c1Uz.A03();
                return;
            }
            return;
        }
        if (this.A0c) {
            A05(this);
        }
        if (this.A0b) {
            A06(this);
        }
    }

    public final void A0I() {
        int i;
        C1Uz c1Uz;
        int i2;
        C02M.A05("ThreadListItemSupplierImplementation.legacyStartLoadMoreThreads", 1696397637);
        try {
            C1OI c1oiA01 = A01();
            String str = this.A0N.A00().dbName;
            C24750yX.A0B(str);
            c1oiA01.A0V("folder_name", str);
            A01().A0V("fetch_path", DGWRegionHintManager.SERVICE_KEY_MSYS);
            this.A0X.size();
            this.A0X.size();
            if (((MobileConfigUnsafeContext) C1CO.A03()).Ac4(72343059039397337L)) {
                int size = this.A0X.size();
                if (this.A01 == 1 && (i2 = size + 10) > this.A03) {
                    this.A0g = true;
                    A01().A0e(true, C0RG.A01);
                    A01().A0d(false);
                    this.A03 = i2;
                    A05(this);
                } else if (this.A02 == 2 && C273418w.A00(this.A07) > this.A0f + 200) {
                    this.A0g = true;
                    A01().A0e(true, C0RG.A0C);
                    A01().A0d(true);
                    this.A0f = C273418w.A00(this.A07);
                    A04();
                }
            } else {
                int i3 = this.A00;
                if ((i3 == 2 || (i3 == 5 && A0D())) && ((InterfaceC17960lN) this.A07.A00.get()).now() > this.A0f + 200) {
                    this.A0g = true;
                    A01().A0e(true, C0RG.A0C);
                    A01().A0d(true);
                    this.A0f = ((InterfaceC17960lN) this.A07.A00.get()).now();
                    A04();
                    i = this.A03 + 20;
                    this.A03 = i;
                    c1Uz = this.A0V;
                    if (c1Uz != null) {
                        c1Uz.A04(i);
                    }
                } else if (this.A00 == 1 && C273418w.A00(this.A07) > this.A0f + 200) {
                    this.A0g = true;
                    A01().A0e(true, C0RG.A01);
                    A01().A0d(false);
                    this.A0f = C273418w.A00(this.A07);
                    i = this.A03 + 20;
                    this.A03 = i;
                    c1Uz = this.A0V;
                    if (c1Uz != null) {
                        c1Uz.A04(i);
                    }
                }
            }
            C02M.A00(1380476215);
        } catch (Throwable th) {
            C02M.A00(-1333370669);
            throw th;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:23:0x0078 A[Catch: all -> 0x01ca, TryCatch #1 {all -> 0x01ca, blocks: (B:3:0x0008, B:5:0x0014, B:7:0x0018, B:9:0x001c, B:11:0x0020, B:13:0x0024, B:14:0x0037, B:16:0x0051, B:18:0x0057, B:41:0x00d6, B:43:0x00e5, B:47:0x0111, B:49:0x011b, B:50:0x013a, B:55:0x019a, B:51:0x0145, B:53:0x016d, B:46:0x010e, B:44:0x00ff, B:19:0x0065, B:21:0x0069, B:24:0x0081, B:26:0x0085, B:28:0x0089, B:30:0x008d, B:32:0x0093, B:34:0x0099, B:35:0x009d, B:39:0x00cc, B:59:0x01c3, B:60:0x01c9, B:23:0x0078, B:36:0x00a5, B:38:0x00b1), top: B:66:0x0008, inners: #0 }] */
    /* JADX WARN: Removed duplicated region for block: B:35:0x009d A[Catch: all -> 0x01ca, TRY_LEAVE, TryCatch #1 {all -> 0x01ca, blocks: (B:3:0x0008, B:5:0x0014, B:7:0x0018, B:9:0x001c, B:11:0x0020, B:13:0x0024, B:14:0x0037, B:16:0x0051, B:18:0x0057, B:41:0x00d6, B:43:0x00e5, B:47:0x0111, B:49:0x011b, B:50:0x013a, B:55:0x019a, B:51:0x0145, B:53:0x016d, B:46:0x010e, B:44:0x00ff, B:19:0x0065, B:21:0x0069, B:24:0x0081, B:26:0x0085, B:28:0x0089, B:30:0x008d, B:32:0x0093, B:34:0x0099, B:35:0x009d, B:39:0x00cc, B:59:0x01c3, B:60:0x01c9, B:23:0x0078, B:36:0x00a5, B:38:0x00b1), top: B:66:0x0008, inners: #0 }] */
    /* JADX WARN: Removed duplicated region for block: B:44:0x00ff A[Catch: all -> 0x01ca, TryCatch #1 {all -> 0x01ca, blocks: (B:3:0x0008, B:5:0x0014, B:7:0x0018, B:9:0x001c, B:11:0x0020, B:13:0x0024, B:14:0x0037, B:16:0x0051, B:18:0x0057, B:41:0x00d6, B:43:0x00e5, B:47:0x0111, B:49:0x011b, B:50:0x013a, B:55:0x019a, B:51:0x0145, B:53:0x016d, B:46:0x010e, B:44:0x00ff, B:19:0x0065, B:21:0x0069, B:24:0x0081, B:26:0x0085, B:28:0x0089, B:30:0x008d, B:32:0x0093, B:34:0x0099, B:35:0x009d, B:39:0x00cc, B:59:0x01c3, B:60:0x01c9, B:23:0x0078, B:36:0x00a5, B:38:0x00b1), top: B:66:0x0008, inners: #0 }] */
    /* JADX WARN: Removed duplicated region for block: B:46:0x010e A[Catch: all -> 0x01ca, PHI: r4
      0x010e: PHI (r4v2 long) = (r4v1 long), (r4v10 long) binds: [B:45:0x010c, B:42:0x00e3] A[DONT_GENERATE, DONT_INLINE], TryCatch #1 {all -> 0x01ca, blocks: (B:3:0x0008, B:5:0x0014, B:7:0x0018, B:9:0x001c, B:11:0x0020, B:13:0x0024, B:14:0x0037, B:16:0x0051, B:18:0x0057, B:41:0x00d6, B:43:0x00e5, B:47:0x0111, B:49:0x011b, B:50:0x013a, B:55:0x019a, B:51:0x0145, B:53:0x016d, B:46:0x010e, B:44:0x00ff, B:19:0x0065, B:21:0x0069, B:24:0x0081, B:26:0x0085, B:28:0x0089, B:30:0x008d, B:32:0x0093, B:34:0x0099, B:35:0x009d, B:39:0x00cc, B:59:0x01c3, B:60:0x01c9, B:23:0x0078, B:36:0x00a5, B:38:0x00b1), top: B:66:0x0008, inners: #0 }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void A0J() {
        long j;
        C02M.A05("ThreadListItemSupplierImplementation.onSubscribe", -1096763850);
        try {
            EnumC28011By enumC28011ByA00 = this.A0N.A00();
            if (enumC28011ByA00 == EnumC28011By.A09 || enumC28011ByA00 == EnumC28011By.A0d || enumC28011ByA00 == EnumC28011By.A0R || enumC28011ByA00 == EnumC28011By.A0F) {
                A07(this, Long.MAX_VALUE, Long.MAX_VALUE);
            } else if (enumC28011ByA00 == EnumC28011By.A0T) {
                A07(this, Long.MAX_VALUE, Long.MAX_VALUE);
                ((C5Q4) C273418w.A0D(this.A0J)).A0A();
            } else if (enumC28011ByA00 == EnumC28011By.A0O) {
                if (((C41121qz) C272118f.A01(83029)).A03()) {
                }
            } else if (enumC28011ByA00 == EnumC28011By.A0L || enumC28011ByA00 == EnumC28011By.A0e) {
                C02M.A05("ThreadListItemSupplierImplementation.maybeInitFTRFromRemote", 761813236);
                try {
                    Integer numA02 = this.A0N.A00().A02();
                    if (numA02 != null) {
                        ((CBN) C273418w.A0D(this.A0D)).A00(new C64182vV(this, 17), A00(), numA02.intValue());
                    }
                    C02M.A00(-1947213988);
                } catch (Throwable th) {
                    C02M.A00(-457527307);
                    throw th;
                }
            } else if (enumC28011ByA00 == EnumC28011By.A0M) {
                if (!A0A()) {
                    if (A0D()) {
                        A04();
                    }
                }
            }
            C273418w.A0C(((C30591Op) C273418w.A0D(this.A0A)).A01).markerPoint(283652050, "MSYS_QUERY_START");
            EnumC28011By enumC28011By = EnumC28011By.A0M;
            if (enumC28011ByA00 != enumC28011By || A0D()) {
                j = 72343059039397337L;
                if (C18N.A1X(C1CO.A03(), 72343059039397337L)) {
                    A05(this);
                }
            } else {
                j = 72343059039397337L;
                if (C18N.A1X(C1CO.A03(), 72343059039397337L)) {
                    SettableFuture settableFuture = ((C28261Dk) AbstractC29061Hl.A06(this.A05, 68079)).A00;
                    if (settableFuture != null) {
                        C1E6.A0E(new C62602sU(this, 2), settableFuture, (Executor) ((C1CN) C273418w.A0D(this.A0I)).A01.getValue());
                    }
                }
            }
            if (C18N.A1X(C1CO.A03(), j)) {
                this.A0M.A00("MSYS_THREAD_LIST", AbstractC65732yL.A00(C0RG.A0Y));
                ((C4GJ) C273418w.A0D(this.A0B)).A08(new C64182vV(this, 19));
            } else {
                C03R c03rA03 = A03();
                ArrayList arrayList = (ArrayList) c03rA03.first;
                ArrayList arrayList2 = (ArrayList) c03rA03.second;
                C1TG c1tg = (C1TG) C273418w.A0D(this.A0F);
                String strA02 = A02();
                EnumC28011By enumC28011ByA002 = this.A0N.A00();
                Integer numA022 = enumC28011ByA002.A02();
                c1tg.A00(this.A0U, numA022, strA02, arrayList, arrayList2, A00(), this.A03, 0, !C18O.A1W(enumC28011ByA002, EnumC28011By.A0N), false, false, false, false, A0B(), false, A0C()).D4A(new C62232rt(this, 12));
            }
            this.A0R.A00 = new C3SE(this, 0);
            if (enumC28011ByA00 == enumC28011By) {
                C37291jG c37291jG = new C37291jG((C37271jE) C1Y5.A00("com_facebook_messaging_threadlist_plugins_interfaces_threadmetadataloader_ThreadMetadataLoaderInterfaceSpec", "Inbox", new Object[]{this.A04, this.A05, new InterfaceC89254Ef() { // from class: X.3SF
                    @Override // p000X.InterfaceC89254Ef
                    public void CFT(String str, List list) {
                        AnonymousClass499 anonymousClass499A00;
                        C24750yX.A0G(list, 1);
                        ThreadListItemSupplierImplementation threadListItemSupplierImplementation = this.A00;
                        StaticUnitConfig staticUnitConfig = ThreadListItemSupplierImplementation.A0h;
                        C37291jG c37291jG2 = threadListItemSupplierImplementation.A0S;
                        if (c37291jG2 == null || (anonymousClass499A00 = c37291jG2.A00(str)) == null) {
                            return;
                        }
                        ImmutableList immutableList = threadListItemSupplierImplementation.A0X;
                        int iA00 = C03S.A00(AnonymousClass177.A1Q(immutableList, 10));
                        if (iA00 < 16) {
                            iA00 = 16;
                        }
                        LinkedHashMap linkedHashMap = new LinkedHashMap(iA00);
                        Iterator<E> it = immutableList.iterator();
                        while (it.hasNext()) {
                            Object next = it.next();
                            linkedHashMap.put(((ThreadSummary) next).A0i, next);
                        }
                        for (Object obj : list) {
                            ThreadSummary threadSummary = (ThreadSummary) linkedHashMap.get(obj);
                            if (threadSummary != null) {
                                Map map = threadListItemSupplierImplementation.A0Z;
                                HeterogeneousMap heterogeneousMap = (HeterogeneousMap) map.get(obj);
                                Parcelable.Creator creator = HeterogeneousMap.CREATOR;
                                C35821gg c35821ggA00 = heterogeneousMap == null ? C35811gf.A00() : C35811gf.A01(heterogeneousMap);
                                C4BY c4byB07 = anonymousClass499A00.B07(threadSummary);
                                if (c4byB07 != null) {
                                    AnonymousClass289 anonymousClass289Auy = anonymousClass499A00.Auy();
                                    C24750yX.A0G(anonymousClass289Auy, 0);
                                    c35821ggA00.A01(anonymousClass289Auy, c4byB07);
                                }
                                map.put(obj, c35821ggA00.A00());
                            }
                        }
                        threadListItemSupplierImplementation.A0M.A00("MSYS_THREAD_LIST", AbstractC10760Rg.A0Z("threadMetadata changed, finderKey:", str));
                    }
                }, enumC28011ByA00}));
                this.A0S = c37291jG;
                c37291jG.A01();
            }
            C02M.A00(347635260);
        } catch (Throwable th2) {
            C02M.A00(-1653915064);
            throw th2;
        }
    }

    public final void A0K() {
        if (C18N.A1X(C1CO.A03(), 72343059039397337L)) {
            ((C4GJ) C273418w.A0D(this.A0B)).A08(new C64182vV(this, 20));
        } else {
            C1Uz c1Uz = this.A0V;
            if (c1Uz != null) {
                c1Uz.DGk();
                this.A0V = null;
            }
        }
        C37291jG c37291jG = this.A0S;
        if (c37291jG != null) {
            c37291jG.A02();
        }
        this.A0S = null;
    }

    public final void A0L() {
        C35641gK c35641gK = this.A0N;
        if (c35641gK.A00() == EnumC28011By.A0M && c35641gK.A01() == EnumC28201Db.A02 && C18N.A1X(C1CO.A03(), 72343059039397337L)) {
            return;
        }
        this.A01 = 0;
        this.A02 = 0;
        A07(this, Long.MAX_VALUE, Long.MAX_VALUE);
    }

    /* JADX WARN: Removed duplicated region for block: B:9:0x0032  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void A0M(C478428q c478428q) {
        C37091iv c37091iv;
        C24750yX.A0G(c478428q, 0);
        ThreadSummary threadSummary = (ThreadSummary) AbstractC12100Xa.A0V(this.A0X);
        if (threadSummary != null) {
            long j = threadSummary.A0N;
            if (j != Long.MAX_VALUE) {
                C37091iv c37091iv2 = C37091iv.A04;
                ThreadsCollection threadsCollection = new ThreadsCollection(this.A0X, false);
                EnumC37101iw enumC37101iw = EnumC37101iw.A03;
                DataFetchDisposition dataFetchDisposition = DataFetchDisposition.A0H;
                C24750yX.A0D(dataFetchDisposition);
                c37091iv = new C37091iv(dataFetchDisposition, threadsCollection, enumC37101iw, j);
            } else {
                c37091iv = C37091iv.A04;
            }
        }
        c478428q.A03(c37091iv);
    }
}
