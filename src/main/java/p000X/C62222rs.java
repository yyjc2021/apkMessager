package p000X;

import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import android.os.Handler;
import android.os.Parcelable;
import android.view.View;
import android.widget.Toast;
import androidx.fragment.app.FragmentActivity;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.base.activity.FbFragmentActivity;
import com.facebook.common.connectionstatus.FbDataConnectionManager;
import com.facebook.common.network.FbNetworkManager;
import com.facebook.common.util.TriState;
import com.facebook.contacts.protocol.push.ContactsMessengerUserMap;
import com.facebook.inject.FbInjector;
import com.facebook.messaging.analytics.perf.efficiency.connection.MessagingConnectionBlackoutLogger;
import com.facebook.messaging.business.inboxads.plugins.inboxads.itemsupplier.InboxAdsItemSupplierImplementation;
import com.facebook.messaging.model.messages.Message;
import com.facebook.messaging.model.messages.ParticipantInfo;
import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.mig.scheme.interfaces.MigColorScheme;
import com.facebook.msys.mca.MailboxFutureImpl;
import com.facebook.orca.R;
import com.facebook.presence.DefaultPresenceManager;
import com.facebook.profilo.module.NotificationControls;
import com.facebook.user.model.UserKey;
import com.google.common.collect.ImmutableList;
import java.io.Serializable;
import java.lang.ref.Reference;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.Set;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.TimeUnit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import redex.C$StoreFenceHelper;

/* renamed from: X.2rs */
/* loaded from: classes2.dex */
public final class C62222rs implements InterfaceC09450Kv {

    /* renamed from: $t */
    public final int f142$t;
    public final Object A00;

    public C62222rs(Object obj, int i) {
        this.f142$t = i;
        this.A00 = obj;
    }

    public static void A00(Context context, Object obj) {
        Activity activity;
        View viewFindViewById;
        int iA00 = C0D8.A00(-1513140762);
        C24750yX.A0G(context, 0);
        C40061ot c40061ot = (C40061ot) ((C62222rs) obj).A00;
        Context context2 = c40061ot.A02;
        if ((context2 instanceof FragmentActivity) && (activity = (Activity) context2) != null && ((viewFindViewById = activity.findViewById(R.id._name_removed__res_0x7f0b16ea)) != null || (viewFindViewById = activity.getWindow().getDecorView()) != null)) {
            MigColorScheme migColorScheme = (MigColorScheme) AbstractC272018e.A08(context, null, 66203);
            C93834aM c93834aM = (C93834aM) AbstractC272018e.A08(context, null, 67082);
            AbstractC272018e.A05(147782);
            C26399Ccq c26399Ccq = new C26399Ccq();
            CharSequence text = context.getText(2132022117);
            C24750yX.A0C(text);
            c93834aM.A01(new DFJ(17, c26399Ccq, viewFindViewById, c40061ot), viewFindViewById, migColorScheme, null, text, context.getText(2132022116), 0);
        }
        C0D8.A01(1242304501, iA00);
    }

    public static void A01(Intent intent, Object obj) {
        DefaultPresenceManager defaultPresenceManager;
        C62222rs c62222rs = (C62222rs) obj;
        int iA00 = C0D8.A00(-560161374);
        int i = 1;
        C24750yX.A0G(intent, 1);
        Integer numA01 = AbstractC58222jC.A01(intent.getIntExtra("event", -1));
        C24750yX.A0C(numA01);
        if (numA01 != C0RG.A0C) {
            if (numA01 == C0RG.A01) {
                defaultPresenceManager = (DefaultPresenceManager) c62222rs.A00;
                i = 0;
                DefaultPresenceManager.A02(defaultPresenceManager).A02("DefaultPresenceManager", "onMqttConnected()", new Object[0]);
            }
            C0D8.A01(-341789115, iA00);
        }
        defaultPresenceManager = (DefaultPresenceManager) c62222rs.A00;
        C1BN.A09();
        DefaultPresenceManager.A02(defaultPresenceManager).A02("DefaultPresenceManager", "onMqttDisconnected()", C18N.A1Z());
        defaultPresenceManager.A0h.A03 = C273418w.A00(defaultPresenceManager.A0M);
        if (defaultPresenceManager.A0o.D7r()) {
            DefaultPresenceManager.A0F(new C3T3(defaultPresenceManager, i), defaultPresenceManager);
        }
        C0D8.A01(-341789115, iA00);
    }

