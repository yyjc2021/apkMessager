package p000X;

import android.os.Bundle;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.common.callercontext.CallerContext;
import com.facebook.fbservice.results.DataFetchDisposition;
import com.facebook.fbservice.service.OperationResult;
import com.facebook.messaging.analytics.perf.MessagingPerformanceLogger;
import com.facebook.messaging.groups.create.model.CreateCustomizableGroupParams;
import com.facebook.messaging.model.messages.Message;
import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.messaging.model.threads.ThreadCriteria;
import com.facebook.messaging.service.model.CreateLocalAdminMessageParams;
import com.facebook.messaging.service.model.DeleteMessagesParams;
import com.facebook.messaging.service.model.DeleteThreadsParams;
import com.facebook.messaging.service.model.FetchMessagesContextParams;
import com.facebook.messaging.service.model.FetchMoreMessagesParams;
import com.facebook.messaging.service.model.FetchMoreRecentMessagesParams;
import com.facebook.messaging.service.model.FetchMoreThreadsParams;
import com.facebook.messaging.service.model.FetchMoreThreadsResult;
import com.facebook.messaging.service.model.FetchThreadKeyByParticipantsParams;
import com.facebook.messaging.service.model.FetchThreadListParams;
import com.facebook.messaging.service.model.FetchThreadListResult;
import com.facebook.messaging.service.model.FetchThreadParams;
import com.facebook.messaging.service.model.IgnoreMessageRequestsParams;
import com.facebook.messaging.service.model.MarkThreadFields;
import com.facebook.messaging.service.model.MarkThreadsParams;
import com.facebook.messaging.service.model.ModifyThreadParams;
import com.facebook.messaging.service.model.RemoveMemberParams;
import com.facebook.messaging.service.model.SaveDraftParams;
import com.facebook.user.model.User;
import com.facebook.user.model.UserKey;
import com.google.common.base.Preconditions;
import com.google.common.collect.ImmutableList;
import com.google.common.collect.ImmutableSet;
import com.mapbox.mapboxsdk.style.layers.Property;
import dalvik.annotation.optimization.NeverInline;
import java.util.AbstractCollection;
import java.util.ArrayList;
import java.util.Collection;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.Set;
import redex.C$StoreFenceHelper;

/* renamed from: X.1NO */
/* loaded from: classes2.dex */
public final class C1NO extends AbstractC89044Df {
    public final FbUserSession A00;
    public final C0M4 A01;
    public final C0M4 A02;
    public final C0M4 A03;
    public final C0M4 A04;
    public final C0M4 A05;
    public final C0M4 A06;
    public final C0M4 A07;
    public static final C45P A09 = new C1NQ();
    public static final C45P A08 = new C1NS();

    public C1NO(FbUserSession fbUserSession) {
        super("MultiCacheServiceHandler");
        this.A07 = new C271918d(67522);
        this.A02 = new C271918d(67523);
        this.A05 = new C271918d(68233);
        this.A01 = new C271818c(67424);
        this.A03 = new C271818c(67425);
        this.A04 = new C271818c(16407);
        this.A06 = new C271818c(66919);
        this.A00 = fbUserSession;
    }

    private C4G0 A00(FbUserSession fbUserSession, EnumC30351Ng enumC30351Ng) {
        int i;
        int iOrdinal = enumC30351Ng.ordinal();
        if (iOrdinal == 0) {
            this.A01.get();
            i = 131161;
        } else if (iOrdinal != 1) {
            if (iOrdinal != 2) {
                if (iOrdinal != 3) {
                    throw AnonymousClass001.A0T(AnonymousClass001.A0Z(enumC30351Ng, "Unexpected PermalinkCacheType: ", AnonymousClass001.A0k()));
                }
                this.A01.get();
            }
            i = 131161;
        } else {
            i = 132342;
        }
        return (C4G0) C1C7.A04(fbUserSession, i);
    }

    public static OperationResult A01(C1NL c1nl, ThreadKey threadKey, C1NO c1no) {
        return c1no.A00(c1no.A00, c1no.A04(threadKey)).BQf(c1nl);
    }

    public static OperationResult A02(C1NL c1nl, C1NO c1no) {
        c1no.A01.get();
        return ((C4G0) C1C7.A04(c1no.A00, 131161)).BQf(c1nl);
    }

    public static OperationResult A03(C1NL c1nl, C1NO c1no) {
        return ((C4G0) C1C7.A04(c1no.A00, 131274)).BQf(c1nl);
    }

