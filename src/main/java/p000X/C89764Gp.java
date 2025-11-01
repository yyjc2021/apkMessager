package p000X;

import android.content.Context;
import android.util.Pair;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.model.messages.Message;
import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.messaging.model.threads.ThreadCustomization;
import com.facebook.messaging.notify.type.MessageReactionNotification;
import com.facebook.messaging.notify.type.NewMessageNotification;
import com.facebook.messaging.push.flags.ServerMessageAlertFlags;
import com.facebook.messenger.msys.provider.MessengerPerUserMsysMailbox;
import com.facebook.mobileconfig.factory.MobileConfigUnsafeContext;
import com.facebook.mobileconfig.init.MobileConfigSessionlessInit;
import com.facebook.msys.mca.MailboxFeature;
import com.facebook.msys.mca.MailboxFutureImpl;
import com.facebook.prefs.shared.FbSharedPreferences;
import com.facebook.push.constants.PushProperty;
import com.facebook.secure.secrettypes.SecretString;
import com.facebook.traffic.knob.InbandTelemetryBweEstimate;
import com.google.common.collect.ImmutableList;
import com.google.common.util.concurrent.ListenableFuture;
import com.google.common.util.concurrent.SettableFuture;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.LinkedHashMap;
import java.util.concurrent.Executor;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicInteger;
import redex.C$StoreFenceHelper;

/* renamed from: X.4Gp */
/* loaded from: classes3.dex */
public final class C89764Gp {
    public static final HashSet A0Q = AbstractC23750vr.A05(2000, 2009, 2004, 2013, 2007, 3006, 3009, 3011, Integer.valueOf(MobileConfigSessionlessInit.SYNC_UPDATE_WAIT_TIME_MS));
    public FbUserSession A00;
    public C273418w A01;
    public C273418w A02;
    public C273418w A03;
    public C273418w A04;
    public C273418w A05;
    public C273418w A06;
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
    public C273418w A0L;
    public C273418w A0M;
    public C273418w A0N;
    public C48L A0O;
    public C1ZI A0P;

    public static final C90104Ii A00(C89764Gp c89764Gp) {
        return (C90104Ii) C273418w.A0D(c89764Gp.A0M);
    }

    public static final void A01(C89764Gp c89764Gp, C4KG c4kg) {
        Long l = c4kg.A05;
        if (l == null) {
            throw AnonymousClass001.A0O();
        }
        long jLongValue = l.longValue();
        MailboxFeature mailboxFeature = MailboxFeature.$redex_init_class;
        F7e f7e = new F7e((C4GJ) C273418w.A0D(c89764Gp.A08));
        InterfaceExecutorC879147r interfaceExecutorC879147rARm = f7e.mMailboxApiHandleMetaProvider.ARm(0);
        MailboxFutureImpl mailboxFutureImpl = new MailboxFutureImpl(interfaceExecutorC879147rARm);
        C18P.A1A(mailboxFutureImpl, interfaceExecutorC879147rARm, new C30401ELk(1, jLongValue, f7e, mailboxFutureImpl), false);
        mailboxFutureImpl.addResultCallback(C273418w.A0E(c89764Gp.A0H), new C35629Gwe(c89764Gp, jLongValue));
    }

