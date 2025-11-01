package p000X;

import android.app.Activity;
import android.app.KeyguardManager;
import android.app.Notification;
import android.app.NotificationChannel;
import android.app.NotificationManager;
import android.content.ComponentCallbacks2;
import android.content.Context;
import android.os.Build;
import android.os.PowerManager;
import android.provider.Settings;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.base.activity.FbFragmentActivity;
import com.facebook.inject.FbInjector;
import com.facebook.messaging.analytics.perf.events.events.BubblesToggleThread;
import com.facebook.messaging.model.messages.Message;
import com.facebook.messaging.model.threadkey.ThreadKey;
import com.google.common.collect.ImmutableList;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.ScheduledFuture;
import java.util.concurrent.atomic.AtomicInteger;
import redex.C$StoreFenceHelper;

/* renamed from: X.5RF */
/* loaded from: classes4.dex */
public final class C5RF {
    public C46763MOt A00;
    public MSL A01;
    public ScheduledFuture A02;
    public final C273418w A03;
    public final C273418w A04;
    public final C273418w A05;
    public final C273418w A06;
    public final C273418w A07;
    public final C273418w A08;
    public final C273418w A09;
    public final C273418w A0A;
    public final C273418w A0B;
    public final InterfaceC50553OYf A0C;
    public final InterfaceC50553OYf A0D;
    public final Context A0E;
    public final C0M4 A0F;

    public C5RF() {
        C18U c18u = FbInjector.A00;
        C24750yX.A0C(c18u);
        this.A0F = c18u;
        Context contextA00 = FbInjector.A02 == null ? FbInjector.A00() : FbInjector.A02;
        C24750yX.A0C(contextA00);
        this.A03 = C273318u.A01(contextA00, 67037);
        this.A0B = C273518x.A00(16426);
        this.A0A = C273518x.A00(100507);
        this.A04 = C273518x.A00(82835);
        Context contextA002 = FbInjector.A02 == null ? FbInjector.A00() : FbInjector.A02;
        C24750yX.A0C(contextA002);
        this.A0E = contextA002;
        this.A05 = C27791Ba.A00(contextA002, 131201);
        this.A09 = C27791Ba.A00(contextA002, 131204);
        this.A08 = C27791Ba.A00(contextA002, 131210);
        this.A07 = C273518x.A00(66918);
        this.A06 = C273518x.A00(100476);
        C31701Wa c31701Wa = new C31701Wa();
        c31701Wa.A03(5L);
        this.A0C = c31701Wa.A02();
        C31701Wa c31701Wa2 = new C31701Wa();
        c31701Wa2.A03(16L);
        c31701Wa2.A06(new C4LO() { // from class: X.5RJ
            @Override // p000X.C4LO
            public void CP2(C54772cK c54772cK) {
                c54772cK.getKey();
            }
        });
        this.A0D = c31701Wa2.A02();
    }

    public static final C46763MOt A00(C5RF c5rf) {
        C46763MOt c46763MOt = c5rf.A00;
        if (c46763MOt != null) {
            return c46763MOt;
        }
        C47687MmX c47687MmX = (C47687MmX) C1Y5.A00("com_facebook_messaging_bubbles_plugins_interfaces_statelistener_BubblesStateListenerInterfaceSpec", "All", C18N.A1Z());
        C46763MOt c46763MOt2 = new C46763MOt();
        c46763MOt2.A00 = c47687MmX;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        c5rf.A00 = c46763MOt2;
        return c46763MOt2;
    }

    public static void A01(Notification notification, C0Ma c0Ma, FbUserSession fbUserSession, Message message, ThreadKey threadKey) {
        String str = message.A1f;
        c0Ma.A0C("message_id", str);
        c0Ma.A09(C112495Pa.A00(fbUserSession, threadKey, str), "thread");
        c0Ma.A00.A5g("push_notification_receive_time", Double.valueOf(notification.when));
        c0Ma.A0B("bubbles_affected_count", 1L);
    }

