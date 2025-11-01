package p000X;

import android.os.Parcelable;
import android.util.Pair;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.auth.viewercontext.ViewerContext;
import com.facebook.common.callercontext.CallerContext;
import com.facebook.fbservice.results.DataFetchDisposition;
import com.facebook.graphql.executor.GraphQLResult;
import com.facebook.inject.FbInjector;
import com.facebook.messaging.model.folders.FolderCounts;
import com.facebook.messaging.model.messages.Message;
import com.facebook.messaging.model.messages.MessagesCollection;
import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.messaging.model.threads.NotificationSetting;
import com.facebook.messaging.model.threads.ThreadsCollection;
import com.facebook.messaging.service.model.FetchMessageParams;
import com.facebook.messaging.service.model.FetchMessageResult;
import com.facebook.messaging.service.model.FetchMoreMessagesResult;
import com.facebook.messaging.service.model.FetchMoreThreadsParams;
import com.facebook.messaging.service.model.FetchMoreThreadsResult;
import com.facebook.messaging.service.model.FetchThreadListParams;
import com.facebook.messaging.service.model.FetchThreadListResult;
import com.facebook.messaging.service.model.FetchThreadResult;
import com.facebook.orca.R$dimen.C01882;
import com.facebook.user.model.User;
import com.google.common.base.Preconditions;
import com.google.common.collect.ImmutableList;
import com.google.common.collect.ImmutableMap;
import com.google.common.collect.RegularImmutableMap;
import com.google.common.util.concurrent.SettableFuture;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Set;
import redex.C$StoreFenceHelper;

/* renamed from: X.GSd */
/* loaded from: classes7.dex */
public final class C34443GSd {
    public FbUserSession A00;
    public C0M4 A01;
    public C0M4 A02;
    public C0M4 A03;
    public C0M4 A04;
    public C0M4 A05;
    public C0M4 A06;
    public C0M4 A07;
    public C0M4 A08;
    public C0M4 A09;
    public C0M4 A0A;
    public C0M4 A0B;
    public C0M4 A0C;
    public C0M4 A0D;
    public C0M4 A0E;
    public C0M4 A0F;
    public C0M4 A0G;

    public static C58462jc A00(CallerContext callerContext, ThreadKey threadKey, C34443GSd c34443GSd, int i, long j, boolean z) throws Exception {
        try {
            ((C1XE) c34443GSd.A02.get()).A04(C28Q.A08, AnonymousClass001.A0Z(threadKey, "fetchMoreMessages (GQL). ", AnonymousClass001.A0k()));
            C64352vo c64352voA00 = C64352vo.A00(41);
            c64352voA00.A05(C18O.A0g(threadKey), "thread_id");
            if (z) {
                c64352voA00.A05(String.valueOf(j), "after_time_ms");
                ECG.A1F(c64352voA00, "after_msg_count", i);
            } else {
                c64352voA00.A05(String.valueOf(j), "before_time_ms");
                ECG.A1F(c64352voA00, "msg_count", i);
            }
            C0M4 c0m4 = c34443GSd.A07;
            ((C34227GDm) c0m4.get()).A02(c64352voA00);
            C84793wt c84793wtA00 = C84793wt.A00(c64352voA00);
            ViewerContext viewerContextB40 = ((InterfaceC90234Iy) c34443GSd.A0G.get()).B40();
            FbUserSession fbUserSessionA06 = viewerContextB40 != null ? C18O.A0C().A06(viewerContextB40) : c34443GSd.A00;
            c84793wtA00.A00 = viewerContextB40;
            c84793wtA00.A01 = callerContext;
            ((C34227GDm) c0m4.get()).A01(c84793wtA00);
            return (C58462jc) ((AbstractC1519679d) ((GraphQLResult) ECL.A09(c84793wtA00, fbUserSessionA06).get())).A03;
        } catch (Exception e) {
            C70453Lb.A00(A03(c34443GSd), "failed_fetch_more_messages_communication", e, AnonymousClass001.A0w());
            throw A05(e);
        }
    }