    /* JADX WARN: Removed duplicated region for block: B:177:0x024b  */
    /* JADX WARN: Removed duplicated region for block: B:179:0x0262  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void A02(C4ZF c4zf, final int i, final boolean z, final boolean z2) {
        Long l;
        ArrayList arrayList;
        C90104Ii c90104IiA00;
        String str;
        C90104Ii c90104IiA002;
        ArrayList arrayListA0t = AnonymousClass001.A0t();
        ArrayList arrayListA0t2 = AnonymousClass001.A0t();
        LinkedHashMap linkedHashMapA10 = C18N.A10();
        ArrayList arrayListA0t3 = AnonymousClass001.A0t();
        ArrayList arrayListA0t4 = AnonymousClass001.A0t();
        final Integer num = ((C119585kO) C273418w.A0D(this.A0I)).A00;
        C24750yX.A0C(num);
        ((C119585kO) C273418w.A0D(this.A0I)).A00 = C0RG.A0Y;
        int count = c4zf.getCount();
        for (int i2 = 0; i2 < count; i2++) {
            final C4KG c4kgB2S = c4zf.B2S(i2);
            long j = c4kgB2S.A02;
            long j2 = c4kgB2S.A01;
            C1ZI c1zi = this.A0P;
            StringBuilder sbA0k = AnonymousClass001.A0k();
            sbA0k.append('(');
            sbA0k.append(i2 + 1);
            sbA0k.append('/');
            sbA0k.append(c4zf.getCount());
            String strA0e = AnonymousClass001.A0e("), ", sbA0k);
            String strA0X = AbstractC10760Rg.A0X("notifType:", j, ", ");
            String str2 = c4kgB2S.A0A;
            String strA0k = AbstractC10760Rg.A0k("notificationId:", str2, ", ");
            String str3 = c4kgB2S.A09;
            String strA0k2 = AbstractC10760Rg.A0k("messageTraceId:", str3, ", ");
            StringBuilder sbA0k2 = AnonymousClass001.A0k();
            sbA0k2.append("threadPk:");
            sbA0k2.append(c4kgB2S.A07);
            String strA0e2 = AnonymousClass001.A0e(", ", sbA0k2);
            StringBuilder sbA0k3 = AnonymousClass001.A0k();
            sbA0k3.append("messagePk:");
            sbA0k3.append(c4kgB2S.A05);
            c1zi.Bet("notif_processing", AbstractC10760Rg.A16("Start handleNotification in MsysPushNotificationHandler ", strA0e, strA0X, strA0k, strA0k2, strA0e2, AnonymousClass001.A0e(", ", sbA0k3), AbstractC10760Rg.A1D("directRender:", c4kgB2S.A0C)));
            String str4 = c4kgB2S.A0B;
            AbstractC31411Sq.A00().CHw(str4, str2);
            if (((C873544s) C273418w.A0D(this.A0D)).A00()) {
                AbstractC31411Sq.A00().CI0(str4, C0RG.A0R);
                C90104Ii.A00(this, c4kgB2S, A00(this), "User opted out DMA").A02(str3, str4, false, "User opted out DMA");
                ((C94424bR) C273418w.A0D(this.A0A)).A03(null, "secure_message", "notif_suppressed", null, str2, "User opted out DMA");
                c1zi.Bet("notif_processing", AbstractC10760Rg.A0a("Notification dropped (", "User opted out DMA", ')'));
                return;
            }
            if (((C30341Nf) C273418w.A0D(this.A0L)).A0E() && j == 37 && !(j2 == 6 && C18N.A1X(C1CO.A03(), 72342423384367876L))) {
                if (c4kgB2S.A05 != null) {
                    if (A0Q.contains(Integer.valueOf((int) c4kgB2S.A01)) && ((MobileConfigUnsafeContext) C1CO.A03()).Ac4(2378185299453878843L) && ((FbSharedPreferences) this.A04.A00.get()).Ac7(C1DM.A3c, true)) {
                        if (c4kgB2S.A0C) {
                            ((ScheduledExecutorService) this.A03.A00.get()).schedule(new Runnable() { // from class: X.4Xs
                                public static final String __redex_internal_original_name = "MsysPushNotificationHandler$maybeScheduleUnwatchedReminder$1";

                                @Override // java.lang.Runnable
                                public final void run() {
                                    C89764Gp.A01(this.A00, c4kgB2S);
                                }
                            }, 2L, TimeUnit.SECONDS);
                        } else {
                            A01(this, c4kgB2S);
                        }
                    }
                }
                final String str5 = c4kgB2S.A0B;
                AbstractC31411Sq.A00().Cbb(str5);
                final C881548t c881548t = (C881548t) this.A0F.A00.get();
                final SettableFuture settableFuture = new SettableFuture();
                if (c4kgB2S.A07 == null) {
                    C18960nH.A0E("MsysNotPresentedNotificationToMessageTranslator", "Invalid value: threadPk is null");
                    settableFuture.setException(new IllegalStateException("Invalid value: threadPk is null"));
                } else {
                    Long l2 = c4kgB2S.A06;
                    if (l2 == null) {
                        C18960nH.A0E("MsysNotPresentedNotificationToMessageTranslator", "Invalid value: senderContactPk is null");
                        settableFuture.setException(new IllegalStateException("Invalid value: senderContactPk is null"));
                    } else {
                        final ImmutableList immutableListM411of = ImmutableList.m411of((Object) l2);
                        ((C475527g) c881548t.A03.A00.get()).A08(new HNC() { // from class: X.4Wi
                            @Override // p000X.HNC
                            public final void Bwj(ImmutableList immutableList) {
                                C881548t c881548t2 = c881548t;
                                ImmutableList immutableList2 = immutableListM411of;
                                C24750yX.A0F(immutableList2);
                                C881548t.A00(c4kgB2S, c881548t2, immutableList2, immutableList, settableFuture, false);
                            }
                        }, immutableListM411of, ((MobileConfigUnsafeContext) C1CO.A03()).Ac4(72342423385940756L), ((MobileConfigUnsafeContext) C1CO.A03()).Ac4(72342423385809682L));
                    }
                }
                long jAxI = ((MobileConfigUnsafeContext) C1CO.A03()).AxI(72623898362447355L);
                if (jAxI != -1) {
                    ((ScheduledExecutorService) C272118f.A01(16431)).schedule(new Runnable() { // from class: X.4Xt
                        public static final String __redex_internal_original_name = "MsysPushNotificationHandler$showNotificationForAdvancedCryptoTransportMessage$1";

                        @Override // java.lang.Runnable
                        public final void run() {
                            ListenableFuture listenableFuture = settableFuture;
                            if (listenableFuture.isDone() || listenableFuture.isCancelled()) {
                                return;
                            }
                            C18960nH.A0F("MsysPushNotificationHandler", "translate_msys_notification_timed_out");
                            AbstractC31411Sq.A00().CHy(str5, C0RG.A02, null);
                        }
                    }, jAxI, TimeUnit.MILLISECONDS);
                }
                final boolean z3 = c4kgB2S.A0E;
                Long l3 = c4kgB2S.A05;
                final String string = l3 != null ? l3.toString() : null;
                C1E6.A0E(new C4LW() { // from class: X.4XF
                    @Override // p000X.C4LW
                    public void onFailure(Throwable th) {
                        C24750yX.A0G(th, 0);
                        String message = th.getMessage();
                        C18960nH.A0N("MsysPushNotificationHandler", "Unable to create message object for ACT notification: %s", message);
                        C4JZ c4jzA00 = AbstractC31411Sq.A00();
                        String str6 = str5;
                        c4jzA00.CHy(str6, C0RG.A15, message);
                        C89764Gp c89764Gp = this.A01;
                        c89764Gp.A0P.Bet("notif_processing", AbstractC10760Rg.A0x("Notification dropped (App Layer failed to create message object for ACT notification), msgId: ", str6, ", msg: ", message));
                        C90104Ii c90104IiA003 = C89764Gp.A00(c89764Gp);
                        boolean z4 = z3;
                        String str7 = string;
                        C82913sv.A02((C82913sv) C273418w.A0D(c90104IiA003.A02), null, z4 ? C0RG.A0A : C0RG.A09, Long.valueOf(((C2R1) C273418w.A0D(c90104IiA003.A01)).A00()), str7, null, null, message, null);
                    }

                    /* JADX WARN: Removed duplicated region for block: B:120:0x048a  */
                    /* JADX WARN: Removed duplicated region for block: B:55:0x020d  */
                    /* JADX WARN: Removed duplicated region for block: B:70:0x02f3  */
                    /* JADX WARN: Removed duplicated region for block: B:75:0x02fc A[PHI: r4 r5
                      0x02fc: PHI (r4v25 int) = (r4v23 int), (r4v30 int), (r4v30 int) binds: [B:74:0x02fa, B:84:0x0352, B:85:0x0354] A[DONT_GENERATE, DONT_INLINE]
                      0x02fc: PHI (r5v7 boolean) = (r5v5 boolean), (r5v9 boolean), (r5v9 boolean) binds: [B:74:0x02fa, B:84:0x0352, B:85:0x0354] A[DONT_GENERATE, DONT_INLINE]] */
                    /* JADX WARN: Removed duplicated region for block: B:79:0x030a  */
                    /* JADX WARN: Removed duplicated region for block: B:83:0x0351 A[PHI: r5
                      0x0351: PHI (r5v9 boolean) = (r5v4 boolean), (r5v10 boolean) binds: [B:71:0x02f4, B:69:0x02f1] A[DONT_GENERATE, DONT_INLINE]] */
                    @Override // p000X.C4LW
                    /*
                        Code decompiled incorrectly, please refer to instructions dump.
                    */
                    public /* bridge */ /* synthetic */ void onSuccess(Object obj) {
                        int i3;
                        String str6;
                        C1ZI c1zi2;
                        StringBuilder sbA0n;
                        String str7;
                        SecretString secretStringA0F;
                        Pair pair;
                        String string2;
                        Message message = (Message) obj;
                        C24750yX.A0G(message, 0);
                        String str8 = message.A1f;
                        String strA00 = str8 != null ? C4IP.A00(str8) : null;
                        C4JZ c4jzA00 = AbstractC31411Sq.A00();
                        C89764Gp c89764Gp = this.A01;
                        FbUserSession fbUserSession = c89764Gp.A00;
                        String str9 = str5;
                        c4jzA00.Cba(str9);
                        C90104Ii c90104IiA003 = C89764Gp.A00(c89764Gp);
                        boolean z4 = z3;
                        C82913sv.A02((C82913sv) C273418w.A0D(c90104IiA003.A02), null, z4 ? C0RG.A08 : C0RG.A07, Long.valueOf(((C2R1) C273418w.A0D(c90104IiA003.A01)).A00()), string, null, null, null, str9);
                        C1283362l c1283362l = (C1283362l) C273418w.A0D(c89764Gp.A0J);
                        Long l4 = c1283362l.A00;
                        C0M4 c0m4 = c1283362l.A05.A00;
                        boolean z5 = false;
                        if (C18N.A1X(C1CO.A09(c0m4), 36324466862610014L) && l4 != null) {
                            long jA0B = C18N.A0B(C1CO.A09(c0m4), 36605941839437647L);
                            long jA0B2 = C18N.A0B(C1CO.A09(c0m4), 36605941839372110L);
                            if (jA0B2 > jA0B) {
                                C18960nH.A0F("NotificationPresenceManager", "app usage interval must be greater than server suppression interval");
                            } else {
                                long jA00 = C273418w.A00(c1283362l.A03);
                                if (!((C1GO) C273418w.A0D(c1283362l.A02)).A0M(jA0B)) {
                                    FbSharedPreferences fbSharedPreferencesA0B = C273418w.A0B(c1283362l.A04);
                                    Context context = ((C34315GHv) C273418w.A0D(c1283362l.A07)).A00;
                                    C24750yX.A0B(context);
                                    if (jA00 - fbSharedPreferencesA0B.AxM(C28061Ce.A01.A03(C34315GHv.A01, (String) AbstractC272018e.A07(context, 66274)), 0L) >= jA0B && jA00 - l4.longValue() < jA0B2) {
                                        z5 = true;
                                    }
                                }
                            }
                        }
                        if (z5) {
                            AbstractC31411Sq.A00().CI0(str9, C0RG.A1H);
                            C90104Ii c90104IiA004 = C89764Gp.A00(c89764Gp);
                            C4KG c4kg = c4kgB2S;
                            C90104Ii.A00(c89764Gp, c4kg, c90104IiA004, "Presence on another device").A02(c4kg.A09, str9, false, "Presence on another device");
                            C18960nH.A0F("MsysPushNotificationHandler", "Suppressing due to presence on another device");
                            c1zi2 = c89764Gp.A0P;
                            sbA0n = AnonymousClass001.A0k();
                            sbA0n.append("Notification dropped (Presence on another device), msgId: ");
                            sbA0n.append(str9);
                        } else {
                            Integer num2 = message.A1K;
                            Integer num3 = message.A1L;
                            if (num2 != null && num2.intValue() > 0 && num3 != null && num3.intValue() > 0) {
                                C272118f.A01(68761);
                                C24750yX.A0G(fbUserSession, 0);
                                if (C18N.A1X(C1CO.A03(), 72342449154171686L)) {
                                    AbstractC31411Sq.A00().CI0(str9, C0RG.A1J);
                                    C90104Ii c90104IiA005 = C89764Gp.A00(c89764Gp);
                                    C4KG c4kg2 = c4kgB2S;
                                    C90104Ii.A00(c89764Gp, c4kg2, c90104IiA005, "Skipping duplicate notifications for grouped photo send").A02(c4kg2.A09, str9, false, "Skipping duplicate notifications for grouped photo send");
                                    c1zi2 = c89764Gp.A0P;
                                    string2 = "Skipping duplicate notifications for grouped photo send.";
                                    c1zi2.Bet("notif_processing", string2);
                                }
                            }
                            EnumC110885Ia enumC110885Ia = EnumC110885Ia.A03;
                            C4KG c4kg3 = c4kgB2S;
                            long j3 = c4kg3.A01;
                            if (j3 != 1 || message.A0V == null || (secretStringA0F = message.A0F()) == null || secretStringA0F.A00 == null) {
                                ThreadKey threadKey = message.A0V;
                                if (threadKey == null || !c4kg3.A0G) {
                                    ServerMessageAlertFlags serverMessageAlertFlags = ServerMessageAlertFlags.A04;
                                    boolean zEquals = "background_e2ee".equals(C17890lF.A00().A04());
                                    String str10 = zEquals ? ((MessengerPerUserMsysMailbox) C273418w.A0D(c89764Gp.A0C)).A09 : null;
                                    boolean zA1X = C18N.A1X(C1CO.A08(), 36325587849599626L);
                                    C90254Jb c90254Jb = (C90254Jb) C273418w.A0D(c89764Gp.A0G);
                                    ThreadCustomization threadCustomization = ThreadCustomization.A03;
                                    Long l5 = c4kg3.A06;
                                    NewMessageNotification newMessageNotificationA03 = c90254Jb.A03(message, threadCustomization, serverMessageAlertFlags, new PushProperty(enumC110885Ia, null, null, c4kg3.A04, str8, strA00, null, l5 != null ? l5.toString() : null, null, null, null, null, null, null, null, zA1X ? AbstractC08010Dg.A01.A03() : 0, 0L, 0L, 0L, false), Long.valueOf(c4kg3.A02), str10, zEquals);
                                    newMessageNotificationA03.A0E = C18O.A1W(num, C0RG.A0Y);
                                    newMessageNotificationA03.A02 = Long.valueOf(j3);
                                    if (zA1X) {
                                        C126345wz c126345wzA01 = ((C126335wy) AbstractC272018e.A05(100469)).A01(newMessageNotificationA03);
                                        C24750yX.A0G(fbUserSession, 0);
                                        C126115wb c126115wb = c126345wzA01.A00;
                                        c126115wb.A01(C0RG.A01);
                                        c126115wb.A03("notif_type", "secure_message_sync_to_render");
                                    }
                                    newMessageNotificationA03.A0C = AnonymousClass001.A1O((j3 > 10L ? 1 : (j3 == 10L ? 0 : -1)));
                                    newMessageNotificationA03.A0D = c4kg3.A0G;
                                    newMessageNotificationA03.A06 = str9;
                                    C273418w.A0G(c89764Gp.A01);
                                    InterfaceC90164Io interfaceC90164IoA0B = C1CO.A0B(fbUserSession, 0);
                                    C1DO c1do = C1DO.A07;
                                    boolean zA1V = C18N.A1V(c1do, interfaceC90164IoA0B, 36326644411161787L);
                                    if (j3 == 2001) {
                                        boolean z6 = true;
                                        if (!C18N.A1V(c1do, C273418w.A09(c89764Gp.A01), 36326644411030714L)) {
                                            z6 = false;
                                            if (zA1V) {
                                                i3 = 1;
                                                if (z6 || zA1V) {
                                                    GSV gsv = (GSV) C273418w.A0D(c89764Gp.A02);
                                                    if (zA1V) {
                                                        boolean z7 = z6 ? false : true;
                                                        Pair pairA00 = GSV.A00(fbUserSession, gsv, null, strA00, str8, i3, true, z7);
                                                        if (!AnonymousClass001.A1U(pairA00.first)) {
                                                            newMessageNotificationA03.A05 = (String) pairA00.second;
                                                            str6 = newMessageNotificationA03.A05;
                                                            boolean zA05 = ((C40351pV) C273418w.A0D(c89764Gp.A0B)).A05(c89764Gp.A00);
                                                            StringBuilder sbA0k4 = AnonymousClass001.A0k();
                                                            sbA0k4.append(AbstractC10760Rg.A1D("{ isRoutingEnabled : ", zA05));
                                                            if (str6 != null) {
                                                                sbA0k4.append(InbandTelemetryBweEstimate.COMPACT_DEBUG_STR_DELIMITER_LEVEL_1);
                                                                sbA0k4.append(AbstractC10760Rg.A0Z("reason : ", str6));
                                                            }
                                                            sbA0k4.append(InbandTelemetryBweEstimate.COMPACT_DEBUG_STR_DELIMITER_LEVEL_1);
                                                            String strA0e3 = AnonymousClass001.A0e(AbstractC10760Rg.A0R("appSelectorValue : ", '}', i3), sbA0k4);
                                                            C24750yX.A0C(strA0e3);
                                                            newMessageNotificationA03.A05 = strA0e3;
                                                            C48L c48l = c89764Gp.A0O;
                                                            c48l.A01(fbUserSession, newMessageNotificationA03);
                                                            c48l.A03(newMessageNotificationA03);
                                                            c48l.A00(fbUserSession, newMessageNotificationA03);
                                                            return;
                                                        }
                                                        AbstractC31411Sq.A00().CI0(str9, C0RG.A04);
                                                        C90104Ii c90104IiA006 = C89764Gp.A00(c89764Gp);
                                                        Object obj2 = pairA00.second;
                                                        C24750yX.A0B(obj2);
                                                        C90104Ii.A00(c89764Gp, c4kg3, c90104IiA006, (String) obj2).A02(c4kg3.A09, str9, false, (String) pairA00.second);
                                                        c1zi2 = c89764Gp.A0P;
                                                        sbA0n = AnonymousClass001.A0n("Notification dropped (");
                                                        str7 = (String) pairA00.second;
                                                        sbA0n.append(str7);
                                                        sbA0n.append(')');
                                                    }
                                                }
                                            } else {
                                                i3 = i;
                                            }
                                            if (z) {
                                            }
                                            str6 = newMessageNotificationA03.A05;
                                            boolean zA052 = ((C40351pV) C273418w.A0D(c89764Gp.A0B)).A05(c89764Gp.A00);
                                            StringBuilder sbA0k42 = AnonymousClass001.A0k();
                                            sbA0k42.append(AbstractC10760Rg.A1D("{ isRoutingEnabled : ", zA052));
                                            if (str6 != null) {
                                            }
                                            sbA0k42.append(InbandTelemetryBweEstimate.COMPACT_DEBUG_STR_DELIMITER_LEVEL_1);
                                            String strA0e32 = AnonymousClass001.A0e(AbstractC10760Rg.A0R("appSelectorValue : ", '}', i3), sbA0k42);
                                            C24750yX.A0C(strA0e32);
                                            newMessageNotificationA03.A05 = strA0e32;
                                            C48L c48l2 = c89764Gp.A0O;
                                            c48l2.A01(fbUserSession, newMessageNotificationA03);
                                            c48l2.A03(newMessageNotificationA03);
                                            c48l2.A00(fbUserSession, newMessageNotificationA03);
                                            return;
                                        }
                                    }
                                } else {
                                    GCE gce = (GCE) C273418w.A0D(c89764Gp.A05);
                                    C24750yX.A0G(threadKey, 1);
                                    C28051Cd c28051Cd = C1DM.A0I;
                                    C28051Cd c28051CdA03 = C5S3.A03(threadKey);
                                    C0M4 c0m42 = gce.A00.A00;
                                    if (((FbSharedPreferences) c0m42.get()).BRj(c28051CdA03) && ((FbSharedPreferences) c0m42.get()).Ac7(c28051CdA03, false)) {
                                        AbstractC31411Sq.A00().CI0(str9, C0RG.A19);
                                        str7 = "Mention notification is muted";
                                        C90104Ii.A00(c89764Gp, c4kg3, C89764Gp.A00(c89764Gp), "Mention notification is muted").A02(c4kg3.A09, str9, false, "Mention notification is muted");
                                        c1zi2 = c89764Gp.A0P;
                                        sbA0n = AnonymousClass001.A0n("Notification dropped (");
                                    }
                                    sbA0n.append(str7);
                                    sbA0n.append(')');
                                }
                                c1zi2.Bet("notif_processing", string2);
                            }
                            boolean z8 = z2;
                            int i4 = i;
                            Integer num4 = num;
                            if (z8) {
                                GSV gsv2 = (GSV) C273418w.A0D(c89764Gp.A02);
                                FbUserSession fbUserSession2 = c89764Gp.A00;
                                C24750yX.A0G(fbUserSession2, 5);
                                pair = GSV.A00(fbUserSession2, gsv2, null, strA00, str8, i4, true, false);
                            } else {
                                pair = new Pair(false, "");
                            }
                            if (!AnonymousClass001.A1U(pair.first)) {
                                String str11 = c4kg3.A0A;
                                PushProperty pushProperty = new PushProperty(enumC110885Ia, null, null, null, str11, null, null, null, null, null, null, null, null, null, null, 0, 0L, 0L, 0L, false);
                                String str12 = c4kg3.A0B;
                                String str13 = (String) pair.second;
                                boolean zA1W = C18O.A1W(num4, C0RG.A0Y);
                                MessageReactionNotification messageReactionNotification = new MessageReactionNotification(EnumC83273tb.A1p, pushProperty);
                                messageReactionNotification.A02 = message;
                                messageReactionNotification.A05 = str11;
                                messageReactionNotification.A07 = str12;
                                messageReactionNotification.A06 = str13;
                                messageReactionNotification.A08 = null;
                                messageReactionNotification.A01 = null;
                                messageReactionNotification.A04 = null;
                                messageReactionNotification.A03 = new C4MI();
                                messageReactionNotification.A00 = null;
                                messageReactionNotification.A09 = zA1W;
                                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                                C878447f c878447f = c89764Gp.A0O.A00.A00;
                                AtomicInteger atomicIntegerA15 = C18N.A15();
                                C1YE c1ye = c878447f.A05;
                                c1ye.A05("messaging.msys.pushnotifications.armadillonotificationclient.ArmadilloNotificationClientInterfaceSpec", "notifyMessageReactionNotification");
                                try {
                                    if (!C878447f.A01(c878447f)) {
                                        if (C878447f.A00(c878447f)) {
                                            atomicIntegerA15.getAndIncrement();
                                            c1ye.A04("messaging.msys.pushnotifications.armadilloprefetch.impl.ArmadilloPrefetchMediaPreviewImplementation", "notifyMessageReactionNotification");
                                        }
                                        return;
                                    } else {
                                        atomicIntegerA15.getAndIncrement();
                                        c1ye.A04("messaging.msys.pushnotifications.defaultarmadillonotification.client.DefaultArmadilloNotificationClientImplementation", "notifyMessageReactionNotification");
                                        try {
                                            try {
                                                ((C45E) C273418w.A0D(c878447f.A04.A01)).Bm9(messageReactionNotification);
                                            } catch (Exception e) {
                                                throw e;
                                            }
                                        } finally {
                                            C18P.A18(c1ye);
                                        }
                                    }
                                    return;
                                } finally {
                                    c1ye.A00();
                                }
                            }
                            AbstractC31411Sq.A00().CI0(c4kg3.A0B, C0RG.A04);
                            C90104Ii c90104IiA007 = C89764Gp.A00(c89764Gp);
                            Object obj3 = pair.second;
                            C24750yX.A0B(obj3);
                            c90104IiA007.A01(c4kg3, (String) obj3);
                            c1zi2 = c89764Gp.A0P;
                            sbA0n = AnonymousClass001.A0k();
                            sbA0n.append("Notification dropped (");
                            sbA0n.append((String) pair.second);
                            sbA0n.append(')');
                        }
                        string2 = sbA0n.toString();
                        c1zi2.Bet("notif_processing", string2);
                    }
                }, settableFuture, (Executor) this.A03.A00.get());
            } else {
                if (j == 1 || (((C30341Nf) this.A0L.A00.get()).A0E() && j == 37)) {
                    if (c4kgB2S.A05 == null) {
                        c90104IiA002 = A00(this);
                        str = "Got message notification with null message_pk";
                        C90104Ii.A00(this, c4kgB2S, c90104IiA002, str).A02(c4kgB2S.A09, c4kgB2S.A0B, false, str);
                        ((C94424bR) C273418w.A0D(this.A0A)).A03(null, "secure_message", "notif_suppressed", null, c4kgB2S.A0A, str);
                        c1zi.Bet("notif_processing", AbstractC10760Rg.A0a("Notification dropped (", str, ')'));
                    } else if (c4kgB2S.A07 == null) {
                        c90104IiA00 = A00(this);
                        str = "Got message notification with null thread_pk";
                        C90104Ii.A00(this, c4kgB2S, c90104IiA00, str).A02(c4kgB2S.A09, c4kgB2S.A0B, false, str);
                        C94424bR c94424bR = (C94424bR) C273418w.A0D(this.A0A);
                        Long l4 = c4kgB2S.A05;
                        c94424bR.A03(null, "secure_message", "notif_suppressed", l4 == null ? l4.toString() : null, c4kgB2S.A0A, str);
                        c1zi.Bet("notif_processing", AbstractC10760Rg.A0a("Notification dropped (", str, ')'));
                    } else {
                        arrayListA0t.add(c4kgB2S.A07);
                        l = c4kgB2S.A05;
                        arrayList = arrayListA0t2;
                        arrayList.add(l);
                        linkedHashMapA10.put(l, Integer.valueOf(i2));
                    }
                } else if ((!((C30341Nf) C273418w.A0D(this.A0L)).A0E() || j != 18) && (j != 37 || j2 != 6 || !((MobileConfigUnsafeContext) C1CO.A03()).Ac4(72342423384367876L))) {
                    String strA0X2 = AbstractC10760Rg.A0X("Notification type ", j, " is not handled.");
                    C90104Ii.A00(this, c4kgB2S, A00(this), strA0X2).A02(c4kgB2S.A09, c4kgB2S.A0B, false, strA0X2);
                    C94424bR c94424bR2 = (C94424bR) C273418w.A0D(this.A0A);
                    Long l5 = c4kgB2S.A05;
                    c94424bR2.A03(null, "secure_message", "notif_suppressed", l5 != null ? l5.toString() : null, c4kgB2S.A0A, strA0X2);
                    c1zi.Bet("notif_processing", AbstractC10760Rg.A0a("Notification dropped (", strA0X2, ')'));
                } else if (c4kgB2S.A0E) {
                    Long l6 = c4kgB2S.A07;
                    if (l6 == null) {
                        ((C0NX) this.A0N.A00.get()).CqL(111688800, "Got group invite notification with null thread_pk");
                    } else {
                        String str6 = c4kgB2S.A0A;
                        C4FY c4fy = (C4FY) this.A06.A00.get();
                        long jLongValue = l6.longValue();
                        C35637Gwm c35637Gwm = new C35637Gwm(num, this, str6, 1);
                        InterfaceExecutorC879147r interfaceExecutorC879147rARm = c4fy.mMailboxApiHandleMetaProvider.ARm(0);
                        MailboxFutureImpl mailboxFutureImpl = new MailboxFutureImpl(interfaceExecutorC879147rARm);
                        mailboxFutureImpl.D4A(c35637Gwm);
                        if (!interfaceExecutorC879147rARm.CtE(new C58994TgR(c4fy, mailboxFutureImpl, str6, jLongValue))) {
                            mailboxFutureImpl.cancel(false);
                        }
                    }
                } else if (c4kgB2S.A05 == null) {
                    c90104IiA002 = A00(this);
                    str = "Got message request notification with null message_pk";
                    C90104Ii.A00(this, c4kgB2S, c90104IiA002, str).A02(c4kgB2S.A09, c4kgB2S.A0B, false, str);
                    ((C94424bR) C273418w.A0D(this.A0A)).A03(null, "secure_message", "notif_suppressed", null, c4kgB2S.A0A, str);
                    c1zi.Bet("notif_processing", AbstractC10760Rg.A0a("Notification dropped (", str, ')'));
                } else if (c4kgB2S.A07 == null) {
                    c90104IiA00 = A00(this);
                    str = "Got message request notification with null thread_pk";
                    C90104Ii.A00(this, c4kgB2S, c90104IiA00, str).A02(c4kgB2S.A09, c4kgB2S.A0B, false, str);
                    C94424bR c94424bR3 = (C94424bR) C273418w.A0D(this.A0A);
                    Long l42 = c4kgB2S.A05;
                    c94424bR3.A03(null, "secure_message", "notif_suppressed", l42 == null ? l42.toString() : null, c4kgB2S.A0A, str);
                    c1zi.Bet("notif_processing", AbstractC10760Rg.A0a("Notification dropped (", str, ')'));
                } else {
                    arrayListA0t3.add(c4kgB2S.A07);
                    l = c4kgB2S.A05;
                    arrayList = arrayListA0t4;
                    arrayList.add(l);
                    linkedHashMapA10.put(l, Integer.valueOf(i2));
                }
            }
            StringBuilder sbA0k4 = AnonymousClass001.A0k();
            sbA0k4.append("End handleNotification in MsysPushNotificationHandler (");
            sbA0k4.append(i2 + 1);
            sbA0k4.append('/');
            sbA0k4.append(c4zf.getCount());
            sbA0k4.append(')');
            c1zi.Bet("notif_processing", sbA0k4.toString());
            AbstractC31411Sq.A00().CHv(str4, c4kgB2S.A0A);
        }
        if (!arrayListA0t.isEmpty() && !arrayListA0t2.isEmpty()) {
            this.A0P.Bet("notif_processing", "Processing Standard Message (open or E2EE) Notifications");
            ((C37771kB) C273418w.A0D(this.A07)).A05(new C35642Gwr(this, c4zf, num, linkedHashMapA10, 0), arrayListA0t, arrayListA0t2);
        }
        if (arrayListA0t3.isEmpty() || arrayListA0t4.isEmpty()) {
            return;
        }
        this.A0P.Bet("notif_processing", "Processing Message Request Notifications");
        ((C37771kB) C273418w.A0D(this.A07)).A05(new C35642Gwr(this, c4zf, num, linkedHashMapA10, 1), arrayListA0t3, arrayListA0t4);
    }
}
