package com.facebook.messaging.tincan.tincanoverwamsys.notificationworkmanager;

import android.app.PendingIntent;
import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.net.Uri;
import android.os.Parcelable;
import android.util.LruCache;
import androidx.work.WorkerParameters;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.auth.viewercontext.ViewerContext;
import com.facebook.messaging.tincan.tincanoverwamsys.notificationworkmanager.SecureMessageOverWANotificationListenableWorker;
import com.facebook.msys.mca.MailboxCallback;
import com.facebook.msys.mca.MailboxFeature;
import com.facebook.msys.mca.MailboxFutureImpl;
import com.facebook.msys.mca.MailboxNullable;
import com.facebook.quicklog.reliability.UserFlowLogger;
import com.facebook.wearable.common.comms.hera.shared.engine.consts.ConstantsKt;
import com.google.common.util.concurrent.ListenableFuture;
import com.google.common.util.concurrent.SettableFuture;
import com.mapbox.mapboxsdk.location.LocationComponentOptions;
import java.util.HashMap;
import java.util.HashSet;
import java.util.concurrent.Callable;
import p000X.AbstractC09850Mz;
import p000X.AbstractC272018e;
import p000X.AbstractC44838L7w;
import p000X.AbstractC76803hP;
import p000X.AbstractC93724aA;
import p000X.AnonymousClass001;
import p000X.AnonymousClass469;
import p000X.C072409y;
import p000X.C0C4;
import p000X.C100474md;
import p000X.C101854pJ;
import p000X.C1518078k;
import p000X.C18N;
import p000X.C18P;
import p000X.C19p;
import p000X.C1BN;
import p000X.C1CO;
import p000X.C1E6;
import p000X.C24750yX;
import p000X.C272118f;
import p000X.C48402N2u;
import p000X.C4U7;
import p000X.C4XC;
import p000X.C5V0;

/* loaded from: classes3.dex */
public final class SecureMessageOverWANotificationListenableWorker extends AbstractC44838L7w {
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public SecureMessageOverWANotificationListenableWorker(Context context, WorkerParameters workerParameters) {
        super(context, workerParameters);
        C18P.A1I(context, workerParameters);
    }

    @Override // p000X.AbstractC44838L7w
    public ListenableFuture getForegroundInfoAsync() {
        Context context = this.mAppContext;
        C24750yX.A0C(context);
        C4U7 c4u7 = (C4U7) AbstractC272018e.A07(context, 66968);
        SettableFuture settableFuture = new SettableFuture();
        FbUserSession fbUserSessionA02 = ((C19p) C272118f.A01(66011)).A02();
        Context context2 = c4u7.A00;
        String packageName = context2.getPackageName();
        Intent intentA03 = AbstractC76803hP.A03();
        intentA03.setComponent(new ComponentName(packageName, "com.facebook.messenger.neue.MainActivity"));
        intentA03.setFlags(67174400);
        String strA00 = AbstractC93724aA.A00(80);
        LruCache lruCache = C0C4.A00;
        intentA03.setData(Uri.parse(strA00));
        C072409y c072409y = new C072409y();
        c072409y.A0C(intentA03);
        PendingIntent pendingIntentA01 = c072409y.A01(context2, (int) System.currentTimeMillis(), 134217728);
        C5V0 c5v0A00 = ((C100474md) c4u7.A01.get()).A00(context2, fbUserSessionA02, 20030);
        ((C1518078k) c5v0A00).A03 = -1;
        c5v0A00.A0K(context2.getResources().getString(2132032736));
        c5v0A00.A0J(context2.getResources().getString(2132032735));
        c5v0A00.A0R = "service";
        c5v0A00.A0e = true;
        c5v0A00.A09(0L);
        if (pendingIntentA01 != null) {
            c5v0A00.A0A(pendingIntentA01);
        }
        settableFuture.set(new C48402N2u(20030, c5v0A00.A06(), 0));
        return settableFuture;
    }