    public static void A02(Intent intent, Object obj) {
        int iA04 = C18P.A04(intent, 566247267);
        DefaultPresenceManager defaultPresenceManager = (DefaultPresenceManager) ((C62222rs) obj).A00;
        C0M4 c0m4 = defaultPresenceManager.A0Z.A00;
        if (c0m4.get() != C02P.A0X && c0m4.get() != C02P.A0Q) {
            Parcelable parcelableExtra = intent.getParcelableExtra(AbstractC93724aA.A00(1145));
            if (parcelableExtra == null) {
                throw AnonymousClass001.A0P("Required value was null.");
            }
            ParticipantInfo participantInfo = ((Message) parcelableExtra).A0L;
            if (participantInfo == null) {
                throw AnonymousClass001.A0P("Required value was null.");
            }
            UserKey userKey = participantInfo.A0G;
            C24750yX.A0B(userKey);
            C51262Oq c51262Oq = (C51262Oq) defaultPresenceManager.A0x.get(userKey);
            ThreadKey threadKeyA00 = C51S.A00((C51S) C273418w.A0D(defaultPresenceManager.A0a), userKey);
            if (c51262Oq != null && threadKeyA00 != null && c51262Oq.A07.containsKey(threadKeyA00)) {
                c51262Oq.A00(threadKeyA00, null);
                DefaultPresenceManager.A0L(defaultPresenceManager, userKey);
            }
        }
        C0D8.A01(535040745, iA04);
    }

    public static void A03(Intent intent, Object obj) {
        ContactsMessengerUserMap contactsMessengerUserMap;
        int iA04 = C18P.A04(intent, -641875740);
        DefaultPresenceManager defaultPresenceManager = (DefaultPresenceManager) ((C62222rs) obj).A00;
        if (intent.hasExtra("extra_on_messenger_map") && (contactsMessengerUserMap = (ContactsMessengerUserMap) intent.getParcelableExtra("extra_on_messenger_map")) != null) {
            C4GG c4ggA0e = C18N.A0e(contactsMessengerUserMap.A00.keySet());
            boolean z = false;
            while (c4ggA0e.hasNext()) {
                UserKey userKey = (UserKey) c4ggA0e.next();
                DefaultPresenceManager.A03(defaultPresenceManager, userKey).A05 = TriState.valueOf(AnonymousClass001.A1U(contactsMessengerUserMap.A00.get(userKey)));
                DefaultPresenceManager.A0L(defaultPresenceManager, userKey);
                z = true;
            }
            if (z) {
                DefaultPresenceManager.A0N(defaultPresenceManager, false);
            }
        }
        C0D8.A01(-315905647, iA04);
    }

    public static void A04(Intent intent, Object obj) {
        int i;
        int iA04 = C18P.A04(intent, -1898226329);
        C52582Vs c52582Vs = (C52582Vs) ((C62222rs) obj).A00;
        if (c52582Vs.A04.isEmpty()) {
            i = 121910881;
        } else {
            ArrayList parcelableArrayListExtra = intent.getParcelableArrayListExtra("multiple_thread_keys");
            if (parcelableArrayListExtra != null) {
                Iterator itA0z = C18N.A0z(parcelableArrayListExtra);
                while (itA0z.hasNext()) {
                    ThreadKey threadKey = (ThreadKey) itA0z.next();
                    C24750yX.A0F(threadKey);
                    if (C52582Vs.A00(threadKey, c52582Vs)) {
                        ((C45E) C273418w.A0D(c52582Vs.A03)).AFz(threadKey, AbstractC93724aA.A00(277));
                    }
                }
            }
            i = 1345673267;
        }
        C0D8.A01(i, iA04);
    }