    private EnumC30351Ng A04(ThreadKey threadKey) {
        AbstractC30311Nc abstractC30311Nc = AbstractC30311Nc.$redex_init_class;
        C2M9 c2m9 = threadKey.A06;
        switch (c2m9.ordinal()) {
            case 0:
            case 1:
            case 2:
            case 4:
            case 5:
            case 7:
            case 8:
            case 21:
            case 23:
            case 24:
            case 25:
            case 26:
                this.A01.get();
                break;
            case 3:
            case 9:
                if (!((C30321Nd) C273418w.A0D(((C30341Nf) this.A02.get()).A01)).A00()) {
                    return EnumC30351Ng.TINCAN_LEGACY;
                }
                break;
            case 6:
            case 10:
            case 11:
            case 14:
            case 15:
            default:
                throw AnonymousClass001.A0T(AnonymousClass001.A0Z(c2m9, "Unexpected thread key type: ", AnonymousClass001.A0k()));
            case 12:
            case 13:
            case 16:
            case 17:
            case 18:
            case 19:
            case 20:
            case 22:
            case 27:
                break;
        }
        return EnumC30351Ng.MSYS;
    }

    public static HashSet A05(C1NL c1nl, EnumC28011By enumC28011By, EnumC28201Db enumC28201Db, C1NO c1no) {
        HashSet hashSet = new HashSet();
        c1no.A05.get();
        if (enumC28011By != null) {
            AbstractC30311Nc abstractC30311Nc = AbstractC30311Nc.$redex_init_class;
            int iOrdinal = enumC28011By.ordinal();
            if (iOrdinal != 1) {
                if (iOrdinal != 4) {
                    if ((iOrdinal == 2 || iOrdinal == 5 || iOrdinal == 3) && ((C30321Nd) ((C30341Nf) c1no.A02.get()).A01.A00.get()).A00()) {
                    }
                }
                hashSet.add(EnumC30351Ng.MSYS);
            } else if (((C30321Nd) c1no.A07.get()).A00()) {
                hashSet.add(((C30321Nd) ((C30341Nf) c1no.A02.get()).A01.A00.get()).A00() ? EnumC30351Ng.MSYS : EnumC30351Ng.TINCAN_LEGACY);
            }
            c1no.A01.get();
            hashSet.add(EnumC30351Ng.MSYS);
        }
        if (hashSet.isEmpty()) {
            String strName = enumC28201Db.name();
            Object obj = c1nl;
            if (c1nl == null) {
                obj = "None";
            }
            C18960nH.A0N("MultiCacheServiceHandler", "No available sub operation for FolderName: %s, ThreadTypeFilter: %s, OperationParams: %s.", enumC28011By, strName, obj);
        }
        return hashSet;
    }

    private LinkedHashMap A06(Iterable iterable) {
        LinkedHashMap linkedHashMapA10 = C18N.A10();
        Iterator it = iterable.iterator();
        while (it.hasNext()) {
            ThreadKey threadKey = (ThreadKey) it.next();
            EnumC30351Ng enumC30351NgA04 = A04(threadKey);
            AbstractCollection abstractCollectionA0t = (AbstractCollection) linkedHashMapA10.get(enumC30351NgA04);
            if (abstractCollectionA0t == null) {
                abstractCollectionA0t = AnonymousClass001.A0t();
                linkedHashMapA10.put(enumC30351NgA04, abstractCollectionA0t);
            }
            abstractCollectionA0t.add(threadKey);
        }
        return linkedHashMapA10;
    }

    @NeverInline
    public static void A07(C69853Ht c69853Ht, C1F6 c1f6, HashMap map) {
        try {
            map.put(c69853Ht.A02, c69853Ht.A00.BQf(c69853Ht.A01));
        } catch (Exception e) {
            c1f6.A08(e);
        }
    }

    @NeverInline
    public static void A08(ImmutableList immutableList, HashMap map) {
        C4GG it = immutableList.iterator();
        while (it.hasNext()) {
            User userA0Z = C18N.A0Z(it);
            UserKey userKey = userA0Z.A0n;
            User user = (User) map.get(userKey);
            if (user == null || userA0Z.A00 > user.A00) {
                map.put(userKey, userA0Z);
            }
        }
    }

    @Override // p000X.AbstractC89044Df
    public OperationResult A09(C4G0 c4g0, C1NL c1nl) {
        return A02(c1nl, this);
    }

    @Override // p000X.AbstractC89044Df
    public OperationResult A0A(C4G0 c4g0, C1NL c1nl) {
        return A02(c1nl, this);
    }

    @Override // p000X.AbstractC89044Df
    public OperationResult A0B(C4G0 c4g0, C1NL c1nl) {
        return A02(c1nl, this);
    }

