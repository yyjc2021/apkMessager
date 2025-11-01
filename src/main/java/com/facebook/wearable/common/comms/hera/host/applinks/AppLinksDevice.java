package com.facebook.wearable.common.comms.hera.host.applinks;

import com.facebook.common.dextricks.Constants;
import com.facebook.wearable.common.comms.hera.shared.connectivity.datax.DataXConnectionTransportProvider;
import com.facebook.wearable.datax.LocalChannel;
import com.facebook.wearable.datax.TypedBuffer;
import com.meta.wearable.warp.core.api.common.ManagedBufferPool;
import com.meta.wearable.warp.core.intf.common.IManagedBufferPool;
import com.meta.wearable.warp.core.utils.logging.WarpLog;
import com.meta.wearable.warp.core.utils.proto.snappmanager.SnAppManagerProtos;
import java.math.BigInteger;
import java.nio.ByteBuffer;
import java.util.UUID;
import java.util.concurrent.Semaphore;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicBoolean;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;
import p000X.AbstractC10760Rg;
import p000X.AbstractC18180ln;
import p000X.AbstractC22356AkH;
import p000X.AbstractC22360AkL;
import p000X.AbstractC36435HSq;
import p000X.AbstractC36438HSt;
import p000X.AbstractC36440HSv;
import p000X.AbstractC42681u7;
import p000X.AbstractC43451vZ;
import p000X.AbstractC57230SjH;
import p000X.AbstractC93764aE;
import p000X.AnonymousClass001;
import p000X.AnonymousClass016;
import p000X.BTR;
import p000X.C08Q;
import p000X.C0AX;
import p000X.C0AY;
import p000X.C0CQ;
import p000X.C0Es;
import p000X.C0K4;
import p000X.C0L1;
import p000X.C0NU;
import p000X.C0RG;
import p000X.C0RQ;
import p000X.C18N;
import p000X.C18O;
import p000X.C18P;
import p000X.C24750yX;
import p000X.C39706Itb;
import p000X.C39707Itc;
import p000X.C39708Itd;
import p000X.C46119Lqo;
import p000X.C4D0;
import p000X.C53914QiW;
import p000X.C53922Qix;
import p000X.C79433mZ;
import p000X.EnumC39776Iuj;
import p000X.EnumC39789Iuw;
import p000X.EnumC39790Iux;
import p000X.EnumC39847Ivs;
import p000X.EnumC39879IwO;
import p000X.EnumC39954Ixb;
import p000X.EnumC52208Pfx;
import p000X.InterfaceC09350Kg;
import p000X.InterfaceC44401Kw4;
import p000X.InterfaceC44402Kw5;
import p000X.InterfaceC44501Kxj;
import p000X.InterfaceC44618Kzc;
import p000X.InterfaceC880948m;
import p000X.J0B;
import p000X.J1K;
import p000X.PbY;
import p000X.ST6;
import redex.C$StoreFenceHelper;

/* loaded from: classes8.dex */
public final class AppLinksDevice {
    public static final Companion Companion = new Companion();
    public static final String ERROR_MESSAGE_BTC_LINK_SWITCH_FAILED = "Link switch to BTC failed";
    public static final String ERROR_MESSAGE_DATAX_ERROR = "[DataX] Error";
    public static final String ERROR_MESSAGE_DATAX_SEND_ERROR = "[DataX] Send error";
    public static final String ERROR_MESSAGE_INVALID_REGISTRATION_MESSAGE = "Invalid registration message received with buffersize";
    public static final String ERROR_MESSAGE_NO_CHANNEL_FOUND_NO_REGISTRATION_SENT = "Not sending registration: No channel found.";
    public static final String ERROR_MESSAGE_NO_DEVICE_FOUND_DATAX_CHANNEL_NOT_OPENED = "Not opening DataX channel: No device found.";
    public static final String ERROR_MESSAGE_NO_DEVICE_FOUND_SNAM_CHANNEL_NOT_OPENED = "Not opening SNAM channel: No device found.";
    public static final String ERROR_MESSAGE_SNAM_DATAX_ERROR = "SNAM DataX error";
    public static final String ERROR_MESSAGE_WD_LINK_SWITCH_FAILED = "Link switch to Wi-Fi Direct failed";
    public static final int INCOMING_BUFFER_POOL_MAX_SIZE = 20;
    public static final int INCOMING_BUFFER_POOL_MIN_SIZE = 5;
    public static final long INCOMING_BUFFER_POOL_POLL_TIMEOUT_MS = 10;
    public static final int MESSAGE_TYPE_REGISTRATION = 52986;
    public static final int MESSAGE_TYPE_REGULAR = 0;
    public static final long RETRY_DELAY_MS = 500;
    public static final String TAG = "Hera.AppLinksDevice";
    public final UUID appLinkUUID;
    public LocalChannel channel;
    public AppLinksDeviceConfig config;
    public final C4D0 coroutineScope;
    public EnumC39879IwO currentSwitchLinkTransportType;
    public final Integer dataXServiceId;
    public C53914QiW device;
    public final String deviceIdentifier;
    public AppLinksDeviceStatus deviceStatus;
    public final C0K4 enableEarlyVersionChecker$delegate;
    public final InterfaceC44402Kw5 inQueue;
    public final ManagedBufferPool incomingBufferPool;
    public final int incomingMtu;
    public final boolean initWithWifiDirect;
    public boolean isAppLinksConnected;
    public final AtomicBoolean isStarted;
    public final Semaphore linkSwitchSemaphore;
    public final LinkedDeviceManager linkedDeviceManager;
    public final int localNodeId;
    public final Long minFirmwareForWifiDirect;
    public final Function2 onDebugStats;
    public final Function2 onDeviceReadyStateListener;
    public InterfaceC44401Kw4 onDeviceStateChanged;
    public final C08Q onRemoteAvailability;
    public final int outgoingMtu;
    public final AtomicBoolean pendingWifiLinkSwitch;
    public Integer remoteNodeId;
    public InterfaceC880948m retryJob;
    public final Integer snAppId;
    public LocalChannel snamChannel;
    public J1K state;
    public final InterfaceC44618Kzc transportEventLogger;
    public final InterfaceC44501Kxj versionEnforcing;

    public abstract /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;
        public static final /* synthetic */ int[] $EnumSwitchMapping$1;
        public static final /* synthetic */ int[] $EnumSwitchMapping$2;

