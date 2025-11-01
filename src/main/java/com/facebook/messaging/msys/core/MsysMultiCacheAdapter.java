package com.facebook.messaging.msys.core;

import android.net.Uri;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.common.stringformat.StringFormatUtil;
import com.facebook.fbservice.results.DataFetchDisposition;
import com.facebook.fbservice.service.OperationResult;
import com.facebook.messaging.groups.create.model.CreateCustomizableGroupParams;
import com.facebook.messaging.model.attachment.Attachment;
import com.facebook.messaging.model.attachment.ImageData;
import com.facebook.messaging.model.attachment.VideoData;
import com.facebook.messaging.model.messages.Message;
import com.facebook.messaging.model.messages.MessageDraft;
import com.facebook.messaging.model.messages.MessagesCollection;
import com.facebook.messaging.model.messages.ParticipantInfo;
import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.messaging.model.threads.ThreadParticipant;
import com.facebook.messaging.model.threads.ThreadSummary;
import com.facebook.messaging.model.threads.ThreadUpdate;
import com.facebook.messaging.onetrace.OneTraceInfo;
import com.facebook.messaging.service.model.AddAdminsToGroupParams;
import com.facebook.messaging.service.model.AddMembersParams;
import com.facebook.messaging.service.model.AddMembersResult;
import com.facebook.messaging.service.model.DeleteMessagesParams;
import com.facebook.messaging.service.model.DeleteThreadsParams;
import com.facebook.messaging.service.model.EditUsernameResult;
import com.facebook.messaging.service.model.FetchMessagesContextParams;
import com.facebook.messaging.service.model.FetchMessagesContextResult;
import com.facebook.messaging.service.model.FetchMoreMessagesParams;
import com.facebook.messaging.service.model.FetchMoreMessagesResult;
import com.facebook.messaging.service.model.FetchMoreThreadsParams;
import com.facebook.messaging.service.model.FetchMoreThreadsResult;
import com.facebook.messaging.service.model.FetchThreadByParticipantsResult;
import com.facebook.messaging.service.model.FetchThreadKeyByParticipantsParams;
import com.facebook.messaging.service.model.FetchThreadListParams;
import com.facebook.messaging.service.model.FetchThreadListResult;
import com.facebook.messaging.service.model.FetchThreadParams;
import com.facebook.messaging.service.model.FetchThreadResult;
import com.facebook.messaging.service.model.IgnoreMessageRequestsParams;
import com.facebook.messaging.service.model.MarkThreadFields;
import com.facebook.messaging.service.model.MarkThreadsParams;
import com.facebook.messaging.service.model.ModifyThreadParams;
import com.facebook.messaging.service.model.RemoveAdminsFromGroupParams;
import com.facebook.messaging.service.model.RemoveMemberParams;
import com.facebook.messaging.service.model.SaveDraftParams;
import com.facebook.mobileconfig.factory.MobileConfigUnsafeContext;
import com.facebook.msys.mca.MailboxFutureImpl;
import com.facebook.msys.mca.MailboxNullable;
import com.facebook.msys.mci.PrivacyContext;
import com.facebook.msys.mci.PrivacyContextCoding;
import com.facebook.msys.mci.TraceLogger;
import com.facebook.push.constants.PushProperty;
import com.facebook.user.model.User;
import com.facebook.user.model.UserIdentifier;
import com.facebook.user.model.UserKey;
import com.google.common.base.Preconditions;
import com.google.common.collect.ImmutableList;
import com.google.common.collect.ImmutableSet;
import com.google.common.util.concurrent.SettableFuture;
import dalvik.annotation.optimization.NeverInline;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.Iterator;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.Executor;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.TimeoutException;
import p000X.AbstractC1070851f;
import p000X.AbstractC10760Rg;
import p000X.AbstractC272018e;
import p000X.AbstractC29061Hl;
import p000X.AbstractC33139Fkc;
import p000X.AbstractC33242FmI;
import p000X.AbstractC62092re;
import p000X.AbstractC76793hO;
import p000X.AbstractC93724aA;
import p000X.AnonymousClass001;
import p000X.C0M4;
import p000X.C0NH;
import p000X.C0RG;
import p000X.C0RU;
import p000X.C105094wT;
import p000X.C1070651d;
import p000X.C1070751e;
import p000X.C112785Qg;
import p000X.C113095Sc;
import p000X.C114285Ys;
import p000X.C183488kJ;
import p000X.C18960nH;
import p000X.C18N;
import p000X.C18O;
import p000X.C18P;
import p000X.C1C4;
import p000X.C1C7;
import p000X.C1CO;
import p000X.C1CP;
import p000X.C1E5;
import p000X.C1E6;
import p000X.C1NL;
import p000X.C1NY;
import p000X.C1Nm;
import p000X.C1OF;
import p000X.C1OH;
import p000X.C23K;
import p000X.C24750yX;
import p000X.C25728CAs;
import p000X.C271818c;
import p000X.C271918d;
import p000X.C272118f;
import p000X.C273418w;
import p000X.C29931Lm;
import p000X.C2A7;
import p000X.C2A9;
import p000X.C2ME;
import p000X.C2MG;
import p000X.C2MQ;
import p000X.C2S9;
import p000X.C30391Nn;
import p000X.C30401Np;
import p000X.C34327GIj;
import p000X.C35680Gyd;
import p000X.C37771kB;
import p000X.C44T;
import p000X.C45G;
import p000X.C463822g;
import p000X.C479529d;
import p000X.C49651Nsl;
import p000X.C4G0;
import p000X.C4GG;
import p000X.C4HI;
import p000X.C4LR;
import p000X.C54182bI;
import p000X.C56315S0j;
import p000X.C59042ThH;
import p000X.C5Q4;
import p000X.C5QX;
import p000X.C5SD;
import p000X.C5SN;
import p000X.C62152rl;
import p000X.C64182vV;
import p000X.C71843Rt;
import p000X.C71933Se;
import p000X.C71963Sh;
import p000X.C79113lz;
import p000X.C877146l;
import p000X.C94424bR;
import p000X.ECE;
import p000X.ECS;
import p000X.ECY;
import p000X.EnumC28011By;
import p000X.EnumC37701k2;
import p000X.EnumC55002cn;
import p000X.EnumC680938l;
import p000X.GQY;
import p000X.GTG;
import p000X.GxK;
import p000X.HK8;
import p000X.HPT;
import p000X.InterfaceExecutorC879147r;
import p000X.Ns2;
import p000X.NsD;
import p000X.NsE;
import p000X.SeG;
import redex.C$StoreFenceHelper;

/* loaded from: classes2.dex */
public final class MsysMultiCacheAdapter implements C4LR {
    public final FbUserSession A00;
    public final C0M4 A03;
    public final C0M4 A06;
    public final C0M4 A07;
    public final C0M4 A08;
    public final C0M4 A04 = new C271818c(16587);
    public final C0M4 A05 = new C271818c(68390);
    public final C0M4 A01 = new C271818c(67425);
    public final C0M4 A0A = new C271918d(67523);
    public final C0M4 A02 = new C271818c(65648);
    public final C0M4 A09 = new C271918d(66038);

    public MsysMultiCacheAdapter(FbUserSession fbUserSession) {
        this.A00 = fbUserSession;
        Integer num = C1C7.A00;
        this.A07 = new C29931Lm(fbUserSession, 65769);
        this.A06 = new C29931Lm(fbUserSession, 49289);
        this.A08 = new C29931Lm(fbUserSession, 16581);
        this.A03 = new C29931Lm(fbUserSession, 65705);
    }

