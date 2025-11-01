package p000X;

import com.facebook.auth.usersession.FbUserSession;
import com.facebook.graphql.query.GraphQlQueryParamSet;
import com.facebook.messaging.business.plugins.quickpromotion.leadautotrigger.LeadIntentAutoDetectedQPTrigger;
import com.facebook.messaging.business.plugins.quickpromotion.leaddetectedtrigger.LeadIntentDetectedQPTrigger;
import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.messaging.model.threads.ThreadSummary;
import com.facebook.messaging.neo.plugins.quickpromotion.threadviewtrigger.MessengerKidsThreadContextFetchQpTrigger;
import com.facebook.messaging.send.plugins.quickpromotion.threadviewtrigger.MessageSentQpTrigger;
import com.facebook.messaging.threadview.plugins.quickpromotion.triggers.callbacks.ThreadViewFragmentCallbacksQpTrigger;
import com.facebook.messaging.threadview.plugins.quickpromotion.triggers.cmmqttupdate.ThreadViewCMMQTTUpdateTrigger;
import com.facebook.messaging.threadview.plugins.quickpromotion.triggers.mediasend.ThreadViewMediaSendTrigger;
import com.facebook.messaging.threadview.plugins.quickpromotion.triggers.primarydata.ThreadSummaryChangedQpTrigger;
import com.facebook.messenger.msys.provider.MessengerPerUserMsysMailbox;
import com.facebook.payments.p2m.messenger.plugins.quickpromotion.threadviewtrigger.P2mTriggerContextFetchQpTrigger;
import com.facebook.systrace.Systrace;
import com.facebook.user.model.User;
import com.google.common.util.concurrent.ListenableFuture;
import com.google.common.util.concurrent.SettableFuture;
import java.util.concurrent.atomic.AtomicInteger;

/* renamed from: X.LBv */
/* loaded from: classes9.dex */
public final class C44913LBv {
    public final C44907LBm A00;

    public C44913LBv(C44907LBm c44907LBm) {
        this.A00 = c44907LBm;
    }