    public static void A05(Object obj) {
        C62222rs c62222rs = (C62222rs) obj;
        int iA00 = C0D8.A00(2008825972);
        if (!C18P.A1Q(66281)) {
            C1ZS c1zs = (C1ZS) c62222rs.A00;
            FbFragmentActivity fbFragmentActivityA0U = c1zs.A0U();
            C121635o5 c121635o5 = (C121635o5) c1zs.A0I.get();
            FbUserSession fbUserSession = c1zs.A0D;
            RunnableC121645o6 runnableC121645o6 = new RunnableC121645o6();
            runnableC121645o6.A02 = new WeakReference(fbFragmentActivityA0U);
            runnableC121645o6.A01 = c121635o5;
            runnableC121645o6.A00 = fbUserSession;
            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
            C1rN c1rN = (C1rN) c1zs.A0G.get();
            c1rN.A01.add(c1rN.A00.DDo(C0RG.A0C, C0RG.A01, runnableC121645o6, "maybeStartInterstitial"));
        }
        AbstractC272018e.A05(82416);
        C0D8.A01(-1108269165, iA00);
    }

    public static void A06(Object obj) {
        int iA00 = C0D8.A00(-249277665);
        C37001ik c37001ik = ((C36901iY) ((C62222rs) obj).A00).A01;
        if (c37001ik == null) {
            throw AnonymousClass001.A0P("setListener() was not called");
        }
        C36781iM c36781iM = c37001ik.A00.A09;
        synchronized (c36781iM) {
            if (AnonymousClass001.A1S(((C48Q) c36781iM).A00)) {
                c36781iM.AEA();
                c36781iM.A01 = null;
            }
            c36781iM.A00 = null;
            final C119795ko c119795ko = (C119795ko) C1C7.A04(c36781iM.A03, 49723);
            C18N.A14(c119795ko.A05).execute(new Runnable() { // from class: X.3WN
                public static final String __redex_internal_original_name = "InboxAdsFetcherWithUnitStore$1";

                @Override // java.lang.Runnable
                public void run() {
                    C119795ko c119795ko2 = c119795ko;
                    ImmutableList immutableList = C119795ko.A0D;
                    c119795ko2.A0C.A00();
                    ((C49Y) c119795ko2.A07.get()).Cus("com.facebook.orca.ACTION_MESSENGER_ADS_CHANGED");
                }
            });
        }
        C0D8.A01(-945157930, iA00);
    }

    public static void A07(Object obj) {
        int iA00 = C0D8.A00(-2005595826);
        MessagingConnectionBlackoutLogger messagingConnectionBlackoutLogger = (MessagingConnectionBlackoutLogger) ((C62222rs) obj).A00;
        boolean zA0R = MessagingConnectionBlackoutLogger.A00(messagingConnectionBlackoutLogger).A0R();
        String strA0J = MessagingConnectionBlackoutLogger.A00(messagingConnectionBlackoutLogger).A0J();
        if (messagingConnectionBlackoutLogger.A03 != zA0R || messagingConnectionBlackoutLogger.A01.compareTo(strA0J) != 0) {
            Iterator it = messagingConnectionBlackoutLogger.A0I.iterator();
            while (it.hasNext()) {
                int iA08 = C18P.A08(it);
                MessagingConnectionBlackoutLogger.A08(messagingConnectionBlackoutLogger, new C110735Hg(MessagingConnectionBlackoutLogger.A01(messagingConnectionBlackoutLogger, iA08), messagingConnectionBlackoutLogger, strA0J, iA08, zA0R), iA08);
            }
            messagingConnectionBlackoutLogger.A03 = zA0R;
            messagingConnectionBlackoutLogger.A01 = strA0J;
        }
        C0D8.A01(45811171, iA00);
    }