    @Override // p000X.AbstractC89044Df
    public OperationResult A0C(C4G0 c4g0, C1NL c1nl) {
        if (!((CreateCustomizableGroupParams) C1NY.A00(c1nl, "CreateCustomizableGroupParams")).A0K) {
            this.A01.get();
        }
        return ((C4G0) C1C7.A04(this.A00, 131161)).BQf(c1nl);
    }

    @Override // p000X.AbstractC89044Df
    public OperationResult A0D(C4G0 c4g0, C1NL c1nl) {
        ThreadKey threadKey = ((CreateLocalAdminMessageParams) C1NY.A00(c1nl, "createLocalAdminMessageParams")).A00.A0V;
        Preconditions.checkNotNull(threadKey);
        return A01(c1nl, threadKey, this);
    }

    @Override // p000X.AbstractC89044Df
    public OperationResult A0E(C4G0 c4g0, C1NL c1nl) {
        return A02(c1nl, this);
    }

    @Override // p000X.AbstractC89044Df
    public OperationResult A0F(C4G0 c4g0, C1NL c1nl) {
        return A02(c1nl, this);
    }

    @Override // p000X.AbstractC89044Df
    public OperationResult A0G(C4G0 c4g0, C1NL c1nl) {
        return A03(c1nl, this);
    }

    @Override // p000X.AbstractC89044Df
    public OperationResult A0H(C4G0 c4g0, C1NL c1nl) {
        ThreadKey threadKey = ((DeleteMessagesParams) C1NY.A00(c1nl, "DeleteMessagesParams")).A00;
        FbUserSession fbUserSession = this.A00;
        C4G0 c4g0A00 = (C4G0) C1C7.A04(fbUserSession, 131274);
        if (threadKey != null) {
            c4g0A00 = A00(fbUserSession, A04(threadKey));
        }
        return c4g0A00.BQf(c1nl);
    }

    @Override // p000X.AbstractC89044Df
    public OperationResult A0I(C4G0 c4g0, C1NL c1nl) throws AnonymousClass347 {
        DeleteThreadsParams deleteThreadsParams = (DeleteThreadsParams) C1NY.A00(c1nl, "deleteThreadsParams");
        LinkedHashMap linkedHashMapA06 = A06(deleteThreadsParams.A00);
        ArrayList arrayListA0t = AnonymousClass001.A0t();
        Iterator itA10 = AnonymousClass001.A10(linkedHashMapA06);
        while (itA10.hasNext()) {
            Map.Entry entryA13 = AnonymousClass001.A13(itA10);
            EnumC30351Ng enumC30351Ng = (EnumC30351Ng) entryA13.getKey();
            Bundle bundleA0G = C18N.A0G();
            Collection collection = (Collection) entryA13.getValue();
            DeleteThreadsParams deleteThreadsParams2 = new DeleteThreadsParams();
            deleteThreadsParams2.A00 = ImmutableList.copyOf(collection);
            deleteThreadsParams2.A01 = false;
            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
            bundleA0G.putParcelable("deleteThreadsParams", deleteThreadsParams2);
            FbUserSession fbUserSession = this.A00;
            arrayListA0t.add(new C69853Ht(A00(fbUserSession, enumC30351Ng), new C1NL(bundleA0G, fbUserSession, "delete_threads"), enumC30351Ng));
        }
        C45P c45p = deleteThreadsParams.A01 ? A08 : A09;
        HashMap map = new HashMap(arrayListA0t.size() * 2);
        C1F6 c1f6 = new C1F6();
        Iterator it = arrayListA0t.iterator();
        while (it.hasNext()) {
            A07((C69853Ht) it.next(), c1f6, map);
        }
        ImmutableSet immutableSetBuild = c1f6.build();
        OperationResult operationResultBk6 = c45p.Bk6(immutableSetBuild, map);
        if (immutableSetBuild.isEmpty() || (c45p instanceof C1NS)) {
            return operationResultBk6;
        }
        throw new AnonymousClass347(operationResultBk6, immutableSetBuild);
    }

    @Override // p000X.AbstractC89044Df
    public OperationResult A0J(C4G0 c4g0, C1NL c1nl) {
        return A03(c1nl, this);
    }

    @Override // p000X.AbstractC89044Df
    public OperationResult A0K(C4G0 c4g0, C1NL c1nl) {
        return A03(c1nl, this);
    }

    @Override // p000X.AbstractC89044Df
    public OperationResult A0L(C4G0 c4g0, C1NL c1nl) {
        return A02(c1nl, this);
    }

    @Override // p000X.AbstractC89044Df
    public OperationResult A0M(C4G0 c4g0, C1NL c1nl) {
        return A02(c1nl, this);
    }

    @Override // p000X.AbstractC89044Df
    public OperationResult A0N(C4G0 c4g0, C1NL c1nl) {
        return A03(c1nl, this);
    }

