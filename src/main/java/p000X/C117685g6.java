package p000X;

import android.app.Notification;
import android.app.NotificationChannel;
import android.app.NotificationManager;
import android.content.Context;
import android.os.Bundle;
import android.provider.Settings;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.common.callercontext.CallerContext;
import com.facebook.common.callercontext.CallerContextable;
import com.facebook.fbservice.ops.BlueServiceOperationFactory;
import com.facebook.fbservice.service.ServiceException;
import com.facebook.http.interfaces.RequestPriority;
import com.facebook.inject.FbInjector;
import com.facebook.messaging.model.threads.ThreadsCollection;
import com.facebook.messaging.service.model.FetchThreadListParams;
import com.facebook.mobileconfig.factory.MobileConfigUnsafeContext;
import com.facebook.msys.mca.MailboxFeature;
import com.facebook.msys.mca.MailboxFutureImpl;
import com.facebook.privacy.acs.falco.FalcoACSProvider;
import com.facebookpay.offsite.models.message.ServerW3CShippingAddressConstants;
import com.google.common.collect.ImmutableList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.ExecutorService;

/* renamed from: X.5g6 */
/* loaded from: classes4.dex */
public final class C117685g6 implements C4H3, CallerContextable {
    public static final String __redex_internal_original_name = "UnreadInboxItemsCalculator";
    public C4EB A00;
    public ThreadsCollection A01;
    public final FbUserSession A02;
    public final C273418w A03;
    public final C273418w A04;
    public final C273418w A05;
    public final C273418w A06;
    public final C273418w A07;
    public final C273418w A08;
    public final C273418w A09;
    public final C273418w A0A;
    public final C273418w A0B;
    public final C273418w A0C;
    public final C273418w A0D;
    public final C273418w A0E;
    public final C273418w A0F;
    public final C1ZI A0G;
    public final Context A0H;
    public final C117705g8 A0I;

    public C117685g6(FbUserSession fbUserSession) {
        C24750yX.A0G(fbUserSession, 1);
        this.A02 = fbUserSession;
        this.A06 = C273518x.A00(131160);
        Context contextA00 = FbInjector.A02 == null ? FbInjector.A00() : FbInjector.A02;
        C24750yX.A0C(contextA00);
        this.A0H = contextA00;
        this.A08 = C27791Ba.A00(contextA00, 65619);
        this.A0A = C273518x.A00(16587);
        this.A07 = C273518x.A00(16437);
        this.A05 = C273318u.A00(65947);
        Context contextA002 = FbInjector.A02 == null ? FbInjector.A00() : FbInjector.A02;
        C24750yX.A0C(contextA002);
        this.A0C = C273318u.A01(contextA002, 16689);
        this.A0D = C273518x.A00(131141);
        this.A04 = C273518x.A00(65617);
        this.A09 = C273518x.A00(131142);
        AbstractC272018e.A05(49468);
        this.A0I = new C117705g8(fbUserSession, FbInjector.A02 == null ? FbInjector.A00() : FbInjector.A02);
        this.A03 = C273518x.A00(148171);
        this.A0B = C273518x.A00(67818);
        this.A0F = C273518x.A00(100190);
        this.A0G = ((C1ZH) new C271818c(16645).get()).A00("notification_instance");
        this.A0E = C273318u.A00(66216);
        ((C29561Jx) C272118f.A01(67657)).A00(this);
    }

    private final C1ER A00(EnumC28011By enumC28011By) {
        EnumC28201Db enumC28201Db = EnumC28201Db.A02;
        ((MobileConfigUnsafeContext) C1CO.A08()).AxI(36595213011192474L);
        FetchThreadListParams fetchThreadListParams = new FetchThreadListParams(EnumC28211Dd.A03, RequestPriority.A00, enumC28011By, enumC28201Db, null, null, C0RG.A00, null, 20, 0);
        Bundle bundle = new Bundle();
        bundle.putParcelable("fetchThreadListParams", fetchThreadListParams);
        BlueServiceOperationFactory blueServiceOperationFactory = (BlueServiceOperationFactory) this.A05.A00.get();
        C1ER c1erA01 = C1EO.A01(bundle, this.A02, CallerContext.A09(C117685g6.class, "badge"), blueServiceOperationFactory, "fetch_thread_list", 0, -88404413);
        C24750yX.A0C(c1erA01);
        return c1erA01;
    }