    public static void A08(Object obj) {
        NotificationControls notificationControls = (NotificationControls) ((C62222rs) obj).A00;
        synchronized (notificationControls) {
            if (notificationControls.A05) {
                C055401p c055401p = C055401p.A0C;
                if (c055401p != null) {
                    c055401p.A0F(null, AnonymousClass006.A00, 0L);
                }
            } else {
                C055401p c055401p2 = C055401p.A0C;
                if (c055401p2 != null && C0OP.A00().A00 != null) {
                    AbstractC24800yc.A00(c055401p2);
                    if (!c055401p2.A0E(0L, AnonymousClass006.A00, 1)) {
                        Toast.makeText(FbInjector.A00(), "Unable to start the Trace. Try again.", 0).show();
                    }
                }
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:232:0x01d7 A[Catch: all -> 0x0240, TryCatch #0 {all -> 0x0240, blocks: (B:224:0x01a6, B:226:0x01b4, B:228:0x01ba, B:239:0x01ec, B:230:0x01d3, B:232:0x01d7, B:234:0x01e1, B:236:0x01e5, B:251:0x020a, B:250:0x0207, B:252:0x020c, B:254:0x0214, B:255:0x021f, B:257:0x0223, B:260:0x022b, B:262:0x0239, B:263:0x023f, B:229:0x01d1), top: B:313:0x01a6 }] */
    /* JADX WARN: Removed duplicated region for block: B:252:0x020c A[Catch: all -> 0x0240, PHI: r3
      0x020c: PHI (r3v3 X.28E) = (r3v2 X.28E), (r3v2 X.28E), (r3v2 X.28E), (r3v4 X.28E), (r3v5 X.28E), (r3v2 X.28E) binds: [B:231:0x01d5, B:233:0x01df, B:235:0x01e3, B:250:0x0207, B:251:0x020a, B:247:0x01fd] A[DONT_GENERATE, DONT_INLINE], TryCatch #0 {all -> 0x0240, blocks: (B:224:0x01a6, B:226:0x01b4, B:228:0x01ba, B:239:0x01ec, B:230:0x01d3, B:232:0x01d7, B:234:0x01e1, B:236:0x01e5, B:251:0x020a, B:250:0x0207, B:252:0x020c, B:254:0x0214, B:255:0x021f, B:257:0x0223, B:260:0x022b, B:262:0x0239, B:263:0x023f, B:229:0x01d1), top: B:313:0x01a6 }] */
    /* JADX WARN: Removed duplicated region for block: B:254:0x0214 A[Catch: all -> 0x0240, TryCatch #0 {all -> 0x0240, blocks: (B:224:0x01a6, B:226:0x01b4, B:228:0x01ba, B:239:0x01ec, B:230:0x01d3, B:232:0x01d7, B:234:0x01e1, B:236:0x01e5, B:251:0x020a, B:250:0x0207, B:252:0x020c, B:254:0x0214, B:255:0x021f, B:257:0x0223, B:260:0x022b, B:262:0x0239, B:263:0x023f, B:229:0x01d1), top: B:313:0x01a6 }] */
    /* JADX WARN: Removed duplicated region for block: B:257:0x0223 A[Catch: all -> 0x0240, TryCatch #0 {all -> 0x0240, blocks: (B:224:0x01a6, B:226:0x01b4, B:228:0x01ba, B:239:0x01ec, B:230:0x01d3, B:232:0x01d7, B:234:0x01e1, B:236:0x01e5, B:251:0x020a, B:250:0x0207, B:252:0x020c, B:254:0x0214, B:255:0x021f, B:257:0x0223, B:260:0x022b, B:262:0x0239, B:263:0x023f, B:229:0x01d1), top: B:313:0x01a6 }] */
    /* JADX WARN: Removed duplicated region for block: B:262:0x0239 A[Catch: all -> 0x0240, TRY_ENTER, TryCatch #0 {all -> 0x0240, blocks: (B:224:0x01a6, B:226:0x01b4, B:228:0x01ba, B:239:0x01ec, B:230:0x01d3, B:232:0x01d7, B:234:0x01e1, B:236:0x01e5, B:251:0x020a, B:250:0x0207, B:252:0x020c, B:254:0x0214, B:255:0x021f, B:257:0x0223, B:260:0x022b, B:262:0x0239, B:263:0x023f, B:229:0x01d1), top: B:313:0x01a6 }] */
    @Override // p000X.InterfaceC09450Kv
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void CO9(Context context, final Intent intent, C0NL c0nl) {
        C055401p c055401p;
        int iA00;
        int i;
        Set setA0x;
        String stringExtra;
        C37161j3 c37161j3;
        int i2;
        EnumC114065Wr enumC114065Wr;
        Bundle bundleExtra;
        switch (this.f142$t) {
            case 0:
                iA00 = C0D8.A00(1956096189);
                final FbDataConnectionManager fbDataConnectionManager = (FbDataConnectionManager) this.A00;
                fbDataConnectionManager.A0E = null;
                ScheduledExecutorService scheduledExecutorService = (ScheduledExecutorService) fbDataConnectionManager.A08.get();
                final boolean zA0R = ((FbNetworkManager) fbDataConnectionManager.A07.get()).A0R();
                scheduledExecutorService.schedule(new Runnable(zA0R) { // from class: X.5Ht
                    public static final String __redex_internal_original_name = "FbDataConnectionManager$NetworkConnectivityChangeRunnable";
                    public boolean A00;

                    {
                        this.A00 = zA0R;
                    }

                    @Override // java.lang.Runnable
                    public void run() {
                        FbDataConnectionManager fbDataConnectionManager2 = this.A01;
                        if (((FbNetworkManager) fbDataConnectionManager2.A07.get()).A0R() == this.A00) {
                            FbDataConnectionManager.A01(fbDataConnectionManager2);
                        }
                    }
                }, 10000L, TimeUnit.MILLISECONDS);
                i = 1641797987;
                break;
            case 1:
                iA00 = C0D8.A00(-827501621);
                C59212ls c59212ls = (C59212ls) this.A00;
                c59212ls.A01(c59212ls.A08.A0A());
                i = 1814627523;
                break;
            case 2:
                A07(this);
                return;
            case 3:
                iA00 = C0D8.A00(-1153886511);
                C37001ik c37001ik = ((C36901iY) this.A00).A01;
                if (c37001ik == null) {
                    throw AnonymousClass001.A0P("setListener() was not called");
                }
                InboxAdsItemSupplierImplementation.A01(c37001ik.A00, false);
                i = 456423222;
                break;
            case 4:
                iA00 = C0D8.A00(904818784);
                C37001ik c37001ik2 = ((C36901iY) this.A00).A01;
                if (c37001ik2 == null) {
                    throw AnonymousClass001.A0P("setListener() was not called");
                }
                InboxAdsItemSupplierImplementation.A01(c37001ik2.A00, true);
                i = -1067822388;
                break;
            case 5:
                A06(this);
                return;
            case 6:
                A00(context, this);
                return;
            case 7:
                iA00 = C0D8.A00(-503507814);
                C471925q.A00((C471925q) this.A00);
                i = 2070897723;
                break;
            case 8:
                iA00 = C0D8.A00(557377212);
                C23I.A00((C23I) this.A00);
                i = 1866166630;
                break;
            case 9:
                iA00 = C0D8.A00(727422920);
                C24750yX.A0G(intent, 1);
                C37151j2 c37151j2 = (C37151j2) this.A00;
                intent.getAction();
                intent.getExtras();
                C02M.A07("threadsUpdatedReceiver action=%s", intent.getAction(), 1470674419);
                try {
                    Bundle bundleExtra2 = intent.getBundleExtra("broadcast_extras");
                    if (intent.hasExtra("multiple_thread_keys")) {
                        ArrayList parcelableArrayListExtra = intent.getParcelableArrayListExtra("multiple_thread_keys");
                        if (parcelableArrayListExtra == null) {
                            C273418w.A06(c37151j2.A04).DBI("ThreadListBroadcastReceiverManager_NoThreadsUpdated", AbstractC10760Rg.A0Z("null threadKeys from ", intent.getStringExtra("calling_class")));
                            setA0x = C18170lm.A00;
                            C28E c28e = C28E.A02;
                            if (bundleExtra2 != null) {
                            }
                        } else {
                            setA0x = AbstractC12100Xa.A0x(parcelableArrayListExtra);
                            C28E c28e2 = C28E.A02;
                            if (bundleExtra2 != null) {
                            }
                        }
                    } else {
                        setA0x = C18170lm.A00;
                        C28E c28e22 = C28E.A02;
                        if (bundleExtra2 != null) {
                            Serializable serializable = bundleExtra2.getSerializable("broadcast_cause");
                            if (!(serializable instanceof EnumC114065Wr) || (enumC114065Wr = (EnumC114065Wr) serializable) == null) {
                                stringExtra = intent.getStringExtra("calling_class");
                                if (stringExtra == null) {
                                    C273418w.A06(c37151j2.A04).DBI("ThreadListBroadcastReceiverManager_NullCallingClass", "handleThreadUpdateIntent: calling class is null");
                                }
                                c37161j3 = c37151j2.A01;
                                if (c37161j3 != null) {
                                    throw AnonymousClass001.A0P("setListener() was not called");
                                }
                                String action = intent.getAction();
                                if (stringExtra == null) {
                                    stringExtra = "calling_class_unknown";
                                }
                                c37161j3.A00(c28e22, action, stringExtra, setA0x);
                                i2 = 551589152;
                                C02M.A00(i2);
                                i = -1197981620;
                                break;
                            } else {
                                int iOrdinal = enumC114065Wr.ordinal();
                                if (iOrdinal == 1 || iOrdinal == 2) {
                                    c28e22 = C28E.A06;
                                } else if (iOrdinal != 8) {
                                    if (iOrdinal == 6) {
                                        i2 = 1328238184;
                                    } else if (iOrdinal == 10) {
                                        i2 = -241839382;
                                    }
                                    C02M.A00(i2);
                                    i = -1197981620;
                                } else {
                                    c28e22 = C28E.A04;
                                }
                                stringExtra = intent.getStringExtra("calling_class");
                                if (stringExtra == null) {
                                }
                                c37161j3 = c37151j2.A01;
                                if (c37161j3 != null) {
                                }
                            }
                        }
                    }
                } catch (Throwable th) {
                    C02M.A00(677048583);
                    throw th;
                }
                break;
            case 10:
                iA00 = C0D8.A00(-581941920);
                ((Function0) this.A00).invoke();
                i = -514703515;
                break;
            case 11:
                iA00 = C18P.A04(intent, 1869085328);
                Parcelable parcelableExtra = intent.getParcelableExtra("multi_select_bulk_actions_config");
                Function1 function1 = (Function1) this.A00;
                if (parcelableExtra == null) {
                    IllegalStateException illegalStateExceptionA0O = AnonymousClass001.A0O();
                    C0D8.A01(1975533802, iA00);
                    throw illegalStateExceptionA0O;
                }
                function1.invoke(parcelableExtra);
                i = 275118820;
                break;
            case 12:
                iA00 = C0D8.A00(-1796574456);
                C24750yX.A0G(intent, 1);
                C52582Vs c52582Vs = (C52582Vs) this.A00;
                if (!c52582Vs.A04.isEmpty()) {
                    ArrayList parcelableArrayListExtra2 = intent.getParcelableArrayListExtra("multiple_thread_keys");
                    if (parcelableArrayListExtra2 != null) {
                        Iterator it = parcelableArrayListExtra2.iterator();
                        C24750yX.A0C(it);
                        while (it.hasNext()) {
                            ThreadKey threadKey = (ThreadKey) it.next();
                            if (threadKey == null) {
                                C24750yX.A08();
                                throw C0RU.createAndThrow();
                            }
                            if (C52582Vs.A00(threadKey, c52582Vs) && ((bundleExtra = intent.getBundleExtra("broadcast_extras")) == null || bundleExtra.getBoolean("com.facebook.orca.ACTION_CLEAR_NOTIFICATION"))) {
                                ((C45E) c52582Vs.A03.A00.get()).AFz(threadKey, "ReadLocally");
                            }
                        }
                    }
                    i = -305110798;
                    break;
                } else {
                    i = -1805276172;
                    break;
                }
                break;
            case 13:
                A04(intent, this);
                return;
            case 14:
                iA00 = C0D8.A00(1846558192);
                L7B l7b = C1XD.A00;
                C1XD c1xd = new C1XD((C4GJ) C273418w.A0D(((C2R4) this.A00).A01));
                InterfaceExecutorC879147r interfaceExecutorC879147rA0I = C18O.A0I(c1xd);
                MailboxFutureImpl mailboxFutureImplA04 = AbstractC62092re.A04(interfaceExecutorC879147rA0I);
                C18P.A19(mailboxFutureImplA04, interfaceExecutorC879147rA0I, new C187678sK(c1xd, mailboxFutureImplA04, 4));
                i = 1665754191;
                break;
            case 15:
                A05(this);
                return;
            case 16:
                iA00 = C0D8.A00(1868716195);
                C34231dc c34231dc = (C34231dc) this.A00;
                C34231dc.A08(intent, c34231dc);
                c34231dc.A0Y.DAj();
                i = -569227598;
                break;
            case 17:
                A01(intent, this);
                return;
            case 18:
                A02(intent, this);
                return;
            case 19:
                iA00 = C18P.A04(intent, 663449252);
                DefaultPresenceManager.A09(intent, (DefaultPresenceManager) this.A00);
                i = 1899372403;
                break;
            case 20:
                A03(intent, this);
                return;
            case 21:
                A08(this);
                return;
            case 22:
                NotificationControls notificationControls = (NotificationControls) this.A00;
                synchronized (notificationControls) {
                    if (notificationControls.A05 && (c055401p = C055401p.A0C) != null) {
                        c055401p.A0F(null, AnonymousClass006.A00, 0L);
                    }
                }
                return;
            case 23:
                iA00 = C0D8.A00(913479540);
                if (AbstractC58222jC.A01(intent.getIntExtra("event", AbstractC58222jC.A00(C0RG.A0N))) == C0RG.A01) {
                    C37181j5 c37181j5 = ((C37171j4) this.A00).A02;
                    if (c37181j5 == null) {
                        throw AnonymousClass001.A0R("setListener() was not called");
                    }
                    C37141j1 c37141j1 = c37181j5.A00;
                    Set set = C37141j1.A07;
                    c37141j1.A04.COe(C28E.A02, "MqttChannelStateBroadcastReceiverManager");
                }
                i = -2056575982;
                break;
            default:
                C53992an c53992an = (C53992an) this.A00;
                synchronized (c53992an) {
                    LinkedList linkedList = c53992an.A00;
                    Iterator it2 = linkedList.iterator();
                    while (it2.hasNext()) {
                        if (((C53902ae) ((WeakReference) it2.next()).get()) == null) {
                            it2.remove();
                        }
                    }
                    if (!linkedList.isEmpty()) {
                        final ImmutableList immutableListCopyOf = ImmutableList.copyOf((Collection) linkedList);
                        ((Handler) C2IO.A01.getValue()).post(new Runnable() { // from class: X.5Kz
                            public static final String __redex_internal_original_name = "UserInfoUpdatedBroadcaster$$ExternalSyntheticLambda0";

                            @Override // java.lang.Runnable
                            public final void run() {
                                ImmutableList immutableList = immutableListCopyOf;
                                Intent intent2 = intent;
                                C4GG it3 = immutableList.iterator();
                                while (it3.hasNext()) {
                                    C53902ae c53902ae = (C53902ae) ((Reference) it3.next()).get();
                                    if (c53902ae != null) {
                                        C53472Zx.A00(intent2, c53902ae.A00);
                                    }
                                }
                            }
                        });
                    }
                }
                return;
        }
        C0D8.A01(i, iA00);
    }
}