    @Override // p000X.AbstractC89044Df
    public OperationResult A0O(C4G0 c4g0, C1NL c1nl) {
        return A01(c1nl, ((FetchMessagesContextParams) C1NY.A00(c1nl, "fetchMessagesContextParams")).A03, this);
    }

    @Override // p000X.AbstractC89044Df
    public OperationResult A0P(C4G0 c4g0, C1NL c1nl) {
        return A03(c1nl, this);
    }

    @Override // p000X.AbstractC89044Df
    public OperationResult A0Q(C4G0 c4g0, C1NL c1nl) {
        return A03(c1nl, this);
    }

    @Override // p000X.AbstractC89044Df
    public OperationResult A0R(C4G0 c4g0, C1NL c1nl) {
        return A03(c1nl, this);
    }

    @Override // p000X.AbstractC89044Df
    public OperationResult A0S(C4G0 c4g0, C1NL c1nl) {
        ThreadKey threadKey = ((FetchMoreMessagesParams) C1NY.A00(c1nl, "fetchMoreMessagesParams")).A02;
        Preconditions.checkNotNull(threadKey);
        return A01(c1nl, threadKey, this);
    }

    @Override // p000X.AbstractC89044Df
    public OperationResult A0T(C4G0 c4g0, C1NL c1nl) {
        ThreadKey threadKey = ((FetchMoreRecentMessagesParams) C1NY.A00(c1nl, "fetchMoreRecentMessagesParams")).A02;
        Preconditions.checkNotNull(threadKey);
        return A01(c1nl, threadKey, this);
    }

    @Override // p000X.AbstractC89044Df
    public OperationResult A0U(C4G0 c4g0, C1NL c1nl) throws C682939k {
        Bundle bundle;
        FetchMoreThreadsParams fetchMoreThreadsParams = (FetchMoreThreadsParams) C1NY.A00(c1nl, "fetchMoreThreadsParams");
        EnumC28011By enumC28011By = fetchMoreThreadsParams.A04;
        HashSet hashSetA05 = A05(c1nl, enumC28011By, fetchMoreThreadsParams.A05, this);
        if (hashSetA05.isEmpty()) {
            throw AnonymousClass001.A0T("Operation not supported.");
        }
        if (hashSetA05.size() == 1) {
            return A00(this.A00, (EnumC30351Ng) hashSetA05.iterator().next()).BQf(c1nl);
        }
        FbUserSession fbUserSession = this.A00;
        ArrayList arrayListA0t = AnonymousClass001.A0t();
        Iterator it = hashSetA05.iterator();
        while (it.hasNext()) {
            EnumC30351Ng enumC30351Ng = (EnumC30351Ng) it.next();
            arrayListA0t.add(new C69853Ht(A00(fbUserSession, enumC30351Ng), c1nl, enumC30351Ng));
        }
        this.A04.get();
        HashMap map = new HashMap(arrayListA0t.size() * 2);
        C1F6 c1f6 = new C1F6();
        Iterator it2 = arrayListA0t.iterator();
        while (it2.hasNext()) {
            A07((C69853Ht) it2.next(), c1f6, map);
        }
        ImmutableSet immutableSetBuild = c1f6.build();
        if (map.isEmpty()) {
            throw new C682939k(immutableSetBuild);
        }
        ArrayList arrayListA0u = AnonymousClass001.A0u(map.size());
        ArrayList arrayListA0u2 = AnonymousClass001.A0u(map.size());
        HashMap mapA0w = AnonymousClass001.A0w();
        Iterator itA11 = AnonymousClass001.A11(map);
        long jMax = Long.MIN_VALUE;
        while (itA11.hasNext()) {
            FetchMoreThreadsResult fetchMoreThreadsResult = (FetchMoreThreadsResult) ((OperationResult) itA11.next()).A09();
            arrayListA0u.add(fetchMoreThreadsResult.A03);
            arrayListA0u2.add(fetchMoreThreadsResult.A01);
            A08(fetchMoreThreadsResult.A06, mapA0w);
            jMax = Math.max(jMax, fetchMoreThreadsResult.A00);
        }
        FetchMoreThreadsResult fetchMoreThreadsResult2 = FetchMoreThreadsResult.A07;
        OperationResult operationResultA05 = OperationResult.A05(new FetchMoreThreadsResult(DataFetchDisposition.A00(arrayListA0u2), enumC28011By, C2ND.A00(arrayListA0u), null, ImmutableList.copyOf(mapA0w.values()), null, jMax));
        OperationResult operationResult = (OperationResult) map.get(EnumC30351Ng.FACEBOOK);
        if (operationResult != null && (bundle = operationResult.resultDataBundle) != null && bundle.containsKey(Property.SYMBOL_Z_ORDER_SOURCE)) {
            operationResultA05.resultDataBundle.putString(Property.SYMBOL_Z_ORDER_SOURCE, bundle.getString(Property.SYMBOL_Z_ORDER_SOURCE));
        }
        if (immutableSetBuild.isEmpty()) {
            return operationResultA05;
        }
        throw new AnonymousClass347(operationResultA05, immutableSetBuild);
    }