    /* JADX WARN: Removed duplicated region for block: B:117:0x0182  */
    /* JADX WARN: Removed duplicated region for block: B:122:0x0197  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final void A01(C117685g6 c117685g6, Long l, String str, List list) {
        Long lValueOf;
        Boolean boolValueOf;
        long size;
        if ("com.facebook.common.appstate.AppStateManager.USER_ENTERED_APP".equals(str) && c117685g6.A0D.A00.get() == C02P.A0Q && ((MobileConfigUnsafeContext) C1CO.A08()).Ac4(36315249862780507L)) {
            C157127Ye c157127Ye = (C157127Ye) C273418w.A0D(c117685g6.A03);
            C62112rg c62112rgA0A = C18O.A0A(AbstractC93754aD.A0K(), C18M.A00(1624));
            if (c62112rgA0A.isSampled()) {
                C0M4 c0m4 = c157127Ye.A01.A00;
                boolean zAc7 = C41371rR.A00((C41371rR) c0m4.get()).Ac7(AbstractC41381rS.A03, false);
                C41371rR c41371rR = (C41371rR) c0m4.get();
                int iAtr = C41371rR.A00(c41371rR).Atr(AbstractC41381rS.A00, -1);
                int iAtr2 = C41371rR.A00(c41371rR).Atr(AbstractC41381rS.A02, -1);
                int iAtr3 = C41371rR.A00(c41371rR).Atr(AbstractC41381rS.A01, -1);
                Long lA0l = iAtr != -1 ? C18N.A0l(iAtr) : null;
                HashMap mapA0w = AnonymousClass001.A0w();
                if (iAtr2 != -1) {
                    AbstractC93734aB.A1T(FNe.OPEN_MESSAGE, mapA0w, iAtr2);
                }
                if (iAtr3 != -1) {
                    AbstractC93734aB.A1T(FNe.E2EE, mapA0w, iAtr3);
                }
                c62112rgA0A.A5q(C9ZG.APP_BADGE, C18M.A00(330));
                c62112rgA0A.A5q(C9ZH.USER_ENTERED_APP, "badge_event");
                c62112rgA0A.A6Z("badge_value_set_map", mapA0w);
                c62112rgA0A.A5N("is_device_badge_count_capable", Boolean.valueOf(zAc7));
                c62112rgA0A.A6X("badge_value_set", lA0l);
                C7Y2 c7y2 = c157127Ye.A02;
                Context context = c157127Ye.A00;
                boolean zA03 = ((C40331pT) AbstractC272018e.A07(context, 67053)).A03();
                C273418w.A0G(c7y2.A01);
                boolean z = Settings.Global.getInt(context.getContentResolver(), "notification_badging", 1) == 1;
                if (zA03) {
                    ImmutableList.Builder builderA0x = AbstractC93734aB.A0x();
                    Iterator it = C86203zr.A00(((C86203zr) C273418w.A0D(c7y2.A00)).A03).iterator();
                    int i = 0;
                    while (it.hasNext()) {
                        C5JY c5jy = (C5JY) it.next();
                        Notification notification = c5jy.A01;
                        if ((notification.flags & 64) == 0) {
                            NotificationChannel notificationChannel = ((NotificationManager) C28231Dh.A01(context, 131210)).getNotificationChannel(notification.getChannelId());
                            boolean zCanShowBadge = notificationChannel != null ? notificationChannel.canShowBadge() : false;
                            C7D8 c7d8 = new C7D8();
                            c7d8.A06("id", C18N.A0l(c5jy.A00));
                            c7d8.A07(FalcoACSProvider.TAG, c5jy.A02);
                            c7d8.A03("affects_badging", Boolean.valueOf(zCanShowBadge));
                            c7d8.A07("channel_id", C3lY.A01(notification.getChannelId()));
                            builderA0x.add((Object) c7d8);
                            if (zCanShowBadge) {
                                i++;
                            }
                        }
                    }
                    boolean z2 = i > 0;
                    ImmutableList immutableListBuild = builderA0x.build();
                    boolean z3 = true;
                    if (zAc7) {
                        if (!z2 || !z) {
                            boolValueOf = null;
                        }
                        if (C18O.A1Y(boolValueOf, true)) {
                            lValueOf = null;
                        } else {
                            lValueOf = Long.valueOf(zAc7 ? iAtr : i);
                        }
                        c62112rgA0A.A7u("unread_notifs", immutableListBuild);
                        size = immutableListBuild.size();
                    } else if (!z2 || !z) {
                        z3 = false;
                    }
                    boolValueOf = Boolean.valueOf(z3);
                    if (C18O.A1Y(boolValueOf, true)) {
                    }
                    c62112rgA0A.A7u("unread_notifs", immutableListBuild);
                    size = immutableListBuild.size();
                } else {
                    lValueOf = null;
                    boolValueOf = zAc7 ? null : false;
                    c62112rgA0A.A7u("unread_notifs", null);
                    size = 0;
                }
                c62112rgA0A.A6X("unread_notifs_count", Long.valueOf(size));
                c62112rgA0A.A5N("was_badge_showing", boolValueOf);
                c62112rgA0A.A6X("current_badge_value_showing", lValueOf);
                c62112rgA0A.A5N("is_badging_enabled_on_device", Boolean.valueOf(z));
                c62112rgA0A.A6X("unread_threads_count", l);
                c62112rgA0A.A7u("unread_threads", list);
                c62112rgA0A.Beo();
            }
        }
    }

    /* JADX WARN: In static synchronized method top region not synchronized by class const: (r9v0 X.5g6) */
    public static final synchronized void A02(final C117685g6 c117685g6, final String str) {
        synchronized (c117685g6) {
            C02M.A05("UnreadInboxItemsCalculator.recalculateUnreadInboxCountInBackground", 498463337);
            try {
                c117685g6.A01 = null;
                C0M4 c0m4 = c117685g6.A0F.A00;
                c0m4.get();
                boolean z = C82163ra.A00(c117685g6.A02);
                if (C24750yX.areEqual(str, "com.facebook.common.appstate.AppStateManager.USER_ENTERED_APP")) {
                    C1RX c1rx = (C1RX) C273418w.A0D(c117685g6.A0B);
                    c1rx.A0I("app_badge_calculation_start");
                    c1rx.A0X("cql_badge_count_enabled", z);
                }
                if (z) {
                    C1IT c1it = (C1IT) C272118f.A01(67028);
                    C1I7 c1i7 = (C1I7) AbstractC272018e.A05(67032);
                    c1i7.A01 = new Runnable() { // from class: X.5gA
                        public static final String __redex_internal_original_name = "UnreadInboxItemsCalculator$recalculateUnreadInboxCountInBackground$1";

                        @Override // java.lang.Runnable
                        public final void run() {
                            this.A00.A03(str);
                        }
                    };
                    c1i7.A03("InboxUnifiedBadgingCalculation");
                    c1i7.A02(ServerW3CShippingAddressConstants.DEFAULT);
                    c1it.A03(c1i7.A01(), "KeepExisting");
                    c0m4.get();
                    if (((MobileConfigUnsafeContext) C1CO.A08()).Ac4(36315249863435871L)) {
                        C1E6.A0E(new AbstractC45222La6() { // from class: X.5gB
                            @Override // p000X.C45I
                            public /* bridge */ /* synthetic */ void A02(Object obj) {
                            }

                            @Override // p000X.AbstractC30612EWe
                            public void A05(ServiceException serviceException) {
                                C24750yX.A0G(serviceException, 0);
                                C18960nH.A0R(C117685g6.__redex_internal_original_name, serviceException, C18M.A00(742));
                                ((C0NX) C273418w.A0D(this.A00.A0E)).ACl(C18M.A00(1366), 448736534);
                            }
                        }, C1ER.A00(c117685g6.A00(EnumC28011By.A0M), true), (ExecutorService) c117685g6.A07.A00.get());
                    }
                } else {
                    C18960nH.A0F(__redex_internal_original_name, "Fetching unread thread list from cache which might be stale");
                    C1E6.A0E(new C65022x0(str, c117685g6, 1), C1ER.A00(c117685g6.A00(EnumC28011By.A0M), true), (ExecutorService) c117685g6.A07.A00.get());
                }
                if (((Boolean) c117685g6.A09.A00.get()).booleanValue()) {
                    C117705g8 c117705g8 = c117685g6.A0I;
                    c117705g8.A02 = new C36821iQ() { // from class: X.315
                    };
                    c117705g8.A00(new C70213Jw(EnumC57382hd.A0G, null, AnonymousClass001.A0x(), -1L));
                }
                C02M.A00(736594414);
            } catch (Throwable th) {
                C02M.A00(-1706517724);
                throw th;
            }
        }
    }