        static {
            int[] iArr = new int[EnumC39879IwO.values().length];
            try {
                iArr[1] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[2] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            $EnumSwitchMapping$0 = iArr;
            int[] iArr2 = new int[EnumC39847Ivs.values().length];
            try {
                iArr2[2] = 1;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                iArr2[13] = 2;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                iArr2[1] = 3;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                iArr2[10] = 4;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                iArr2[0] = 5;
            } catch (NoSuchFieldError unused7) {
            }
            try {
                iArr2[5] = 6;
            } catch (NoSuchFieldError unused8) {
            }
            try {
                iArr2[12] = 7;
            } catch (NoSuchFieldError unused9) {
            }
            $EnumSwitchMapping$1 = iArr2;
            int[] iArr3 = new int[EnumC39790Iux.values().length];
            try {
                iArr3[0] = 1;
            } catch (NoSuchFieldError unused10) {
            }
            try {
                iArr3[1] = 2;
            } catch (NoSuchFieldError unused11) {
            }
            try {
                iArr3[2] = 3;
            } catch (NoSuchFieldError unused12) {
            }
            $EnumSwitchMapping$2 = iArr3;
        }
    }

    @DebugMetadata(m488c = "com.facebook.wearable.common.comms.hera.host.applinks.AppLinksDevice$teardownAndMaybeScheduleRetry$1", m489f = "AppLinksDevice.kt", i = {}, m490l = {578}, m491m = "invokeSuspend", n = {}, s = {})
    /* renamed from: com.facebook.wearable.common.comms.hera.host.applinks.AppLinksDevice$teardownAndMaybeScheduleRetry$1 */
    public final class C02721 extends C0NU implements Function2 {
        public final /* synthetic */ boolean $skipDelay;
        public int label;
        public final /* synthetic */ AppLinksDevice this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C02721(boolean z, AppLinksDevice appLinksDevice, InterfaceC09350Kg interfaceC09350Kg) {
            super(2, interfaceC09350Kg);
            this.$skipDelay = z;
            this.this$0 = appLinksDevice;
        }

        @Override // p000X.AbstractC09620Lt
        public final InterfaceC09350Kg create(Object obj, InterfaceC09350Kg interfaceC09350Kg) {
            return new C02721(this.$skipDelay, this.this$0, interfaceC09350Kg);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(C4D0 c4d0, InterfaceC09350Kg interfaceC09350Kg) {
            return ((C02721) create(c4d0, interfaceC09350Kg)).invokeSuspend(C0Es.A00);
        }

        @Override // p000X.AbstractC09620Lt
        public final Object invokeSuspend(Object obj) {
            C0AY c0ay = C0AY.A02;
            int i = this.label;
            if (i == 0) {
                C0AX.A01(obj);
                if (!this.$skipDelay) {
                    this.label = 1;
                    if (AbstractC43451vZ.A01(this, 500L) == c0ay) {
                        return c0ay;
                    }
                }
            } else {
                if (i != 1) {
                    throw AnonymousClass001.A0N();
                }
                C0AX.A01(obj);
            }
            if (this.this$0.isStarted.get()) {
                this.this$0.startConnection();
            }
            return C0Es.A00;
        }
    }