    @Override // p000X.AbstractC89044Df
    public OperationResult A0V(C4G0 c4g0, C1NL c1nl) {
        return A0U(c4g0, c1nl);
    }

    @Override // p000X.AbstractC89044Df
    public OperationResult A0W(C4G0 c4g0, C1NL c1nl) {
        return A03(c1nl, this);
    }

    @Override // p000X.AbstractC89044Df
    public OperationResult A0X(C4G0 c4g0, C1NL c1nl) {
        return A03(c1nl, this);
    }

    @Override // p000X.AbstractC89044Df
    public OperationResult A0Y(C4G0 c4g0, C1NL c1nl) {
        return A03(c1nl, this);
    }

    @Override // p000X.AbstractC89044Df
    public OperationResult A0Z(C4G0 c4g0, C1NL c1nl) {
        C0M4 c0m4 = this.A06;
        ((C1NX) c0m4.get()).A00("handle_fetch_thread_start");
        try {
            ThreadKey threadKeyA00 = ((FetchThreadParams) C1NY.A00(c1nl, "fetchThreadParams")).A05.A00();
            if (threadKeyA00 != null) {
                return A00(this.A00, A04(threadKeyA00)).BQf(c1nl);
            }
            Preconditions.checkNotNull(threadKeyA00);
            throw C0RU.createAndThrow();
        } finally {
            ((C1NX) c0m4.get()).A00("handle_fetch_thread_end");
        }
    }

    @Override // p000X.AbstractC89044Df
    public OperationResult A0a(C4G0 c4g0, C1NL c1nl) {
        if (!((FetchThreadKeyByParticipantsParams) C1NY.A00(c1nl, "fetch_thread_with_participants_key")).A05) {
            this.A01.get();
        }
        return ((C4G0) C1C7.A04(this.A00, 131161)).BQf(c1nl);
    }

    @Override // p000X.AbstractC89044Df
    public OperationResult A0b(C4G0 c4g0, C1NL c1nl) throws C682939k {
        OperationResult operationResultA05;
        Bundle bundle;
        String string;
        MessagingPerformanceLogger messagingPerformanceLogger = (MessagingPerformanceLogger) C272118f.A01(66918);
        messagingPerformanceLogger.A0h("fetch_thread_list_operation_begin_multicache");
        C1NX c1nx = (C1NX) C272118f.A01(66919);
        c1nx.A00("fetch_tl_multi_cache_start");
        FetchThreadListParams fetchThreadListParams = (FetchThreadListParams) C1NY.A00(c1nl, "fetchThreadListParams");
        EnumC28011By enumC28011By = fetchThreadListParams.A04;
        HashSet hashSetA05 = A05(c1nl, enumC28011By, fetchThreadListParams.A05, this);
        if (hashSetA05.isEmpty()) {
            throw AnonymousClass001.A0T("Operation not supported.");
        }
        if (hashSetA05.size() == 1) {
            operationResultA05 = A00(this.A00, (EnumC30351Ng) hashSetA05.iterator().next()).BQf(c1nl);
        } else {
            FbUserSession fbUserSession = this.A00;
            ArrayList arrayListA0t = AnonymousClass001.A0t();
            Iterator it = hashSetA05.iterator();
            while (it.hasNext()) {
                EnumC30351Ng enumC30351Ng = (EnumC30351Ng) it.next();
                arrayListA0t.add(new C69853Ht(A00(fbUserSession, enumC30351Ng), c1nl, enumC30351Ng));
            }
            this.A04.get();
            HashMap map = new HashMap(arrayListA0t.size() * 2);
            C1F6 c1f6 = new C1F6();
            Iterator it2 = arrayListA0t.iterator();
            while (it2.hasNext()) {
                A07((C69853Ht) it2.next(), c1f6, map);
            }
            ImmutableSet immutableSetBuild = c1f6.build();
            if (map.isEmpty() && !immutableSetBuild.isEmpty()) {
                throw new C682939k(immutableSetBuild);
            }
            ArrayList arrayListA0u = AnonymousClass001.A0u(map.size());
            ArrayList arrayListA0u2 = AnonymousClass001.A0u(map.size());
            HashMap mapA0w = AnonymousClass001.A0w();
            Iterator itA11 = AnonymousClass001.A11(map);
            long jMax = Long.MIN_VALUE;
            while (itA11.hasNext()) {
                FetchThreadListResult fetchThreadListResult = (FetchThreadListResult) ((OperationResult) itA11.next()).A09();
                arrayListA0u.add(fetchThreadListResult.A07);
                arrayListA0u2.add(fetchThreadListResult.A02);
                A08(fetchThreadListResult.A0A, mapA0w);
                jMax = Math.max(jMax, fetchThreadListResult.A00);
            }
            C1OK c1ok = new C1OK();
            c1ok.A02 = DataFetchDisposition.A00(arrayListA0u2);
            c1ok.A04 = enumC28011By;
            c1ok.A05 = fetchThreadListParams.A06;
            c1ok.A07 = C2ND.A00(arrayListA0u);
            c1ok.A0C = ImmutableList.copyOf(mapA0w.values());
            c1ok.A00 = jMax;
            operationResultA05 = OperationResult.A05(new FetchThreadListResult(c1ok));
            OperationResult operationResult = (OperationResult) map.get(EnumC30351Ng.FACEBOOK);
            if (operationResult != null && (bundle = operationResult.resultDataBundle) != null && (string = bundle.getString(Property.SYMBOL_Z_ORDER_SOURCE)) != null) {
                operationResultA05.resultDataBundle.putString(Property.SYMBOL_Z_ORDER_SOURCE, string);
            }
            if (!immutableSetBuild.isEmpty()) {
                throw new AnonymousClass347(operationResultA05, immutableSetBuild);
            }
        }
        messagingPerformanceLogger.A0h("fetch_thread_list_operation_end_multicache");
        c1nx.A00("fetch_tl_multi_cache_end");
        return operationResultA05;
    }

