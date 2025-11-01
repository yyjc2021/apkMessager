package p000X;

import android.content.ContentValues;
import android.database.SQLException;
import android.database.sqlite.SQLiteDatabase;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.common.callercontext.CallerContext;
import com.facebook.messaging.groups.create.logging.CreateGroupAggregatedLatencyLogger;
import com.facebook.messaging.model.messages.GenericAdminMessageInfo;
import com.facebook.messaging.model.messages.Message;
import com.facebook.messaging.model.messages.MessagesCollection;
import com.facebook.messaging.model.messages.ParticipantInfo;
import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.messaging.model.threads.ThreadSummary;
import com.facebook.messaging.service.model.FetchThreadResult;
import com.google.common.collect.ImmutableList;
import com.google.common.collect.ImmutableMap;
import com.google.common.collect.ImmutableSet;
import com.google.common.collect.RegularImmutableMap;
import com.google.common.collect.RegularImmutableSet;
import java.lang.reflect.InvocationTargetException;
import java.util.Iterator;
import java.util.Set;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.TimeUnit;
import redex.C$StoreFenceHelper;

/* loaded from: classes7.dex */
public final class H04 implements InterfaceC36361HPm {
    public final /* synthetic */ long A00;
    public final /* synthetic */ C34680GdY A01;
    public final /* synthetic */ Set A02;
    public final /* synthetic */ Set A03;

    public H04(C34680GdY c34680GdY, Set set, Set set2, long j) {
        this.A01 = c34680GdY;
        this.A03 = set;
        this.A02 = set2;
        this.A00 = j;
    }