    public AppLinksDevice(int i, int i2, UUID uuid, AppLinksDeviceConfig appLinksDeviceConfig, Integer num, Integer num2, C4D0 c4d0, int i3, InterfaceC44402Kw5 interfaceC44402Kw5, LinkedDeviceManager linkedDeviceManager, Function2 function2, C08Q c08q, InterfaceC44618Kzc interfaceC44618Kzc, Long l, InterfaceC44501Kxj interfaceC44501Kxj, boolean z) {
        AbstractC22360AkL.A1O(uuid, appLinksDeviceConfig);
        C18O.A1Q(c4d0, 7, interfaceC44402Kw5);
        AbstractC93764aE.A15(linkedDeviceManager, function2, c08q);
        C24750yX.A0G(interfaceC44618Kzc, 13);
        this.incomingMtu = i;
        this.outgoingMtu = i2;
        this.appLinkUUID = uuid;
        this.dataXServiceId = num;
        this.snAppId = num2;
        this.coroutineScope = c4d0;
        this.localNodeId = i3;
        this.inQueue = interfaceC44402Kw5;
        this.linkedDeviceManager = linkedDeviceManager;
        this.onDebugStats = function2;
        this.onRemoteAvailability = c08q;
        this.transportEventLogger = interfaceC44618Kzc;
        this.minFirmwareForWifiDirect = l;
        this.versionEnforcing = interfaceC44501Kxj;
        this.initWithWifiDirect = z;
        this.enableEarlyVersionChecker$delegate = AnonymousClass016.A00(C0RG.A0C, new AppLinksDevice$enableEarlyVersionChecker$2(this));
        this.incomingBufferPool = new ManagedBufferPool(5, 20, i);
        this.isStarted = AbstractC36435HSq.A1K(false);
        this.deviceIdentifier = C24750yX.A03(appLinksDeviceConfig.serviceUUID);
        this.linkSwitchSemaphore = new Semaphore(1);
        this.pendingWifiLinkSwitch = AbstractC36435HSq.A1K(false);
        this.config = appLinksDeviceConfig;
        this.state = C39708Itd.A00;
        this.deviceStatus = new AppLinksDeviceStatus(uuid, null, null, null);
        this.onDeviceReadyStateListener = new AppLinksDevice$onDeviceReadyStateListener$1(appLinksDeviceConfig, this);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final IManagedBufferPool.IManagedBuffer convertBuffer(ByteBuffer byteBuffer) {
        IManagedBufferPool.IManagedBuffer iManagedBufferPoll = this.incomingBufferPool.poll(10L, TimeUnit.MILLISECONDS);
        if (iManagedBufferPoll == null) {
            logWarning("Dropping incoming packet due to buffer starvation.");
            return null;
        }
        ByteBuffer buffer = iManagedBufferPoll.getBuffer();
        buffer.put(byteBuffer);
        buffer.flip();
        iManagedBufferPoll.setLimit(buffer.limit());
        return iManagedBufferPoll;
    }

    public static /* synthetic */ void getChannel$annotations() {
    }

    public static /* synthetic */ void getDevice$annotations() {
    }

    private final boolean getEnableEarlyVersionChecker() {
        return C18P.A1Z(this.enableEarlyVersionChecker$delegate);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final EnumC39789Iuw getLinkType() {
        EnumC39776Iuj enumC39776IujA02;
        C53914QiW c53914QiW = this.device;
        if (c53914QiW != null && (enumC39776IujA02 = c53914QiW.A02()) != null) {
            if (enumC39776IujA02 == EnumC39776Iuj.A04) {
                return EnumC39789Iuw.A04;
            }
            if (enumC39776IujA02 == EnumC39776Iuj.A02 || enumC39776IujA02 == EnumC39776Iuj.A03) {
                return EnumC39789Iuw.A02;
            }
        }
        return EnumC39789Iuw.A03;
    }

    public static /* synthetic */ void getSnamChannel$annotations() {
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final BTR getVersionEnforcingDevice() {
        AppLinksDeviceConfig appLinksDeviceConfig = this.config;
        return new BTR(appLinksDeviceConfig.deviceType, appLinksDeviceConfig.firmwareVersion);
    }

    private final void handleHingeStateChangeOnWD(AbstractC57230SjH abstractC57230SjH) {
        if (C24750yX.areEqual(abstractC57230SjH, ST6.A00)) {
            logTracing("Hinge closed, disconnecting WiFi Direct");
            this.onDebugStats.invoke("Hinge closed, disconnecting WiFi Direct", this);
            try {
                AppLinksDeviceConfig appLinksDeviceConfig = this.config;
                C53922Qix c53922Qix = appLinksDeviceConfig.linkedAppManager;
                if (c53922Qix != null) {
                    c53922Qix.A04(EnumC39879IwO.A03, appLinksDeviceConfig.serviceUUID, new C02681());
                }
            } catch (Exception e) {
                logTracing(AbstractC10760Rg.A1C("Exception during link switch after hinge close: ", e));
            }
        }
    }

    public static /* synthetic */ void isStarted$annotations() {
    }

    private final synchronized void linkSwitchToBtc() {
        this.onDebugStats.invoke("Link switch to BTC requested.", this);
        logTracing("Link switch to BTC requested.");
        if (!this.isStarted.get()) {
            this.onDebugStats.invoke("Connection was not started, skip BTC switch request", this);
            logTracing("Link switch request to BTC ignored: Connection was not started.");
        } else if (this.config.requiresStatusCheckForSwitchingToBTC() && !this.deviceStatus.allowSwitchToBTC()) {
            this.onDebugStats.invoke("deviceState does not allow BTC switch", this);
            logTracing("Link switch request to BTC ignored: Not in required status");
            setState(C39708Itd.A00);
        } else if (this.linkSwitchSemaphore.tryAcquire()) {
            this.onDebugStats.invoke("Initiating link switch to BTC...", this);
            StringBuilder sbA0k = AnonymousClass001.A0k();
            sbA0k.append("Initiating link switch to BTC for UUID ");
            sbA0k.append(this.config.serviceUUID);
            logTracing(AnonymousClass001.A0e("...", sbA0k));
            EnumC39789Iuw enumC39789Iuw = EnumC39789Iuw.A02;
            C39707Itc c39707Itc = new C39707Itc();
            c39707Itc.A00 = enumC39789Iuw;
            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
            setState(c39707Itc);
            try {
                EnumC39879IwO enumC39879IwO = EnumC39879IwO.A03;
                this.currentSwitchLinkTransportType = enumC39879IwO;
                AppLinksDeviceConfig appLinksDeviceConfig = this.config;
                C53922Qix c53922Qix = appLinksDeviceConfig.linkedAppManager;
                if (c53922Qix != null) {
                    c53922Qix.A04(enumC39879IwO, appLinksDeviceConfig.serviceUUID, new C02691(this));
                }
            } catch (IllegalStateException e) {
                this.onDebugStats.invoke(AbstractC10760Rg.A1C("Switch link failed, error: ", e), this);
                logErrorAndRetry(ERROR_MESSAGE_BTC_LINK_SWITCH_FAILED, AbstractC10760Rg.A1C("Link switch to BTC failed: ", e), e.getMessage(), false);
            }
        } else {
            this.onDebugStats.invoke("Existing pending link switch request", this);
            logTracing("Link switch request to BTC ignored: Existing pending link switch request.");
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void logAppLinksConnectedEvent(boolean z, String str) {
        this.transportEventLogger.BpR(this.deviceIdentifier, str, z);
    }

    private final void logError(String str, String str2) {
        String strA0Z;
        WarpLog.Companion companion = WarpLog.Companion;
        String str3 = this.config.deviceSerial;
        if (str2 == null || (strA0Z = AbstractC10760Rg.A0Z(" - ", str2)) == null) {
            strA0Z = "";
        }
        companion.m481e(TAG, AbstractC10760Rg.A12("Error for [", str3, "]: ", str, strA0Z), new String[0]);
        this.transportEventLogger.C0U(this.deviceIdentifier, this.config.deviceSerial, str, str2);
    }

    public static /* synthetic */ void logError$default(AppLinksDevice appLinksDevice, String str, String str2, int i, Object obj) {
        if ((i & 2) != 0) {
            str2 = null;
        }
        appLinksDevice.logError(str, str2);
    }

    public static /* synthetic */ void logErrorAndRetry$default(AppLinksDevice appLinksDevice, String str, String str2, String str3, boolean z, int i, Object obj) {
        if ((i & 4) != 0) {
            str3 = null;
        }
        if ((i & 8) != 0) {
            z = false;
        }
        appLinksDevice.logErrorAndRetry(str, str2, str3, z);
    }

    private final void logIneligibleVersionEvent(String str, String str2, String str3, EnumC39790Iux enumC39790Iux, String str4) {
        String str5;
        int iOrdinal = enumC39790Iux.ordinal();
        if (iOrdinal == 0) {
            str5 = "FoA app version is too old";
        } else if (iOrdinal == 1) {
            str5 = "MWA app version is too old";
        } else {
            if (iOrdinal != 2) {
                throw C18N.A16();
            }
            str5 = "Wearable device firmware version is too old";
        }
        this.transportEventLogger.C0P(str, str2, str3, str5, str4);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void logTracing(String str) {
        WarpLog.Companion.m483i(TAG, AbstractC10760Rg.A0x("Tracing for [", this.config.deviceSerial, "]: ", str));
        this.transportEventLogger.C0V(this.deviceIdentifier, this.config.deviceSerial, str);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void logWarning(String str) {
        WarpLog.Companion.m486w(TAG, AbstractC10760Rg.A0x("Warning for [", this.config.deviceSerial, "]: ", str), (Throwable) null);
        this.transportEventLogger.C0V(this.deviceIdentifier, this.config.deviceSerial, str);
    }

    private final void sendOnChannelGuarded(LocalChannel localChannel, int i, ByteBuffer byteBuffer) {
        try {
            AbstractC36440HSv.A19(localChannel, i, byteBuffer);
        } catch (C79433mZ e) {
            logErrorAndRetry(ERROR_MESSAGE_DATAX_SEND_ERROR, AbstractC10760Rg.A0F(i, "DataX Send Error for ", ": ", e.getMessage()), e.getMessage(), false);
        }
    }

    private final void setConfig(AppLinksDeviceConfig appLinksDeviceConfig) {
        if (C24750yX.areEqual(this.config, appLinksDeviceConfig)) {
            return;
        }
        this.config = appLinksDeviceConfig;
        this.transportEventLogger.C0M(appLinksDeviceConfig.toDeviceConfig());
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Removed duplicated region for block: B:16:0x0048  */
    /* JADX WARN: Removed duplicated region for block: B:21:0x0056  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void setState(J1K j1k) {
        boolean z;
        boolean z2;
        InterfaceC44618Kzc interfaceC44618Kzc;
        String str;
        boolean z3;
        J1K j1k2 = this.state;
        this.state = j1k;
        if (C24750yX.areEqual(j1k2, j1k)) {
            return;
        }
        C46119Lqo deviceConfig = this.config.toDeviceConfig();
        WarpLog.Companion companion = WarpLog.Companion;
        StringBuilder sbA0k = AnonymousClass001.A0k();
        sbA0k.append("State updated: ");
        sbA0k.append(j1k);
        companion.m478d(TAG, AnonymousClass001.A0Z(deviceConfig, " config: ", sbA0k));
        InterfaceC44401Kw4 interfaceC44401Kw4 = this.onDeviceStateChanged;
        if (interfaceC44401Kw4 != null) {
            interfaceC44401Kw4.invoke(deviceConfig, j1k);
        }
        if ((j1k instanceof PbY) || (j1k instanceof C39708Itd)) {
            this.isAppLinksConnected = false;
        }
        if (j1k instanceof C39706Itb) {
            z = ((C39706Itb) j1k).A00 == EnumC39789Iuw.A04;
        }
        if (j1k2 instanceof C39706Itb) {
            z2 = ((C39706Itb) j1k2).A00 == EnumC39789Iuw.A04;
        }
        if (z) {
            if (z2) {
                return;
            }
            interfaceC44618Kzc = this.transportEventLogger;
            str = this.deviceIdentifier;
            z3 = true;
        } else {
            if (!z2) {
                return;
            }
            interfaceC44618Kzc = this.transportEventLogger;
            str = this.deviceIdentifier;
            z3 = false;
        }
        interfaceC44618Kzc.Cep(str, z3);
    }

    private final void subscribeToLinkFailureNotifications() {
        unsubscribeFromLinkFailureNotifications();
        C53922Qix c53922Qix = this.config.linkedAppManager;
        if (c53922Qix != null) {
            c53922Qix.A04.A0K = new C02711();
        }
        logTracing("Subscribed to link failure notifications");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void switchLinkCallback(EnumC52208Pfx enumC52208Pfx) {
        EnumC39879IwO enumC39879IwO = this.currentSwitchLinkTransportType;
        if (enumC39879IwO != null) {
            int iOrdinal = enumC39879IwO.ordinal();
            if (iOrdinal == 1) {
                this.linkSwitchSemaphore.release();
                this.onDebugStats.invoke(AbstractC10760Rg.A0Z("Switch link failed, error: ", enumC52208Pfx.message), this);
                logErrorAndRetry(ERROR_MESSAGE_BTC_LINK_SWITCH_FAILED, AnonymousClass001.A0Z(enumC52208Pfx, "Link switch to BTC failed: ", AnonymousClass001.A0k()), enumC52208Pfx.message, false);
                return;
            } else if (iOrdinal == 2) {
                this.linkSwitchSemaphore.release();
                if (this.state instanceof PbY) {
                    String str = enumC52208Pfx.message;
                    logErrorAndRetry(ERROR_MESSAGE_WD_LINK_SWITCH_FAILED, str, str, false);
                    return;
                }
                logError(ERROR_MESSAGE_WD_LINK_SWITCH_FAILED, enumC52208Pfx.message);
                EnumC39789Iuw enumC39789Iuw = EnumC39789Iuw.A02;
                C39706Itb c39706Itb = new C39706Itb();
                c39706Itb.A00 = enumC39789Iuw;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                setState(c39706Itb);
                return;
            }
        }
        this.linkSwitchSemaphore.release();
        Function2 function2 = this.onDebugStats;
        StringBuilder sbA0k = AnonymousClass001.A0k();
        sbA0k.append("Switch link failed for unknown transport type: ");
        sbA0k.append(this.currentSwitchLinkTransportType);
        sbA0k.append(", error: ");
        function2.invoke(AnonymousClass001.A0e(enumC52208Pfx.message, sbA0k), this);
        StringBuilder sbA0k2 = AnonymousClass001.A0k();
        sbA0k2.append(this.currentSwitchLinkTransportType);
        sbA0k2.append(": ");
        logError("Unknown transport type switch failed", AnonymousClass001.A0e(enumC52208Pfx.message, sbA0k2));
    }

    private final void teardownAndMaybeScheduleRetry(String str, boolean z) {
        String strA0x;
        teardown();
        if (!this.isStarted.get()) {
            strA0x = "Not scheduling retry. Not started (or already stopped).";
        } else if (!this.config.requiresStatusCheckForSwitchingToBTC() || this.deviceStatus.allowSwitchToBTC()) {
            this.retryJob = AbstractC42681u7.A02(null, null, new C02721(z, this, null), this.coroutineScope, 3);
            this.onDebugStats.invoke(AbstractC10760Rg.A0Z("Scheduled retry: ", str), this);
            strA0x = AbstractC10760Rg.A0x("Scheduled retry ", z ? "immediately" : "in 500ms", ". Retry reason: ", str);
        } else {
            this.onDebugStats.invoke(AbstractC10760Rg.A0Z("Pending retry awaiting device state, last error: ", str), this);
            strA0x = "Not scheduling retry. Device is NOT in required status for BTC.";
        }
        logTracing(strA0x);
    }

    public static /* synthetic */ void teardownAndMaybeScheduleRetry$default(AppLinksDevice appLinksDevice, String str, boolean z, int i, Object obj) {
        if ((i & 2) != 0) {
            z = false;
        }
        appLinksDevice.teardownAndMaybeScheduleRetry(str, z);
    }

    private final void unsubscribeFromLinkFailureNotifications() {
        C53922Qix c53922Qix = this.config.linkedAppManager;
        if (c53922Qix != null) {
            c53922Qix.A04.A0K = null;
        }
        logTracing("Unsubscribed from link failure notifications");
    }

    public final UUID getAppLinkUUID() {
        return this.appLinkUUID;
    }

    public final LocalChannel getChannel() {
        return this.channel;
    }

    public final AppLinksDeviceConfig getConfig() {
        return this.config;
    }

    public final C53914QiW getDevice() {
        return this.device;
    }

    public final AppLinksDeviceStatus getDeviceStatus() {
        return this.deviceStatus;
    }

    public final InterfaceC44401Kw4 getOnDeviceStateChanged() {
        return this.onDeviceStateChanged;
    }

    public final C08Q getOnRemoteAvailability() {
        return this.onRemoteAvailability;
    }

    public final LocalChannel getSnamChannel() {
        return this.snamChannel;
    }

    public final J1K getState() {
        return this.state;
    }

    public final void handleLinkedDeviceReady() {
        if (!C18P.A1Z(this.enableEarlyVersionChecker$delegate)) {
            try {
                InterfaceC44501Kxj interfaceC44501Kxj = this.versionEnforcing;
                if (interfaceC44501Kxj != null) {
                    interfaceC44501Kxj.AEs(getVersionEnforcingDevice());
                }
            } catch (J0B e) {
                WarpLog.Companion.m481e(TAG, AbstractC10760Rg.A1C("Stopping AppLinks. Version enforcing failed: ", e), new String[0]);
                setState(new PbY(e));
                teardown();
                this.onDebugStats.invoke(AbstractC10760Rg.A1C("Version enforcing failed: ", e), this);
                return;
            }
        }
        EnumC39954Ixb enumC39954Ixb = this.config.deviceType;
        if (enumC39954Ixb.requireSnam) {
            startSnamChannel(enumC39954Ixb.awaitSnamForDataX);
        } else {
            startDataXChannel();
        }
    }

    public final void handleRegistrationResponse(TypedBuffer typedBuffer) {
        boolean z;
        EnumC39789Iuw enumC39789Iuw;
        EnumC39776Iuj enumC39776IujA02;
        C24750yX.A0G(typedBuffer, 0);
        logTracing("Received registration message");
        if (typedBuffer.getSize() != 4) {
            this.onDebugStats.invoke("Invalid registraion message", this);
            logErrorAndRetry(AbstractC10760Rg.A0V("Invalid registration message received with buffersize=", typedBuffer.getSize()), "Invalid reg msg", null, false);
            return;
        }
        int iIntValue = new BigInteger(AbstractC36438HSt.A1b(typedBuffer)).intValue();
        logTracing(AbstractC10760Rg.A0V("Remote node id: ", iIntValue));
        Integer numValueOf = Integer.valueOf(iIntValue);
        this.remoteNodeId = numValueOf;
        setConfig(AppLinksDeviceConfig.copy$default(this.config, null, null, null, null, null, null, null, null, null, null, null, null, null, null, numValueOf, DataXConnectionTransportProvider.MAX_BYTES_PER_DATAX_BUFFER, null));
        this.onRemoteAvailability.invoke(numValueOf, true, this, getLinkType());
        C53914QiW c53914QiW = this.device;
        if (c53914QiW == null || (enumC39776IujA02 = c53914QiW.A02()) == null || enumC39776IujA02 != EnumC39776Iuj.A04) {
            z = false;
            enumC39789Iuw = EnumC39789Iuw.A02;
        } else {
            z = true;
            enumC39789Iuw = EnumC39789Iuw.A04;
        }
        C39706Itb c39706Itb = new C39706Itb();
        c39706Itb.A00 = enumC39789Iuw;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        setState(c39706Itb);
        String strA0Z = AbstractC10760Rg.A0Z(z ? "Wi-Fi" : "BTC", " Link Ready");
        this.onDebugStats.invoke(strA0Z, this);
        logTracing(strA0Z);
        this.transportEventLogger.C0N(numValueOf, this.deviceIdentifier, this.config.deviceSerial, true);
        if (this.pendingWifiLinkSwitch.get()) {
            this.pendingWifiLinkSwitch.set(false);
            if (z) {
                return;
            }
            logTracing("BTC Switching to Wi-Fi Direct now due to pending request.");
            linkSwitchToWifiDirect();
        }
    }

    public final void handleSnamResponse(TypedBuffer typedBuffer) {
        String strName;
        String str;
        C24750yX.A0G(typedBuffer, 0);
        logTracing("[SNAM] handleSnamResponse");
        ByteBuffer byteBuffer = typedBuffer.bytes;
        if (byteBuffer == null) {
            logTracing("[SNAM] handleSnamResponse: No bytes found");
            strName = null;
            str = "SNAM No bytes";
        } else {
            int i = typedBuffer.type;
            if (i != 2001) {
                if (i == 2003) {
                    String strName2 = SnAppManagerProtos.INSTANCE.parseAppStopResponse(byteBuffer).name();
                    logTracing(AbstractC10760Rg.A0Z("[SNAM] Stop App Response: ", strName2));
                    this.onDebugStats.invoke(AbstractC10760Rg.A0Z("SNAM Stop App Response: ", strName2), this);
                    return;
                }
                return;
            }
            EnumC39847Ivs appStartResponse = SnAppManagerProtos.parseAppStartResponse(byteBuffer);
            strName = appStartResponse.name();
            logTracing(AbstractC10760Rg.A0Z("[SNAM] Start App Response: ", strName));
            switch (appStartResponse.ordinal()) {
                case 0:
                case 1:
                case 5:
                case 10:
                case 12:
                    str = "SNAM Start App Error";
                    break;
                case 2:
                case 13:
                    startDataXChannel();
                    return;
                case 3:
                case 4:
                case 6:
                case 7:
                case 8:
                case 9:
                case 11:
                default:
                    this.onDebugStats.invoke(AbstractC10760Rg.A0Z("SNAM Start App Error: ", strName), this);
                    logError("SNAM Start App Error", strName);
                    return;
            }
        }
        logErrorAndRetry(str, str, strName, false);
    }

    public final boolean hasStarted() {
        return this.isStarted.get();
    }

    public final AtomicBoolean isStarted() {
        return this.isStarted;
    }

    public final synchronized void linkSwitchToWifiDirect() {
        String strA0b;
        Long lA0g;
        C53914QiW c53914QiW;
        EnumC39776Iuj enumC39776IujA02;
        if (!this.isStarted.get()) {
            strA0b = "Link switch request to Wi-Fi Direct ignored: Connection was not started.";
        } else if (this.config.supportsSwitchingToWifiDirect()) {
            Long l = this.minFirmwareForWifiDirect;
            if (l == null) {
                strA0b = "Link switch request to Wi-Fi Direct ignored: No min firmware version found.";
            } else {
                String str = this.config.firmwareVersion;
                if (str != null && str.startsWith("eng") && l.longValue() == 1) {
                    logTracing("Link switch request to Wi-Fi Direct firmware check bypassed: Device is eng build and minFirmwareForWifiDirect is overridden to 1");
                } else {
                    String str2 = this.config.firmwareVersion;
                    if (str2 == null || (lA0g = AbstractC18180ln.A0g(str2)) == null) {
                        StringBuilder sbA0k = AnonymousClass001.A0k();
                        sbA0k.append("Link switch request to Wi-Fi Direct ignored: Missing device firmware version for ");
                        strA0b = AnonymousClass001.A0b(this.config.deviceType, sbA0k);
                    } else {
                        long jLongValue = lA0g.longValue();
                        Long l2 = this.minFirmwareForWifiDirect;
                        if (jLongValue < l2.longValue()) {
                            StringBuilder sbA0k2 = AnonymousClass001.A0k();
                            sbA0k2.append("Link switch request to Wi-Fi Direct ignored: Device firmware version too low. (Expected min: ");
                            sbA0k2.append(l2);
                            sbA0k2.append(", Actual: ");
                            sbA0k2.append(lA0g);
                            strA0b = AnonymousClass001.A0g(sbA0k2, ')');
                        } else {
                            try {
                                InterfaceC44501Kxj interfaceC44501Kxj = this.versionEnforcing;
                                if (interfaceC44501Kxj != null) {
                                    interfaceC44501Kxj.AEr(getVersionEnforcingDevice());
                                }
                            } catch (J0B e) {
                                StringBuilder sbA0k3 = AnonymousClass001.A0k();
                                sbA0k3.append("Link switch request to Wi-Fi Direct ignored: Device firmware version too low. (Expected min: ");
                                sbA0k3.append(this.minFirmwareForWifiDirect);
                                sbA0k3.append(", Actual: ");
                                sbA0k3.append(lA0g);
                                String strA0g = AnonymousClass001.A0g(sbA0k3, ')');
                                WarpLog.Companion.m483i(TAG, strA0g);
                                String str3 = this.deviceIdentifier;
                                AppLinksDeviceConfig appLinksDeviceConfig = this.config;
                                logIneligibleVersionEvent(str3, appLinksDeviceConfig.deviceSerial, appLinksDeviceConfig.deviceType.deviceName, e.error, strA0g);
                            }
                        }
                    }
                }
                if (!this.config.requiresStatusCheckForSwitchingToWifiDirect() || this.deviceStatus.allowSwitchToWifiDirect()) {
                    C53914QiW c53914QiW2 = this.device;
                    if (c53914QiW2 != null && (enumC39776IujA02 = c53914QiW2.A02()) != null && enumC39776IujA02 == EnumC39776Iuj.A04) {
                        strA0b = "Already on Wi-Fi Direct. No need to switch.";
                    } else if (!this.linkSwitchSemaphore.tryAcquire()) {
                        logTracing("Link switch request to Wi-Fi Direct ignored: Existing pending link switch request.");
                        this.pendingWifiLinkSwitch.set(true);
                    } else if (this.initWithWifiDirect || ((c53914QiW = this.device) != null && c53914QiW.A02() == EnumC39776Iuj.A03)) {
                        EnumC39789Iuw enumC39789Iuw = EnumC39789Iuw.A04;
                        C39707Itc c39707Itc = new C39707Itc();
                        c39707Itc.A00 = enumC39789Iuw;
                        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                        setState(c39707Itc);
                        this.onDebugStats.invoke("Initiating link switch to Wi-Fi Direct...", this);
                        StringBuilder sbA0k4 = AnonymousClass001.A0k();
                        sbA0k4.append("Initiating link switch to Wi-Fi Direct for UUID ");
                        sbA0k4.append(this.config.serviceUUID);
                        logTracing(AnonymousClass001.A0e("...", sbA0k4));
                        this.transportEventLogger.Ceq(this.deviceIdentifier);
                        EnumC39879IwO enumC39879IwO = EnumC39879IwO.A04;
                        this.currentSwitchLinkTransportType = enumC39879IwO;
                        AppLinksDeviceConfig appLinksDeviceConfig2 = this.config;
                        C53922Qix c53922Qix = appLinksDeviceConfig2.linkedAppManager;
                        if (c53922Qix != null) {
                            c53922Qix.A04(enumC39879IwO, appLinksDeviceConfig2.serviceUUID, new C02701(this));
                        }
                    } else {
                        logTracing("Link switch request to Wi-Fi Direct ignored: Not currently on BTC.");
                        this.pendingWifiLinkSwitch.set(true);
                        this.linkSwitchSemaphore.release();
                    }
                } else {
                    logTracing("Link switch request to Wi-Fi Direct ignored: Device not in required status");
                    this.pendingWifiLinkSwitch.set(true);
                }
            }
        } else {
            StringBuilder sbA0k5 = AnonymousClass001.A0k();
            sbA0k5.append("Link switch request to Wi-Fi Direct ignored: Device not supported: ");
            strA0b = AnonymousClass001.A0b(this.config.deviceType, sbA0k5);
        }
        logTracing(strA0b);
    }

    public final void logErrorAndRetry(String str, String str2, String str3, boolean z) {
        String strA0Z;
        int iA0U = C24750yX.A0U(str, str2);
        WarpLog.Companion companion = WarpLog.Companion;
        String str4 = this.config.deviceSerial;
        if (str3 == null || (strA0Z = AbstractC10760Rg.A0Z(" - ", str3)) == null) {
            strA0Z = "";
        }
        companion.m481e(TAG, AbstractC10760Rg.A12("Retrying for [", str4, "] due to ", str, strA0Z), new String[iA0U]);
        teardownAndMaybeScheduleRetry(str2, z);
        this.transportEventLogger.C0U(this.deviceIdentifier, this.config.deviceSerial, str, str3);
    }

    public final void sendRegistration() {
        logTracing("Sending registration message");
        ByteBuffer byteBufferAllocateDirect = ByteBuffer.allocateDirect(4);
        byteBufferAllocateDirect.putInt(this.localNodeId);
        byteBufferAllocateDirect.flip();
        LocalChannel localChannel = this.channel;
        if (localChannel == null) {
            logErrorAndRetry(ERROR_MESSAGE_NO_CHANNEL_FOUND_NO_REGISTRATION_SENT, "Missing DataX channel", null, false);
        } else {
            sendOnChannelGuarded(localChannel, 52986, byteBufferAllocateDirect);
        }
    }

    public final void sendSnamStartOrStopSignal(LocalChannel localChannel, boolean z) {
        C24750yX.A0G(localChannel, 0);
        int appControlRequestMessageType = SnAppManagerProtos.INSTANCE.getAppControlRequestMessageType(z);
        Integer num = this.snAppId;
        sendOnChannelGuarded(localChannel, appControlRequestMessageType, SnAppManagerProtos.createAppControlRequest(z, num != null ? num.intValue() : 29));
    }

    public final void setChannel(LocalChannel localChannel) {
        this.channel = localChannel;
    }

    public final void setDevice(C53914QiW c53914QiW) {
        this.device = c53914QiW;
    }

    public final void setDeviceStatus(AppLinksDeviceStatus appLinksDeviceStatus) {
        AbstractC57230SjH abstractC57230SjH;
        C53914QiW c53914QiW;
        EnumC39776Iuj enumC39776IujA02;
        C24750yX.A0G(appLinksDeviceStatus, 0);
        AppLinksDeviceStatus appLinksDeviceStatus2 = this.deviceStatus;
        this.deviceStatus = appLinksDeviceStatus;
        if (this.isStarted.get()) {
            AbstractC57230SjH abstractC57230SjH2 = appLinksDeviceStatus2.hinge;
            if (abstractC57230SjH2 != null && (abstractC57230SjH = appLinksDeviceStatus.hinge) != null && !abstractC57230SjH2.equals(abstractC57230SjH) && (c53914QiW = this.device) != null && (enumC39776IujA02 = c53914QiW.A02()) != null && enumC39776IujA02 == EnumC39776Iuj.A04) {
                handleHingeStateChangeOnWD(appLinksDeviceStatus.hinge);
            }
            if (appLinksDeviceStatus2.allowSwitchToBTC() != appLinksDeviceStatus.allowSwitchToBTC()) {
                InterfaceC44618Kzc interfaceC44618Kzc = this.transportEventLogger;
                String str = this.deviceIdentifier;
                AppLinksDeviceConfig appLinksDeviceConfig = this.config;
                interfaceC44618Kzc.C0T(appLinksDeviceConfig.toDeviceConfig(), str, appLinksDeviceConfig.deviceSerial, appLinksDeviceStatus.allowSwitchToBTC());
                if (appLinksDeviceStatus.allowSwitchToBTC()) {
                    logTracing("device status changed to allow BTC");
                    teardownAndMaybeScheduleRetry("device status changed to allow BTC", true);
                }
            }
        }
    }

    public final void setOnDeviceStateChanged(InterfaceC44401Kw4 interfaceC44401Kw4) {
        this.onDeviceStateChanged = interfaceC44401Kw4;
    }

    public final void setSnamChannel(LocalChannel localChannel) {
        this.snamChannel = localChannel;
    }

    public final void startConnection() {
        this.onDebugStats.invoke("startConnection", this);
        logTracing("startConnection()");
        if (C18P.A1Z(this.enableEarlyVersionChecker$delegate)) {
            try {
                InterfaceC44501Kxj interfaceC44501Kxj = this.versionEnforcing;
                if (interfaceC44501Kxj != null) {
                    interfaceC44501Kxj.AEs(getVersionEnforcingDevice());
                }
            } catch (J0B e) {
                logTracing(AbstractC10760Rg.A1C("Stopping AppLinks. Version enforcing failed: ", e));
                setState(new PbY(e));
                String str = this.deviceIdentifier;
                AppLinksDeviceConfig appLinksDeviceConfig = this.config;
                logIneligibleVersionEvent(str, appLinksDeviceConfig.deviceSerial, appLinksDeviceConfig.deviceType.deviceName, e.error, AbstractC10760Rg.A1C("Version enforcing failed: ", e));
                teardown();
                this.onDebugStats.invoke(AbstractC10760Rg.A1C("Version enforcing failed: ", e), this);
                return;
            }
        }
        this.isStarted.set(true);
        subscribeToLinkFailureNotifications();
        InterfaceC44618Kzc interfaceC44618Kzc = this.transportEventLogger;
        String str2 = this.deviceIdentifier;
        AppLinksDeviceConfig appLinksDeviceConfig2 = this.config;
        interfaceC44618Kzc.C0T(appLinksDeviceConfig2.toDeviceConfig(), str2, appLinksDeviceConfig2.deviceSerial, this.deviceStatus.allowSwitchToBTC());
        this.linkedDeviceManager.addOnDeviceReadyStateListener(this.onDeviceReadyStateListener);
        if (!this.initWithWifiDirect || !this.config.supportsSwitchingToWifiDirect()) {
            linkSwitchToBtc();
        } else {
            logTracing("Link switching to WiFi Direct initially due to initWithWifiDirect being enabled.");
            linkSwitchToWifiDirect();
        }
    }

    public final void startDataXChannel() {
        C53914QiW c53914QiW = this.device;
        if (c53914QiW == null) {
            logErrorAndRetry(ERROR_MESSAGE_NO_DEVICE_FOUND_DATAX_CHANNEL_NOT_OPENED, "Missing device", null, false);
            return;
        }
        this.onDebugStats.invoke("Opening DataX channel", this);
        Integer num = this.dataXServiceId;
        int iIntValue = num != null ? num.intValue() : 42001;
        logTracing(AbstractC10760Rg.A0V("[DataX] Opening channel to service: ", iIntValue));
        LocalChannel localChannel = new LocalChannel(c53914QiW.A09.A00.A07, iIntValue);
        localChannel.onClosed = new AppLinksDevice$startDataXChannel$channel$1$1(this);
        localChannel.onReceived = new AppLinksDevice$startDataXChannel$channel$1$2(this);
        localChannel.onError = new AppLinksDevice$startDataXChannel$channel$1$3(this);
        this.channel = localChannel;
        this.onDebugStats.invoke("DataX channel opened", this);
        sendRegistration();
    }

    public final void startSnamChannel(boolean z) {
        this.onDebugStats.invoke("Opening SNAM channel", this);
        logTracing("Opening SNAM channel");
        C53914QiW c53914QiW = this.device;
        if (c53914QiW == null) {
            logErrorAndRetry(ERROR_MESSAGE_NO_DEVICE_FOUND_SNAM_CHANNEL_NOT_OPENED, "SNAM Missing device", null, false);
            return;
        }
        LocalChannel localChannel = new LocalChannel(c53914QiW.A09.A00.A07, 28);
        localChannel.onClosed = new AppLinksDevice$startSnamChannel$channel$1$1(this);
        localChannel.onReceived = new AppLinksDevice$startSnamChannel$channel$1$2(z, this);
        localChannel.onError = new AppLinksDevice$startSnamChannel$channel$1$3(z, this);
        this.snamChannel = localChannel;
        this.onDebugStats.invoke("SNAM channel opened", this);
        logTracing("SNAM channel opened");
        sendSnamStartOrStopSignal(localChannel, true);
        if (z) {
            return;
        }
        startDataXChannel();
    }

    public final void stop() {
        this.isStarted.set(false);
        this.pendingWifiLinkSwitch.set(false);
        this.linkedDeviceManager.removeOnDeviceReadyStateListener(this.onDeviceReadyStateListener);
        unsubscribeFromLinkFailureNotifications();
        teardown();
    }

    public final void teardown() {
        setState(new PbY(null));
        try {
            LocalChannel localChannel = this.channel;
            if (localChannel != null) {
                localChannel.close();
            }
        } catch (Throwable th) {
            C0AX.A00(th);
        }
        this.channel = null;
        try {
            LocalChannel localChannel2 = this.snamChannel;
            if (localChannel2 != null) {
                localChannel2.close();
            }
        } catch (Throwable th2) {
            C0AX.A00(th2);
        }
        this.snamChannel = null;
        this.device = null;
        InterfaceC880948m interfaceC880948m = this.retryJob;
        if (interfaceC880948m != null) {
            interfaceC880948m.ADv(null);
        }
        this.retryJob = null;
    }

    public String toString() {
        AppLinksDeviceConfig appLinksDeviceConfig = this.config;
        String str = appLinksDeviceConfig.deviceName;
        String str2 = appLinksDeviceConfig.deviceSerial;
        return AbstractC10760Rg.A0o(str, str2 != null ? C0CQ.A03(str2, 4) : null, C0CQ.A03(this.config.BtcAddress, 5), ' ', ' ');
    }

    public final void write(int i, int i2, ByteBuffer byteBuffer) {
        StringBuilder sbA0k;
        String str;
        C24750yX.A0G(byteBuffer, 2);
        LocalChannel localChannel = this.channel;
        if (localChannel == null) {
            sbA0k = AnonymousClass001.A0k();
            C18P.A1M("Message with type ", " and size ", sbA0k, i, i2);
            str = " dropped: No channel found.";
        } else if (byteBuffer.remaining() <= this.outgoingMtu) {
            sendOnChannelGuarded(localChannel, 0, byteBuffer);
            return;
        } else {
            sbA0k = AnonymousClass001.A0k();
            C18P.A1M("Message with type ", " and size ", sbA0k, i, i2);
            str = " dropped: Payload too large.";
        }
        logError(ERROR_MESSAGE_DATAX_SEND_ERROR, AnonymousClass001.A0e(str, sbA0k));
    }

    public final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
        }

        public static /* synthetic */ void getERROR_MESSAGE_INVALID_REGISTRATION_MESSAGE$annotations() {
        }

        /* renamed from: getERROR_MESSAGE_NO_CHANNEL_FOUND_NO_REGISTRATION_SENT$annotations */
        public static /* synthetic */ void m367xcbb52b32() {
        }

        /* renamed from: getERROR_MESSAGE_NO_DEVICE_FOUND_DATAX_CHANNEL_NOT_OPENED$annotations */
        public static /* synthetic */ void m368x998c7f2f() {
        }

        /* renamed from: getERROR_MESSAGE_NO_DEVICE_FOUND_SNAM_CHANNEL_NOT_OPENED$annotations */
        public static /* synthetic */ void m369x44b3e1bc() {
        }

        public static /* synthetic */ void getINCOMING_BUFFER_POOL_POLL_TIMEOUT_MS$annotations() {
        }

        public Companion() {
        }
    }

    /* renamed from: com.facebook.wearable.common.comms.hera.host.applinks.AppLinksDevice$handleHingeStateChangeOnWD$1 */
    public final class C02681 extends C0RQ implements Function1 {
        public C02681() {
            super(1);
        }

        public final void invoke(EnumC52208Pfx enumC52208Pfx) {
            C24750yX.A0G(enumC52208Pfx, 0);
            AppLinksDevice.this.logTracing(AbstractC10760Rg.A0Z("Link switch to BTC after hinge close failed: ", enumC52208Pfx.message));
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
            invoke((EnumC52208Pfx) obj);
            return C0Es.A00;
        }
    }

    /* renamed from: com.facebook.wearable.common.comms.hera.host.applinks.AppLinksDevice$linkSwitchToBtc$1 */
    public final /* synthetic */ class C02691 extends C0L1 implements Function1 {
        public C02691(Object obj) {
            super(1, obj, AppLinksDevice.class, "switchLinkCallback", "switchLinkCallback(Lcom/meta/wearable/applinks/sdk/utils/LinkSwitchError;)V", 0);
        }

        public final void invoke(EnumC52208Pfx enumC52208Pfx) {
            ((AppLinksDevice) AbstractC22356AkH.A0o(enumC52208Pfx, this)).switchLinkCallback(enumC52208Pfx);
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
            invoke((EnumC52208Pfx) obj);
            return C0Es.A00;
        }
    }

    /* renamed from: com.facebook.wearable.common.comms.hera.host.applinks.AppLinksDevice$linkSwitchToWifiDirect$1 */
    public final /* synthetic */ class C02701 extends C0L1 implements Function1 {
        public C02701(Object obj) {
            super(1, obj, AppLinksDevice.class, "switchLinkCallback", "switchLinkCallback(Lcom/meta/wearable/applinks/sdk/utils/LinkSwitchError;)V", 0);
        }

        public final void invoke(EnumC52208Pfx enumC52208Pfx) {
            ((AppLinksDevice) AbstractC22356AkH.A0o(enumC52208Pfx, this)).switchLinkCallback(enumC52208Pfx);
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
            invoke((EnumC52208Pfx) obj);
            return C0Es.A00;
        }
    }

    /* renamed from: com.facebook.wearable.common.comms.hera.host.applinks.AppLinksDevice$subscribeToLinkFailureNotifications$1 */
    public final class C02711 extends C0RQ implements Function2 {
        public C02711() {
            super(2);
        }

        public final void invoke(UUID uuid, Exception exc) {
            boolean zA0U = C24750yX.A0U(uuid, exc);
            if (uuid.equals(AppLinksDevice.this.config.serviceUUID)) {
                AppLinksDevice.this.logTracing(AbstractC10760Rg.A1C("Received DataX protocol error notification: ", exc));
                AppLinksDevice.this.linkSwitchSemaphore.release();
                AppLinksDevice.this.logErrorAndRetry(AppLinksDevice.ERROR_MESSAGE_BTC_LINK_SWITCH_FAILED, AbstractC10760Rg.A1C("Link switch to BTC failed: DataX protocol error - ", exc), AbstractC10760Rg.A1C("DataX protocol error: ", exc), zA0U);
            }
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
            invoke((UUID) obj, (Exception) obj2);
            return C0Es.A00;
        }
    }

    public /* synthetic */ AppLinksDevice(int i, int i2, UUID uuid, AppLinksDeviceConfig appLinksDeviceConfig, Integer num, Integer num2, C4D0 c4d0, int i3, InterfaceC44402Kw5 interfaceC44402Kw5, LinkedDeviceManager linkedDeviceManager, Function2 function2, C08Q c08q, InterfaceC44618Kzc interfaceC44618Kzc, Long l, InterfaceC44501Kxj interfaceC44501Kxj, boolean z, int i4, DefaultConstructorMarker defaultConstructorMarker) {
        this(i, i2, uuid, appLinksDeviceConfig, num, num2, c4d0, i3, interfaceC44402Kw5, linkedDeviceManager, function2, c08q, interfaceC44618Kzc, (i4 & Constants.LOAD_RESULT_MIXED_MODE_ATTEMPTED) != 0 ? null : l, (i4 & Constants.LOAD_RESULT_DEX2OAT_CLASSPATH_SET) != 0 ? null : interfaceC44501Kxj, (i4 & Constants.LOAD_RESULT_PGO) != 0 ? false : z);
    }
}