    @Override // p000X.AbstractC89044Df
    public OperationResult A0c(C4G0 c4g0, C1NL c1nl) {
        return A03(c1nl, this);
    }

    @Override // p000X.AbstractC89044Df
    public OperationResult A0d(C4G0 c4g0, C1NL c1nl) {
        return A0Z(c4g0, c1nl);
    }

    @Override // p000X.AbstractC89044Df
    public OperationResult A0e(C4G0 c4g0, C1NL c1nl) {
        FbUserSession fbUserSession = this.A00;
        FetchThreadParams fetchThreadParams = (FetchThreadParams) C1NY.A00(c1nl, "fetchThreadParams");
        ThreadCriteria threadCriteria = fetchThreadParams.A05;
        ImmutableSet<ThreadKey> immutableSet = threadCriteria.A00;
        C0SJ c0sj = new C0SJ(0);
        for (ThreadKey threadKey : immutableSet) {
            EnumC30351Ng enumC30351NgA04 = A04(threadKey);
            Set setA0x = (Set) c0sj.get(enumC30351NgA04);
            if (setA0x == null) {
                setA0x = AnonymousClass001.A0x();
                c0sj.put(enumC30351NgA04, setA0x);
            }
            setA0x.add(threadKey);
        }
        ArrayList arrayListA0t = AnonymousClass001.A0t();
        int size = c0sj.size();
        for (int i = 0; i < size; i++) {
            EnumC30351Ng enumC30351Ng = (EnumC30351Ng) c0sj.A04(i);
            Object objA06 = c0sj.A06(i);
            String str = c1nl.A05;
            String str2 = c1nl.A06;
            Bundle bundle = c1nl.A00;
            C30261Mx c30261Mx = c1nl.A04;
            CallerContext callerContext = c1nl.A02;
            FbUserSession fbUserSession2 = c1nl.A01;
            C30281Mz c30281Mz = c1nl.A03;
            EnumC28211Dd enumC28211Dd = fetchThreadParams.A03;
            EnumC28211Dd enumC28211Dd2 = fetchThreadParams.A04;
            ImmutableList immutableList = fetchThreadParams.A06;
            int i2 = fetchThreadParams.A01;
            boolean z = fetchThreadParams.A0A;
            boolean z2 = fetchThreadParams.A08;
            boolean z3 = fetchThreadParams.A07;
            boolean z4 = fetchThreadParams.A00;
            boolean z5 = fetchThreadParams.A09;
            long j = fetchThreadParams.A02;
            String str3 = threadCriteria.A01;
            Preconditions.checkNotNull(objA06);
            Collection collection = (Collection) objA06;
            C24750yX.A0G(collection, 1);
            bundle.putParcelable("fetchThreadParams", new FetchThreadParams(enumC28211Dd, enumC28211Dd2, new ThreadCriteria(str3, collection), immutableList, i2, j, z3, z2, z4, z5, z));
            C1NL c1nl2 = new C1NL(str2, bundle, str, c30261Mx, callerContext, fbUserSession2, c30281Mz);
            Preconditions.checkNotNull(threadCriteria.A00());
            ArrayList arrayListA0E = A00(fbUserSession, enumC30351Ng).BQf(c1nl2).A0E();
            if (arrayListA0E != null) {
                arrayListA0t.addAll(arrayListA0E);
            }
        }
        return OperationResult.A07(arrayListA0t);
    }