    /* JADX WARN: Code restructure failed: missing block: B:27:0x0038, code lost:
    
        if (p000X.C18N.A1V(p000X.C1DO.A07, p000X.C1CO.A0A(r7.A00), 36315739491674264L) == false) goto L28;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static OperationResult A00(C4G0 c4g0, C1NL c1nl, MsysMultiCacheAdapter msysMultiCacheAdapter, String str) {
        if (!str.equals("modify_thread")) {
            throw new AssertionError();
        }
        ModifyThreadParams modifyThreadParams = (ModifyThreadParams) C1NY.A00(c1nl, "modifyThreadParams");
        if (modifyThreadParams.A0F) {
            if (modifyThreadParams.A02.A11()) {
                msysMultiCacheAdapter.A0A.get();
            }
            return c4g0.BQf(c1nl);
        }
        A0B(msysMultiCacheAdapter).A08(modifyThreadParams);
        return OperationResult.A00;
    }

    /* JADX WARN: Removed duplicated region for block: B:63:0x0138  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private OperationResult A01(C1NL c1nl) throws ExecutionException, InterruptedException, NumberFormatException {
        ImmutableList immutableListA0c;
        FetchThreadKeyByParticipantsParams fetchThreadKeyByParticipantsParams = (FetchThreadKeyByParticipantsParams) C1NY.A00(c1nl, "fetch_thread_with_participants_key");
        ImmutableSet immutableSet = fetchThreadKeyByParticipantsParams.A04;
        Preconditions.checkState(!immutableSet.isEmpty());
        C114285Ys c114285Ys = (C114285Ys) this.A06.get();
        UserKey userKey = fetchThreadKeyByParticipantsParams.A00;
        boolean z = fetchThreadKeyByParticipantsParams.A05;
        Preconditions.checkState(C18O.A1T(immutableSet.size()));
        C18O.A12(c114285Ys.A01);
        FbUserSession fbUserSession = c114285Ys.A00;
        SeG seG = (SeG) C1C7.A04(fbUserSession, 164040);
        c114285Ys.A03.get();
        if (C18N.A1X(C1CO.A0B(fbUserSession, 0), 36323912811959145L)) {
            C5Q4 c5q4 = (C5Q4) c114285Ys.A04.get();
            try {
                SettableFuture settableFutureA0f = C18N.A0f();
                ArrayList arrayListA0t = AnonymousClass001.A0t();
                ImmutableList.Builder builder = ImmutableList.builder();
                C4GG c4ggA0e = C18N.A0e(immutableSet);
                while (c4ggA0e.hasNext()) {
                    User userA0Z = C18N.A0Z(c4ggA0e);
                    UserKey userKey2 = userA0Z.A0n;
                    String str = userKey2.f3830id;
                    C24750yX.A0C(str);
                    long j = Long.parseLong(str);
                    C2ME c2me = new C2ME();
                    C79113lz c79113lz = new C79113lz();
                    c79113lz.A0A = userKey2;
                    c79113lz.A0E = userA0Z.A0a.displayName;
                    c79113lz.A0C = userA0Z.A0s;
                    c79113lz.A01(Long.valueOf(userA0Z.A0N));
                    c79113lz.A02(Long.valueOf(userA0Z.A0O));
                    c2me.A01(c79113lz.A00());
                    builder.add((Object) new ThreadParticipant(c2me));
                    C18N.A1R(arrayListA0t, j);
                }
                ECY ecy = new ECY(builder, settableFutureA0f, 7);
                PrivacyContext privacyContextNewPrivacyContextNative = PrivacyContextCoding.newPrivacyContextNative(null, "FBLegacyBroker", "798981217579266");
                C24750yX.A0C(privacyContextNewPrivacyContextNative);
                C1070651d c1070651d = (C1070651d) C273418w.A0D(c5q4.A07);
                boolean zA1X = C18N.A1X(C1OH.A00((C1OH) C273418w.A0D(c5q4.A09)), 2342157730799166199L);
                InterfaceExecutorC879147r interfaceExecutorC879147rA0P = C18N.A0P(c1070651d, 0);
                C1070751e c1070751eA07 = AbstractC62092re.A07(interfaceExecutorC879147rA0P);
                int iA02 = AbstractC62092re.A02(c1070751eA07, "loadSearchThreadsContainingExactlySelectedUsers");
                C18N.A1U(C18P.A1V(c1070751eA07, interfaceExecutorC879147rA0P, new GxK(c1070751eA07, privacyContextNewPrivacyContextNative, c1070651d, arrayListA0t, iA02, zA1X), false), iA02);
                c1070751eA07.addResultCallback(ecy);
                Object obj = settableFutureA0f.get();
                C24750yX.A0C(obj);
                immutableListA0c = (ImmutableList) obj;
            } catch (InterruptedException | ExecutionException e) {
                C18960nH.A0H(ECE.A00(24), "Unable to find a thread", e);
                immutableListA0c = C18N.A0c();
            }
            if (immutableListA0c.isEmpty()) {
                if (z) {
                    ThreadSummary threadSummaryA07 = ((C5Q4) c114285Ys.A04.get()).A07(immutableSet);
                    immutableListA0c = threadSummaryA07 != null ? ImmutableList.m411of((Object) threadSummaryA07) : ImmutableList.m410of();
                } else {
                    C4GG it = immutableSet.iterator();
                    while (it.hasNext()) {
                        C18N.A0Z(it).A0n.equals(userKey);
                    }
                    C24750yX.A0G(userKey, 0);
                    ImmutableList.Builder builder2 = ImmutableList.builder();
                    String str2 = userKey.f3830id;
                    C24750yX.A0C(str2);
                    builder2.add((Object) C18O.A0c(str2));
                    C4GG c4ggA0e2 = C18N.A0e(immutableSet);
                    while (c4ggA0e2.hasNext()) {
                        String str3 = C18N.A0Z(c4ggA0e2).A0n.f3830id;
                        C24750yX.A0C(str3);
                        builder2.add((Object) C18O.A0c(str3));
                    }
                    try {
                        FbUserSession fbUserSession2 = seG.A00;
                        C37771kB c37771kB = (C37771kB) AbstractC29061Hl.A06(fbUserSession2, 98354);
                        ImmutableList immutableListBuild = builder2.build();
                        InterfaceExecutorC879147r interfaceExecutorC879147rA0P2 = C18N.A0P(c37771kB, 0);
                        C1070751e c1070751eA072 = AbstractC62092re.A07(interfaceExecutorC879147rA0P2);
                        int iA022 = AbstractC62092re.A02(c1070751eA072, "loadOrcaGroupThreadLookup");
                        C18N.A1U(C18P.A1V(c1070751eA072, interfaceExecutorC879147rA0P2, new C56315S0j(iA022, 0, c1070751eA072, immutableListBuild, c37771kB), false), iA022);
                        Object obj2 = ((MailboxNullable) c1070751eA072.get()).value;
                        C24750yX.A0F(obj2);
                        ECS ecs = (ECS) obj2;
                        if (ecs == null) {
                            immutableListA0c = C18N.A0c();
                        } else {
                            ImmutableList.Builder builder3 = ImmutableList.builder();
                            int iA04 = C18N.A04(ecs);
                            for (int i = 0; i < iA04; i++) {
                                builder3.add((Object) Long.valueOf(ecs.mResultSet.getLong(i, 0)));
                            }
                            ImmutableList immutableListA01 = C1C4.A01(builder3);
                            if (immutableListA01.isEmpty()) {
                                immutableListA0c = C18N.A0c();
                            } else {
                                Object obj3 = c37771kB.A01(0, null, immutableListA01.get(0).toString(), null, 0, 0, 0, 0L, false, false, false, false, false, false, false, false).get();
                                C24750yX.A0C(obj3);
                                C183488kJ c183488kJ = (C183488kJ) obj3;
                                ThreadSummary threadSummary = ((C45G) AbstractC29061Hl.A06(fbUserSession2, 16773)).A08(C5SN.A00(c183488kJ.A00, null, c183488kJ.A01, c183488kJ.A02, null, c183488kJ.A05, null, null), null).A00;
                                C24750yX.A0C(threadSummary);
                                immutableListA0c = ImmutableList.m411of((Object) threadSummary);
                                C24750yX.A0C(immutableListA0c);
                            }
                        }
                    } catch (InterruptedException | ExecutionException e2) {
                        C18960nH.A0H("MsysFacebookLookupService", "lookup thread by participants failed", e2);
                        immutableListA0c = C18N.A0c();
                    }
                }
            }
        }
        FetchThreadByParticipantsResult fetchThreadByParticipantsResult = new FetchThreadByParticipantsResult();
        fetchThreadByParticipantsResult.A00 = immutableListA0c;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        return OperationResult.A05(fetchThreadByParticipantsResult);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static OperationResult A02(C1NL c1nl, MsysMultiCacheAdapter msysMultiCacheAdapter, String str) {
        int i;
        String str2;
        Integer numValueOf;
        Uri uri;
        Integer num;
        String str3;
        String str4;
        String str5;
        String strA00;
        String strA002;
        String strA003;
        String strA004;
        if (!str.equals("pushed_message")) {
            throw new AssertionError();
        }
        Message message = (Message) C1NY.A00(c1nl, "message");
        PushProperty pushProperty = (PushProperty) C1NY.A00(c1nl, "pushProperty");
        OneTraceInfo oneTraceInfo = (OneTraceInfo) c1nl.A00.getParcelable("one_trace_info");
        if (oneTraceInfo != null && (strA004 = AbstractC33242FmI.A00(oneTraceInfo)) != null) {
            ((C105094wT) msysMultiCacheAdapter.A09.get()).A06(strA004, null, 3, 556);
        }
        C463822g c463822gA0B = A0B(msysMultiCacheAdapter);
        boolean zA0Q = C24750yX.A0Q(0, message, pushProperty);
        ThreadKey threadKey = message.A0V;
        if (!ThreadKey.A0r(threadKey) && !ThreadKey.A0a(threadKey) && !ThreadKey.A0j(threadKey) && !ThreadKey.A0Z(threadKey)) {
            throw AnonymousClass001.A0q(StringFormatUtil.formatStrLocaleSafe("insertPushedMessage is not supported for thread type: %s", threadKey != null ? threadKey.A06 : null));
        }
        if (oneTraceInfo != null && (strA003 = AbstractC33242FmI.A00(oneTraceInfo)) != null) {
            ((C105094wT) C273418w.A0D(c463822gA0B.A09)).A06(strA003, null, 3, 557);
        }
        GTG gtgA00 = C463822g.A00(c463822gA0B);
        if (threadKey == null) {
            i = 53;
        } else {
            ParticipantInfo participantInfo = message.A0L;
            if (participantInfo == null) {
                i = 54;
            } else {
                String str6 = message.A1f;
                String str7 = message.A1q;
                if (str6 != null && str7 != null) {
                    Long lA0c = C18O.A0c(participantInfo.A0G.f3830id);
                    String str8 = message.A1w;
                    Long lA0c2 = str8 == null ? null : C18O.A0c(str8);
                    C34327GIj c34327GIjA00 = C34327GIj.A00(message);
                    String string = message.A1o;
                    if (string != null) {
                        str2 = null;
                        numValueOf = null;
                    } else {
                        ImmutableList immutableList = message.A10;
                        if (immutableList.isEmpty()) {
                            str2 = null;
                            numValueOf = null;
                        } else {
                            Attachment attachment = (Attachment) immutableList.get(0);
                            str2 = attachment.A0H;
                            EnumC55002cn enumC55002cn = attachment.A04;
                            numValueOf = enumC55002cn == null ? null : Integer.valueOf(enumC55002cn.value);
                            ImageData imageData = attachment.A07;
                            if (imageData != null) {
                                string = imageData.A05;
                            } else {
                                VideoData videoData = attachment.A08;
                                if (videoData != null && (uri = videoData.A0C) != null) {
                                    string = uri.toString();
                                }
                            }
                        }
                        string = null;
                    }
                    if (oneTraceInfo != null && (strA00 = AbstractC33242FmI.A00(oneTraceInfo)) != null) {
                        ((C105094wT) gtgA00.A0T.get()).A06(strA00, null, 3, 555);
                    }
                    C94424bR c94424bR = (C94424bR) gtgA00.A0O.get();
                    String str9 = pushProperty.A0C;
                    c94424bR.A02(C0RG.A0N, "open_message", str6, str9, "before notification delivery receipt");
                    C2S9 c2s9 = (C2S9) gtgA00.A0F.get();
                    Long lValueOf = Long.valueOf(threadKey.A0x());
                    String strValueOf = String.valueOf(lA0c);
                    Integer numValueOf2 = Integer.valueOf(ThreadKey.A00(threadKey.A06));
                    long j = message.A05;
                    Long lValueOf2 = Long.valueOf(j);
                    String str10 = message.A0F().A00;
                    boolean zA1W = C18O.A1W(message.A04(), C2A9.A04);
                    String str11 = c34327GIjA00.A02;
                    String str12 = c34327GIjA00.A01;
                    String str13 = c34327GIjA00.A00;
                    String str14 = c34327GIjA00.A03;
                    String str15 = pushProperty.A0D;
                    if (str15 == null) {
                        num = null;
                    } else {
                        try {
                            num = ((EnumC680938l) Enum.valueOf(EnumC680938l.class, str15)).messageTypeId;
                        } catch (IllegalArgumentException unused) {
                            ((C0NH) C272118f.A01(65727)).DBJ("NotificationTypeId_fromString", AbstractC10760Rg.A0Z(str15, " is not supported yet"), zA0Q ? 1 : 0);
                            num = EnumC680938l.orca_message.messageTypeId;
                        }
                    }
                    String strValueOf2 = String.valueOf(num);
                    String strValueOf3 = String.valueOf(j);
                    String strValueOf4 = String.valueOf(pushProperty.A02);
                    if (oneTraceInfo == null) {
                        str3 = null;
                        str4 = null;
                        str5 = null;
                    } else {
                        str3 = oneTraceInfo.A02;
                        str4 = oneTraceInfo.A00;
                        str5 = oneTraceInfo.A01;
                    }
                    InterfaceExecutorC879147r interfaceExecutorC879147rA0I = C18O.A0I(c2s9);
                    MailboxFutureImpl mailboxFutureImplA04 = AbstractC62092re.A04(interfaceExecutorC879147rA0I);
                    C18P.A1A(mailboxFutureImplA04, interfaceExecutorC879147rA0I, new C49651Nsl(c2s9, mailboxFutureImplA04, false, lValueOf, numValueOf2, lValueOf2, lA0c2, numValueOf, strValueOf, str6, str7, str10, str11, str12, str13, str14, str2, string, strValueOf2, strValueOf3, str9, strValueOf4, str3, str4, str5, zA1W), false);
                    return OperationResult.A00;
                }
                i = 55;
            }
        }
        String str16 = message.A1f;
        if (oneTraceInfo != null && (strA002 = AbstractC33242FmI.A00(oneTraceInfo)) != null) {
            C0M4 c0m4 = gtgA00.A0T;
            ((C105094wT) c0m4.get()).A06(strA002, Collections.singletonList(C18N.A0l(i)), 3, 560);
            ((C105094wT) c0m4.get()).A03(3, strA002);
            c0m4.get();
            TraceLogger.processPendingTraces();
        }
        ((C94424bR) gtgA00.A0O.get()).A02(C0RG.A0N, "open_message", str16, null, "logRecipientNotificationSendOptimisticDeliveryFail");
        return OperationResult.A00;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:94:0x002a  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static OperationResult A03(C1NL c1nl, MsysMultiCacheAdapter msysMultiCacheAdapter, String str) {
        boolean z;
        int iA00;
        boolean zCtE;
        GQY gqyA01;
        C1070751e c1070751eA05;
        int i;
        if (!str.equals("mark_threads")) {
            throw new AssertionError();
        }
        MarkThreadsParams markThreadsParams = (MarkThreadsParams) C1NY.A00(c1nl, "markThreadsParams");
        Integer num = markThreadsParams.A02;
        Preconditions.checkNotNull(num);
        if (num != C0RG.A00) {
            z = num == C0RG.A01;
        }
        Preconditions.checkArgument(z);
        ImmutableList immutableList = markThreadsParams.A00;
        int size = immutableList.size();
        for (int i2 = 0; i2 < size; i2++) {
            MarkThreadFields markThreadFields = (MarkThreadFields) immutableList.get(i2);
            int iIntValue = num.intValue();
            if (iIntValue == 0) {
                ThreadKey threadKey = markThreadFields.A06;
                boolean z2 = markThreadFields.A07;
                C463822g c463822g = (C463822g) msysMultiCacheAdapter.A07.get();
                if (z2) {
                    long j = markThreadFields.A04;
                    C24750yX.A0G(threadKey, 0);
                    if (ThreadKey.A0Y(threadKey)) {
                        gqyA01 = C463822g.A01(c463822g);
                        c1070751eA05 = GQY.A00(gqyA01).A05(null, C18O.A0h(threadKey, gqyA01));
                        i = 13;
                        c1070751eA05.addResultCallback(new C64182vV(gqyA01, i));
                    } else {
                        if (!ThreadKey.A0r(threadKey) && !ThreadKey.A0a(threadKey) && !ThreadKey.A0j(threadKey) && !ThreadKey.A0Z(threadKey)) {
                            throw C18P.A0r(threadKey, "Send read receipt not supported for thread type: ", AnonymousClass001.A0k());
                        }
                        GTG gtgA00 = C463822g.A00(c463822g);
                        C4HI c4hi = (C4HI) gtgA00.A05.get();
                        FbUserSession fbUserSession = gtgA00.A01;
                        c4hi.A01.A05(AbstractC93724aA.A00(69), threadKey.A0z());
                        gtgA00.A0R.get();
                        boolean zA01 = C62152rl.A01(fbUserSession);
                        C877146l c877146lA0L = C18O.A0L(gtgA00);
                        if (zA01) {
                            c877146lA0L.A05(Long.valueOf(j), ((C112785Qg) gtgA00.A0S.get()).A01(threadKey));
                        } else {
                            long jA0x = threadKey.A0x();
                            Long lValueOf = Long.valueOf(j);
                            InterfaceExecutorC879147r interfaceExecutorC879147rARm = c877146lA0L.mMailboxApiHandleMetaProvider.ARm(0);
                            C1070751e c1070751e = new C1070751e(interfaceExecutorC879147rARm);
                            iA00 = AbstractC1070851f.A00("markAsReadThread", "mca");
                            c1070751e.A00 = iA00;
                            zCtE = interfaceExecutorC879147rARm.CtE(new NsD(iA00, 1, jA0x, c877146lA0L, c1070751e, lValueOf));
                            if (!zCtE) {
                                c1070751e.cancel(false);
                            }
                            AbstractC1070851f.A07(Boolean.valueOf(zCtE), iA00);
                        }
                    }
                } else {
                    C24750yX.A0G(threadKey, 0);
                    if (ThreadKey.A0Y(threadKey)) {
                        gqyA01 = C463822g.A01(c463822g);
                        c1070751eA05 = GQY.A00(gqyA01).A0D(C18O.A0h(threadKey, gqyA01));
                        i = 12;
                        c1070751eA05.addResultCallback(new C64182vV(gqyA01, i));
                    } else {
                        if (!ThreadKey.A0r(threadKey) && !ThreadKey.A0a(threadKey) && !ThreadKey.A0j(threadKey) && !ThreadKey.A0Z(threadKey)) {
                            throw C18P.A0r(threadKey, "Mark thread as unread not supported for thread type: ", AnonymousClass001.A0k());
                        }
                        GTG gtgA002 = C463822g.A00(c463822g);
                        boolean zA02 = C62152rl.A02(gtgA002);
                        C877146l c877146lA0L2 = C18O.A0L(gtgA002);
                        if (zA02) {
                            c877146lA0L2.A0D(((C112785Qg) gtgA002.A0S.get()).A01(threadKey));
                        } else {
                            long jA0x2 = threadKey.A0x();
                            InterfaceExecutorC879147r interfaceExecutorC879147rARm2 = c877146lA0L2.mMailboxApiHandleMetaProvider.ARm(0);
                            C1070751e c1070751e2 = new C1070751e(interfaceExecutorC879147rARm2);
                            iA00 = AbstractC1070851f.A00("markAsUnreadThread", "mca");
                            c1070751e2.A00 = iA00;
                            zCtE = interfaceExecutorC879147rARm2.CtE(new Ns2(c1070751e2, c877146lA0L2, iA00, 2, jA0x2));
                            if (!zCtE) {
                                c1070751e2.cancel(false);
                            }
                            AbstractC1070851f.A07(Boolean.valueOf(zCtE), iA00);
                        }
                    }
                }
            } else if (iIntValue == 1) {
                ThreadKey threadKey2 = markThreadFields.A06;
                if (!markThreadFields.A07) {
                    A0B(msysMultiCacheAdapter).A06(threadKey2);
                } else if (threadKey2.A15() || threadKey2.A1T() || threadKey2.A13()) {
                    A0B(msysMultiCacheAdapter).A05(threadKey2);
                } else {
                    A0B(msysMultiCacheAdapter).A09(ImmutableList.m411of((Object) threadKey2));
                }
            }
        }
        return OperationResult.A00;
    }

    /* JADX WARN: Removed duplicated region for block: B:67:0x0065  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static OperationResult A04(C1NL c1nl, MsysMultiCacheAdapter msysMultiCacheAdapter, String str) {
        boolean z;
        if (!str.equals("delete_messages")) {
            throw new AssertionError();
        }
        DeleteMessagesParams deleteMessagesParams = (DeleteMessagesParams) C1NY.A00(c1nl, "DeleteMessagesParams");
        ThreadKey threadKey = deleteMessagesParams.A00;
        c1nl.A00.getBoolean("KEEP_IN_DB_AS_HIDDEN", false);
        C463822g c463822gA0B = A0B(msysMultiCacheAdapter);
        ImmutableSet immutableSet = deleteMessagesParams.A01;
        C18O.A1K(threadKey, 0, immutableSet);
        boolean zA0r = ThreadKey.A0r(threadKey);
        if (!zA0r && !ThreadKey.A0p(threadKey) && !ThreadKey.A0a(threadKey) && !ThreadKey.A0j(threadKey) && !ThreadKey.A0Z(threadKey)) {
            throw C18P.A0r(threadKey, "Delete messages not supported for thread type: ", AnonymousClass001.A0k());
        }
        GTG gtgA00 = C463822g.A00(c463822gA0B);
        if (zA0r || ThreadKey.A0p(threadKey)) {
            z = true;
        } else {
            z = false;
            if (ThreadKey.A0a(threadKey)) {
            }
        }
        Preconditions.checkArgument(z, "Thread is not open messaging or CM thread");
        Preconditions.checkState(!immutableSet.isEmpty(), "messageIds is empty");
        C4GG it = immutableSet.iterator();
        while (it.hasNext()) {
            String str2 = (String) it.next();
            gtgA00.A0R.get();
            C24750yX.A0G(gtgA00.A01, 0);
            boolean zAc4 = ((MobileConfigUnsafeContext) C1CO.A08()).Ac4(36318406664140633L);
            C877146l c877146l = (C877146l) gtgA00.A0I.get();
            if (zAc4) {
                c877146l.A0V(((C112785Qg) gtgA00.A0S.get()).A01(threadKey), str2).A00(new C35680Gyd(threadKey, gtgA00, str2, 1));
            } else {
                long jA0x = threadKey.A0x();
                InterfaceExecutorC879147r interfaceExecutorC879147rARm = c877146l.mMailboxApiHandleMetaProvider.ARm(0);
                C1070751e c1070751e = new C1070751e(interfaceExecutorC879147rARm);
                int iA00 = AbstractC1070851f.A00("deleteMessage", "mca");
                c1070751e.A00 = iA00;
                boolean zCtE = interfaceExecutorC879147rARm.CtE(new NsE(c1070751e, c877146l, str2, iA00, 2, jA0x));
                if (!zCtE) {
                    c1070751e.cancel(false);
                }
                AbstractC1070851f.A07(Boolean.valueOf(zCtE), iA00);
                c1070751e.addResultCallback(new C35680Gyd(threadKey, gtgA00, str2, 2));
            }
        }
        return OperationResult.A00;
    }

    public static OperationResult A05(C1NL c1nl, MsysMultiCacheAdapter msysMultiCacheAdapter, String str) {
        SettableFuture settableFutureA0f;
        if (!str.equals("create_group")) {
            throw new AssertionError();
        }
        CreateCustomizableGroupParams createCustomizableGroupParams = (CreateCustomizableGroupParams) C1NY.A00(c1nl, "CreateCustomizableGroupParams");
        ImmutableList immutableListA05 = createCustomizableGroupParams.A05();
        String str2 = createCustomizableGroupParams.A0E;
        boolean z = createCustomizableGroupParams.A0K;
        String strA00 = createCustomizableGroupParams.A0L ? AbstractC33139Fkc.A00() : null;
        String str3 = createCustomizableGroupParams.A0F;
        try {
            C463822g c463822g = (C463822g) msysMultiCacheAdapter.A07.get();
            C24750yX.A0G(immutableListA05, 0);
            if (z) {
                Object objA0D = C273418w.A0D(((C5QX) C273418w.A0D(c463822g.A05)).A0B);
                ArrayList arrayListA0t = AnonymousClass001.A0t();
                Iterator<E> it = immutableListA05.iterator();
                while (it.hasNext()) {
                    String str4 = C18N.A0Z(it).A17;
                    C24750yX.A0C(str4);
                    arrayListA0t.add(C18O.A0c(str4));
                }
                String str5 = C18P.A0Y().A17;
                C24750yX.A0C(str5);
                arrayListA0t.add(C18O.A0c(str5));
                HK8 hk8 = new HK8(arrayListA0t, objA0D, str2, 12);
                HK8 hk82 = new HK8(immutableListA05, objA0D, str2, 13);
                C479529d c479529d = new C479529d();
                hk8.invoke(c479529d.A00(hk82, false, false));
                settableFutureA0f = c479529d.A00;
            } else {
                GTG gtgA00 = C463822g.A00(c463822g);
                final C23K c23k = (C23K) gtgA00.A0C.get();
                settableFutureA0f = C18N.A0f();
                final C71933Se c71933Se = new C71933Se(gtgA00, settableFutureA0f, C18P.A0D(gtgA00.A06), gtgA00.A0L(str2, strA00, str3, immutableListA05));
                c23k.A00(c71933Se);
                settableFutureA0f.addListener(new Runnable() { // from class: X.3Y5
                    public static final String __redex_internal_original_name = "MsysFacebookMutationService$$ExternalSyntheticLambda10";

                    @Override // java.lang.Runnable
                    public final void run() {
                        c23k.A01(c71933Se);
                    }
                }, C1E5.A01);
            }
            ThreadSummary threadSummary = (ThreadSummary) settableFutureA0f.get();
            FetchThreadResult fetchThreadResult = FetchThreadResult.A0C;
            C113095Sc c113095Sc = new C113095Sc();
            c113095Sc.A01 = DataFetchDisposition.A0F;
            c113095Sc.A00 = System.currentTimeMillis();
            c113095Sc.A04 = threadSummary;
            c113095Sc.A02 = MessagesCollection.A02(threadSummary.A0i);
            c113095Sc.A06 = immutableListA05;
            return OperationResult.A05(c113095Sc.A00());
        } catch (InterruptedException | ExecutionException e) {
            throw C18N.A0r("Error during handleCreateGroup: ", e);
        }
    }

    public static OperationResult A06(C1NL c1nl, MsysMultiCacheAdapter msysMultiCacheAdapter, String str) {
        String str2;
        if (!str.equals("save_draft")) {
            throw new AssertionError();
        }
        SaveDraftParams saveDraftParams = (SaveDraftParams) C1NY.A00(c1nl, "saveDraftParams");
        C463822g c463822gA0B = A0B(msysMultiCacheAdapter);
        ThreadKey threadKey = saveDraftParams.A01;
        MessageDraft messageDraft = saveDraftParams.A00;
        C24750yX.A0G(threadKey, 0);
        if (!ThreadKey.A0r(threadKey) && !ThreadKey.A0a(threadKey) && !ThreadKey.A0j(threadKey) && !ThreadKey.A0Z(threadKey)) {
            throw C18P.A0r(threadKey, "Save draft not supported for thread type: ", AnonymousClass001.A0k());
        }
        GTG gtgA00 = C463822g.A00(c463822gA0B);
        String strValueOf = String.valueOf(threadKey.A05);
        String strLocaleSafe = StringFormatUtil.formatStrLocaleSafe("%s%s%d%s%d", strValueOf, "_", Long.valueOf(threadKey.A0x()), "_", 0);
        C25728CAs c25728CAs = (C25728CAs) gtgA00.A0E.get();
        long jA0x = threadKey.A0x();
        Long l = null;
        if (messageDraft != null) {
            str2 = messageDraft.A03;
            l = messageDraft.A02;
        } else {
            str2 = null;
        }
        InterfaceExecutorC879147r interfaceExecutorC879147rA0P = C18N.A0P(c25728CAs, 0);
        MailboxFutureImpl mailboxFutureImplA04 = AbstractC62092re.A04(interfaceExecutorC879147rA0P);
        C18P.A1A(mailboxFutureImplA04, interfaceExecutorC879147rA0P, new C59042ThH(c25728CAs, mailboxFutureImplA04, l, strValueOf, str2, strLocaleSafe, jA0x), false);
        return OperationResult.A00;
    }

    public static OperationResult A07(C1NL c1nl, MsysMultiCacheAdapter msysMultiCacheAdapter, String str) {
        if (!str.equals("add_members")) {
            throw new AssertionError();
        }
        AddMembersParams addMembersParams = (AddMembersParams) C1NY.A00(c1nl, "addMembersParams");
        C463822g c463822g = (C463822g) msysMultiCacheAdapter.A07.get();
        ThreadKey threadKey = addMembersParams.A00;
        ImmutableList immutableList = addMembersParams.A01;
        C24750yX.A0G(threadKey, 0);
        C24750yX.A0G(immutableList, 1);
        if (!ThreadKey.A0n(threadKey)) {
            StringBuilder sb = new StringBuilder();
            sb.append("addParticipantById not supported for thread type: ");
            sb.append(threadKey.A06);
            throw new UnsupportedOperationException(sb.toString());
        }
        GTG gtgA00 = C463822g.A00(c463822g);
        ImmutableList.Builder builderBuilderWithExpectedSize = ImmutableList.builderWithExpectedSize(immutableList.size());
        Iterator<E> it = immutableList.iterator();
        while (it.hasNext()) {
            builderBuilderWithExpectedSize.add((Object) Long.valueOf(Long.parseLong(((UserIdentifier) it.next()).getId())));
        }
        ((C877146l) gtgA00.A0I.get()).A0W(((C112785Qg) gtgA00.A0S.get()).A01(threadKey), builderBuilderWithExpectedSize.build()).A00(new C71963Sh(gtgA00, "Failed to add participants for "));
        return OperationResult.A05(new AddMembersResult(null, 0L));
    }

    public static OperationResult A08(C1NL c1nl, MsysMultiCacheAdapter msysMultiCacheAdapter, String str) {
        if (!str.equals("remove_member")) {
            throw new AssertionError();
        }
        RemoveMemberParams removeMemberParams = (RemoveMemberParams) C1NY.A00(c1nl, "removeMemberParams");
        boolean z = removeMemberParams.A03;
        C463822g c463822gA0B = A0B(msysMultiCacheAdapter);
        if (z) {
            c463822gA0B.A04(removeMemberParams.A00);
        } else {
            ThreadKey threadKey = removeMemberParams.A00;
            ImmutableList immutableListCopyOf = ImmutableList.copyOf((Collection) removeMemberParams.A02);
            C24750yX.A0I(threadKey, immutableListCopyOf);
            if (!ThreadKey.A0n(threadKey) && !ThreadKey.A0a(threadKey)) {
                throw C18P.A0r(threadKey, "removeParticipantById not supported for thread type: ", AnonymousClass001.A0k());
            }
            GTG gtgA00 = C463822g.A00(c463822gA0B);
            C71963Sh c71963Sh = new C71963Sh(gtgA00, "Failed to remove participant for ");
            Iterator<E> it = immutableListCopyOf.iterator();
            while (it.hasNext()) {
                UserIdentifier userIdentifier = (UserIdentifier) it.next();
                C18O.A0L(gtgA00).A07(C18O.A0c(userIdentifier.getId()), C18P.A0k(threadKey, gtgA00)).addResultCallback(c71963Sh);
            }
        }
        return OperationResult.A00;
    }

    public static OperationResult A09(C1NL c1nl, MsysMultiCacheAdapter msysMultiCacheAdapter, String str) {
        if (!str.equals(AbstractC76793hO.A00(8))) {
            throw new AssertionError();
        }
        ThreadUpdate threadUpdate = (ThreadUpdate) C1NY.A00(c1nl, ECE.A00(713));
        ThreadSummary threadSummary = threadUpdate.A02;
        String str2 = threadSummary == null ? null : threadSummary.A1s;
        Object objA05 = AbstractC272018e.A05(66265);
        ImmutableList.Builder builder = ImmutableList.builder();
        builder.addAll(threadUpdate.A03);
        builder.add(objA05);
        ImmutableList immutableListBuild = builder.build();
        String str3 = threadUpdate.A05;
        String str4 = threadUpdate.A04;
        C463822g c463822gA0B = A0B(msysMultiCacheAdapter);
        C24750yX.A0G(immutableListBuild, 0);
        long jA0L = C463822g.A00(c463822gA0B).A0L(str2, str3, str4, immutableListBuild);
        C2MQ c2mq = threadSummary == null ? new C2MQ() : new C2MQ(threadSummary);
        c2mq.A02(ThreadKey.A0H(jA0L));
        return OperationResult.A05(new ThreadUpdate(threadUpdate.A01, new ThreadSummary(c2mq), immutableListBuild, str3, str4, threadUpdate.A00));
    }

    /* JADX WARN: Multi-variable type inference failed */
    private OperationResult A0A(final ThreadKey threadKey, C2MG c2mg, ImmutableList immutableList) throws ExecutionException, InterruptedException {
        ImmutableList.Builder builderBuilderWithExpectedSize = ImmutableList.builderWithExpectedSize(immutableList.size());
        int size = immutableList.size();
        for (int i = 0; i < size; i++) {
            final UserKey userKey = (UserKey) immutableList.get(i);
            final SettableFuture settableFutureA0f = C18N.A0f();
            ((C463822g) this.A07.get()).A07(threadKey, c2mg, new HPT() { // from class: X.3SG
                @Override // p000X.HPT
                public void C4K() {
                    SettableFuture settableFuture = settableFutureA0f;
                    StringBuilder sbA0k = AnonymousClass001.A0k();
                    sbA0k.append("Failed updating admin in thread ");
                    sbA0k.append(threadKey);
                    sbA0k.append(" for user ");
                    settableFuture.setException(AnonymousClass001.A0T(AnonymousClass001.A0b(userKey, sbA0k)));
                }

                @Override // p000X.HPT
                public void CXb() {
                    settableFutureA0f.set(null);
                }
            }, C18O.A0c(userKey.f3830id), null);
            builderBuilderWithExpectedSize.add((Object) settableFutureA0f);
        }
        try {
            C1E6.A00(builderBuilderWithExpectedSize.build()).get();
            return OperationResult.A00;
        } catch (InterruptedException | ExecutionException e) {
            return new OperationResult(e);
        }
    }