    private final void A02(Notification notification, FbUserSession fbUserSession, Message message, ThreadKey threadKey) {
        threadKey.A0z();
        C4IA.A02(message);
        C112495Pa c112495Pa = (C112495Pa) C273418w.A0D(this.A04);
        C56332fO c56332fOA05 = C56332fO.A05(AbstractC93754aD.A0K());
        if (C0JZ.A00(c56332fOA05)) {
            A01(notification, c56332fOA05, fbUserSession, message, threadKey);
            C112495Pa.A04(c56332fOA05, c112495Pa, "message_notification_received", 12);
        }
    }

    public static final void A03(FbUserSession fbUserSession, MSL msl, C5RF c5rf) {
        InterfaceC50542OXs interfaceC50542OXs;
        ThreadKey threadKey = msl.A01;
        threadKey.A0z();
        C112495Pa c112495Pa = (C112495Pa) C273418w.A0D(c5rf.A04);
        C24750yX.A0G(fbUserSession, 0);
        C56332fO c56332fOA05 = C56332fO.A05(AbstractC93754aD.A0K());
        if (C0JZ.A00(c56332fOA05)) {
            C112495Pa.A03(c56332fOA05, fbUserSession, threadKey);
            C112495Pa.A04(c56332fOA05, c112495Pa, null, 2);
        }
        C46763MOt c46763MOtA00 = A00(c5rf);
        ThreadKey threadKey2 = msl.A01;
        C2N6.A07(threadKey2, "threadKey");
        WeakReference weakReference = msl.A02;
        C2N6.A07(threadKey2, "threadKey");
        C48016Ms9 c48016Ms9 = c46763MOtA00.A00.A00;
        AtomicInteger atomicIntegerA15 = C18N.A15();
        C1YE c1ye = c48016Ms9.A01;
        c1ye.A05("messaging.bubbles.statelistener.BubblesStateListenerInterfaceSpec", "onBubbleCollapsed");
        try {
            if (C48016Ms9.A00(c48016Ms9)) {
                atomicIntegerA15.getAndIncrement();
                c1ye.A04(AbstractC44809L6o.A00(464), "onBubbleCollapsed");
                ComponentCallbacks2 componentCallbacks2 = null;
                try {
                    if (weakReference != null) {
                        try {
                            componentCallbacks2 = (Activity) weakReference.get();
                        } catch (Exception e) {
                            throw e;
                        }
                    }
                    if ((componentCallbacks2 instanceof InterfaceC50542OXs) && (interfaceC50542OXs = (InterfaceC50542OXs) componentCallbacks2) != null) {
                        interfaceC50542OXs.CZa();
                    }
                    C18P.A18(c1ye);
                } catch (Throwable th) {
                    C18P.A18(c1ye);
                    throw th;
                }
            }
        } finally {
            c1ye.A00();
        }
    }

    public static final void A04(FbUserSession fbUserSession, MSL msl, C5RF c5rf, String str) {
        InterfaceC50553OYf interfaceC50553OYf = c5rf.A0C;
        ThreadKey threadKey = msl.A01;
        interfaceC50553OYf.BUV(threadKey.A0z());
        threadKey.A0z();
        C112495Pa c112495Pa = (C112495Pa) C273418w.A0D(c5rf.A04);
        C56332fO c56332fOA05 = C56332fO.A05(C18P.A0J(fbUserSession));
        if (C0JZ.A00(c56332fOA05)) {
            C112495Pa.A03(c56332fOA05, fbUserSession, threadKey);
            C112495Pa.A04(c56332fOA05, c112495Pa, str, 3);
        }
        MSL msl2 = c5rf.A01;
        if (msl2 == null || msl.A00 != msl2.A00) {
            return;
        }
        A06(c5rf);
        c5rf.A01 = null;
    }