    @Override // p000X.AbstractC89044Df
    public OperationResult A0f(C4G0 c4g0, C1NL c1nl) {
        return A03(c1nl, this);
    }

    @Override // p000X.AbstractC89044Df
    public OperationResult A0g(C4G0 c4g0, C1NL c1nl) {
        return A03(c1nl, this);
    }

    @Override // p000X.AbstractC89044Df
    public OperationResult A0h(C4G0 c4g0, C1NL c1nl) {
        return A03(c1nl, this);
    }

    @Override // p000X.AbstractC89044Df
    public OperationResult A0i(C4G0 c4g0, C1NL c1nl) {
        return A03(c1nl, this);
    }

    @Override // p000X.AbstractC89044Df
    public OperationResult A0j(C4G0 c4g0, C1NL c1nl) {
        return A02(c1nl, this);
    }

    @Override // p000X.AbstractC89044Df
    public OperationResult A0k(C4G0 c4g0, C1NL c1nl) throws AnonymousClass347 {
        IgnoreMessageRequestsParams ignoreMessageRequestsParams = (IgnoreMessageRequestsParams) C1NY.A00(c1nl, "ignoreMessageRequestsParams");
        LinkedHashMap linkedHashMapA06 = A06(ignoreMessageRequestsParams.A00);
        ArrayList arrayListA0t = AnonymousClass001.A0t();
        Iterator itA10 = AnonymousClass001.A10(linkedHashMapA06);
        while (itA10.hasNext()) {
            Map.Entry entryA13 = AnonymousClass001.A13(itA10);
            EnumC30351Ng enumC30351Ng = (EnumC30351Ng) entryA13.getKey();
            Bundle bundleA0G = C18N.A0G();
            ImmutableList immutableListCopyOf = ImmutableList.copyOf((Collection) entryA13.getValue());
            String str = ignoreMessageRequestsParams.A01;
            IgnoreMessageRequestsParams ignoreMessageRequestsParams2 = new IgnoreMessageRequestsParams();
            ignoreMessageRequestsParams2.A00 = immutableListCopyOf;
            ignoreMessageRequestsParams2.A01 = str;
            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
            bundleA0G.putParcelable("ignoreMessageRequestsParams", ignoreMessageRequestsParams2);
            FbUserSession fbUserSession = this.A00;
            arrayListA0t.add(new C69853Ht(A00(fbUserSession, enumC30351Ng), new C1NL(bundleA0G, fbUserSession, "message_ignore_requests"), enumC30351Ng));
        }
        C45P c45p = A09;
        HashMap map = new HashMap(arrayListA0t.size() * 2);
        C1F6 c1f6 = new C1F6();
        Iterator it = arrayListA0t.iterator();
        while (it.hasNext()) {
            A07((C69853Ht) it.next(), c1f6, map);
        }
        ImmutableSet immutableSetBuild = c1f6.build();
        OperationResult operationResultBk6 = c45p.Bk6(immutableSetBuild, map);
        if (immutableSetBuild.isEmpty()) {
            return operationResultBk6;
        }
        throw new AnonymousClass347(operationResultBk6, immutableSetBuild);
    }

    @Override // p000X.AbstractC89044Df
    public OperationResult A0l(C4G0 c4g0, C1NL c1nl) {
        return A03(c1nl, this);
    }

