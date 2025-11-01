package p000X;

import android.content.Context;
import android.content.Intent;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.common.network.FbNetworkManager;
import com.facebook.graphql.executor.OfflineMutationsManager;
import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.messaging.model.threads.ThreadSummary;
import com.facebook.messaging.search.lists.model.FTSMessageIndexProgress;
import com.facebook.quicklog.QuickPerformanceLogger;
import dalvik.annotation.optimization.NeverInline;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.concurrent.Executor;

/* renamed from: X.2vI */
/* loaded from: classes2.dex */
public final class C2vI implements InterfaceC09450Kv {

    /* renamed from: $t */
    public final int f262$t;
    public final Object A00;
    public final Object A01;

    @NeverInline
    public C2vI(Object obj, Object obj2, int i) {
        this.f262$t = i;
        this.A00 = obj2;
        this.A01 = obj;
    }

    /* JADX WARN: Removed duplicated region for block: B:115:0x0014  */
    /* JADX WARN: Removed duplicated region for block: B:131:0x0067  */
    @Override // p000X.InterfaceC09450Kv
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void CO9(final Context context, Intent intent, C0NL c0nl) {
        int iA00;
        int i;
        C1Z9 c1z9;
        switch (this.f262$t) {
            case 0:
                iA00 = C0D8.A00(-1131196321);
                OfflineMutationsManager offlineMutationsManager = (OfflineMutationsManager) this.A00;
                if (offlineMutationsManager.A04.A0R()) {
                    C18N.A14(offlineMutationsManager.A07).execute(new Runnable() { // from class: X.3Xk
                        public static final String __redex_internal_original_name = "OfflineMutationsManager$1$1";

                        @Override // java.lang.Runnable
                        public void run() {
                            C2vI c2vI = this;
                            ((OfflineMutationsManager) c2vI.A00).A06.A03((FbUserSession) c2vI.A01, C0RG.A01);
                        }
                    });
                }
                i = -1641951599;
                C0D8.A01(i, iA00);
                return;
            case 1:
                iA00 = C0D8.A00(-632391331);
                C1T5 c1t5 = (C1T5) this.A01;
                boolean zA07 = FbNetworkManager.A07(c1t5.A05.A00);
                FbUserSession fbUserSession = (FbUserSession) this.A00;
                if (zA07) {
                    C1T5.A06(fbUserSession, c1t5);
                } else {
                    c1t5.A0C(fbUserSession);
                }
                i = -1739029187;
                C0D8.A01(i, iA00);
                return;
            case 2:
                iA00 = C0D8.A00(877644099);
                final C1W8 c1w8 = (C1W8) this.A01;
                C0M4 c0m4 = c1w8.A09.A00;
                boolean zA072 = FbNetworkManager.A07(c0m4);
                String strA0J = ((FbNetworkManager) c0m4.get()).A0J();
                if (c1w8.A02 != zA072 || c1w8.A00.compareTo(strA0J) != 0) {
                    Executor executorA0E = C273418w.A0E(c1w8.A08);
                    final FbUserSession fbUserSession2 = (FbUserSession) this.A00;
                    executorA0E.execute(new Runnable() { // from class: X.5Hp
                        public static final String __redex_internal_original_name = "ConnectionBannerLogger$registerNetworkListener$1$onReceive$1";

                        @Override // java.lang.Runnable
                        public final void run() {
                            C1W8 c1w82 = c1w8;
                            Iterator itA0v = C18O.A0v(c1w82.A0D);
                            while (itA0v.hasNext()) {
                                int iA08 = C18P.A08(itA0v);
                                if (C1W8.A02(c1w82).isMarkerOn(729362838, iA08)) {
                                    C1W8.A01(c1w82, iA08);
                                    BSh bShA01 = C1W8.A01(c1w82, iA08);
                                    int i2 = bShA01.A00 + 1;
                                    bShA01.A00 = i2;
                                    if (i2 <= 3) {
                                        QuickPerformanceLogger quickPerformanceLoggerA02 = C1W8.A02(c1w82);
                                        StringBuilder sbA0k = AnonymousClass001.A0k();
                                        sbA0k.append("network_");
                                        C0M4 c0m42 = c1w82.A09.A00;
                                        sbA0k.append(FbNetworkManager.A07(c0m42) ? "connected" : "disconnected");
                                        sbA0k.append('_');
                                        quickPerformanceLoggerA02.markerPoint(729362838, iA08, AbstractC93734aB.A1A(sbA0k, bShA01.A00));
                                        C1W8.A02(c1w82).markerAnnotate(729362838, iA08, AbstractC10760Rg.A0V("network_state_", bShA01.A00), FbNetworkManager.A07(c0m42) ? "connected" : "disconnected");
                                        C1W8.A02(c1w82).markerAnnotate(729362838, iA08, AbstractC10760Rg.A0V("network_type_", bShA01.A00), ((FbNetworkManager) c0m42.get()).A0H());
                                    }
                                }
                            }
                        }
                    });
                    c1w8.A02 = zA072;
                    c1w8.A00 = strA0J;
                }
                i = 1247005897;
                C0D8.A01(i, iA00);
                return;
            case 3:
                iA00 = C0D8.A00(800016002);
                C31461Sv c31461Sv = (C31461Sv) this.A01;
                boolean zA073 = FbNetworkManager.A07(c31461Sv.A0C.A00);
                if (c31461Sv.A03 != zA073) {
                    c31461Sv.A03 = zA073;
                    if (zA073) {
                        FbUserSession fbUserSession3 = (FbUserSession) this.A00;
                        synchronized (c31461Sv) {
                            C24750yX.A0G(fbUserSession3, 0);
                            if (c31461Sv.A04) {
                                C31461Sv.A01(fbUserSession3, c31461Sv, "network_connected");
                            }
                        }
                    } else {
                        synchronized (c31461Sv) {
                            boolean z = c31461Sv.A04;
                            boolean z2 = c31461Sv.A05;
                            if (z && z2) {
                                C31461Sv.A00(c31461Sv).markerPoint(729359638, "on_network_disconnected");
                                C31461Sv.A02(c31461Sv, "network_disconnected");
                            }
                        }
                    }
                }
                i = -1489744018;
                C0D8.A01(i, iA00);
                return;
            case 4:
                iA00 = C0D8.A00(1023723464);
                intent.getAction();
                C472025r.A02((FbUserSession) this.A01, (C472025r) this.A00, "connectivity_changed_broadcast");
                i = 1271710127;
                C0D8.A01(i, iA00);
                return;
            case 5:
                iA00 = C0D8.A00(670669278);
                C24750yX.A0G(intent, 1);
                AnonymousClass473 anonymousClass473 = (AnonymousClass473) this.A00;
                C37151j2 c37151j2 = (C37151j2) this.A01;
                C36611i3 c36611i3 = (C36611i3) AbstractC29061Hl.A05(c37151j2.A02.A00.A00, anonymousClass473, 16671);
                ArrayList parcelableArrayListExtra = intent.getParcelableArrayListExtra("multiple_thread_keys");
                C0SN c0sn = new C0SN(0);
                if (parcelableArrayListExtra == null) {
                    C273418w.A06(c37151j2.A04).DBI("ThreadListBroadcastReceiverManager_NoThreadsUpdated", "null threadKeys");
                    i = 1431205203;
                } else {
                    Iterator it = parcelableArrayListExtra.iterator();
                    while (it.hasNext()) {
                        ThreadKey threadKey = (ThreadKey) it.next();
                        ThreadSummary threadSummaryA05 = c36611i3.A05(threadKey);
                        if (threadSummaryA05 != null && threadSummaryA05.A0c != EnumC28011By.A0Q) {
                            C24750yX.A0F(threadKey);
                            c0sn.add(threadKey);
                        }
                    }
                    if (!c0sn.isEmpty()) {
                        String stringExtra = intent.getStringExtra("calling_class");
                        if (stringExtra == null) {
                            C273418w.A06(c37151j2.A04).DBI("ThreadListBroadcastReceiverManager_NullCallingClass", "onReceive: calling class is null");
                        }
                        C37161j3 c37161j3 = c37151j2.A01;
                        if (c37161j3 == null) {
                            throw AnonymousClass001.A0P("setListener() was not called");
                        }
                        String action = intent.getAction();
                        C28E c28e = C28E.A02;
                        if (stringExtra == null) {
                            stringExtra = "calling_class_unknown";
                        }
                        c37161j3.A00(c28e, action, stringExtra, c0sn);
                    }
                    i = 881793696;
                }
                C0D8.A01(i, iA00);
                return;
            case 6:
                iA00 = C0D8.A00(-564878015);
                C2UB.A01((FbUserSession) this.A00, (C2UB) this.A01);
                i = -1127430675;
                C0D8.A01(i, iA00);
                return;
            case 7:
                iA00 = C0D8.A00(119019581);
                C2UB.A01((FbUserSession) this.A00, (C2UB) this.A01);
                i = 1459381021;
                C0D8.A01(i, iA00);
                return;
            case 8:
                iA00 = C0D8.A00(389736599);
                C41331rM.A08(((C1ZS) this.A00).A0D, new InterfaceC75823dg() { // from class: X.5pI
                    @Override // p000X.InterfaceC75823dg
                    public final void Bwh(FTSMessageIndexProgress fTSMessageIndexProgress) {
                        C2vI c2vI = this;
                        C24750yX.A0G(fTSMessageIndexProgress, 0);
                        int i2 = fTSMessageIndexProgress.A01;
                        if (i2 == 0 || i2 > fTSMessageIndexProgress.A00) {
                            AbstractC123785sD.A00(((C1ZS) c2vI.A00).A0D);
                        }
                    }
                });
                i = 2012868690;
                C0D8.A01(i, iA00);
                return;
            case 9:
                C1Z9.A06((C1Z9) this.A00, true);
                return;
            case 10:
                c1z9 = (C1Z9) this.A00;
                if (!"com.facebook.rti.mqtt.intent.ACTION_WAKEUP".equals(intent.getAction())) {
                    return;
                }
                C1Z9.A04(c1z9, "onWakeupBroadcast");
                if (C1Z9.A08(c1z9)) {
                    C1Z9.A02(c1z9);
                    return;
                } else if (intent.hasExtra("EXPIRED_SESSION")) {
                    intent.getLongExtra("EXPIRED_SESSION", 0L);
                    C36331ha.A00((C36331ha) c1z9.A08.get());
                    return;
                } else {
                    intent.getBooleanExtra("EXTRA_SKIP_PING", false);
                    C1Z9.A05(c1z9, intent.getBooleanExtra("EXTRA_FORCE_KICK", false) ? "onWakeupBroadcastWithForceKick" : "onWakeupBroadcast");
                    return;
                }
            case 11:
                C1Z9 c1z92 = (C1Z9) this.A00;
                c1z92.A08.get();
                if (C1Z9.A08(c1z92)) {
                    C1Z9.A05(c1z92, "onForceRebindBroadcast");
                    return;
                }
                return;
            default:
                c1z9 = (C1Z9) this.A00;
                C1Z9.A04(c1z9, "onWakeupBroadcast");
                if (C1Z9.A08(c1z9)) {
                }
                break;
        }
    }
}