    public final synchronized void A03(String str) {
        C02M.A05("UnreadInboxItemsCalculator.retrieveBadgeCountsFromMsysDb", -1651314116);
        try {
            C2S9 c2s9 = (C2S9) AbstractC29061Hl.A06(this.A02, 65705);
            MailboxFeature mailboxFeature = MailboxFeature.$redex_init_class;
            C117735gC c117735gC = new C117735gC(c2s9.mMailboxApiHandleMetaProvider);
            InterfaceExecutorC879147r interfaceExecutorC879147rARm = c117735gC.mMailboxApiHandleMetaProvider.ARm(0);
            MailboxFutureImpl mailboxFutureImpl = new MailboxFutureImpl(interfaceExecutorC879147rARm);
            if (!interfaceExecutorC879147rARm.CtE(new C30190ECh(c117735gC, mailboxFutureImpl, 14))) {
                mailboxFutureImpl.cancel(false);
            }
            ((InterfaceC17960lN) this.A06.A00.get()).now();
            mailboxFutureImpl.addResultCallback(new C64692wR(str, this, 0));
            C02M.A00(-440543620);
        } catch (Throwable th) {
            C02M.A00(-147724288);
            throw th;
        }
    }

    @Override // p000X.C4H3
    public synchronized void AG0() {
        C4EB c4eb = this.A00;
        if (c4eb != null) {
            c4eb.DGl();
            this.A00 = null;
        }
        this.A01 = null;
    }
}