    @Override // p000X.AbstractC89044Df
    public OperationResult A0m(C4G0 c4g0, C1NL c1nl) throws AnonymousClass347 {
        MarkThreadsParams markThreadsParams = (MarkThreadsParams) C1NY.A00(c1nl, "markThreadsParams");
        LinkedHashMap linkedHashMapA06 = A06(markThreadsParams.A01);
        ArrayList arrayListA0t = AnonymousClass001.A0t();
        Iterator itA10 = AnonymousClass001.A10(linkedHashMapA06);
        while (itA10.hasNext()) {
            Map.Entry entryA13 = AnonymousClass001.A13(itA10);
            ImmutableList.Builder builder = ImmutableList.builder();
            Integer num = markThreadsParams.A02;
            boolean z = markThreadsParams.A03;
            C4GG it = markThreadsParams.A00.iterator();
            while (it.hasNext()) {
                MarkThreadFields markThreadFields = (MarkThreadFields) it.next();
                if (((AbstractCollection) entryA13.getValue()).contains(markThreadFields.A06)) {
                    builder.add((Object) markThreadFields);
                }
            }
            Bundle bundleA0G = C18N.A0G();
            bundleA0G.putParcelable("markThreadsParams", new MarkThreadsParams(builder, num, z));
            EnumC30351Ng enumC30351Ng = (EnumC30351Ng) entryA13.getKey();
            FbUserSession fbUserSession = this.A00;
            arrayListA0t.add(new C69853Ht(A00(fbUserSession, enumC30351Ng), new C1NL(bundleA0G, fbUserSession, "mark_threads"), enumC30351Ng));
        }
        C45P c45p = A09;
        HashMap map = new HashMap(arrayListA0t.size() * 2);
        C1F6 c1f6 = new C1F6();
        Iterator it2 = arrayListA0t.iterator();
        while (it2.hasNext()) {
            A07((C69853Ht) it2.next(), c1f6, map);
        }
        ImmutableSet immutableSetBuild = c1f6.build();
        OperationResult operationResultBk6 = c45p.Bk6(immutableSetBuild, map);
        if (immutableSetBuild.isEmpty()) {
            return operationResultBk6;
        }
        throw new AnonymousClass347(operationResultBk6, immutableSetBuild);
    }

    @Override // p000X.AbstractC89044Df
    public OperationResult A0n(C4G0 c4g0, C1NL c1nl) {
        return A01(c1nl, ((ModifyThreadParams) C1NY.A00(c1nl, "modifyThreadParams")).A02, this);
    }

    @Override // p000X.AbstractC89044Df
    public OperationResult A0o(C4G0 c4g0, C1NL c1nl) {
        ThreadKey threadKey;
        Message message = (Message) c1nl.A00.getParcelable("message");
        FbUserSession fbUserSession = this.A00;
        C4G0 c4g0A00 = (C4G0) C1C7.A04(fbUserSession, 131274);
        if (message != null && (threadKey = message.A0V) != null) {
            c4g0A00 = A00(fbUserSession, A04(threadKey));
        }
        return c4g0A00.BQf(c1nl);
    }

    @Override // p000X.AbstractC89044Df
    public OperationResult A0p(C4G0 c4g0, C1NL c1nl) {
        return A02(c1nl, this);
    }

    /* JADX WARN: Removed duplicated region for block: B:19:0x0027  */
    @Override // p000X.AbstractC89044Df
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public OperationResult A0q(C4G0 c4g0, C1NL c1nl) {
        int i;
        ThreadKey threadKey = ((RemoveMemberParams) C1NY.A00(c1nl, "removeMemberParams")).A00;
        if (threadKey.A15() || threadKey.A1D()) {
            i = 131161;
        } else {
            boolean zA00 = ((C54182bI) this.A03.get()).A00(threadKey);
            i = 131274;
            if (zA00) {
            }
        }
        return ((C4G0) C1C7.A04(this.A00, i)).BQf(c1nl);
    }

    @Override // p000X.AbstractC89044Df
    public OperationResult A0r(C4G0 c4g0, C1NL c1nl) {
        return A01(c1nl, ((SaveDraftParams) C1NY.A00(c1nl, "saveDraftParams")).A01, this);
    }

    @Override // p000X.AbstractC89044Df
    public OperationResult A0s(C4G0 c4g0, C1NL c1nl) {
        return A03(c1nl, this);
    }

    @Override // p000X.AbstractC89044Df
    public OperationResult A0t(C4G0 c4g0, C1NL c1nl) {
        return A03(c1nl, this);
    }

    @Override // p000X.AbstractC89044Df
    public OperationResult A0u(C4G0 c4g0, C1NL c1nl) {
        return ((C4G0) C1C7.A04(this.A00, 131274)).BQf(c1nl);
    }

    @Override // p000X.AbstractC89044Df
    public OperationResult A0v(C4G0 c4g0, C1NL c1nl) {
        return A03(c1nl, this);
    }

    @Override // p000X.AbstractC89044Df
    public OperationResult A0w(C4G0 c4g0, C1NL c1nl) {
        return A03(c1nl, this);
    }

    @Override // p000X.AbstractC89044Df
    public OperationResult A0x(C4G0 c4g0, C1NL c1nl) {
        return A03(c1nl, this);
    }

    @Override // p000X.AbstractC89044Df
    public OperationResult A0y(C4G0 c4g0, C1NL c1nl) {
        return A03(c1nl, this);
    }
}