    public static EL3 A01(CallerContext callerContext, C34443GSd c34443GSd, String str) {
        try {
            EEH eeh = (EEH) c34443GSd.A0B.get();
            ArrayList arrayListA03 = AbstractC29301Ir.A03(str);
            FbUserSession fbUserSession = c34443GSd.A00;
            SettableFuture settableFutureA09 = ECL.A09(eeh.A00(fbUserSession, callerContext, arrayListA03), fbUserSession);
            if (((GraphQLResult) settableFutureA09.get()) != null) {
                Collection collectionA00 = ((GraphQLResult) settableFutureA09.get()).A00();
                if (!collectionA00.isEmpty()) {
                    return (EL3) collectionA00.iterator().next();
                }
            }
            return null;
        } catch (Exception e) {
            C70453Lb.A00(A03(c34443GSd), "failed_fetch_user_communication", e, AnonymousClass001.A0w());
            throw A05(e);
        }
    }

    public static FetchMoreMessagesResult A02(CallerContext callerContext, C58462jc c58462jc, ThreadKey threadKey, C34443GSd c34443GSd) {
        User user = (User) AbstractC93744aC.A0b(69404);
        if (user == null) {
            A03(c34443GSd).A01(callerContext);
            throw AnonymousClass001.A0T("user info is not available");
        }
        MessagesCollection messagesCollectionA08 = ((C34440GSa) c34443GSd.A05.get()).A08(C18N.A0K(C18N.A0K(c58462jc, 1026442562, -1377263452), -462094004, 1105096044), threadKey, user);
        Parcelable.Creator creator = FetchMoreMessagesResult.CREATOR;
        return new FetchMoreMessagesResult(DataFetchDisposition.A0H, messagesCollectionA08, System.currentTimeMillis());
    }

    public static C70453Lb A03(C34443GSd c34443GSd) {
        return (C70453Lb) c34443GSd.A09.get();
    }

    public static ImmutableList A04(Set set) {
        ImmutableList.Builder builder = ImmutableList.builder();
        Iterator it = set.iterator();
        while (it.hasNext()) {
            FetchMessageParams fetchMessageParams = (FetchMessageParams) it.next();
            C58472je c58472jeA0H = AbstractC22352AkD.A0H(57);
            c58472jeA0H.A0A("thread_id", Long.toString(fetchMessageParams.A00.A0w()));
            c58472jeA0H.A0A("message_id", fetchMessageParams.A01);
            builder.add((Object) c58472jeA0H);
        }
        return builder.build();
    }