    public void A00() {
        long j;
        boolean zA0F;
        C44906LBk c44906LBk = this.A00.A00;
        AtomicInteger atomicIntegerA15 = C18N.A15();
        C1YE c1ye = c44906LBk.A0M;
        c1ye.A05("messaging.quickpromotion.threadviewtrigger.ThreadViewQpTriggerInterfaceSpec", "onUnsubscribe");
        try {
            try {
                if (C44906LBk.A06(c44906LBk)) {
                    atomicIntegerA15.getAndIncrement();
                    c1ye.A04("messaging.threadview.quickpromotion.triggers.mediasend.ThreadViewMediaSendTrigger", "onUnsubscribe");
                    try {
                        ThreadViewMediaSendTrigger threadViewMediaSendTrigger = c44906LBk.A06;
                        threadViewMediaSendTrigger.A00 = null;
                        C135396Wk c135396Wk = (C135396Wk) threadViewMediaSendTrigger.A01.A00(68248);
                        InterfaceC164597mS interfaceC164597mS = (InterfaceC164597mS) threadViewMediaSendTrigger.A02.getValue();
                        if (interfaceC164597mS != null) {
                            c135396Wk.A01.remove(interfaceC164597mS);
                        }
                        C18P.A18(c1ye);
                    } catch (Exception e) {
                        throw e;
                    }
                }
                if (C44906LBk.A05(c44906LBk)) {
                    atomicIntegerA15.getAndIncrement();
                    c1ye.A04("messaging.threadview.quickpromotion.triggers.cmmqttupdate.ThreadViewCMMQTTUpdateTrigger", "onUnsubscribe");
                    ThreadViewCMMQTTUpdateTrigger threadViewCMMQTTUpdateTrigger = c44906LBk.A05;
                    ((LCU) C273418w.A0D(threadViewCMMQTTUpdateTrigger.A01)).A00 = null;
                    threadViewCMMQTTUpdateTrigger.A00 = null;
                    C18P.A18(c1ye);
                }
                try {
                    if (C44906LBk.A04(c44906LBk)) {
                        atomicIntegerA15.getAndIncrement();
                        c1ye.A04("messaging.threadview.quickpromotion.triggers.callbacks.ThreadViewFragmentCallbacksQpTrigger", "onUnsubscribe");
                        try {
                            ThreadViewFragmentCallbacksQpTrigger threadViewFragmentCallbacksQpTrigger = c44906LBk.A04;
                            AbstractC90674Kz abstractC90674Kz = c44906LBk.A0K;
                            C18P.A1I(abstractC90674Kz, c44906LBk.A0I);
                            C135396Wk c135396Wk2 = (C135396Wk) abstractC90674Kz.A00(68248);
                            InterfaceC164597mS interfaceC164597mS2 = threadViewFragmentCallbacksQpTrigger.A00;
                            if (interfaceC164597mS2 != null) {
                                c135396Wk2.A01.remove(interfaceC164597mS2);
                            }
                            C18P.A18(c1ye);
                        } catch (Exception e2) {
                            throw e2;
                        }
                    }
                    if (C44906LBk.A03(c44906LBk)) {
                        atomicIntegerA15.getAndIncrement();
                        c1ye.A04("messaging.send.quickpromotion.threadviewtrigger.MessageSentQpTrigger", "onUnsubscribe");
                        MessageSentQpTrigger messageSentQpTrigger = c44906LBk.A03;
                        C4EB c4eb = messageSentQpTrigger.A00;
                        if (c4eb != null) {
                            c4eb.DGl();
                        }
                        messageSentQpTrigger.A00 = null;
                        C18P.A18(c1ye);
                    }
                    if (C44906LBk.A02(c44906LBk)) {
                        atomicIntegerA15.getAndIncrement();
                        c1ye.A04("messaging.neo.quickpromotion.threadviewtrigger.MessengerKidsThreadContextFetchQpTrigger", "onUnsubscribe");
                        MessengerKidsThreadContextFetchQpTrigger messengerKidsThreadContextFetchQpTrigger = c44906LBk.A02;
                        ListenableFuture listenableFuture = messengerKidsThreadContextFetchQpTrigger.A01;
                        if (listenableFuture != null) {
                            listenableFuture.cancel(true);
                        }
                        messengerKidsThreadContextFetchQpTrigger.A01 = null;
                        messengerKidsThreadContextFetchQpTrigger.A00 = null;
                        C18P.A18(c1ye);
                    }
                    if (C44906LBk.A07(c44906LBk)) {
                        atomicIntegerA15.getAndIncrement();
                        c1ye.A04("payments.p2m.messenger.quickpromotion.threadviewtrigger.P2mTriggerContextFetchQpTrigger", "onUnsubscribe");
                        ListenableFuture listenableFuture2 = c44906LBk.A08.A00;
                        if (listenableFuture2 != null) {
                            listenableFuture2.cancel(true);
                        }
                        C18P.A18(c1ye);
                    }
                    if (C44906LBk.A01(c44906LBk)) {
                        atomicIntegerA15.getAndIncrement();
                        c1ye.A04("messaging.business.quickpromotion.leaddetectedtrigger.LeadIntentDetectedQPTrigger", "onUnsubscribe");
                        LeadIntentDetectedQPTrigger leadIntentDetectedQPTrigger = c44906LBk.A01;
                        MessengerPerUserMsysMailbox messengerPerUserMsysMailbox = (MessengerPerUserMsysMailbox) AbstractC29061Hl.A06(leadIntentDetectedQPTrigger.A01, 16585);
                        AbstractC63362tn abstractC63362tn = leadIntentDetectedQPTrigger.A00;
                        if (abstractC63362tn == null) {
                            throw AnonymousClass001.A0P("stored procedure listener must be not null");
                        }
                        if (messengerPerUserMsysMailbox.A0C) {
                            MessengerPerUserMsysMailbox.A01("removeStoredProcedureChangedListener");
                        } else {
                            messengerPerUserMsysMailbox.A09(new C187678sK(messengerPerUserMsysMailbox, abstractC63362tn, 18));
                        }
                        C18P.A18(c1ye);
                    }
                    if (C44906LBk.A00(c44906LBk)) {
                        atomicIntegerA15.getAndIncrement();
                        c1ye.A04("messaging.business.quickpromotion.leadautotrigger.LeadIntentAutoDetectedQPTrigger", "onUnsubscribe");
                        LeadIntentAutoDetectedQPTrigger leadIntentAutoDetectedQPTrigger = c44906LBk.A00;
                        AbstractC63362tn abstractC63362tn2 = leadIntentAutoDetectedQPTrigger.A00;
                        if (abstractC63362tn2 != null) {
                            MessengerPerUserMsysMailbox messengerPerUserMsysMailbox2 = (MessengerPerUserMsysMailbox) AbstractC29061Hl.A06(leadIntentAutoDetectedQPTrigger.A01, 16585);
                            if (messengerPerUserMsysMailbox2.A0C) {
                                MessengerPerUserMsysMailbox.A01("removeStoredProcedureChangedListener");
                            } else {
                                messengerPerUserMsysMailbox2.A09(new C187678sK(messengerPerUserMsysMailbox2, abstractC63362tn2, 18));
                            }
                        }
                        leadIntentAutoDetectedQPTrigger.A00 = null;
                        C18P.A18(c1ye);
                    }
                } finally {
                    th = th;
                    if (!zA0F) {
                    }
                    C0CT.A00(j, 820237276);
                    throw th;
                }
            } catch (Throwable th) {
                th = th;
                j = c1ye.A00;
                if (!Systrace.A0F(j)) {
                    throw th;
                }
            }
        } finally {
            c1ye.A00();
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:129:0x0074 A[Catch: all -> 0x0200, TRY_LEAVE, TryCatch #0 {all -> 0x0200, blocks: (B:103:0x0014, B:105:0x0018, B:126:0x0067, B:123:0x005a, B:182:0x01f8, B:183:0x01fb, B:127:0x006a, B:129:0x0074, B:139:0x00a3, B:136:0x0099, B:140:0x00a6, B:142:0x00ac, B:175:0x01e6, B:179:0x01ed, B:130:0x007c, B:132:0x008c, B:134:0x0097, B:106:0x0022, B:108:0x002a, B:116:0x0044, B:118:0x0050, B:117:0x004e, B:109:0x002f, B:111:0x0035, B:113:0x0039, B:114:0x003e, B:120:0x0054, B:121:0x0058, B:143:0x00b4, B:145:0x00bf, B:147:0x00c7, B:149:0x00cd, B:151:0x00d1, B:153:0x00e3, B:155:0x00e9, B:157:0x00fa, B:160:0x0100, B:162:0x0104, B:167:0x010e, B:173:0x017e, B:174:0x01d3, B:172:0x012b, B:177:0x01eb), top: B:189:0x0014, inners: #2, #3, #5 }] */
    /* JADX WARN: Removed duplicated region for block: B:140:0x00a6 A[Catch: all -> 0x0200, TryCatch #0 {all -> 0x0200, blocks: (B:103:0x0014, B:105:0x0018, B:126:0x0067, B:123:0x005a, B:182:0x01f8, B:183:0x01fb, B:127:0x006a, B:129:0x0074, B:139:0x00a3, B:136:0x0099, B:140:0x00a6, B:142:0x00ac, B:175:0x01e6, B:179:0x01ed, B:130:0x007c, B:132:0x008c, B:134:0x0097, B:106:0x0022, B:108:0x002a, B:116:0x0044, B:118:0x0050, B:117:0x004e, B:109:0x002f, B:111:0x0035, B:113:0x0039, B:114:0x003e, B:120:0x0054, B:121:0x0058, B:143:0x00b4, B:145:0x00bf, B:147:0x00c7, B:149:0x00cd, B:151:0x00d1, B:153:0x00e3, B:155:0x00e9, B:157:0x00fa, B:160:0x0100, B:162:0x0104, B:167:0x010e, B:173:0x017e, B:174:0x01d3, B:172:0x012b, B:177:0x01eb), top: B:189:0x0014, inners: #2, #3, #5 }] */
    /* JADX WARN: Removed duplicated region for block: B:142:0x00ac A[Catch: all -> 0x0200, TRY_LEAVE, TryCatch #0 {all -> 0x0200, blocks: (B:103:0x0014, B:105:0x0018, B:126:0x0067, B:123:0x005a, B:182:0x01f8, B:183:0x01fb, B:127:0x006a, B:129:0x0074, B:139:0x00a3, B:136:0x0099, B:140:0x00a6, B:142:0x00ac, B:175:0x01e6, B:179:0x01ed, B:130:0x007c, B:132:0x008c, B:134:0x0097, B:106:0x0022, B:108:0x002a, B:116:0x0044, B:118:0x0050, B:117:0x004e, B:109:0x002f, B:111:0x0035, B:113:0x0039, B:114:0x003e, B:120:0x0054, B:121:0x0058, B:143:0x00b4, B:145:0x00bf, B:147:0x00c7, B:149:0x00cd, B:151:0x00d1, B:153:0x00e3, B:155:0x00e9, B:157:0x00fa, B:160:0x0100, B:162:0x0104, B:167:0x010e, B:173:0x017e, B:174:0x01d3, B:172:0x012b, B:177:0x01eb), top: B:189:0x0014, inners: #2, #3, #5 }] */
    /* JADX WARN: Removed duplicated region for block: B:159:0x00ff  */
    /* JADX WARN: Removed duplicated region for block: B:164:0x0109  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void A01(OTw oTw, C60P c60p) {
        long j;
        boolean zA0F;
        SettableFuture settableFutureA06;
        ECW ecw;
        int i;
        boolean zA00;
        Boolean bool;
        Object obj;
        C44906LBk c44906LBk = this.A00.A00;
        AtomicInteger atomicIntegerA15 = C18N.A15();
        C1YE c1ye = c44906LBk.A0M;
        c1ye.A05("messaging.quickpromotion.threadviewtrigger.ThreadViewQpTriggerInterfaceSpec", "onThreadPrimaryDataChanged");
        try {
            if (c44906LBk.A09 == null) {
                atomicIntegerA15.getAndIncrement();
                c1ye.A02("messaging.threadview.quickpromotion.triggers.primarydata.ThreadSummaryChangedQpTrigger");
                try {
                    try {
                        Boolean boolBZU = c44906LBk.A0J.BZU("com.facebook.messaging.threadview.plugins.quickpromotion.ThreadviewQuickpromotionKillSwitch");
                        if (boolBZU != null) {
                            zA00 = boolBZU.booleanValue();
                        } else {
                            int i2 = C1Y5.A00;
                            zA00 = (AbstractC171567zZ.A00 != i2 || (bool = AbstractC171567zZ.A01) == null) ? AbstractC171567zZ.A00(c1ye, atomicIntegerA15, i2) : bool.booleanValue();
                        }
                        if (zA00) {
                            c44906LBk.A07 = new ThreadSummaryChangedQpTrigger();
                            obj = C1Y5.A02;
                        } else {
                            obj = C1Y5.A03;
                        }
                        c44906LBk.A09 = obj;
                        C18P.A17(c1ye);
                        if (c44906LBk.A09 != C1Y5.A03) {
                            if (C44906LBk.A02(c44906LBk)) {
                            }
                            return;
                        }
                        atomicIntegerA15.getAndIncrement();
                        c1ye.A04("messaging.threadview.quickpromotion.triggers.primarydata.ThreadSummaryChangedQpTrigger", "onThreadPrimaryDataChanged");
                        try {
                            try {
                                ThreadSummaryChangedQpTrigger threadSummaryChangedQpTrigger = c44906LBk.A07;
                                C24750yX.A0G(oTw, 1);
                                ThreadSummary threadSummary = threadSummaryChangedQpTrigger.A00;
                                ThreadSummary threadSummary2 = c60p.A02;
                                if (!C24750yX.areEqual(threadSummary, threadSummary2)) {
                                    threadSummaryChangedQpTrigger.A00 = threadSummary2;
                                    oTw.DFw(AbstractC464322m.A0C, C0RG.A01, null);
                                }
                                C18P.A18(c1ye);
                                if (C44906LBk.A02(c44906LBk)) {
                                    atomicIntegerA15.getAndIncrement();
                                    c1ye.A04("messaging.neo.quickpromotion.threadviewtrigger.MessengerKidsThreadContextFetchQpTrigger", "onThreadPrimaryDataChanged");
                                    try {
                                        try {
                                            MessengerKidsThreadContextFetchQpTrigger messengerKidsThreadContextFetchQpTrigger = c44906LBk.A02;
                                            ThreadKey threadKey = c44906LBk.A0L;
                                            C18P.A1I(oTw, threadKey);
                                            ThreadSummary threadSummary3 = c60p.A02;
                                            if (threadSummary3 != null && !threadSummary3.equals(messengerKidsThreadContextFetchQpTrigger.A00) && ThreadKey.A0q(threadKey) && messengerKidsThreadContextFetchQpTrigger.A01 == null) {
                                                messengerKidsThreadContextFetchQpTrigger.A00 = threadSummary3;
                                                String strValueOf = String.valueOf(threadKey.A05);
                                                String strA15 = AbstractC93734aB.A15(threadKey);
                                                if (strValueOf.length() > 0 && strA15.length() > 0) {
                                                    FbUserSession fbUserSession = messengerKidsThreadContextFetchQpTrigger.A02;
                                                    User userA0f = ECI.A0f((C48332Ba) AbstractC29061Hl.A06(fbUserSession, 65744), strValueOf);
                                                    if (userA0f != null) {
                                                        boolean z = userA0f.A26;
                                                        User user = c60p.A04;
                                                        if (user != null) {
                                                            boolean z2 = user.A26;
                                                            if (z || z2) {
                                                                C48143Mub c48143Mub = (C48143Mub) C273418w.A0D(messengerKidsThreadContextFetchQpTrigger.A03);
                                                                if (((C34331dm) c48143Mub.A00.get()).A03(fbUserSession, 35)) {
                                                                    if (z) {
                                                                        GraphQlQueryParamSet graphQlQueryParamSetA0U = AbstractC93734aB.A0U();
                                                                        graphQlQueryParamSetA0U.A06("viewer_id", strValueOf);
                                                                        graphQlQueryParamSetA0U.A06("other_user_id", strA15);
                                                                        C84793wt c84793wtA0F = C18O.A0F(graphQlQueryParamSetA0U, new C84783ws(C31674Eqb.class, null, "MessengerKidsThreadContextQuery", null, "fbandroid", null, 1339641824, 0, 4043822726L, 4043822726L, false, true));
                                                                        c84793wtA0F.A0C(604800L);
                                                                        c84793wtA0F.A0B(604800L);
                                                                        c48143Mub.A03.get();
                                                                        C1OB c1obA02 = C1O9.A02(fbUserSession);
                                                                        AbstractC93734aB.A1N(c84793wtA0F, 588147455138818L);
                                                                        settableFutureA06 = c1obA02.A06(c84793wtA0F);
                                                                        ecw = new ECW(c48143Mub, 24);
                                                                    } else if (z2) {
                                                                        AbstractC272018e.A09(c48143Mub.A04, 66026);
                                                                        GraphQlQueryParamSet graphQlQueryParamSetA0U2 = AbstractC93734aB.A0U();
                                                                        graphQlQueryParamSetA0U2.A06("other_user_id", strA15);
                                                                        C84793wt c84793wtA0F2 = C18O.A0F(graphQlQueryParamSetA0U2, new C84783ws(LhF.class, null, "OtherUserMessengerKidsParentThreadContextQuery", null, "fbandroid", null, 1665888986, 0, 2708108051L, 2708108051L, false, true));
                                                                        c84793wtA0F2.A0C(604800L);
                                                                        c84793wtA0F2.A0B(604800L);
                                                                        C1OB c1obA022 = C1O9.A02(fbUserSession);
                                                                        AbstractC93734aB.A1N(c84793wtA0F2, 588147455138818L);
                                                                        settableFutureA06 = c1obA022.A06(c84793wtA0F2);
                                                                        ecw = new ECW(c48143Mub, 25);
                                                                    }
                                                                    C2AH c2ahA0o = ECI.A0o(c48143Mub.A01, ecw, settableFutureA06);
                                                                    messengerKidsThreadContextFetchQpTrigger.A01 = c2ahA0o;
                                                                    C273418w.A0J(messengerKidsThreadContextFetchQpTrigger.A04, LFk.A00(oTw, 20), c2ahA0o);
                                                                }
                                                            }
                                                        }
                                                    }
                                                }
                                            }
                                            C18P.A18(c1ye);
                                        } finally {
                                            th = th;
                                            if (!zA0F) {
                                            }
                                            i = 820237276;
                                            C0CT.A00(j, i);
                                            throw th;
                                        }
                                    } catch (Exception e) {
                                        throw e;
                                    }
                                }
                                return;
                            } catch (Exception e2) {
                                throw e2;
                            }
                        } catch (Throwable th) {
                            th = th;
                            j = c1ye.A00;
                            if (!Systrace.A0F(j)) {
                                throw th;
                            }
                            i = 820237276;
                            C0CT.A00(j, i);
                            throw th;
                        }
                    } catch (Exception e3) {
                        c44906LBk.A09 = C1Y5.A03;
                        throw e3;
                    }
                } catch (Throwable th2) {
                    th = th2;
                    j = c1ye.A00;
                    if (!Systrace.A0F(j)) {
                        throw th;
                    }
                    i = -1763805368;
                }
            } else if (c44906LBk.A09 != C1Y5.A03) {
            }
            C0CT.A00(j, i);
            throw th;
        } finally {
            c1ye.A00();
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:114:0x00b7 A[Catch: Exception -> 0x01ef, all -> 0x01f1, TryCatch #1 {Exception -> 0x01ef, blocks: (B:108:0x008d, B:110:0x00a1, B:111:0x00a6, B:112:0x00a8, B:114:0x00b7, B:115:0x00bd, B:117:0x00c5, B:123:0x00de, B:128:0x0110, B:130:0x011f, B:132:0x012c, B:137:0x0194, B:139:0x01b2, B:140:0x01b6, B:141:0x01bc, B:146:0x01ce), top: B:161:0x008d, outer: #0 }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void A02(OTw oTw, String str) {
        long j;
        boolean zA0F;
        InterfaceC164597mS interfaceC164597mS;
        InterfaceC164597mS lcf;
        InterfaceC164597mS interfaceC164597mS2;
        C44906LBk c44906LBk = this.A00.A00;
        AtomicInteger atomicIntegerA15 = C18N.A15();
        C1YE c1ye = c44906LBk.A0M;
        c1ye.A05("messaging.quickpromotion.threadviewtrigger.ThreadViewQpTriggerInterfaceSpec", "onSubscribe");
        try {
            try {
                if (C44906LBk.A06(c44906LBk)) {
                    atomicIntegerA15.getAndIncrement();
                    c1ye.A04("messaging.threadview.quickpromotion.triggers.mediasend.ThreadViewMediaSendTrigger", "onSubscribe");
                    try {
                        ThreadViewMediaSendTrigger threadViewMediaSendTrigger = c44906LBk.A06;
                        C24750yX.A0G(oTw, 0);
                        threadViewMediaSendTrigger.A00 = oTw;
                        C135396Wk c135396Wk = (C135396Wk) threadViewMediaSendTrigger.A01.A00(68248);
                        InterfaceC164597mS interfaceC164597mS3 = (InterfaceC164597mS) threadViewMediaSendTrigger.A02.getValue();
                        if (interfaceC164597mS3 != null) {
                            c135396Wk.A01.add(interfaceC164597mS3);
                        }
                        C18P.A18(c1ye);
                    } catch (Exception e) {
                        throw e;
                    }
                }
                if (C44906LBk.A05(c44906LBk)) {
                    atomicIntegerA15.getAndIncrement();
                    c1ye.A04("messaging.threadview.quickpromotion.triggers.cmmqttupdate.ThreadViewCMMQTTUpdateTrigger", "onSubscribe");
                    ThreadViewCMMQTTUpdateTrigger threadViewCMMQTTUpdateTrigger = c44906LBk.A05;
                    C24750yX.A0G(oTw, 0);
                    threadViewCMMQTTUpdateTrigger.A00 = oTw;
                    ((LCU) C273418w.A0D(threadViewCMMQTTUpdateTrigger.A01)).A00 = new LCH(oTw, threadViewCMMQTTUpdateTrigger);
                    C18P.A18(c1ye);
                }
            } catch (Throwable th) {
                th = th;
                j = c1ye.A00;
                if (!Systrace.A0F(j)) {
                    throw th;
                }
            }
            try {
                if (C44906LBk.A04(c44906LBk)) {
                    atomicIntegerA15.getAndIncrement();
                    c1ye.A04("messaging.threadview.quickpromotion.triggers.callbacks.ThreadViewFragmentCallbacksQpTrigger", "onSubscribe");
                    try {
                        ThreadViewFragmentCallbacksQpTrigger threadViewFragmentCallbacksQpTrigger = c44906LBk.A04;
                        AbstractC90674Kz abstractC90674Kz = c44906LBk.A0K;
                        AbstractC93764aE.A0j(0, oTw, abstractC90674Kz, c44906LBk.A0I);
                        if (str.equals("server_qp")) {
                            lcf = new LC3(oTw);
                        } else if (str.equals("msys_qp")) {
                            lcf = new LCF(oTw);
                        } else {
                            interfaceC164597mS = null;
                            threadViewFragmentCallbacksQpTrigger.A00 = interfaceC164597mS;
                            C135396Wk c135396Wk2 = (C135396Wk) abstractC90674Kz.A00(68248);
                            interfaceC164597mS2 = threadViewFragmentCallbacksQpTrigger.A00;
                            if (interfaceC164597mS2 != null) {
                                c135396Wk2.A01.add(interfaceC164597mS2);
                            }
                            C18P.A18(c1ye);
                        }
                        interfaceC164597mS = lcf;
                        threadViewFragmentCallbacksQpTrigger.A00 = interfaceC164597mS;
                        C135396Wk c135396Wk22 = (C135396Wk) abstractC90674Kz.A00(68248);
                        interfaceC164597mS2 = threadViewFragmentCallbacksQpTrigger.A00;
                        if (interfaceC164597mS2 != null) {
                        }
                        C18P.A18(c1ye);
                    } catch (Exception e2) {
                        throw e2;
                    }
                }
                if (C44906LBk.A03(c44906LBk)) {
                    atomicIntegerA15.getAndIncrement();
                    c1ye.A04("messaging.send.quickpromotion.threadviewtrigger.MessageSentQpTrigger", "onSubscribe");
                    MessageSentQpTrigger messageSentQpTrigger = c44906LBk.A03;
                    C24750yX.A0G(oTw, 0);
                    C28301Dr c28301DrA0N = AbstractC93734aB.A0N(C1Dq.A00(C273418w.A0D(messageSentQpTrigger.A01)), new LAW(oTw, 5), "com.facebook.orca.ACTION_MESSAGE_SENT");
                    messageSentQpTrigger.A00 = c28301DrA0N;
                    c28301DrA0N.Cm1();
                    C18P.A18(c1ye);
                }
                if (C44906LBk.A07(c44906LBk)) {
                    atomicIntegerA15.getAndIncrement();
                    c1ye.A04("payments.p2m.messenger.quickpromotion.threadviewtrigger.P2mTriggerContextFetchQpTrigger", "onSubscribe");
                    P2mTriggerContextFetchQpTrigger p2mTriggerContextFetchQpTrigger = c44906LBk.A08;
                    ThreadKey threadKey = c44906LBk.A0L;
                    boolean zA0Q = C24750yX.A0Q(0, oTw, threadKey);
                    if (ThreadKey.A0q(threadKey)) {
                        C273418w.A0G(p2mTriggerContextFetchQpTrigger.A02);
                        FbUserSession fbUserSession = p2mTriggerContextFetchQpTrigger.A01;
                        if (LCA.A00(fbUserSession, threadKey)) {
                            C47804MoX c47804MoX = (C47804MoX) C273418w.A0D(p2mTriggerContextFetchQpTrigger.A03);
                            String strA0g = C18O.A0g(threadKey);
                            C1OB c1obA0f = AbstractC36438HSt.A0f(fbUserSession);
                            GraphQlQueryParamSet graphQlQueryParamSetA0U = AbstractC93734aB.A0U();
                            graphQlQueryParamSetA0U.A06("message_thread_id", strA0g);
                            C2AH c2ahA02 = C2AA.A02(C35915H7f.A00, c1obA0f.A06(C18O.A0F(graphQlQueryParamSetA0U, new C84783ws(C45665Lhz.class, null, "P2mQPFilterQuery", null, "fbandroid", null, -1158777072, 0, 2249425367L, 2249425367L, false, zA0Q))), ECH.A18(c47804MoX.A00));
                            p2mTriggerContextFetchQpTrigger.A00 = c2ahA02;
                            C273418w.A0J(p2mTriggerContextFetchQpTrigger.A04, LFk.A00(oTw, 32), c2ahA02);
                        }
                    }
                    C18P.A18(c1ye);
                }
                if (C44906LBk.A01(c44906LBk)) {
                    atomicIntegerA15.getAndIncrement();
                    c1ye.A04("messaging.business.quickpromotion.leaddetectedtrigger.LeadIntentDetectedQPTrigger", "onSubscribe");
                    LeadIntentDetectedQPTrigger leadIntentDetectedQPTrigger = c44906LBk.A01;
                    C24750yX.A0G(oTw, 0);
                    LeadIntentDetectedQPTrigger.A00(leadIntentDetectedQPTrigger, oTw);
                    leadIntentDetectedQPTrigger.A00 = new LC8(leadIntentDetectedQPTrigger, oTw);
                    MessengerPerUserMsysMailbox messengerPerUserMsysMailbox = (MessengerPerUserMsysMailbox) AbstractC29061Hl.A06(leadIntentDetectedQPTrigger.A01, 16585);
                    AbstractC63362tn abstractC63362tn = leadIntentDetectedQPTrigger.A00;
                    if (abstractC63362tn == null) {
                        throw AnonymousClass001.A0P("stored procedure listener must be not null");
                    }
                    messengerPerUserMsysMailbox.A0A(abstractC63362tn);
                    C18P.A18(c1ye);
                }
                if (C44906LBk.A00(c44906LBk)) {
                    atomicIntegerA15.getAndIncrement();
                    c1ye.A04("messaging.business.quickpromotion.leadautotrigger.LeadIntentAutoDetectedQPTrigger", "onSubscribe");
                    LeadIntentAutoDetectedQPTrigger leadIntentAutoDetectedQPTrigger = c44906LBk.A00;
                    C24750yX.A0G(oTw, 0);
                    LeadIntentAutoDetectedQPTrigger.A00(leadIntentAutoDetectedQPTrigger, oTw);
                    LC8 lc8 = new LC8(leadIntentAutoDetectedQPTrigger, oTw);
                    leadIntentAutoDetectedQPTrigger.A00 = lc8;
                    ((MessengerPerUserMsysMailbox) AbstractC29061Hl.A06(leadIntentAutoDetectedQPTrigger.A01, 16585)).A0A(lc8);
                    C18P.A18(c1ye);
                }
            } finally {
                th = th;
                if (!zA0F) {
                }
                C0CT.A00(j, 820237276);
                throw th;
            }
        } finally {
            c1ye.A00();
        }
    }
}