    @NeverInline
    public static C463822g A0B(MsysMultiCacheAdapter msysMultiCacheAdapter) {
        return (C463822g) msysMultiCacheAdapter.A07.get();
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:216:0x006b  */
    /* JADX WARN: Removed duplicated region for block: B:248:0x0127  */
    /* JADX WARN: Removed duplicated region for block: B:291:0x0210  */
    @Override // p000X.C4LR
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public OperationResult BQg(C4G0 c4g0, C1NL c1nl) throws ExecutionException, InterruptedException, TimeoutException {
        String str;
        Object objA02;
        String strA00;
        String str2;
        String str3 = c1nl.A06;
        try {
            switch (str3.hashCode()) {
                case -2099347849:
                    str2 = "fetch_more_threads_v2";
                    if (str3.equals(str2)) {
                        FetchMoreThreadsParams fetchMoreThreadsParams = (FetchMoreThreadsParams) C1NY.A00(c1nl, "fetchMoreThreadsParams");
                        EnumC28011By enumC28011By = fetchMoreThreadsParams.A04;
                        if (enumC28011By == EnumC28011By.A0M || enumC28011By == EnumC28011By.A0T || enumC28011By == EnumC28011By.A0b || enumC28011By == EnumC28011By.A0V || enumC28011By == EnumC28011By.A09) {
                            MsysFetchThreadListOperation msysFetchThreadListOperationA00 = ((C30401Np) this.A08.get()).A00(enumC28011By, fetchMoreThreadsParams.A05);
                            objA02 = msysFetchThreadListOperationA00 == null ? FetchMoreThreadsResult.A07 : msysFetchThreadListOperationA00.A02(fetchMoreThreadsParams.A06, fetchMoreThreadsParams.A00, fetchMoreThreadsParams.A02);
                            return OperationResult.A05(objA02);
                        }
                        Preconditions.checkArgument(false);
                        throw C0RU.createAndThrow();
                    }
                    throw new AssertionError();
                case -2026784901:
                    return A07(c1nl, this, str3);
                case -2019346271:
                    if (str3.equals("fetch_messages_context")) {
                        if (((C30391Nn) ((C1Nm) this.A05.get()).A00.A00.get()).A03(C0RG.A00)) {
                            FetchMessagesContextParams fetchMessagesContextParams = (FetchMessagesContextParams) C1NY.A00(c1nl, "fetchMessagesContextParams");
                            String str4 = fetchMessagesContextParams.A04;
                            if (str4 != null) {
                                ThreadKey threadKey = fetchMessagesContextParams.A03;
                                FetchThreadResult fetchThreadResult = (FetchThreadResult) C114285Ys.A00(threadKey, (C114285Ys) this.A06.get(), str4, true).get();
                                MessagesCollection messagesCollection = fetchThreadResult.A03;
                                if (messagesCollection != null && !messagesCollection.A01.isEmpty() && C2A7.A10(messagesCollection, str4, fetchMessagesContextParams.A02)) {
                                    DataFetchDisposition dataFetchDisposition = fetchThreadResult.A02;
                                    Preconditions.checkNotNull(dataFetchDisposition);
                                    ThreadSummary threadSummary = fetchThreadResult.A05;
                                    long jCurrentTimeMillis = System.currentTimeMillis();
                                    Preconditions.checkNotNull(dataFetchDisposition);
                                    FetchMessagesContextResult fetchMessagesContextResult = new FetchMessagesContextResult();
                                    fetchMessagesContextResult.A02 = messagesCollection;
                                    fetchMessagesContextResult.A01 = dataFetchDisposition;
                                    fetchMessagesContextResult.A00 = jCurrentTimeMillis;
                                    fetchMessagesContextResult.A03 = threadSummary;
                                    C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                                    return OperationResult.A05(fetchMessagesContextResult);
                                }
                                ((C2S9) this.A03.get()).A02(null, Integer.valueOf(ThreadKey.A00(threadKey.A06)), str4, threadKey.A0w());
                                FetchMessagesContextResult fetchMessagesContextResult2 = (FetchMessagesContextResult) c4g0.BQf(c1nl).A0A();
                                if (fetchMessagesContextResult2 == null) {
                                    return OperationResult.A03(EnumC37701k2.API_ERROR, "Failed to fetch messages");
                                }
                                MessagesCollection messagesCollection2 = fetchMessagesContextResult2.A02;
                                Preconditions.checkNotNull(messagesCollection2);
                                DataFetchDisposition dataFetchDisposition2 = fetchMessagesContextResult2.A01;
                                Preconditions.checkNotNull(dataFetchDisposition2);
                                ThreadSummary threadSummary2 = fetchThreadResult.A05;
                                long jCurrentTimeMillis2 = System.currentTimeMillis();
                                Preconditions.checkNotNull(messagesCollection2);
                                Preconditions.checkNotNull(dataFetchDisposition2);
                                FetchMessagesContextResult fetchMessagesContextResult3 = new FetchMessagesContextResult();
                                fetchMessagesContextResult3.A02 = messagesCollection2;
                                fetchMessagesContextResult3.A01 = dataFetchDisposition2;
                                fetchMessagesContextResult3.A00 = jCurrentTimeMillis2;
                                fetchMessagesContextResult3.A03 = threadSummary2;
                                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                                return OperationResult.A05(fetchMessagesContextResult3);
                            }
                            return OperationResult.A02(EnumC37701k2.API_ERROR);
                        }
                        return OperationResult.A05(FetchThreadResult.A0C);
                    }
                    throw new AssertionError();
                case -1593320096:
                    return A04(c1nl, this, str3);
                case -1351990217:
                    return A03(c1nl, this, str3);
                case -1323098582:
                    strA00 = "create_community_channel";
                    if (str3.equals(strA00)) {
                        return c4g0.BQf(c1nl);
                    }
                    throw new AssertionError();
                case -1297002120:
                    if (str3.equals(AbstractC76793hO.A00(12))) {
                        return A01(c1nl);
                    }
                    throw new AssertionError();
                case -1194340248:
                    strA00 = "fetch_community_channel";
                    if (str3.equals(strA00)) {
                    }
                    throw new AssertionError();
                case -1172172252:
                    str2 = "fetch_more_threads";
                    if (str3.equals(str2)) {
                    }
                    throw new AssertionError();
                case -1106603636:
                    str = "fetch_thread_v2";
                    if (str3.equals(str)) {
                        if (!((C30391Nn) ((C1Nm) this.A05.get()).A00.A00.get()).A03(C0RG.A00)) {
                            C18960nH.A0E("com.facebook.messaging.msys.core.MsysMultiCacheAdapter", "No valid MSYS account found. Returning empty FetchThreadResult!");
                            return OperationResult.A05(FetchThreadResult.A0C);
                        }
                        FetchThreadParams fetchThreadParams = (FetchThreadParams) C1NY.A00(c1nl, "fetchThreadParams");
                        ThreadKey threadKeyA00 = fetchThreadParams.A05.A00();
                        if (threadKeyA00 != null) {
                            if (!((C54182bI) this.A01.get()).A00(threadKeyA00)) {
                                return OperationResult.A05(((C30401Np) this.A08.get()).A03(threadKeyA00, fetchThreadParams.A01, false, fetchThreadParams.A07));
                            }
                            try {
                                return OperationResult.A05(C114285Ys.A00(threadKeyA00, (C114285Ys) this.A06.get(), null, fetchThreadParams.A01 > 0).get(((MobileConfigUnsafeContext) C1CO.A08()).AxI(36607062826885178L), TimeUnit.MILLISECONDS));
                            } catch (TimeoutException e) {
                                e = e;
                                C18960nH.A0H("com.facebook.messaging.msys.core.MsysMultiCacheAdapter", "Timeout when fetching thread by key", e);
                                return OperationResult.A04(EnumC37701k2.CACHE_DISK_ERROR, e);
                            }
                        }
                        return OperationResult.A02(EnumC37701k2.API_ERROR);
                    }
                    throw new AssertionError();
                case -1097333483:
                    if (str3.equals("delete_threads")) {
                        ImmutableList immutableList = ((DeleteThreadsParams) C1NY.A00(c1nl, "deleteThreadsParams")).A00;
                        if (!immutableList.isEmpty()) {
                            A0B(this).A09(immutableList);
                            ((C1OF) this.A04.get()).A0B(this.A00, immutableList, "MsysMultiCacheAdapter");
                        }
                        return OperationResult.A00;
                    }
                    throw new AssertionError();
                case -707806463:
                    return A02(c1nl, this, str3);
                case -649515729:
                    return A00(c4g0, c1nl, this, str3);
                case -255269351:
                    return A09(c1nl, this, str3);
                case 119428440:
                    if (str3.equals("save_username")) {
                        OperationResult operationResultBQf = c4g0.BQf(c1nl);
                        EditUsernameResult editUsernameResult = (EditUsernameResult) operationResultBQf.A0A();
                        User user = (User) AbstractC272018e.A05(66265);
                        if (editUsernameResult == null) {
                            return operationResultBQf;
                        }
                        C1CP c1cp = new C1CP();
                        c1cp.A02(user);
                        c1cp.A1O = editUsernameResult.A00;
                        ((C44T) this.A02.get()).Ctl(new User(c1cp));
                        return operationResultBQf;
                    }
                    throw new AssertionError();
                case 125049003:
                    strA00 = "create_public_chat";
                    if (str3.equals(strA00)) {
                    }
                    throw new AssertionError();
                case 304627372:
                    strA00 = AbstractC76793hO.A00(13);
                    if (str3.equals(strA00)) {
                    }
                    throw new AssertionError();
                case 381645361:
                    if (str3.equals("fetch_more_messages")) {
                        ThreadKey threadKey2 = ((FetchMoreMessagesParams) C1NY.A00(c1nl, "fetchMoreMessagesParams")).A02;
                        if (threadKey2 != null) {
                            ((C30401Np) this.A08.get()).A03(threadKey2, -1, true, false);
                            return OperationResult.A05(FetchMoreMessagesResult.A04);
                        }
                        return OperationResult.A02(EnumC37701k2.API_ERROR);
                    }
                    throw new AssertionError();
                case 386230105:
                    if (str3.equals("message_ignore_requests")) {
                        A0B(this).A09(((IgnoreMessageRequestsParams) C1NY.A00(c1nl, "ignoreMessageRequestsParams")).A00);
                        return OperationResult.A00;
                    }
                    throw new AssertionError();
                case 1161540277:
                    return A08(c1nl, this, str3);
                case 1358248696:
                    if (str3.equals("add_admins_to_group")) {
                        AddAdminsToGroupParams addAdminsToGroupParams = (AddAdminsToGroupParams) C1NY.A00(c1nl, "addAdminsToGroupParams");
                        return A0A(addAdminsToGroupParams.A00, C2MG.A05, addAdminsToGroupParams.A01);
                    }
                    throw new AssertionError();
                case 1398721631:
                    return A06(c1nl, this, str3);
                case 1705553838:
                    if (str3.equals("fetch_thread_list")) {
                        FetchThreadListParams fetchThreadListParams = (FetchThreadListParams) C1NY.A00(c1nl, "fetchThreadListParams");
                        EnumC28011By enumC28011By2 = fetchThreadListParams.A04;
                        if (enumC28011By2 == null) {
                            Preconditions.checkNotNull(enumC28011By2);
                            throw C0RU.createAndThrow();
                        }
                        if (((C30391Nn) ((C1Nm) this.A05.get()).A00.A00.get()).A03(C0RG.A00)) {
                            if (enumC28011By2 == EnumC28011By.A0M || enumC28011By2 == EnumC28011By.A09 || enumC28011By2 == EnumC28011By.A0T || enumC28011By2 == EnumC28011By.A0b || enumC28011By2 == EnumC28011By.A0V) {
                                objA02 = ((C30401Np) this.A08.get()).A02(enumC28011By2, fetchThreadListParams.A05, Math.max(1, fetchThreadListParams.A00));
                            }
                            Preconditions.checkArgument(false);
                            throw C0RU.createAndThrow();
                        }
                        objA02 = FetchThreadListResult.A00(enumC28011By2);
                        return OperationResult.A05(objA02);
                    }
                    throw new AssertionError();
                case 1867337084:
                    return A05(c1nl, this, str3);
                case 1888614090:
                    if (str3.equals("remove_admins_from_group")) {
                        RemoveAdminsFromGroupParams removeAdminsFromGroupParams = (RemoveAdminsFromGroupParams) C1NY.A00(c1nl, "removeAdminsFromGroupParams");
                        return A0A(removeAdminsFromGroupParams.A00, C2MG.A04, removeAdminsFromGroupParams.A01);
                    }
                    throw new AssertionError();
                case 2005655343:
                    str = "fetch_thread";
                    if (str3.equals(str)) {
                    }
                    throw new AssertionError();
                case 2045773604:
                    if (str3.equals("fetch_threads")) {
                        if (((C30391Nn) C273418w.A0D(((C1Nm) this.A05.get()).A00)).A03(C0RG.A00)) {
                            ImmutableSet immutableSet = ((FetchThreadParams) C1NY.A00(c1nl, "fetchThreadParams")).A05.A00;
                            if (!immutableSet.isEmpty()) {
                                ArrayList arrayListA0u = AnonymousClass001.A0u(immutableSet.size());
                                ImmutableList immutableListM410of = ImmutableList.m410of();
                                try {
                                    C114285Ys c114285Ys = (C114285Ys) this.A06.get();
                                    Executor executor = (Executor) AbstractC272018e.A05(16441);
                                    SettableFuture settableFutureA0f = C18N.A0f();
                                    ArrayList arrayListA0u2 = AnonymousClass001.A0u(immutableSet.size());
                                    ArrayList arrayListA0u3 = AnonymousClass001.A0u(immutableSet.size());
                                    C4GG it = immutableSet.iterator();
                                    boolean z = false;
                                    while (it.hasNext()) {
                                        ThreadKey threadKey3 = (ThreadKey) it.next();
                                        String strValueOf = String.valueOf(threadKey3.A0x());
                                        int iA00 = C5SD.A00(threadKey3);
                                        if (ThreadKey.A0Y(threadKey3) || ThreadKey.A0f(threadKey3)) {
                                            z = true;
                                        }
                                        arrayListA0u2.add(strValueOf);
                                        AnonymousClass001.A1J(arrayListA0u3, iA00);
                                    }
                                    c114285Ys.A08.A00(new C71843Rt(settableFutureA0f, 0), null, null, EnumC28011By.A0M.dbName, arrayListA0u2, arrayListA0u3, executor, arrayListA0u2.size(), true, false, z, false, false, false, false, false, false, false);
                                    immutableListM410of = (ImmutableList) settableFutureA0f.get();
                                } catch (InterruptedException | ExecutionException e2) {
                                    C18960nH.A0H("com.facebook.messaging.msys.core.MsysMultiCacheAdapter", "fail to get thread summaries", e2);
                                }
                                int size = immutableListM410of.size();
                                for (int i = 0; i < size; i++) {
                                    ThreadSummary threadSummary3 = (ThreadSummary) immutableListM410of.get(i);
                                    FetchThreadResult fetchThreadResult2 = FetchThreadResult.A0C;
                                    C113095Sc c113095Sc = new C113095Sc();
                                    c113095Sc.A04 = threadSummary3;
                                    c113095Sc.A01 = DataFetchDisposition.A0F;
                                    arrayListA0u.add(c113095Sc.A00());
                                }
                                return OperationResult.A07(arrayListA0u);
                            }
                            return OperationResult.A02(EnumC37701k2.API_ERROR);
                        }
                        return OperationResult.A05(FetchThreadResult.A0C);
                    }
                    throw new AssertionError();
                default:
                    throw new AssertionError();
            }
        } catch (InterruptedException | ExecutionException e3) {
            e = e3;
        }
    }
}