    /* JADX WARN: Code restructure failed: missing block: B:41:0x003e, code lost:
    
        return r4;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static Exception A05(Exception exc) {
        int i = 0;
        Throwable cause = exc;
        while (true) {
            if (!(cause instanceof C79183m8)) {
                if (!(cause instanceof IOException)) {
                    cause = cause.getCause();
                    if (cause == null) {
                        break;
                    }
                    int i2 = i + 1;
                    if (i >= 5) {
                        break;
                    }
                    i = i2;
                } else {
                    FQI fqi = new FQI("Network failure while fetching thread/messages.", exc);
                    fqi.isNetworkError = true;
                    C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                    return fqi;
                }
            } else if (((C79183m8) cause).AnZ().A06()) {
                FQI fqi2 = new FQI("Network failure while fetching thread/messages.", exc);
                fqi2.isNetworkError = false;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                return fqi2;
            }
        }
    }

    public C64352vo A06(Boolean bool, Boolean bool2, Set set, int i) {
        ImmutableList.Builder builder = ImmutableList.builder();
        Iterator it = set.iterator();
        while (it.hasNext()) {
            builder.add((Object) C18O.A0g(ECF.A0m(it)));
        }
        ImmutableList immutableListBuild = builder.build();
        C64352vo c64352voA00 = C64352vo.A00(44);
        A0C(c64352voA00, immutableListBuild, bool, bool2, i);
        return c64352voA00;
    }

    public FetchMoreThreadsResult A07(CallerContext callerContext, FetchMoreThreadsParams fetchMoreThreadsParams) throws Exception {
        User user = (User) AbstractC93744aC.A0b(69404);
        if (user == null) {
            A03(this).A01(callerContext);
            throw AnonymousClass001.A0T("user info is not available");
        }
        C101084nm c101084nm = (C101084nm) this.A0C.get();
        FbUserSession fbUserSession = this.A00;
        EnumC28011By enumC28011By = fetchMoreThreadsParams.A04;
        long jCurrentTimeMillis = fetchMoreThreadsParams.A02;
        synchronized (c101084nm) {
            if (AbstractC93764aE.A1F()) {
                StringBuilder sbA0k = AnonymousClass001.A0k();
                sbA0k.append("folder: ");
                sbA0k.append(enumC28011By);
                sbA0k.append(", endTimeMs: ");
                sbA0k.append(jCurrentTimeMillis);
                C101084nm.A04(C101084nm.A01(null, c101084nm, null, "fetchMoreThreadsFromWeb", AnonymousClass001.A0Z(callerContext, ", callerContext: ", sbA0k)), c101084nm);
            }
        }
        try {
            ((C1XE) this.A02.get()).A04(C28Q.A08, "fetchMoreThreads (GQL)");
            ViewerContext viewerContextB40 = ((InterfaceC90234Iy) this.A0G.get()).B40();
            this.A03.get();
            C64352vo c64352voA00 = C64352vo.A00(42);
            Boolean bool = Boolean.TRUE;
            c64352voA00.A05(bool.toString(), "include_message_info");
            if (jCurrentTimeMillis == 0) {
                jCurrentTimeMillis = System.currentTimeMillis();
            }
            c64352voA00.A05(String.valueOf(jCurrentTimeMillis), "after_time_ms");
            int i = fetchMoreThreadsParams.A01;
            c64352voA00.A05(Integer.valueOf(i), AnonymousClass000.A00(32));
            c64352voA00.A05(bool.toString(), "include_full_user_info");
            c64352voA00.A05(Boolean.FALSE.toString(), "fetch_users_separately");
            c64352voA00.A05(false, "include_related_page_thread");
            c64352voA00.A05(false, "fetch_page_comm_item");
            c64352voA00.A05(false, "include_page_follow_up_status");
            c64352voA00.A05(false, "include_assigned_admin");
            this.A03.get();
            AbstractC272018e.A07(FbInjector.A00(), 69404);
            c64352voA00.A05(false, "include_biz_inbox_suggested_reply");
            c64352voA00.A05(Boolean.toString(fetchMoreThreadsParams.A07 == EnumC57382hd.A09), "filter_to_groups");
            C0M4 c0m4 = this.A07;
            ((C34227GDm) c0m4.get()).A03(c64352voA00, enumC28011By);
            ((EEH) this.A0B.get()).A01(c64352voA00);
            C34227GDm.A00(c64352voA00, enumC28011By);
            c64352voA00.A06("slim_thread_list", C18P.A0b(C18N.A0N(this.A0E), 18301749001923147L));
            C84793wt c84793wtA00 = C84793wt.A00(c64352voA00);
            c84793wtA00.A00 = viewerContextB40;
            c84793wtA00.A01 = callerContext;
            ((C34227GDm) c0m4.get()).A01(c84793wtA00);
            String strA01 = ((C54492bp) this.A0D.get()).A01(this.A00);
            if (!AbstractC29281Ij.A09(strA01)) {
                c84793wtA00.A07("X-MSGR-Region", strA01);
            }
            SettableFuture settableFutureA09 = ECL.A09(c84793wtA00, viewerContextB40 != null ? C18O.A0C().A06(viewerContextB40) : this.A00);
            Pair pair = new Pair(ECG.A0u(settableFutureA09), ((AbstractC1519679d) C2AA.A01(((GIH) this.A06.get()).A00, settableFutureA09).get()).A00());
            HT4 ht4 = (HT4) pair.first;
            Collection collection = (Collection) pair.second;
            try {
                C0M4 c0m42 = this.A09;
                C70453Lb c70453Lb = (C70453Lb) c0m42.get();
                C58462jc c58462jcA0K = C18N.A0K((C58462jc) ht4.A0O(C58462jc.class, 1583331334), 1754948465, 634873822);
                c70453Lb.A04("Fetch-more-threads null response", c58462jcA0K);
                ((C70453Lb) c0m42.get()).A04("Page info missing", (C58462jc) c58462jcA0K.A0S(C58462jc.class, 1837058922));
                ImmutableMap immutableMapA08 = ((EL7) this.A0A.get()).A08(collection);
                C0M4 c0m43 = this.A08;
                GT3 gt3 = (GT3) c0m43.get();
                ImmutableList immutableListA1J = c58462jcA0K.A1J(1517090099);
                ImmutableList immutableListA0E = gt3.A0E(user, immutableListA1J);
                ThreadsCollection threadsCollectionA0B = ((GT3) c0m43.get()).A0B(fbUserSession, user, immutableListA1J, immutableMapA08, immutableListA1J.size() < i);
                this.A0F.get();
                ImmutableList immutableListA0D = enumC28011By == EnumC28011By.A0M ? ((GT3) c0m43.get()).A0D(user, immutableListA1J) : ImmutableList.m410of();
                FetchMoreThreadsResult fetchMoreThreadsResult = FetchMoreThreadsResult.A07;
                return new FetchMoreThreadsResult(DataFetchDisposition.A0H, enumC28011By, threadsCollectionA0B, immutableListA0E, ImmutableList.copyOf((Collection) immutableMapA08.values()), immutableListA0D, System.currentTimeMillis());
            } catch (Exception e) {
                C18N.A0I(A03(this).A00).softReport("failed_fetch_more_threads", e);
                throw e;
            }
        } catch (Exception e2) {
            C70453Lb.A00(A03(this), "failed_fetch_more_threads_communication", e2, AnonymousClass001.A0w());
            throw A05(e2);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:103:0x0077  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public FetchThreadListResult A08(CallerContext callerContext, FetchThreadListParams fetchThreadListParams) throws Exception {
        boolean z;
        ThreadsCollection threadsCollection;
        C0M4 c0m4 = this.A01;
        long jA0D = C18P.A0D(c0m4);
        try {
            EnumC28011By enumC28011By = fetchThreadListParams.A04;
            ThreadKey threadKey = fetchThreadListParams.A06;
            String strA00 = AbstractC33080Fjc.A00(enumC28011By, threadKey);
            ((C1XE) this.A02.get()).A04(C28Q.A08, AbstractC10760Rg.A0Z("fetchThreadList (GQL) - ", strA00));
            C101084nm c101084nm = (C101084nm) this.A0C.get();
            synchronized (c101084nm) {
                if (AbstractC93764aE.A1F()) {
                    StringBuilder sbA0k = AnonymousClass001.A0k();
                    sbA0k.append("folders: ");
                    sbA0k.append(strA00);
                    C101084nm.A04(C101084nm.A01(null, c101084nm, null, "fetchThreadListFromWeb", AnonymousClass001.A0Z(callerContext, ", callerContext: ", sbA0k)), c101084nm);
                }
            }
            if (!C18N.A1X(C18N.A0N(this.A0E), 18301749001726537L)) {
                z = C18N.A1X(C1CO.A08(), 36316409504279624L);
            }
            ViewerContext viewerContextB40 = ((InterfaceC90234Iy) this.A0G.get()).B40();
            C34227GDm c34227GDm = (C34227GDm) this.A07.get();
            c34227GDm.A00.get();
            Integer num = fetchThreadListParams.A08;
            C84783ws c84783wsA00 = C64352vo.A00(43);
            Boolean bool = Boolean.TRUE;
            c84783wsA00.A05(bool.toString(), "include_thread_info");
            int iMax = Math.max(1, fetchThreadListParams.A00);
            Integer numValueOf = Integer.valueOf(iMax);
            c84783wsA00.A05(numValueOf, AnonymousClass000.A00(32));
            c84783wsA00.A05(true, "include_booking_requests");
            c84783wsA00.A05(false, "include_related_page_thread");
            c84783wsA00.A05(false, "include_page_follow_up_status");
            c84783wsA00.A05(false, "fetch_page_comm_item");
            c84783wsA00.A05(false, "include_assigned_admin");
            c34227GDm.A00.get();
            C0M4 c0m42 = c34227GDm.A08;
            ((InterfaceC90234Iy) c0m42.get()).B40();
            C1BN.A0G(c0m42.get());
            c84783wsA00.A05(false, "include_biz_inbox_suggested_reply");
            c84783wsA00.A05(Boolean.toString(num == C0RG.A01), "filter_to_groups");
            if (threadKey == null || iMax <= 50) {
                c84783wsA00.A05(Boolean.FALSE.toString(), "fetch_users_separately");
            } else {
                c84783wsA00.A05(bool.toString(), "fetch_users_separately");
                c84783wsA00.A05(Boolean.FALSE.toString(), "include_full_user_info");
            }
            c84783wsA00.A06("include_user_message_capabilities", Boolean.valueOf(z));
            EnumC57382hd enumC57382hd = fetchThreadListParams.A07;
            if (enumC57382hd == EnumC57382hd.A0G || enumC57382hd == EnumC57382hd.A07) {
                c84783wsA00.A05(true, "pinned_threads_only");
            }
            c34227GDm.A03(c84783wsA00, enumC28011By);
            ((EEH) c34227GDm.A02.get()).A01(c84783wsA00);
            C0M4 c0m43 = ((C33749Fuy) c34227GDm.A01.get()).A00.A00;
            c84783wsA00.A05(Integer.valueOf(((G7l) c0m43.get()).A00.getResources().getDimensionPixelSize(C01882._name_removed__res_0x7f19002c)), "reaction_static_asset_size_small");
            c84783wsA00.A05(Integer.valueOf(((G7l) c0m43.get()).A00.getResources().getDimensionPixelSize(2132344901)), "reaction_static_asset_size_large");
            c84783wsA00.A05(Integer.valueOf(C0CS.A00(((G7l) c0m43.get()).A00, 24.0f)), "theme_icon_size_small");
            c84783wsA00.A05(Integer.valueOf(C0CS.A00(((G7l) c0m43.get()).A00, 50.0f)), "theme_icon_size_large");
            c84783wsA00.A05(Integer.valueOf(((G7l) c0m43.get()).A00()), "theme_background_size");
            C34227GDm.A00(c84783wsA00, enumC28011By);
            if (threadKey != null) {
                c84783wsA00.A05(C18O.A0g(threadKey), AbstractC93724aA.A00(8));
            }
            c84783wsA00.A06("slim_thread_list", true);
            c84783wsA00.A06("min_thread_list", false);
            C84793wt c84793wtA00 = C84793wt.A00(c84783wsA00);
            c84793wtA00.A00 = viewerContextB40;
            c84793wtA00.A01 = callerContext;
            c34227GDm.A01(c84793wtA00);
            ((EEH) this.A0B.get()).A01(c84793wtA00.A0N);
            String strA01 = ((C54492bp) this.A0D.get()).A01(this.A00);
            if (!AbstractC29281Ij.A09(strA01)) {
                c84793wtA00.A07("X-MSGR-Region", strA01);
            }
            SettableFuture settableFutureA09 = ECL.A09(c84793wtA00, viewerContextB40 != null ? C18O.A0C().A06(viewerContextB40) : this.A00);
            Pair pair = new Pair(ECG.A0u(settableFutureA09), ECG.A0u(C2AA.A01(((GIH) this.A06.get()).A01, settableFutureA09)));
            ((C70453Lb) this.A09.get()).A03(null, C18P.A0D(c0m4) - jA0D, null, null, true);
            try {
                C58462jc c58462jc = (C58462jc) pair.first;
                List list = (List) pair.second;
                Preconditions.checkNotNull(c58462jc);
                Preconditions.checkNotNull(list);
                C58462jc c58462jcA0K = C18N.A0K((C58462jc) c58462jc.A0O(C58462jc.class, -188902646), 1754948465, 198257603);
                if (c58462jcA0K == null) {
                    C18N.A0I(A03(this).A00).DBI(AbstractC10760Rg.A0Z("null_thread_list_result_", AbstractC33080Fjc.A00(enumC28011By, threadKey)), "Thread list returned from server was null");
                    throw AnonymousClass001.A0R("Null message_threads in response");
                }
                String strA0t = c58462jcA0K.A0t(-1037975883);
                if (strA0t == null) {
                    C18N.A0I(A03(this).A00).DBI(AbstractC10760Rg.A0Z("null_sync_sequence_id_", AbstractC33080Fjc.A00(enumC28011By, threadKey)), "Sync sequence id returned from server was null");
                    throw AnonymousClass001.A0R("Null sync sequence id");
                }
                User user = (User) AbstractC93744aC.A0b(69404);
                if (user == null) {
                    A03(this).A01(callerContext);
                    throw AnonymousClass001.A0T("user info is not available");
                }
                NotificationSetting notificationSettingA00 = C2MM.A00(ECF.A07(c58462jcA0K, 1613397432));
                FolderCounts folderCounts = new FolderCounts(c58462jcA0K.getIntValue(1949198463), c58462jcA0K.getIntValue(419093924), 0L);
                EL7 el7 = (EL7) this.A0A.get();
                FbUserSession fbUserSession = this.A00;
                ImmutableMap immutableMapA08 = el7.A08(list);
                C0M4 c0m44 = this.A08;
                GT3 gt3 = (GT3) c0m44.get();
                ImmutableList immutableListA1J = c58462jcA0K.A1J(1517090099);
                ImmutableList immutableListA0E = gt3.A0E(user, immutableListA1J);
                ThreadsCollection threadsCollectionA0B = ((GT3) c0m44.get()).A0B(fbUserSession, user, immutableListA1J, immutableMapA08, AbstractC22357AkI.A1W(immutableListA1J.size(), iMax));
                long j = Long.parseLong(strA0t);
                if (enumC28011By == EnumC28011By.A0Q) {
                    C18960nH.A0G("GQLThreadQueryHelper", "Fetching montage omnistore list");
                }
                ThreadsCollection threadsCollection2 = ThreadsCollection.A03;
                ImmutableList.m410of();
                ImmutableList.m410of();
                ImmutableList.m410of();
                ImmutableMap immutableMap = RegularImmutableMap.A03;
                DataFetchDisposition dataFetchDisposition = DataFetchDisposition.A0H;
                ImmutableList immutableListCopyOf = ImmutableList.copyOf((Collection) immutableMapA08.values());
                this.A0F.get();
                EnumC28011By enumC28011By2 = EnumC28011By.A0M;
                FetchThreadListResult fetchThreadListResult = new FetchThreadListResult(dataFetchDisposition, folderCounts, enumC28011By, threadKey, notificationSettingA00, threadsCollectionA0B, enumC28011By == enumC28011By2 ? ((GT3) c0m44.get()).A0D(user, immutableListA1J) : ImmutableList.m410of(), immutableListA0E, immutableMap, immutableListCopyOf, System.currentTimeMillis(), j);
                if (enumC28011By == enumC28011By2 && (threadsCollection = fetchThreadListResult.A07) != null) {
                    ImmutableList immutableList = threadsCollection.A01;
                    if (immutableList.size() < iMax) {
                        if (threadsCollection.A02) {
                            immutableList.size();
                            return fetchThreadListResult;
                        }
                        C18960nH.A0P("GQLThreadQueryHelper", "Client requested %d threads for %s, but server returned %d threads", numValueOf, enumC28011By, ECH.A0s(immutableList));
                    }
                }
                return fetchThreadListResult;
            } catch (Exception e) {
                C18N.A0I(A03(this).A00).softReport("failed_fetch_thread_list", e);
                throw e;
            }
        } catch (Exception e2) {
            C0M4 c0m45 = this.A09;
            ((C70453Lb) c0m45.get()).A03(null, C18P.A0D(c0m4) - jA0D, e2.getMessage(), null, false);
            Throwable cause = e2;
            C62112rg c62112rgA0A = C18O.A0A(AbstractC93734aB.A0J(((C70453Lb) c0m45.get()).A01), "failed_fetch_thread_list_communication");
            if (c62112rgA0A.isSampled()) {
                c62112rgA0A.A7f("pigeon_reserved_keyword_module", "ThreadsModel");
                c62112rgA0A.A7f("reason", e2.getMessage());
                if (e2.getCause() != null) {
                    cause = e2.getCause();
                }
                c62112rgA0A.A7f("type", AnonymousClass001.A0Y(cause));
                c62112rgA0A.Beo();
            }
            throw A05(e2);
        }
    }

    public ImmutableMap A09(CallerContext callerContext, Boolean bool, Set set, int i) {
        C101084nm c101084nm = (C101084nm) this.A0C.get();
        FbUserSession fbUserSession = this.A00;
        String string = set.toString();
        synchronized (c101084nm) {
            if (AbstractC93764aE.A1F()) {
                StringBuilder sbA0k = AnonymousClass001.A0k();
                sbA0k.append(AbstractC93724aA.A00(1634));
                sbA0k.append(string);
                sbA0k.append(", messageCount: ");
                sbA0k.append(i);
                C101084nm.A04(C101084nm.A01(null, c101084nm, null, "fetchThreadsFromWeb", AnonymousClass001.A0Z(callerContext, ", callerContext: ", sbA0k)), c101084nm);
            }
        }
        Boolean bool2 = Boolean.TRUE;
        long jCurrentTimeMillis = System.currentTimeMillis();
        User user = (User) AbstractC93744aC.A0b(69404);
        if (user == null) {
            A03(this).A01(callerContext);
            throw AnonymousClass001.A0T("user info is not available");
        }
        HashMap mapA0B = A0B(((InterfaceC90234Iy) this.A0G.get()).B40(), callerContext, user, bool2, bool, set, i);
        try {
            ImmutableMap.Builder builderA15 = ECF.A15();
            Iterator it = set.iterator();
            while (it.hasNext()) {
                ThreadKey threadKeyA0m = ECF.A0m(it);
                C58462jc c58462jc = (C58462jc) mapA0B.get(AbstractC165617oR.A0j(threadKeyA0m));
                if (c58462jc != null) {
                    FetchThreadResult fetchThreadResultA0C = ((GT3) this.A08.get()).A0C(fbUserSession, c58462jc, threadKeyA0m, user);
                    HashMap mapA0w = AnonymousClass001.A0w();
                    long jCurrentTimeMillis2 = System.currentTimeMillis() - jCurrentTimeMillis;
                    mapA0w.put("fetch_location", AbstractC33021Fhz.A00(C0RG.A0Y));
                    mapA0w.put("server_duration", Long.toString(jCurrentTimeMillis2));
                    fetchThreadResultA0C.A00 = mapA0w;
                    builderA15.put(threadKeyA0m, fetchThreadResultA0C);
                    if (ThreadKey.A0q(threadKeyA0m) || threadKeyA0m.A1L()) {
                        MessagesCollection messagesCollection = fetchThreadResultA0C.A03;
                        if (messagesCollection != null) {
                            ImmutableList immutableList = messagesCollection.A01;
                            if (immutableList.size() < i) {
                                if (messagesCollection.A02) {
                                    immutableList.size();
                                } else {
                                    C18960nH.A0P("GQLThreadQueryHelper", "Client requested %d messages for %s, but server returned %d messages", Integer.valueOf(i), threadKeyA0m, ECH.A0s(immutableList));
                                }
                            }
                        }
                    }
                }
            }
            return builderA15.build();
        } catch (Exception e) {
            C18N.A0I(A03(this).A00).softReport("failed_fetch_threads", e);
            throw e;
        }
    }

    public ImmutableMap A0A(Collection collection, Set set) {
        HashMap map = new HashMap(collection.size());
        Iterator it = collection.iterator();
        while (it.hasNext()) {
            HT4 ht4A0V = AbstractC93734aB.A0V(it);
            if (ht4A0V != null) {
                map.put(ECG.A0z(ht4A0V), ht4A0V);
            }
        }
        ImmutableMap.Builder builderA15 = ECF.A15();
        Iterator it2 = set.iterator();
        while (it2.hasNext()) {
            FetchMessageParams fetchMessageParams = (FetchMessageParams) it2.next();
            String str = fetchMessageParams.A01;
            C58462jc c58462jc = (C58462jc) map.get(str);
            if (c58462jc != null) {
                try {
                    ThreadKey threadKey = fetchMessageParams.A00;
                    User user = (User) AbstractC93744aC.A0b(69404);
                    if (user == null) {
                        A03(this).A01(null);
                        throw AnonymousClass001.A0T("user info is not available");
                    }
                    Message messageA05 = ((C34440GSa) this.A05.get()).A05(this.A00, c58462jc, threadKey, user);
                    FetchMessageResult fetchMessageResult = new FetchMessageResult(EnumC94414bQ.A06, System.currentTimeMillis());
                    fetchMessageResult.A00 = messageA05;
                    C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                    builderA15.put(str, fetchMessageResult);
                } catch (Exception e) {
                    C18N.A0I(this.A04).softReport("message_fetch", "Failed to convert graphql message model", e);
                }
            }
        }
        return builderA15.build();
    }

    public HashMap A0B(ViewerContext viewerContext, CallerContext callerContext, User user, Boolean bool, Boolean bool2, Set set, int i) throws Exception {
        if (set.isEmpty()) {
            return AnonymousClass001.A0w();
        }
        try {
            C84793wt c84793wtA00 = C84793wt.A00(A06(bool, bool2, set, i));
            c84793wtA00.A00 = viewerContext;
            c84793wtA00.A01 = callerContext;
            ((C34227GDm) this.A07.get()).A01(c84793wtA00);
            List list = (List) C2AA.A01(new H75(1), ECL.A09(c84793wtA00, viewerContext != null ? C18O.A0C().A06(viewerContext) : this.A00)).get();
            HashMap map = new HashMap(list.size());
            Iterator it = list.iterator();
            while (it.hasNext()) {
                C58462jc c58462jcA0S = ECF.A0S(it);
                ThreadKey threadKeyA09 = ((GT3) this.A08.get()).A09(c58462jcA0S, user);
                if (threadKeyA09 != null && set.contains(threadKeyA09)) {
                    map.put(AbstractC165617oR.A0j(threadKeyA09), c58462jcA0S);
                }
            }
            return map;
        } catch (Exception e) {
            HashMap mapA0w = AnonymousClass001.A0w();
            mapA0w.put("thread_keys", Arrays.toString(set.toArray()));
            if (callerContext != null) {
                mapA0w.put("caller_context", callerContext.toString());
            }
            C70453Lb.A00(A03(this), "failed_fetch_threads_communication", e, mapA0w);
            throw A05(e);
        }
    }

    public void A0C(C84783ws c84783ws, ImmutableList immutableList, Boolean bool, Boolean bool2, int i) {
        this.A03.get();
        if (!immutableList.isEmpty()) {
            c84783ws.A05(immutableList, "thread_ids");
        }
        c84783ws.A05(bool2.toString(), "fetch_users_separately");
        c84783ws.A05(Boolean.TRUE.toString(), "include_message_info");
        ECG.A1F(c84783ws, "msg_count", i);
        c84783ws.A05(Boolean.valueOf(((C02S) this.A03.get()).A02 == C02P.A0Q), "include_booking_requests");
        c84783ws.A05(false, "include_related_page_thread");
        c84783ws.A05(false, "fetch_page_comm_item");
        c84783ws.A05(false, "include_assigned_admin");
        c84783ws.A05(false, "include_page_follow_up_status");
        this.A03.get();
        AbstractC272018e.A07(FbInjector.A00(), 69404);
        c84783ws.A05(false, "include_biz_inbox_suggested_reply");
        c84783ws.A05(bool.toString(), "include_full_user_info");
        ((C34227GDm) this.A07.get()).A02(c84783ws);
        ((EEH) this.A0B.get()).A01(c84783ws);
    }
}