    /* JADX WARN: Removed duplicated region for block: B:17:0x0069  */
    @Override // p000X.AbstractC44838L7w
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public ListenableFuture startWork() {
        final FbUserSession fbUserSessionA06;
        final SettableFuture settableFuture = new SettableFuture();
        C101854pJ c101854pJ = this.mWorkerParams.A02;
        Object objA0g = C18N.A0g();
        Object obj = c101854pJ.A00.get("ignore_vc");
        if (obj instanceof Boolean) {
            objA0g = obj;
        }
        final boolean zA1U = AnonymousClass001.A1U(objA0g);
        if (zA1U) {
            fbUserSessionA06 = C1BN.A02();
        } else {
            String strA01 = this.mWorkerParams.A02.A01("viewer_context");
            if (strA01 != null) {
                Parcelable.Creator creator = ViewerContext.CREATOR;
                C24750yX.A0D(creator);
                ViewerContext viewerContext = (ViewerContext) AbstractC09850Mz.A00(creator, strA01);
                if (viewerContext == null) {
                    viewerContext = ViewerContext.A01;
                }
                C19p c19p = (C19p) C272118f.A01(66011);
                C24750yX.A0F(viewerContext);
                fbUserSessionA06 = c19p.A06(viewerContext);
            }
        }
        C1E6.A0D(new C4XC(1), ((AnonymousClass469) C272118f.A01(C18N.A1X(C1CO.A08(), 36316229117815763L) ? 16408 : 16397)).submit(new Callable() { // from class: X.4Y9
            @Override // java.util.concurrent.Callable
            public /* bridge */ /* synthetic */ Object call() {
                SecureMessageOverWANotificationListenableWorker secureMessageOverWANotificationListenableWorker = this;
                FbUserSession fbUserSession = fbUserSessionA06;
                boolean z = zA1U;
                SettableFuture settableFuture2 = settableFuture;
                C24750yX.A0F(settableFuture2);
                Thread.currentThread().getId();
                C1ZI c1ziA00 = ((C1ZH) C272118f.A01(16645)).A00("notification_instance");
                StringBuilder sbA0k = AnonymousClass001.A0k();
                sbA0k.append("Work manager job (Start): ");
                sbA0k.append(fbUserSession);
                sbA0k.append("; ignore VC: ");
                sbA0k.append(z);
                c1ziA00.Bet("notif_processing", sbA0k.toString());
                if (!C18N.A1X(C1CO.A03(), 72342423384695561L)) {
                    ((C1X1) AbstractC29061Hl.A06(fbUserSession, 66711)).A00();
                    c1ziA00.Bet("notif_processing", "Work manager job (Wa msys initialized)");
                }
                String strA012 = secureMessageOverWANotificationListenableWorker.mWorkerParams.A02.A01("payload");
                HashMap mapA0w = AnonymousClass001.A0w();
                C4FI.A01(null, strA012, null, null, mapA0w);
                String strA013 = secureMessageOverWANotificationListenableWorker.mWorkerParams.A02.A01("push_source");
                String strA014 = secureMessageOverWANotificationListenableWorker.mWorkerParams.A02.A01("priority_diff");
                Integer numValueOf = strA014 != null ? Integer.valueOf(Integer.parseInt(strA014)) : null;
                String str = (String) mapA0w.get("atid");
                String str2 = (String) mapA0w.get("thread_id");
                String str3 = (String) mapA0w.get("wa_push_id");
                if (str3 == null) {
                    str3 = "null_wa_push_id";
                }
                String str4 = (String) mapA0w.get("wa_push_id");
                String strA0I = str4 != null ? AbstractC18130li.A0I(str4, "_", str4) : null;
                AbstractC872243y.A00().CMX(str3);
                if (str != null) {
                    C1GO c1go = (C1GO) C272118f.A01(65725);
                    boolean z2 = Boolean.parseBoolean((String) mapA0w.get("silent_push"));
                    boolean zA0I = c1go.A0I();
                    Boolean boolValueOf = Boolean.valueOf(zA0I);
                    C4A1 c4a1 = (C4A1) AbstractC29061Hl.A06(fbUserSession, 98567);
                    if (strA013 == null) {
                        strA013 = "";
                    }
                    if (C4A1.A00(c4a1).A02() && C4A1.A00(c4a1).A03(false)) {
                        C4HD c4hdA00 = C4A1.A00(c4a1);
                        if (C4HD.A00(c4hdA00).isOngoingFlow(c4hdA00.A01)) {
                            int i = c4hdA00.A00;
                            String strA0V = i > 0 ? AbstractC10760Rg.A0V("atid_", i) : "atid";
                            UserFlowLogger userFlowLoggerA00 = C4HD.A00(c4hdA00);
                            long j = c4hdA00.A01;
                            userFlowLoggerA00.flowAnnotate(j, strA0V, str);
                            C4HD.A00(c4hdA00).flowAnnotateWithCrucialData(j, "c", AbstractC92344Tl.A00.A00);
                            UserFlowLogger userFlowLoggerA002 = C4HD.A00(c4hdA00);
                            String str5 = ConstantsKt.CAMERA_ID_BACK;
                            userFlowLoggerA002.flowAnnotate(j, "is_from_work_manager", ConstantsKt.CAMERA_ID_BACK);
                            if (c4hdA00.A00 == 0) {
                                C4HD.A00(c4hdA00).flowAnnotateWithCrucialData(j, "atid", str);
                                C4HD.A00(c4hdA00).flowAnnotate(j, "push_source", strA013);
                                C4HD.A00(c4hdA00).flowAnnotate(j, "silent_push", z2 ? ConstantsKt.CAMERA_ID_BACK : ConstantsKt.CAMERA_ID_FRONT);
                                if (boolValueOf != null) {
                                    UserFlowLogger userFlowLoggerA003 = C4HD.A00(c4hdA00);
                                    if (!zA0I) {
                                        str5 = ConstantsKt.CAMERA_ID_FRONT;
                                    }
                                    userFlowLoggerA003.flowAnnotate(j, "is_background", str5);
                                }
                                if (numValueOf != null) {
                                    C4HD.A00(c4hdA00).flowAnnotate(j, "priority_diff", String.valueOf(numValueOf.intValue()));
                                }
                                if (str2 != null) {
                                    C4HD.A00(c4hdA00).flowAnnotate(j, "thread_id", str2);
                                }
                            }
                        }
                    }
                }
                StringBuilder sbA0k2 = AnonymousClass001.A0k();
                sbA0k2.append("Work manager job (Handle push notification with configs), threadId:");
                sbA0k2.append((String) mapA0w.get("thread_id"));
                sbA0k2.append(", atid:");
                sbA0k2.append(str);
                c1ziA00.Bet("notif_processing", AnonymousClass001.A0Z(numValueOf, ", priorityDiff:", sbA0k2));
                C1XT c1xt = (C1XT) AbstractC29061Hl.A06(fbUserSession, 65548);
                C273418w c273418wA02 = AbstractC29061Hl.A02(fbUserSession, 81924);
                if (str2 != null && strA0I != null) {
                    MailboxFeature mailboxFeature = (MailboxFeature) C273418w.A0D(c273418wA02);
                    C92844Wu c92844Wu = new MailboxCallback() { // from class: X.4Wu
                        @Override // com.facebook.msys.mca.MailboxCallback
                        public /* bridge */ /* synthetic */ void onCompletion(Object obj2) {
                            C24750yX.areEqual(((MailboxNullable) obj2).value, AnonymousClass001.A0K());
                        }
                    };
                    InterfaceExecutorC879147r interfaceExecutorC879147rARm = mailboxFeature.mMailboxApiHandleMetaProvider.ARm(0);
                    MailboxFutureImpl mailboxFutureImpl = new MailboxFutureImpl(interfaceExecutorC879147rARm);
                    mailboxFutureImpl.D4A(c92844Wu);
                    C18P.A1A(mailboxFutureImpl, interfaceExecutorC879147rARm, new C59114TiR(mailboxFeature, mailboxFutureImpl, strA0I, str2, 5), false);
                }
                c1xt.A09(new C35640Gwp(fbUserSession, c1ziA00, str3, 11), mapA0w);
                synchronized (C57362hb.class) {
                    C24750yX.A0G(settableFuture2, 1);
                    HashSet hashSet = C57362hb.A00;
                    hashSet.size();
                    hashSet.add(settableFuture2);
                }
                C1E6.A0D(new ED8(mapA0w, fbUserSession, 67), settableFuture2);
                C1T1 c1t1 = (C1T1) C272118f.A01(67802);
                C24750yX.A0G(fbUserSession, 0);
                C1T1.A04(c1t1, new C22480AmK(c1t1, "securePushWorkManagerJobProcessed", 1, 0), 1);
                AnonymousClass001.A09().postDelayed(new HBL(settableFuture2), LocationComponentOptions.STALE_STATE_DELAY_MS);
                return C0Es.A00;
            }
        }));
        return settableFuture;
    }
}
