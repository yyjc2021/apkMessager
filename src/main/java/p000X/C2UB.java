package p000X;

import android.content.Context;
import android.content.Intent;
import android.net.ConnectivityManager;
import android.net.Network;
import android.os.Build;
import android.os.PowerManager;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.common.network.FbNetworkManager;
import com.facebook.common.stringformat.StringFormatUtil;
import com.facebook.endtoend.EndToEnd;
import com.facebook.inject.FbInjector;
import com.facebook.messaging.analytics.perf.efficiency.MessagingStateChangePerformanceLogger;
import com.facebook.messaging.tincan.tincanoverwamsys.plugins.dozemode.dozemode.AdvancedCryptoTransportDozeModeHandlerImplementation;
import com.facebook.messaging.tincan.tincanoverwamsys.plugins.networkblocked.networkblocked.AdvancedCryptoTransportNetworkBlockedHandlerImplementation;
import com.facebook.mobileconfig.factory.MobileConfigUnsafeContext;
import com.facebook.msys.config.infranosqlite.MsysInfraNoSqliteObjectHolder;
import com.facebook.msys.mca.MailboxFutureImpl;
import com.facebook.msys.mcd.MqttNetworkSessionPlugin;
import com.facebook.msys.mci.Execution;
import com.facebook.msys.mci.NetworkSession;
import com.facebook.systrace.Systrace;
import com.facebookpay.offsite.models.message.OffsiteInitAvailabilityRequestKt;
import java.util.concurrent.Executor;
import java.util.concurrent.atomic.AtomicInteger;
import redex.C$StoreFenceHelper;

/* renamed from: X.2UB */
/* loaded from: classes2.dex */
public final class C2UB {
    public final Context A00;
    public final C273418w A01;
    public final C273418w A02;
    public final C273418w A03;
    public final C273418w A04;
    public final C273418w A05;
    public final C273418w A06;
    public final C273418w A07;
    public final C273418w A08;
    public final C273418w A09;
    public final C273418w A0A;
    public final C273418w A0B;
    public final Context A0C;
    public volatile ConnectivityManager.NetworkCallback A0D;
    public volatile C4EB A0E;
    public volatile C4EB A0F;
    public volatile C4EB A0G;

    public C2UB() {
        Context contextA00 = FbInjector.A02 == null ? FbInjector.A00() : FbInjector.A02;
        C24750yX.A0C(contextA00);
        this.A00 = contextA00;
        Context contextA002 = FbInjector.A02 == null ? FbInjector.A00() : FbInjector.A02;
        C24750yX.A0C(contextA002);
        this.A0C = contextA002;
        this.A04 = C27791Ba.A00(contextA002, 65619);
        this.A06 = C27791Ba.A00(contextA002, 65620);
        this.A05 = C273518x.A00(65824);
        this.A08 = C273518x.A00(68348);
        this.A0B = C273318u.A00(67523);
        this.A0A = C273518x.A00(66093);
        this.A07 = C273518x.A00(67796);
        this.A09 = C273518x.A00(67814);
        this.A02 = C273518x.A00(68083);
        this.A01 = C273518x.A00(16422);
        this.A03 = C273518x.A00(16750);
    }

