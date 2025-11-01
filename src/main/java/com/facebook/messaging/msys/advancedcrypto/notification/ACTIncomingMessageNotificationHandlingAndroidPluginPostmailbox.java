package com.facebook.messaging.msys.advancedcrypto.notification;

import com.facebook.messenger.mcp.sessionedcontext.MessengerSessionedMCPContext;
import com.facebook.msys.mci.AccountSession;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.TimeUnit;
import p000X.AbstractC29061Hl;
import p000X.AbstractC31411Sq;
import p000X.C072509z;
import p000X.C0K8;
import p000X.C18N;
import p000X.C18P;
import p000X.C1CO;
import p000X.C24750yX;
import p000X.C273418w;
import p000X.C273518x;
import p000X.C4KG;
import p000X.C4QI;
import p000X.C4TM;
import p000X.C4Wj;
import p000X.C89764Gp;
import redex.C$StoreFenceHelper;

/* loaded from: classes3.dex */
public final class ACTIncomingMessageNotificationHandlingAndroidPluginPostmailbox extends Postmailbox {
    public static final /* synthetic */ C0K8[] $$delegatedProperties = {new C072509z(ACTIncomingMessageNotificationHandlingAndroidPluginPostmailbox.class, "notificationHandler", "getNotificationHandler()Lcom/facebook/messaging/msys/pushnotifications/MsysPushNotificationHandler;"), new C072509z(ACTIncomingMessageNotificationHandlingAndroidPluginPostmailbox.class, "executorService", "getExecutorService()Ljava/util/concurrent/ScheduledExecutorService;")};
    public static final C4TM Companion = new C4TM();

    @Deprecated
    public static final String TAG = "ACTIncomingMessageNotificationHandlingAndroidPluginPostmailbox";
    public final C273418w executorService$delegate;
    public final C273418w notificationHandler$delegate;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ACTIncomingMessageNotificationHandlingAndroidPluginPostmailbox(AccountSession accountSession, MessengerSessionedMCPContext messengerSessionedMCPContext) {
        super(accountSession, messengerSessionedMCPContext);
        C18P.A1I(accountSession, messengerSessionedMCPContext);
        this.notificationHandler$delegate = AbstractC29061Hl.A02(this.mAppContext.fbUserSession, 100462);
        this.executorService$delegate = C273518x.A00(16429);
    }

    private final ScheduledExecutorService getExecutorService() {
        return (ScheduledExecutorService) C273418w.A0D(this.executorService$delegate);
    }

    private final C89764Gp getNotificationHandler() {
        return (C89764Gp) C273418w.A0D(this.notificationHandler$delegate);
    }

    private final long getThreadSwitchDelayMs() {
        return C18N.A0B(C1CO.A03(), 72623786691724775L);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void handleNotification(C4KG c4kg) {
        C89764Gp notificationHandler = getNotificationHandler();
        C24750yX.A0G(c4kg, 0);
        C4Wj c4Wj = new C4Wj();
        c4Wj.A00 = c4kg;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        notificationHandler.A02(c4Wj, 2, false, false);
    }

    @Override // com.facebook.messaging.msys.advancedcrypto.notification.Postmailbox
    public void TamNotificationHandler_TamNotificationHandle(long j, String str, String str2, String str3, String str4, String str5, Number number, Number number2, Number number3, int i, int i2, String str6, boolean z, String str7, String str8, String str9, Number number4, boolean z2, boolean z3, boolean z4, Number number5, int i3, String str10, String str11, String str12, Number number6, Number number7, Number number8, String str13, int i4, String str14) {
        C24750yX.A0G(str6, 11);
        if (C18N.A1X(C1CO.A03(), 72342745506718786L)) {
            return;
        }
        if (str14 != null && i2 == 2) {
            AbstractC31411Sq.A00().DDd(str14, str9);
        }
        Long lValueOf = number5 != null ? Long.valueOf(number5.longValue()) : null;
        Integer numValueOf = number6 != null ? Integer.valueOf(number6.intValue()) : null;
        Integer numValueOf2 = number7 != null ? Integer.valueOf(number7.intValue()) : null;
        Integer numValueOf3 = Integer.valueOf(i3);
        C4QI c4qi = new C4QI();
        c4qi.A04 = numValueOf3;
        c4qi.A06 = lValueOf;
        c4qi.A0C = str10;
        c4qi.A0D = str11;
        c4qi.A0B = str12;
        c4qi.A02 = numValueOf;
        c4qi.A03 = numValueOf2;
        c4qi.A0E = null;
        c4qi.A0F = null;
        c4qi.A0J = null;
        c4qi.A00 = null;
        c4qi.A0G = null;
        c4qi.A08 = null;
        c4qi.A0I = null;
        c4qi.A09 = null;
        c4qi.A0H = null;
        c4qi.A07 = null;
        c4qi.A01 = null;
        c4qi.A0A = null;
        c4qi.A05 = null;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        Long lValueOf2 = number != null ? Long.valueOf(number.longValue()) : null;
        Long lValueOf3 = number2 != null ? Long.valueOf(number2.longValue()) : null;
        Long lValueOf4 = number3 != null ? Long.valueOf(number3.longValue()) : null;
        long j2 = i;
        long j3 = i2;
        Long lValueOf5 = number8 != null ? Long.valueOf(number8.longValue()) : null;
        final C4KG c4kg = new C4KG();
        c4kg.A00 = j;
        c4kg.A07 = lValueOf2;
        c4kg.A04 = lValueOf5;
        c4kg.A05 = lValueOf3;
        c4kg.A0B = str9;
        c4kg.A06 = lValueOf4;
        c4kg.A0A = str6;
        c4kg.A02 = j2;
        c4kg.A01 = j3;
        c4kg.A08 = str3;
        c4kg.A0G = z;
        c4kg.A0D = z2;
        c4kg.A0E = z3;
        c4kg.A0F = z4;
        c4kg.A09 = str7;
        c4kg.A0C = true;
        c4kg.A03 = c4qi;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        long threadSwitchDelayMs = getThreadSwitchDelayMs();
        if (threadSwitchDelayMs == -1) {
            handleNotification(c4kg);
        } else if (threadSwitchDelayMs == 0) {
            getExecutorService().execute(new Runnable() { // from class: X.4Xq
                public static final String __redex_internal_original_name = "ACTIncomingMessageNotificationHandlingAndroidPluginPostmailbox$TamNotificationHandler_TamNotificationHandle$1";

                @Override // java.lang.Runnable
                public final void run() {
                    this.A00.handleNotification(c4kg);
                }
            });
        } else {
            getExecutorService().schedule(new Runnable() { // from class: X.4Xr
                public static final String __redex_internal_original_name = "ACTIncomingMessageNotificationHandlingAndroidPluginPostmailbox$TamNotificationHandler_TamNotificationHandle$2";

                @Override // java.lang.Runnable
                public final void run() {
                    this.A00.handleNotification(c4kg);
                }
            }, threadSwitchDelayMs, TimeUnit.MILLISECONDS);
        }
    }
}