    public static final void A05(FbUserSession fbUserSession, C5RF c5rf, ThreadKey threadKey, String str) {
        Object obj = c5rf.A0F.get();
        C24750yX.A0C(obj);
        C25W.A00(fbUserSession, (Context) obj);
        boolean zA00 = C126565xc.A00(threadKey, (C126565xc) AbstractC272018e.A05(100098));
        BubblesToggleThread bubblesToggleThread = new BubblesToggleThread(C18O.A03(threadKey));
        bubblesToggleThread.A00 = threadKey;
        bubblesToggleThread.A01 = str;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        C140056gy c140056gyA00 = AbstractC141026ih.A00();
        c140056gyA00.A0C = threadKey.A06.name();
        c140056gyA00.A09 = "bubbles";
        c140056gyA00.A0K = zA00;
        C25W.A01(c140056gyA00, bubblesToggleThread);
    }

    public static final void A06(C5RF c5rf) {
        ScheduledFuture scheduledFuture = c5rf.A02;
        if (scheduledFuture != null) {
            scheduledFuture.cancel(false);
            c5rf.A02 = null;
        }
    }

    public final ImmutableList A07() {
        String conversationId;
        List listA0w;
        if (Build.VERSION.SDK_INT < 30) {
            return C18N.A0c();
        }
        List<NotificationChannel> notificationChannels = ((NotificationManager) C273418w.A0D(this.A08)).getNotificationChannels();
        C24750yX.A0C(notificationChannels);
        ArrayList arrayListA0t = AnonymousClass001.A0t();
        for (NotificationChannel notificationChannel : notificationChannels) {
            if (notificationChannel.canBubble() && (conversationId = notificationChannel.getConversationId()) != null && (listA0w = C18O.A0w(AbstractC18140lj.A0Y(conversationId, "thread_shortcut_", ""), ":", 0)) != null) {
                arrayListA0t.add(C18N.A17(AbstractC12100Xa.A0U(listA0w), listA0w.size() == 3 ? listA0w.get(1) : AbstractC12100Xa.A0W(listA0w)));
            }
        }
        return AbstractC07670Bu.A00(arrayListA0t);
    }