    private final void A00(FbUserSession fbUserSession) {
        if (Build.VERSION.SDK_INT < 29 || this.A0D != null) {
            return;
        }
        ((Executor) this.A01.A00.get()).execute(new Runnable() { // from class: X.2Uj
            public static final String __redex_internal_original_name = "MessengerMsysBroadcastReceiver$maybeRegisterOnBlockedStatusChangeCallback$1";
            public final /* synthetic */ FbUserSession A00;
            public final /* synthetic */ C2UB A01;

            public RunnableC52442Uj(FbUserSession fbUserSession2, C2UB this) {
                c2ub = this;
                fbUserSession = fbUserSession2;
            }

            @Override // java.lang.Runnable
            public final void run() {
                C2UB c2ub = c2ub;
                Object systemService = c2ub.A00.getSystemService("connectivity");
                if (systemService == null) {
                    C24750yX.A0K(systemService, "null cannot be cast to non-null type android.net.ConnectivityManager");
                } else {
                    ConnectivityManager connectivityManager = (ConnectivityManager) systemService;
                    c2ub.A0D = new ConnectivityManager.NetworkCallback() { // from class: X.2Vu
                        public final /* synthetic */ FbUserSession A00;
                        public final /* synthetic */ C2UB A01;

                        public C52602Vu(FbUserSession fbUserSession2, C2UB c2ub2) {
                            c2ub = c2ub2;
                            fbUserSession = fbUserSession2;
                        }

                        /* JADX WARN: Removed duplicated region for block: B:102:0x0090  */
                        /* JADX WARN: Removed duplicated region for block: B:127:0x00e6 A[Catch: all -> 0x0133, TRY_LEAVE, TryCatch #2 {all -> 0x0133, blocks: (B:81:0x0030, B:83:0x0034, B:108:0x00b7, B:124:0x00dd, B:121:0x00d1, B:136:0x012f, B:137:0x0132, B:125:0x00e0, B:127:0x00e6, B:129:0x011d, B:133:0x0124, B:84:0x0040, B:86:0x0044, B:88:0x004a, B:107:0x00a4, B:109:0x00b9, B:111:0x00c0, B:110:0x00be, B:89:0x004f, B:91:0x0055, B:93:0x0059, B:94:0x005e, B:105:0x009c, B:97:0x0064, B:104:0x0099, B:115:0x00c6, B:116:0x00c9, B:118:0x00cb, B:119:0x00cf, B:128:0x00ee, B:131:0x0122), top: B:145:0x0030, inners: #0, #1 }] */
                        @Override // android.net.ConnectivityManager.NetworkCallback
                        /*
                            Code decompiled incorrectly, please refer to instructions dump.
                        */
                        public void onBlockedStatusChanged(Network network, boolean z) {
                            long j;
                            int i;
                            boolean zBooleanValue;
                            Boolean bool;
                            Object obj;
                            Boolean boolBZU;
                            C24750yX.A0G(network, 0);
                            C2UB c2ub2 = c2ub;
                            FbUserSession fbUserSession2 = fbUserSession;
                            network.getNetworkHandle();
                            if (z) {
                                C3GE c3ge = (C3GE) C1Y5.A00("com_facebook_messaging_tincan_tincanoverwamsys_plugins_interfaces_networkblocked_NetworkBlockedHandlerInterfaceSpec", "All", new Object[]{fbUserSession2, c2ub2.A00});
                                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                                C68603Bp c68603Bp = c3ge.A00;
                                AtomicInteger atomicIntegerA15 = C18N.A15();
                                C1YE c1ye = c68603Bp.A03;
                                c1ye.A05("messaging.tincan.tincanoverwamsys.networkblocked.NetworkBlockedHandlerInterfaceSpec", "notifyNetworkBlockedStatusChanged");
                                try {
                                    if (c68603Bp.A05 != null) {
                                        if (c68603Bp.A05 != C1Y5.A03) {
                                        }
                                        return;
                                    }
                                    atomicIntegerA15.getAndIncrement();
                                    C1YE c1ye2 = c68603Bp.A03;
                                    c1ye2.A02("messaging.tincan.tincanoverwamsys.networkblocked.networkblocked.AdvancedCryptoTransportNetworkBlockedHandlerImplementation");
                                    try {
                                        try {
                                            C4H2 c4h2 = c68603Bp.A02;
                                            if (c4h2 == null || (boolBZU = c4h2.BZU("com.facebook.messaging.tincan.tincanoverwamsys.plugins.networkblocked.AdvancedCryptoTransportNetworkBlockedHandlerKillSwitch")) == null) {
                                                int i2 = C1Y5.A00;
                                                int i3 = C3AF.A00;
                                                if (i3 != i2 || (bool = C3AF.A01) == null) {
                                                    if (C3AF.A01 == null || i3 != i2) {
                                                        atomicIntegerA15.getAndIncrement();
                                                        c1ye2.A03("messaging.tincan.tincanoverwamsys.networkblocked.AdvancedCryptoTransportNetworkBlockedHandlerKillSwitch");
                                                        try {
                                                            try {
                                                                if (((C30341Nf) AbstractC272018e.A05(67523)).A0E()) {
                                                                    C1BN.A0C();
                                                                    boolean z2 = C18N.A1V(C1DO.A07, C1CO.A08(), 36313789598539529L);
                                                                    C3AF.A01 = Boolean.valueOf(z2);
                                                                    C3AF.A00 = i2;
                                                                }
                                                            } catch (Exception e) {
                                                                throw e;
                                                            }
                                                        } finally {
                                                            c1ye2.A01();
                                                        }
                                                    }
                                                    zBooleanValue = C3AF.A01.booleanValue();
                                                } else {
                                                    zBooleanValue = bool.booleanValue();
                                                }
                                            } else {
                                                zBooleanValue = boolBZU.booleanValue();
                                            }
                                            if (zBooleanValue) {
                                                Context context = c68603Bp.A00;
                                                FbUserSession fbUserSession22 = c68603Bp.A01;
                                                C24750yX.A0G(context, 1);
                                                C24750yX.A0G(fbUserSession22, 2);
                                                AdvancedCryptoTransportNetworkBlockedHandlerImplementation advancedCryptoTransportNetworkBlockedHandlerImplementation = new AdvancedCryptoTransportNetworkBlockedHandlerImplementation();
                                                advancedCryptoTransportNetworkBlockedHandlerImplementation.A00 = context;
                                                advancedCryptoTransportNetworkBlockedHandlerImplementation.A01 = fbUserSession22;
                                                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                                                c68603Bp.A04 = advancedCryptoTransportNetworkBlockedHandlerImplementation;
                                                obj = C1Y5.A02;
                                            } else {
                                                obj = C1Y5.A03;
                                            }
                                            c68603Bp.A05 = obj;
                                            C18P.A17(c1ye2);
                                            if (c68603Bp.A05 != C1Y5.A03) {
                                                atomicIntegerA15.getAndIncrement();
                                                c1ye.A04("messaging.tincan.tincanoverwamsys.networkblocked.networkblocked.AdvancedCryptoTransportNetworkBlockedHandlerImplementation", "notifyNetworkBlockedStatusChanged");
                                                try {
                                                    try {
                                                        FbUserSession fbUserSession3 = c68603Bp.A04.A01;
                                                        ((C1X1) AbstractC29061Hl.A06(fbUserSession3, 66711)).A00();
                                                        L7B l7b = C1XD.A00;
                                                        C1XD c1xd = new C1XD((C4KV) AbstractC29061Hl.A06(fbUserSession3, 16585));
                                                        InterfaceExecutorC879147r interfaceExecutorC879147rA0P = C18N.A0P(c1xd, 2);
                                                        MailboxFutureImpl mailboxFutureImplA04 = AbstractC62092re.A04(interfaceExecutorC879147rA0P);
                                                        C18P.A1A(mailboxFutureImplA04, interfaceExecutorC879147rA0P, new C56242Ryr(1, c1xd, mailboxFutureImplA04, z), false);
                                                        C18P.A18(c1ye);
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
                                                }
                                            }
                                            return;
                                        } catch (Exception e3) {
                                            c68603Bp.A05 = C1Y5.A03;
                                            throw e3;
                                        }
                                    } catch (Throwable th2) {
                                        th = th2;
                                        j = c1ye2.A00;
                                        if (!Systrace.A0F(j)) {
                                            throw th;
                                        }
                                        i = -1763805368;
                                    }
                                    C0CT.A00(j, i);
                                    throw th;
                                } finally {
                                    c1ye.A00();
                                }
                            }
                        }
                    };
                    ConnectivityManager.NetworkCallback networkCallback = c2ub2.A0D;
                    if (networkCallback != null) {
                        connectivityManager.registerDefaultNetworkCallback(networkCallback);
                        return;
                    }
                    C24750yX.A08();
                }
                throw C0RU.createAndThrow();
            }
        });
    }

    public static final void A01(FbUserSession fbUserSession, C2UB c2ub) {
        ((Executor) c2ub.A01.A00.get()).execute(new Runnable() { // from class: X.2Uv
            public static final String __redex_internal_original_name = "MessengerMsysBroadcastReceiver$notifyDozeModeChanged$1";
            public final /* synthetic */ FbUserSession A00;
            public final /* synthetic */ C2UB A01;

            public C2Uv(FbUserSession fbUserSession2, C2UB c2ub2) {
                c2ub = c2ub2;
                fbUserSession = fbUserSession2;
            }

            /* JADX WARN: Removed duplicated region for block: B:136:0x00f2 A[Catch: all -> 0x0164, TRY_LEAVE, TryCatch #3 {all -> 0x0164, blocks: (B:97:0x005b, B:99:0x005f, B:131:0x00de, B:133:0x00e6, B:128:0x00d2, B:151:0x015c, B:152:0x015f, B:134:0x00ec, B:136:0x00f2, B:142:0x013f, B:144:0x0147, B:148:0x0151, B:137:0x00fa, B:139:0x010a, B:141:0x013c, B:146:0x014f, B:100:0x0069, B:102:0x0071, B:116:0x00b3, B:118:0x00c1, B:117:0x00bf, B:103:0x0076, B:105:0x007c, B:107:0x0080, B:108:0x0085, B:114:0x00ab, B:111:0x008b, B:113:0x00a8, B:122:0x00c7, B:123:0x00ca, B:125:0x00cc, B:126:0x00d0), top: B:161:0x005b, inners: #0, #1 }] */
            @Override // java.lang.Runnable
            /*
                Code decompiled incorrectly, please refer to instructions dump.
            */
            public final void run() {
                long j;
                int i;
                boolean zBooleanValue;
                Boolean bool;
                Object obj;
                Context context = c2ub.A00;
                Object systemService = context.getSystemService("power");
                if (systemService == null) {
                    C24750yX.A0K(systemService, "null cannot be cast to non-null type android.os.PowerManager");
                    throw C0RU.createAndThrow();
                }
                PowerManager powerManager = (PowerManager) systemService;
                boolean zIsDeviceIdleMode = powerManager.isDeviceIdleMode();
                if (!zIsDeviceIdleMode && Build.VERSION.SDK_INT >= 33 && ((MobileConfigUnsafeContext) C1CO.A08()).Ac4(36324058842158228L)) {
                    zIsDeviceIdleMode = powerManager.isDeviceLightIdleMode();
                }
                C2WT c2wt = (C2WT) C1Y5.A00("com_facebook_messaging_tincan_tincanoverwamsys_plugins_interfaces_dozemode_DozeModeHandlerInterfaceSpec", "All", new Object[]{context});
                FbUserSession fbUserSession2 = fbUserSession;
                C2WY c2wy = c2wt.A00;
                AtomicInteger atomicInteger = C1Y5.A04;
                atomicInteger.getAndIncrement();
                C1YE c1ye = c2wy.A04;
                c1ye.A05("messaging.tincan.tincanoverwamsys.dozemode.DozeModeHandlerInterfaceSpec", "notifyDozeModeChanged");
                try {
                    if (c2wy.A01 != null) {
                        if (c2wy.A01 != C1Y5.A03) {
                        }
                        return;
                    }
                    atomicInteger.getAndIncrement();
                    c1ye.A02("messaging.tincan.tincanoverwamsys.dozemode.dozemode.AdvancedCryptoTransportDozeModeHandlerImplementation");
                    try {
                        try {
                            Boolean boolBZU = c2wy.A03.BZU("com.facebook.messaging.tincan.tincanoverwamsys.plugins.dozemode.AdvancedCryptoTransportDozeModeHandlerKillSwitch");
                            if (boolBZU != null) {
                                zBooleanValue = boolBZU.booleanValue();
                            } else {
                                int i2 = C1Y5.A00;
                                int i3 = AbstractC52632Wc.A00;
                                if (i3 != i2 || (bool = AbstractC52632Wc.A01) == null) {
                                    if (AbstractC52632Wc.A01 == null || i3 != i2) {
                                        atomicInteger.getAndIncrement();
                                        c1ye.A03("messaging.tincan.tincanoverwamsys.dozemode.AdvancedCryptoTransportDozeModeHandlerKillSwitch");
                                        try {
                                            try {
                                                AbstractC52632Wc.A01 = Boolean.valueOf(((C30341Nf) AbstractC272018e.A05(67523)).A0E());
                                                AbstractC52632Wc.A00 = i2;
                                            } catch (Exception e) {
                                                throw e;
                                            }
                                        } finally {
                                            c1ye.A01();
                                        }
                                    }
                                    zBooleanValue = AbstractC52632Wc.A01.booleanValue();
                                } else {
                                    zBooleanValue = bool.booleanValue();
                                }
                            }
                            if (zBooleanValue) {
                                c2wy.A00 = new AdvancedCryptoTransportDozeModeHandlerImplementation(c2wy.A02);
                                obj = C1Y5.A02;
                            } else {
                                obj = C1Y5.A03;
                            }
                            c2wy.A01 = obj;
                            long j2 = c1ye.A00;
                            if (Systrace.A0F(j2)) {
                                C0CT.A00(j2, -1763805368);
                            }
                            if (c2wy.A01 != C1Y5.A03) {
                                atomicInteger.getAndIncrement();
                                c1ye.A04("messaging.tincan.tincanoverwamsys.dozemode.dozemode.AdvancedCryptoTransportDozeModeHandlerImplementation", "notifyDozeModeChanged");
                                try {
                                    try {
                                        if (!"background_e2ee".equals(C17890lF.A00().A04())) {
                                            ((C1X1) C1C7.A01(null, null, fbUserSession2, 66711)).A00();
                                            L7B l7b = C1XD.A00;
                                            C1XD c1xd = new C1XD((C4KV) C1C7.A01(null, null, fbUserSession2, 16585));
                                            InterfaceExecutorC879147r interfaceExecutorC879147rARm = c1xd.mMailboxApiHandleMetaProvider.ARm(2);
                                            MailboxFutureImpl mailboxFutureImpl = new MailboxFutureImpl(interfaceExecutorC879147rARm);
                                            if (!interfaceExecutorC879147rARm.CtE(new C56242Ryr(0, c1xd, mailboxFutureImpl, zIsDeviceIdleMode))) {
                                                mailboxFutureImpl.cancel(false);
                                            }
                                        }
                                        long j3 = c1ye.A00;
                                        if (Systrace.A0F(j3)) {
                                            C0CT.A00(j3, 820237276);
                                        }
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
                                }
                            }
                            return;
                        } catch (Exception e3) {
                            c2wy.A01 = C1Y5.A03;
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
                    C0CT.A00(j, i);
                    throw th;
                } finally {
                    c1ye.A00();
                }
            }
        });
    }

    public static final boolean A02(FbUserSession fbUserSession, C2UB c2ub) {
        C0M4 c0m4 = c2ub.A08.A00;
        c0m4.get();
        C24750yX.A0G(fbUserSession, 0);
        if (!((MobileConfigUnsafeContext) C1CO.A08()).Ac4(36317015094341616L) && !EndToEnd.A06("msgr.e2e.msys_debug.disable_mqtt_client")) {
            c0m4.get();
        } else if (!((C30321Nd) C273418w.A0D(((C30341Nf) C273418w.A0D(c2ub.A0B)).A01)).A00()) {
            return true;
        }
        return false;
    }

    public final synchronized void A03(FbUserSession fbUserSession) {
        C24750yX.A0G(fbUserSession, 0);
        if (!A02(fbUserSession, this) && this.A0E == null) {
            Execution.initialize();
            C0M4 c0m4 = this.A07.A00;
            MessagingStateChangePerformanceLogger messagingStateChangePerformanceLogger = (MessagingStateChangePerformanceLogger) c0m4.get();
            if (messagingStateChangePerformanceLogger.A0L) {
                MessagingStateChangePerformanceLogger.A04(messagingStateChangePerformanceLogger, "register_broadcast_receiver");
            }
            C0M4 c0m42 = this.A03.A00;
            if (((C27U) c0m42.get()).A03()) {
                MessagingStateChangePerformanceLogger messagingStateChangePerformanceLogger2 = (MessagingStateChangePerformanceLogger) c0m4.get();
                if (messagingStateChangePerformanceLogger2.A0L) {
                    MessagingStateChangePerformanceLogger.A04(messagingStateChangePerformanceLogger2, "mqtt_connected");
                }
            }
            MqttNetworkSessionPlugin mqttNetworkSessionPlugin = MqttNetworkSessionPlugin.get();
            if (((C27U) c0m42.get()).A03()) {
                Execution.executeOnNetworkContext(new C58752kQ(mqttNetworkSessionPlugin), 0, 0L, false);
                ((C40051os) this.A02.A00.get()).A0I("mqtt_connected");
            } else {
                Execution.executeOnNetworkContext(new C2UJ(mqttNetworkSessionPlugin), 0, 0L, false);
                ((C40051os) this.A02.A00.get()).A0I("mqtt_disconnected");
            }
            C0M4 c0m43 = this.A04.A00;
            C1Dq c1Dq = new C1Dq((C4DX) ((C49Y) c0m43.get()));
            c1Dq.A05(new InterfaceC09450Kv() { // from class: X.2UO
                public Integer A00 = C0RG.A0N;
                public final /* synthetic */ FbUserSession A01;
                public final /* synthetic */ C2UB A02;

                public C2UO(FbUserSession fbUserSession2, C2UB this) {
                    c2ub = this;
                    fbUserSession = fbUserSession2;
                }

                public static String A00(Integer num) {
                    switch (num.intValue()) {
                        case 1:
                            return "CHANNEL_CONNECTED";
                        case 2:
                            return "CHANNEL_DISCONNECTED";
                        case 3:
                            return OffsiteInitAvailabilityRequestKt.DEFAULT_PARTNER_ID;
                        default:
                            return "CHANNEL_CONNECTING";
                    }
                }

                @Override // p000X.InterfaceC09450Kv
                public void CO9(Context context, Intent intent, C0NL c0nl) {
                    AbstractRunnableC50869Og6 c58732kN;
                    int iA00 = C0D8.A00(1453920373);
                    C24750yX.A0G(intent, 1);
                    Integer numA01 = AbstractC58222jC.A01(intent.getIntExtra("event", 3));
                    C24750yX.A0C(numA01);
                    C2UB c2ub = c2ub;
                    C2VK.A01((C2VK) c2ub.A0A.A00.get(), "[broadcast_received]", StringFormatUtil.formatStrLocaleSafe("%s -> %s", A00(this.A00), A00(numA01)));
                    Integer num = C0RG.A01;
                    if (numA01 == num && this.A00 == num) {
                        C18960nH.A0F("MessengerMsysBroadcastReceiver", "onReceive: received CONNECTED event while CONNECTED!");
                    }
                    if (this.A00 != numA01) {
                        int iIntValue = numA01.intValue();
                        if (iIntValue != 1) {
                            if (iIntValue != 0) {
                                MessagingStateChangePerformanceLogger messagingStateChangePerformanceLogger3 = (MessagingStateChangePerformanceLogger) C273418w.A0D(c2ub.A07);
                                if (messagingStateChangePerformanceLogger3.A0L) {
                                    MessagingStateChangePerformanceLogger.A04(messagingStateChangePerformanceLogger3, "mqtt_disconnected");
                                }
                                ((AbstractC63092tJ) C273418w.A0D(c2ub.A02)).A0I("mqtt_disconnected");
                                c58732kN = new C2UJ(MqttNetworkSessionPlugin.get());
                            } else {
                                MessagingStateChangePerformanceLogger messagingStateChangePerformanceLogger4 = (MessagingStateChangePerformanceLogger) c2ub.A07.A00.get();
                                if (messagingStateChangePerformanceLogger4.A0L) {
                                    MessagingStateChangePerformanceLogger.A04(messagingStateChangePerformanceLogger4, "mqtt_connecting");
                                }
                                ((AbstractC63092tJ) c2ub.A02.A00.get()).A0I("mqtt_connecting");
                                c58732kN = new AbstractRunnableC50869Og6() { // from class: X.2kN
                                    public static final String __redex_internal_original_name = "MqttNetworkSessionPlugin$2";

                                    public C58732kN() {
                                        super("onMqttConnecting");
                                    }

                                    @Override // java.lang.Runnable
                                    public void run() {
                                        mqttNetworkSessionPlugin.onMqttConnecting();
                                    }
                                };
                            }
                            Execution.executeOnNetworkContext(c58732kN, 0, 0L, false);
                        } else {
                            MessagingStateChangePerformanceLogger messagingStateChangePerformanceLogger5 = (MessagingStateChangePerformanceLogger) c2ub.A07.A00.get();
                            if (messagingStateChangePerformanceLogger5.A0L) {
                                MessagingStateChangePerformanceLogger.A04(messagingStateChangePerformanceLogger5, "mqtt_connected");
                            }
                            ((AbstractC63092tJ) c2ub.A02.A00.get()).A0I("mqtt_connected");
                            Execution.executeOnNetworkContext(new C58752kQ(MqttNetworkSessionPlugin.get()), 0, 0L, false);
                        }
                        this.A00 = numA01;
                    }
                    C0D8.A01(-1773256300, iA00);
                }
            }, "com.facebook.push.mqtt.ACTION_CHANNEL_STATE_CHANGED");
            this.A0E = c1Dq.A02();
            C4EB c4eb = this.A0E;
            C24750yX.A0F(c4eb);
            c4eb.Cm1();
            NetworkSession networkSessionA01 = MsysInfraNoSqliteObjectHolder.A01();
            C0M4 c0m44 = this.A05.A00;
            boolean zA0R = ((FbNetworkManager) c0m44.get()).A0R();
            if (networkSessionA01 != null) {
                if (zA0R) {
                    networkSessionA01.setNetworkStateConnected();
                    ((C1P0) this.A09.A00.get()).A0I("network_connected");
                } else {
                    networkSessionA01.setNetworkStateDisconnected();
                    ((C1P0) this.A09.A00.get()).A0I("network_disconnected");
                }
            }
            if (((MobileConfigUnsafeContext) C1CO.A03()).Ac4(72340460584047837L)) {
                ((FbNetworkManager) c0m44.get()).A0Y = true;
            }
            A00(fbUserSession2);
            if (this.A0G == null) {
                C1Dq c1Dq2 = new C1Dq((C4DX) ((C49Y) c0m43.get()));
                c1Dq2.A05(new InterfaceC09450Kv(fbUserSession2, this, C1CO.A08()) { // from class: X.2Up
                    public String A00;
                    public boolean A01;
                    public final boolean A02;
                    public final /* synthetic */ FbUserSession A03;
                    public final /* synthetic */ C2UB A04;
                    public final /* synthetic */ InterfaceC90164Io A05;

                    public C2Up(FbUserSession fbUserSession2, C2UB this, InterfaceC90164Io interfaceC90164Io) {
                        this.A04 = this;
                        this.A05 = interfaceC90164Io;
                        this.A03 = fbUserSession2;
                        C0M4 c0m45 = this.A05.A00;
                        this.A01 = ((FbNetworkManager) c0m45.get()).A0R();
                        this.A00 = ((FbNetworkManager) c0m45.get()).A0H();
                        this.A02 = ((MobileConfigUnsafeContext) interfaceC90164Io).Ac4(36319454635834693L);
                    }

                    /* JADX WARN: Removed duplicated region for block: B:91:0x005a  */
                    @Override // p000X.InterfaceC09450Kv
                    /*
                        Code decompiled incorrectly, please refer to instructions dump.
                    */
                    public void CO9(Context context, Intent intent, C0NL c0nl) {
                        String str;
                        int iA00 = C0D8.A00(-1213383416);
                        NetworkSession networkSessionA012 = MsysInfraNoSqliteObjectHolder.A01();
                        C2UB c2ub = this.A04;
                        C0M4 c0m45 = c2ub.A05.A00;
                        boolean zA07 = FbNetworkManager.A07(c0m45);
                        String strA0H = ((FbNetworkManager) c0m45.get()).A0H();
                        boolean z = this.A01;
                        String str2 = this.A00;
                        if (z != zA07 || (this.A02 && !str2.equals(strA0H))) {
                            C2VK.A00((C2VK) C273418w.A0D(c2ub.A0A), AbstractC10760Rg.A0Z("[connectivity]: ", StringFormatUtil.formatStrLocaleSafe("%s -> %s", this.A01 ? "connected" : "disconnected", zA07 ? "connected" : "disconnected")));
                            if (zA07) {
                                boolean z2 = this.A01;
                                this.A01 = zA07;
                                this.A00 = strA0H;
                                if (networkSessionA012 != null) {
                                    if (zA07) {
                                        if (z2 && C18N.A1X(this.A05, 36313287066262498L)) {
                                            networkSessionA012.setNetworkStateDisconnected();
                                        }
                                        MessagingStateChangePerformanceLogger messagingStateChangePerformanceLogger3 = (MessagingStateChangePerformanceLogger) C273418w.A0D(c2ub.A07);
                                        str = "network_connected";
                                        if (messagingStateChangePerformanceLogger3.A0L) {
                                            MessagingStateChangePerformanceLogger.A04(messagingStateChangePerformanceLogger3, "network_connected");
                                        }
                                        networkSessionA012.setNetworkStateConnected();
                                    } else {
                                        MessagingStateChangePerformanceLogger messagingStateChangePerformanceLogger4 = (MessagingStateChangePerformanceLogger) C273418w.A0D(c2ub.A07);
                                        str = "network_disconnected";
                                        if (messagingStateChangePerformanceLogger4.A0L) {
                                            MessagingStateChangePerformanceLogger.A04(messagingStateChangePerformanceLogger4, "network_disconnected");
                                        }
                                        networkSessionA012.setNetworkStateDisconnected();
                                    }
                                    ((AbstractC63092tJ) C273418w.A0D(c2ub.A09)).A0I(str);
                                } else {
                                    C18960nH.A0E("MessengerMsysBroadcastReceiver", "network session is null and skipped the network state");
                                }
                            }
                        }
                        C0D8.A01(-737444444, iA00);
                    }
                }, "com.facebook.orca.ACTION_NETWORK_CONNECTIVITY_CHANGED");
                this.A0G = c1Dq2.A02();
                C4EB c4eb2 = this.A0G;
                C24750yX.A0F(c4eb2);
                c4eb2.Cm1();
            }
            if (this.A0F == null) {
                A01(fbUserSession2, this);
                C1Dq c1Dq3 = new C1Dq((C4DX) ((C49Y) this.A06.A00.get()));
                c1Dq3.A05(new C2vI(this, fbUserSession2, 6), "android.os.action.DEVICE_IDLE_MODE_CHANGED");
                if (Build.VERSION.SDK_INT >= 33 && ((MobileConfigUnsafeContext) C1CO.A08()).Ac4(36324058842158228L)) {
                    c1Dq3.A05(new C2vI(this, fbUserSession2, 7), "android.os.action.LIGHT_DEVICE_IDLE_MODE_CHANGED");
                }
                this.A0F = c1Dq3.A02();
                try {
                    C4EB c4eb3 = this.A0F;
                    C24750yX.A0F(c4eb3);
                    c4eb3.Cm1();
                } catch (NullPointerException unused) {
                }
            }
            C2VK.A01((C2VK) this.A0A.A00.get(), "[broadcast_receiver_registered]", null);
        }
    }
}