    /* JADX WARN: Removed duplicated region for block: B:19:0x0082 A[Catch: all -> 0x0385, TryCatch #1 {all -> 0x0385, blocks: (B:17:0x007a, B:19:0x0082, B:21:0x008a, B:22:0x009f, B:24:0x00a5, B:26:0x00b8, B:28:0x00bc, B:30:0x00d5, B:32:0x00e5, B:34:0x00f1, B:36:0x00f9, B:29:0x00d1, B:38:0x0107, B:41:0x0117, B:42:0x0140, B:44:0x0144, B:45:0x0159), top: B:107:0x007a, outer: #7 }] */
    /* JADX WARN: Removed duplicated region for block: B:44:0x0144 A[Catch: all -> 0x0385, TryCatch #1 {all -> 0x0385, blocks: (B:17:0x007a, B:19:0x0082, B:21:0x008a, B:22:0x009f, B:24:0x00a5, B:26:0x00b8, B:28:0x00bc, B:30:0x00d5, B:32:0x00e5, B:34:0x00f1, B:36:0x00f9, B:29:0x00d1, B:38:0x0107, B:41:0x0117, B:42:0x0140, B:44:0x0144, B:45:0x0159), top: B:107:0x007a, outer: #7 }] */
    @Override // p000X.InterfaceC36361HPm
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public C34038G1g ASe() throws IllegalAccessException, IllegalArgumentException, InvocationTargetException {
        ThreadSummary threadSummary;
        MessagesCollection messagesCollection;
        Message messageA05;
        C2A9 c2a9A04;
        GenericAdminMessageInfo genericAdminMessageInfo;
        H97 h97Ben;
        MessagesCollection messagesCollection2;
        MessagesCollection messagesCollection3;
        boolean z = false;
        try {
            C34680GdY c34680GdY = this.A01;
            Set set = this.A03;
            Set set2 = this.A02;
            long j = this.A00;
            CallerContext callerContextA09 = CallerContext.A09(c34680GdY.getClass(), "fetchThreadsAndMessages");
            C34680GdY.A02(c34680GdY, set, set2);
            C1F6 c1f6A17 = ECF.A17();
            ImmutableMap.Builder builderA15 = ECF.A15();
            if (!set.isEmpty()) {
                ImmutableMap immutableMapA09 = ((C34443GSd) c34680GdY.A0D.get()).A09(callerContextA09, false, set, 20);
                Iterator it = set.iterator();
                while (it.hasNext()) {
                    ThreadKey threadKeyA0m = ECF.A0m(it);
                    FetchThreadResult fetchThreadResult = (FetchThreadResult) immutableMapA09.get(threadKeyA0m);
                    if (fetchThreadResult == null || (threadSummary = fetchThreadResult.A05) == null) {
                        c1f6A17.A08(threadKeyA0m);
                    } else if ((!ThreadKey.A0m(threadKeyA0m) && !ThreadKey.A0b(threadKeyA0m)) || (messagesCollection = fetchThreadResult.A03) == null || messagesCollection.A01.isEmpty() || (messageA05 = messagesCollection.A05()) == null || (((c2a9A04 = messageA05.A04()) != C2A9.A04 || (genericAdminMessageInfo = messageA05.A0D) == null || genericAdminMessageInfo.A09 != "GROUP_THREAD_CREATED") && c2a9A04 != C2A9.A0R)) {
                        h97Ben = ((InterfaceC36387HQm) c34680GdY.A0F.get()).Ben(callerContextA09);
                        C34680GdY.A01(threadKeyA0m, c34680GdY);
                        FetchThreadResult fetchThreadResultA00 = fetchThreadResult;
                        messagesCollection2 = fetchThreadResult.A03;
                        if (messagesCollection2 != null) {
                        }
                        messagesCollection3 = fetchThreadResultA00.A03;
                        if (messagesCollection3 != null) {
                        }
                        C0M4 c0m4 = c34680GdY.A08;
                        ECJ.A0H(c0m4).A0R(threadKeyA0m);
                        C0M4 c0m42 = c34680GdY.A03;
                        ECF.A0g(c0m42).A04(threadKeyA0m);
                        ECJ.A0H(c0m4).A0U(FetchThreadResult.A0C, fetchThreadResultA00);
                        ECF.A0g(c0m42).A0A(fetchThreadResultA00, 20, false);
                        h97Ben.close();
                        ThreadSummary threadSummary2 = fetchThreadResultA00.A05;
                        AnonymousClass066.A00(threadSummary2);
                        ((GSF) c34680GdY.A0I.get()).A06(c34680GdY.A00, ImmutableList.m411of((Object) threadSummary2), "FETCH_THREAD");
                        builderA15.put(threadKeyA0m, threadSummary);
                        ((GD6) c34680GdY.A0H.get()).A02(fetchThreadResult);
                        C34589Gc0.A00(threadKeyA0m, (C34589Gc0) c34680GdY.A0A.get());
                    } else {
                        String str = messageA05.A1q;
                        try {
                            if (str == null) {
                                C0NH c0nhA0I = C18N.A0I(c34680GdY.A0C);
                                StringBuilder sbA0k = AnonymousClass001.A0k();
                                sbA0k.append("Got a message with null otid, mid: ");
                                sbA0k.append(messageA05.A1f);
                                sbA0k.append(" thread_key: ");
                                c0nhA0I.DBI("null-otid-group-dedupe", AnonymousClass001.A0b(messageA05.A0V, sbA0k));
                            } else {
                                ThreadKey threadKeyA0H = ThreadKey.A0H(Long.parseLong(str));
                                if (ECK.A0Y(c34680GdY.A07, threadKeyA0H) != null) {
                                    C100654n3 c100654n3A0H = ECJ.A0H(c34680GdY.A08);
                                    ThreadKey threadKey = threadSummary.A0i;
                                    C0M4 c0m43 = c100654n3A0H.A0F;
                                    SQLiteDatabase sQLiteDatabaseA0F = AbstractC93754aD.A0F(c0m43);
                                    AbstractC058503g.A01(sQLiteDatabaseA0F, 107444872);
                                    try {
                                        try {
                                            ContentValues contentValuesA0A = AbstractC93734aB.A0A();
                                            contentValuesA0A.put("thread_key", threadKey.toString());
                                            SQLiteDatabase sQLiteDatabaseA0F2 = AbstractC93754aD.A0F(c0m43);
                                            String string = threadKeyA0H.toString();
                                            C2A9 c2a9 = C2A9.A0M;
                                            int iUpdate = sQLiteDatabaseA0F2.update("messages", contentValuesA0A, "thread_key=? AND msg_type=?", new String[]{string, String.valueOf(c2a9.dbKeyValue)});
                                            C101084nm c101084nm = (C101084nm) c100654n3A0H.A0D.get();
                                            synchronized (c101084nm) {
                                                if (AbstractC93764aE.A1F()) {
                                                    StringBuilder sbA0k2 = AnonymousClass001.A0k();
                                                    sbA0k2.append("old: ");
                                                    sbA0k2.append(threadKeyA0H);
                                                    sbA0k2.append(", new: ");
                                                    sbA0k2.append(threadKey);
                                                    sbA0k2.append(", count=");
                                                    C101084nm.A04(C101084nm.A01(null, c101084nm, null, "replaceThreadMessagesThreadKeyInDb", AbstractC93734aB.A1A(sbA0k2, iUpdate)), c101084nm);
                                                }
                                            }
                                            MessagesCollection messagesCollectionA0B = ECJ.A0G(c100654n3A0H.A03).A0B(messagesCollection, threadKey);
                                            long j2 = threadSummary.A0N + 1;
                                            ImmutableList.Builder builder = ImmutableList.builder();
                                            C4GG it2 = messagesCollectionA0B.A01.reverse().iterator();
                                            while (it2.hasNext()) {
                                                Message messageA0h = AbstractC93734aB.A0h(it2);
                                                if (messageA0h.A04() == c2a9 && messageA0h.A05 < j2) {
                                                    C5QF c5qfA0k = ECF.A0k(messageA0h);
                                                    c5qfA0k.A05 = j2;
                                                    c5qfA0k.A04 = j2;
                                                    messageA0h = AbstractC93734aB.A0g(c5qfA0k);
                                                    j2++;
                                                }
                                                builder.add((Object) messageA0h);
                                            }
                                            C5T1 c5t1A00 = MessagesCollection.A00(messagesCollectionA0B);
                                            c5t1A00.A01(builder.build());
                                            c5t1A00.A02 = true;
                                            MessagesCollection messagesCollectionA00 = c5t1A00.A00();
                                            C113095Sc c113095Sc = new C113095Sc(fetchThreadResult);
                                            c113095Sc.A02 = messagesCollectionA00;
                                            c100654n3A0H.A0U(FetchThreadResult.A0C, c113095Sc.A00());
                                            c100654n3A0H.A0R(threadKeyA0H);
                                            sQLiteDatabaseA0F.setTransactionSuccessful();
                                            AbstractC058503g.A03(sQLiteDatabaseA0F, 192850605);
                                            C0M4 c0m44 = c34680GdY.A03;
                                            ECF.A0g(c0m44).A09(fetchThreadResult);
                                            ECF.A0g(c0m44).A04(threadKeyA0H);
                                            C34591Gc2 c34591Gc2 = (C34591Gc2) c34680GdY.A06.get();
                                            long j3 = threadKeyA0H.A03;
                                            ((ScheduledExecutorService) c34591Gc2.A0H.get()).schedule(new RunnableC36052HCu(c34591Gc2, ((C101054ni) c34591Gc2.A05.get()).A0H(threadKey, c2a9)), 0L, TimeUnit.MILLISECONDS);
                                            C1OF c1ofA0e = ECF.A0e(c34591Gc2.A0D);
                                            FbUserSession fbUserSession = c34591Gc2.A01;
                                            c1ofA0e.A0J(ThreadKey.A0H(j3), threadSummary, C34591Gc2.__redex_internal_original_name);
                                            C34591Gc2.A00(c34591Gc2, j3);
                                            C0M4 c0m45 = c34591Gc2.A09;
                                            ((C35261ff) ((C33906Fxv) c0m45.get()).A00.get()).A00("android_group_creation_success");
                                            c0m45.get();
                                            ((CreateGroupAggregatedLatencyLogger) c34591Gc2.A0C.get()).A00(fbUserSession, j3);
                                        } catch (SQLException e) {
                                            C100654n3.A08(e);
                                            throw C0RU.createAndThrow();
                                        }
                                    } catch (Throwable th) {
                                        AbstractC058503g.A03(sQLiteDatabaseA0F, 1784181043);
                                        throw th;
                                    }
                                }
                                builderA15.put(threadKeyA0m, threadSummary);
                                ((GD6) c34680GdY.A0H.get()).A02(fetchThreadResult);
                                C34589Gc0.A00(threadKeyA0m, (C34589Gc0) c34680GdY.A0A.get());
                            }
                            C34680GdY.A01(threadKeyA0m, c34680GdY);
                            FetchThreadResult fetchThreadResultA002 = fetchThreadResult;
                            messagesCollection2 = fetchThreadResult.A03;
                            if (messagesCollection2 != null) {
                                ImmutableList immutableList = messagesCollection2.A01;
                                if (!immutableList.isEmpty()) {
                                    ImmutableList.Builder builder2 = ImmutableList.builder();
                                    String str2 = (String) AbstractC93744aC.A0b(66270);
                                    C4GG it3 = immutableList.iterator();
                                    boolean z2 = false;
                                    while (it3.hasNext()) {
                                        Message messageA0h2 = AbstractC93734aB.A0h(it3);
                                        ParticipantInfo participantInfo = messageA0h2.A0L;
                                        AnonymousClass066.A00(participantInfo);
                                        if (str2.equals(participantInfo.A0G.f3830id)) {
                                            String str3 = messageA0h2.A1q;
                                            if (str3 == null) {
                                                C18N.A0I(c34680GdY.A0C).DBI("null_offline_threading_id", AbstractC10760Rg.A0k("fetched message ", messageA0h2.A1f, " doesn't have an offline threading id"));
                                            } else {
                                                Message messageA03 = ((GQd) c34680GdY.A02.get()).A03(messageA0h2.A0V, str3);
                                                if (messageA03 != null || (messageA03 = ECJ.A0G(c34680GdY.A07).A09(str3)) != null) {
                                                    long j4 = messageA03.A04;
                                                    if (j4 > 0) {
                                                        C5QF c5qfA0k2 = ECF.A0k(messageA0h2);
                                                        c5qfA0k2.A04 = j4;
                                                        ECH.A1N(c5qfA0k2, builder2);
                                                        z2 = true;
                                                    }
                                                }
                                            }
                                        }
                                        builder2.add((Object) messageA0h2);
                                    }
                                    if (z2) {
                                        ImmutableList immutableListBuild = builder2.build();
                                        AnonymousClass066.A05(immutableList.size() == immutableListBuild.size());
                                        C5T1 c5t1 = new C5T1();
                                        c5t1.A00 = messagesCollection2.A00;
                                        c5t1.A01(immutableListBuild);
                                        c5t1.A03 = messagesCollection2.A02;
                                        c5t1.A04 = messagesCollection2.A03;
                                        c5t1.A02 = true;
                                        MessagesCollection messagesCollectionA002 = c5t1.A00();
                                        C113095Sc c113095Sc2 = new C113095Sc(fetchThreadResult);
                                        c113095Sc2.A02 = messagesCollectionA002;
                                        fetchThreadResultA002 = c113095Sc2.A00();
                                    }
                                }
                            }
                            messagesCollection3 = fetchThreadResultA002.A03;
                            if (messagesCollection3 != null) {
                                MessagesCollection messagesCollectionA0B2 = ECJ.A0G(c34680GdY.A07).A0B(messagesCollection3, threadKeyA0m);
                                C113095Sc c113095Sc3 = new C113095Sc(fetchThreadResultA002);
                                c113095Sc3.A02 = messagesCollectionA0B2;
                                fetchThreadResultA002 = c113095Sc3.A00();
                            }
                            C0M4 c0m46 = c34680GdY.A08;
                            ECJ.A0H(c0m46).A0R(threadKeyA0m);
                            C0M4 c0m422 = c34680GdY.A03;
                            ECF.A0g(c0m422).A04(threadKeyA0m);
                            ECJ.A0H(c0m46).A0U(FetchThreadResult.A0C, fetchThreadResultA002);
                            ECF.A0g(c0m422).A0A(fetchThreadResultA002, 20, false);
                            h97Ben.close();
                            ThreadSummary threadSummary22 = fetchThreadResultA002.A05;
                            AnonymousClass066.A00(threadSummary22);
                            ((GSF) c34680GdY.A0I.get()).A06(c34680GdY.A00, ImmutableList.m411of((Object) threadSummary22), "FETCH_THREAD");
                            builderA15.put(threadKeyA0m, threadSummary);
                            ((GD6) c34680GdY.A0H.get()).A02(fetchThreadResult);
                            C34589Gc0.A00(threadKeyA0m, (C34589Gc0) c34680GdY.A0A.get());
                        } catch (Throwable th2) {
                            try {
                                h97Ben.close();
                                throw th2;
                            } catch (Throwable th3) {
                                Throwable.class.getDeclaredMethod("addSuppressed", Throwable.class).invoke(th2, th3);
                                throw th2;
                            }
                        }
                        h97Ben = ((InterfaceC36387HQm) c34680GdY.A0F.get()).Ben(callerContextA09);
                    }
                }
            }
            C34680GdY.A00(callerContextA09, c34680GdY, set2, j);
            ImmutableMap immutableMapBuild = builderA15.build();
            ImmutableSet immutableSetBuild = c1f6A17.build();
            FY9 fy9 = new FY9();
            fy9.A00 = immutableMapBuild;
            fy9.A01 = immutableSetBuild;
            fy9.A02 = null;
            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
            return new C34038G1g(false, fy9);
        } catch (FQI e2) {
            e = e2;
            C18960nH.A0I(C34680GdY.__redex_internal_original_name, "ExponentialBackoffHelper, RetryableThreadServerFetchException", e);
            z = true;
            ImmutableMap immutableMap = RegularImmutableMap.A03;
            RegularImmutableSet regularImmutableSet = RegularImmutableSet.A05;
            FY9 fy92 = new FY9();
            AnonymousClass066.A04(immutableMap.isEmpty());
            AnonymousClass066.A04(regularImmutableSet.isEmpty());
            fy92.A00 = immutableMap;
            fy92.A01 = regularImmutableSet;
            fy92.A02 = e;
            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
            return new C34038G1g(z, fy92);
        } catch (Exception e3) {
            e = e3;
            C18960nH.A0I(C34680GdY.__redex_internal_original_name, "ExponentialBackoffHelper, Exception", e);
            ImmutableMap immutableMap2 = RegularImmutableMap.A03;
            RegularImmutableSet regularImmutableSet2 = RegularImmutableSet.A05;
            FY9 fy922 = new FY9();
            AnonymousClass066.A04(immutableMap2.isEmpty());
            AnonymousClass066.A04(regularImmutableSet2.isEmpty());
            fy922.A00 = immutableMap2;
            fy922.A01 = regularImmutableSet2;
            fy922.A02 = e;
            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
            return new C34038G1g(z, fy922);
        }
    }

    @Override // p000X.InterfaceC36361HPm
    public void C4N(long j) {
    }
}