    public final void A08(Notification notification, FbUserSession fbUserSession, Message message) {
        ThreadKey threadKey;
        C0M4 c0m4 = this.A03.A00;
        if (((C48202Ak) c0m4.get()).A01() && Settings.Global.getInt(((C48202Ak) c0m4.get()).A00.getContentResolver(), "notification_bubbles", 0) == 1 && (threadKey = message.A0V) != null) {
            InterfaceC50553OYf interfaceC50553OYf = this.A0C;
            MSL msl = (MSL) interfaceC50553OYf.AsH(threadKey.A0z());
            if (msl != null) {
                if (notification.getBubbleMetadata() == null) {
                    ((C5RE) C273418w.A0D(this.A06)).A00(fbUserSession, null, "notifyNewMessageNotificationSubmitted", null, null, "removing bubble");
                    A04(fbUserSession, msl, this, null);
                    return;
                } else {
                    if (!((KeyguardManager) C273418w.A0D(this.A05)).inKeyguardRestrictedInputMode() && ((PowerManager) C273418w.A0D(this.A09)).isInteractive() && this.A01 == null) {
                        A02(notification, fbUserSession, message, threadKey);
                        return;
                    }
                    return;
                }
            }
            if (((C113995Wk) C273418w.A0D(this.A0A)).A02(notification)) {
                String strA0z = threadKey.A0z();
                MSL msl2 = new MSL();
                msl2.A00 = -1;
                msl2.A01 = threadKey;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                interfaceC50553OYf.Cju(strA0z, msl2);
                threadKey.A0z();
                C4IA.A02(message);
                C112495Pa c112495Pa = (C112495Pa) C273418w.A0D(this.A04);
                C56332fO c56332fOA05 = C56332fO.A05(AbstractC93754aD.A0K());
                if (C0JZ.A00(c56332fOA05)) {
                    A01(notification, c56332fOA05, fbUserSession, message, threadKey);
                    C112495Pa.A04(c56332fOA05, c112495Pa, "message_notification_received", 5);
                }
                C48016Ms9 c48016Ms9 = A00(this).A00.A00;
                C1Y5.A04.getAndIncrement();
                C1YE c1ye = c48016Ms9.A01;
                c1ye.A05("messaging.bubbles.statelistener.BubblesStateListenerInterfaceSpec", "onBubblePopped");
                c1ye.A00();
                if (this.A01 == null) {
                    A02(notification, fbUserSession, message, threadKey);
                }
                this.A0D.BUV(threadKey.A0z());
            }
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void A09(FbUserSession fbUserSession, FbFragmentActivity fbFragmentActivity) {
        MSL msl;
        C24750yX.A0G(fbUserSession, 1);
        if (((C48202Ak) C273418w.A0D(this.A03)).A01() && AbstractC40721qH.A00(fbFragmentActivity)) {
            int taskId = fbFragmentActivity.getTaskId();
            if (taskId == -1) {
                C18960nH.A0O("BubblesStateManager", "Unable to get task id from %s.", AnonymousClass001.A0X(fbFragmentActivity));
                return;
            }
            if (!(fbFragmentActivity instanceof C4CF)) {
                Iterator itA0u = C18O.A0u(this.A0C.AA9());
                while (itA0u.hasNext()) {
                    msl = (MSL) itA0u.next();
                    if (msl.A00 == taskId) {
                    }
                }
                return;
            }
            ThreadKey threadKeyAi0 = ((C4CF) fbFragmentActivity).Ai0();
            if (threadKeyAi0 == null) {
                throw AnonymousClass001.A0P("ThreadKey cannot be null here. Otherwise we don't know which thread each bubble is hosting.");
            }
            InterfaceC50553OYf interfaceC50553OYf = this.A0C;
            msl = (MSL) interfaceC50553OYf.AsH(threadKeyAi0.A0z());
            if (msl == null) {
                msl = new MSL();
                msl.A00 = -1;
                msl.A01 = threadKeyAi0;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                interfaceC50553OYf.Cju(threadKeyAi0.A0z(), msl);
                ThreadKey threadKey = msl.A01;
                threadKey.A0z();
                C112495Pa c112495Pa = (C112495Pa) C273418w.A0D(this.A04);
                C56332fO c56332fOA05 = C56332fO.A05(AbstractC93754aD.A0K());
                if (C0JZ.A00(c56332fOA05)) {
                    C112495Pa.A03(c56332fOA05, fbUserSession, threadKey);
                    C112495Pa.A04(c56332fOA05, c112495Pa, null, 5);
                }
                C46763MOt c46763MOtA00 = A00(this);
                ThreadKey threadKey2 = msl.A01;
                C2N6.A07(threadKey2, "threadKey");
                C2N6.A07(threadKey2, "threadKey");
                C48016Ms9 c48016Ms9 = c46763MOtA00.A00.A00;
                C1Y5.A04.getAndIncrement();
                C1YE c1ye = c48016Ms9.A01;
                c1ye.A05("messaging.bubbles.statelistener.BubblesStateListenerInterfaceSpec", "onBubblePopped");
                c1ye.A00();
            }
            msl.A00 = taskId;
            fbFragmentActivity.A5G(new LWF(fbUserSession, msl, this));
        }
    }

    public final void A0A(FbUserSession fbUserSession, ThreadKey threadKey) {
        C24750yX.A0G(fbUserSession, 0);
        if (((C48202Ak) C273418w.A0D(this.A03)).A01()) {
            MSL msl = (MSL) this.A0C.AsH(threadKey.A0z());
            if (msl != null) {
                A04(fbUserSession, msl, this, null);
            }
            this.A0D.Cju(threadKey.A0z(), threadKey);
            threadKey.A0z();
        }
    }

    public final boolean A0B(FbUserSession fbUserSession, ThreadKey threadKey) {
        C24750yX.A0G(fbUserSession, 0);
        MSL msl = this.A01;
        boolean zAreEqual = C24750yX.areEqual(msl != null ? msl.A01 : null, threadKey);
        ((C5RE) this.A06.A00.get()).A00(fbUserSession, null, "isBubbleExpanded", null, null, AbstractC10760Rg.A1D("Bubble expanded = ", zAreEqual));
        return zAreEqual;
    }
}
