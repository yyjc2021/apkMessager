package com.facebook.wearable.common.comms.hera.host.applinks;

import android.content.Context;
import android.os.Build;
import com.facebook.proxygen.LigerHttpResponseHandler;
import com.facebook.wearable.common.comms.hera.shared.soloader.HeraNativeLoader;
import com.meta.wearable.warp.core.intf.transport.IJavaTransport;
import com.meta.wearable.warp.core.utils.logging.WarpLog;
import dalvik.annotation.optimization.NeverInline;
import java.nio.ByteBuffer;
import java.util.Collection;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.concurrent.atomic.AtomicBoolean;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.DefaultConstructorMarker;
import p000X.AbstractC10760Rg;
import p000X.AbstractC12100Xa;
import p000X.AbstractC165627oS;
import p000X.AbstractC22361AkM;
import p000X.AbstractC36435HSq;
import p000X.AbstractC36438HSt;
import p000X.AbstractC42501to;
import p000X.AbstractC42631u1;
import p000X.AbstractC42681u7;
import p000X.AbstractC63382tr;
import p000X.AbstractC93744aC;
import p000X.AnonymousClass001;
import p000X.C0AX;
import p000X.C0Es;
import p000X.C0LZ;
import p000X.C0NU;
import p000X.C0RG;
import p000X.C0RQ;
import p000X.C17K;
import p000X.C18N;
import p000X.C18O;
import p000X.C18P;
import p000X.C24750yX;
import p000X.C270717q;
import p000X.C46119Lqo;
import p000X.C4D0;
import p000X.E9A;
import p000X.EnumC39788Iuv;
import p000X.InterfaceC09350Kg;
import p000X.InterfaceC44401Kw4;
import p000X.InterfaceC44402Kw5;
import p000X.InterfaceC44501Kxj;
import p000X.InterfaceC44618Kzc;
import p000X.J1K;
import p000X.KQ2;

/* loaded from: classes8.dex */
public final class AppLinksTransportProvider implements IJavaTransport, E9A {
    public static final Companion Companion = new Companion();
    public static final int DATAX_INCOMING_MTU = 16379;
    public static final int DATAX_OUTGOING_MTU = 960;
    public final C4D0 coroutineScope;
    public final Integer dataXServiceId;
    public final Map deviceDebugStats;
    public final Function0 hasBtPermissions;
    public InterfaceC44402Kw5 inQueue;
    public volatile String initStats;
    public final boolean initWithWifiDirect;
    public final AtomicBoolean isStarted;
    public final LinkedDeviceManager linkedDeviceManager;
    public final Map linkedDevices;
    public final int localNodeId;
    public final Map minFirmwareVersionsForWifiDirect;
    public final Function1 onDeviceDiscoveredListener;
    public final Function1 onDeviceGoneListener;
    public final List onDeviceStateChangedListeners;
    public final Function1 onDeviceStatusUpdatedListener;
    public Function3 onRemoteAvailability;
    public final Map remoteNodeIdToLinkedDevices;
    public final Integer snAppId;
    public final InterfaceC44618Kzc transportEventLogger;
    public final InterfaceC44501Kxj versionEnforcing;
    public final AtomicBoolean wifiDirectRequestedForPeerVideo;

    /* renamed from: com.facebook.wearable.common.comms.hera.host.applinks.AppLinksTransportProvider$1 */
    public final class C02731 extends C0RQ implements Function0 {
        public final /* synthetic */ Context $appContext;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C02731(Context context) {
            super(0);
            this.$appContext = context;
        }

        /* JADX WARN: Removed duplicated region for block: B:6:0x0011  */
        @Override // kotlin.jvm.functions.Function0
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        public final Boolean invoke() {
            boolean z;
            if (Build.VERSION.SDK_INT >= 31) {
                z = this.$appContext.checkSelfPermission("android.permission.BLUETOOTH_CONNECT") == 0;
            }
            return Boolean.valueOf(z);
        }
    }

    @DebugMetadata(m488c = "com.facebook.wearable.common.comms.hera.host.applinks.AppLinksTransportProvider$onBluetoothPermissionsChanged$1", m489f = "AppLinksTransportProvider.kt", i = {}, m490l = {}, m491m = "invokeSuspend", n = {}, s = {})
    /* renamed from: com.facebook.wearable.common.comms.hera.host.applinks.AppLinksTransportProvider$onBluetoothPermissionsChanged$1 */
    public final class C02751 extends C0NU implements Function2 {
        public int label;

        public C02751(InterfaceC09350Kg interfaceC09350Kg) {
            super(2, interfaceC09350Kg);
        }

        @Override // p000X.AbstractC09620Lt
        public final InterfaceC09350Kg create(Object obj, InterfaceC09350Kg interfaceC09350Kg) {
            return AppLinksTransportProvider.this.new C02751(interfaceC09350Kg);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(C4D0 c4d0, InterfaceC09350Kg interfaceC09350Kg) {
            return AppLinksTransportProvider.this.new C02751(interfaceC09350Kg).invokeSuspend(C0Es.A00);
        }

        @Override // p000X.AbstractC09620Lt
        public final Object invokeSuspend(Object obj) {
            if (this.label != 0) {
                throw AnonymousClass001.A0N();
            }
            C0AX.A01(obj);
            AppLinksTransportProvider.this.reconfigure();
            return C0Es.A00;
        }
    }

    public AppLinksTransportProvider(Context context, C4D0 c4d0, int i, LinkedDeviceManager linkedDeviceManager, Integer num, Integer num2, InterfaceC44618Kzc interfaceC44618Kzc, Map map, InterfaceC44501Kxj interfaceC44501Kxj, Function0 function0, boolean z) {
        C18O.A1M(c4d0, 2, linkedDeviceManager);
        AbstractC93744aC.A1L(interfaceC44618Kzc, 7, function0);
        this.coroutineScope = c4d0;
        this.localNodeId = i;
        this.linkedDeviceManager = linkedDeviceManager;
        this.dataXServiceId = num;
        this.snAppId = num2;
        this.transportEventLogger = interfaceC44618Kzc;
        this.minFirmwareVersionsForWifiDirect = map;
        this.versionEnforcing = interfaceC44501Kxj;
        this.hasBtPermissions = function0;
        this.initWithWifiDirect = z;
        this.initStats = "Pending Initialization";
        this.linkedDevices = C18N.A10();
        this.onDeviceStateChangedListeners = AnonymousClass001.A0t();
        this.remoteNodeIdToLinkedDevices = C18N.A10();
        this.deviceDebugStats = C18N.A10();
        this.isStarted = AbstractC36435HSq.A1K(false);
        this.wifiDirectRequestedForPeerVideo = AbstractC36435HSq.A1K(false);
        this.onDeviceDiscoveredListener = new AppLinksTransportProvider$onDeviceDiscoveredListener$1(this);
        this.onDeviceGoneListener = new AppLinksTransportProvider$onDeviceGoneListener$1(this);
        this.onDeviceStatusUpdatedListener = new AppLinksTransportProvider$onDeviceStatusUpdatedListener$1(this);
        HeraNativeLoader.load();
        C0LZ c0lz = c4d0.getCoroutineContext().get(C17K.A00);
        c0lz = c0lz instanceof AbstractC63382tr ? c0lz : null;
        AbstractC63382tr abstractC63382tr = AbstractC42501to.A00;
        if (C24750yX.areEqual(c0lz, AbstractC42631u1.A00)) {
            throw AnonymousClass001.A0P("AppLinksTransportProvider must not run on Main thread");
        }
        linkedDeviceManager.addOnDeviceStateChangedListener(new InterfaceC44401Kw4() { // from class: com.facebook.wearable.common.comms.hera.host.applinks.AppLinksTransportProvider.3
            @Override // p000X.InterfaceC44401Kw4
            public final void invoke(C46119Lqo c46119Lqo, J1K j1k) {
                C24750yX.A0I(c46119Lqo, j1k);
                AppLinksTransportProvider appLinksTransportProvider = AppLinksTransportProvider.this;
                synchronized (appLinksTransportProvider.onDeviceStateChangedListeners) {
                    Iterator it = appLinksTransportProvider.onDeviceStateChangedListeners.iterator();
                    while (it.hasNext()) {
                        ((InterfaceC44401Kw4) it.next()).invoke(c46119Lqo, j1k);
                    }
                }
            }
        });
    }

    public static /* synthetic */ void getLinkedDevices$annotations() {
    }

    public static /* synthetic */ void getRemoteNodeIdToLinkedDevices$annotations() {
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void logTracing(String str) {
        WarpLog.Companion.m483i(AppLinksTransportProviderKt.TAG, str);
        this.transportEventLogger.Cbj(str);
    }

    @Override // p000X.E9A
    @NeverInline
    public void addOnDeviceStateChangedListener(InterfaceC44401Kw4 interfaceC44401Kw4) {
        C24750yX.A0G(interfaceC44401Kw4, 0);
        synchronized (this.onDeviceStateChangedListeners) {
            this.onDeviceStateChangedListeners.add(interfaceC44401Kw4);
        }
    }

    public final String getDebugStats() {
        String strA0j;
        String str = this.linkedDeviceManager.debugStat;
        if (str == null) {
            str = this.initStats;
        }
        synchronized (this.deviceDebugStats) {
            strA0j = C18O.A0j("\n", this.deviceDebugStats.entrySet(), AppLinksTransportProvider$getDebugStats$1$1.INSTANCE);
        }
        return AbstractC10760Rg.A0b(str, strA0j, '\n');
    }

    public final Map getLinkedDevices() {
        return this.linkedDevices;
    }

    @Override // com.meta.wearable.warp.core.intf.transport.IJavaTransport
    public int getMtu() {
        return DATAX_OUTGOING_MTU;
    }

    public final Map getRemoteNodeIdToLinkedDevices() {
        return this.remoteNodeIdToLinkedDevices;
    }

    @Override // com.meta.wearable.warp.core.intf.transport.IJavaTransport
    public void init(InterfaceC44402Kw5 interfaceC44402Kw5, Function3 function3) {
        C24750yX.A0I(interfaceC44402Kw5, function3);
        this.inQueue = interfaceC44402Kw5;
        this.onRemoteAvailability = function3;
        this.initStats = "Initializing...";
    }

    public final void maybeRequestLinkSwitchToWifiDirect(int i) {
        AppLinksDevice appLinksDevice = (AppLinksDevice) AbstractC93744aC.A0h(this.remoteNodeIdToLinkedDevices, i);
        if (appLinksDevice == null) {
            logTracing(AbstractC10760Rg.A0R("Wi-Fi Direct link switch request ignored. No linked device found for nodeID ", '.', i));
        } else {
            appLinksDevice.linkSwitchToWifiDirect();
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:9:0x0023, code lost:
    
        logTracing(p000X.AbstractC10760Rg.A0Z("Requesting Wi-Fi Direct link switch for peer video for ", r2.config.deviceSerial));
        r2.linkSwitchToWifiDirect();
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void maybeRequestLinkSwitchToWifiDirectForPeerVideo() {
        this.wifiDirectRequestedForPeerVideo.set(true);
        synchronized (this.linkedDevices) {
            Iterator itA0u = C18O.A0u(this.linkedDevices);
            while (true) {
                if (!itA0u.hasNext()) {
                    break;
                }
                AppLinksDevice appLinksDevice = (AppLinksDevice) itA0u.next();
                if (appLinksDevice.config.shouldSwitchToWifiDirectForPeerVideo()) {
                    break;
                }
            }
        }
    }

    public final void onBluetoothPermissionsChanged() {
        if (this.isStarted.get()) {
            logTracing("BT Permissions changed while transport is started. Reconfiguring transport.");
            AbstractC42681u7.A02(null, null, new C02751(null), this.coroutineScope, 3);
        }
    }

    public final synchronized void reconfigure() {
        List listA0s;
        boolean zA1a = AbstractC165627oS.A1a(this.hasBtPermissions);
        this.initStats = AbstractC10760Rg.A1D("Reconfiguring... hasBtPermissions = ", zA1a);
        logTracing(AbstractC10760Rg.A1D("Reconfiguring transport... hasBtPermissions = ", zA1a));
        synchronized (this.linkedDevices) {
            Collection collectionValues = this.linkedDevices.values();
            LinkedHashMap linkedHashMapA10 = C18N.A10();
            for (Object obj : collectionValues) {
                ((List) AbstractC22361AkM.A0n(((AppLinksDevice) obj).config.deviceType.category, linkedHashMapA10)).add(obj);
            }
            Iterator itA10 = AnonymousClass001.A10(linkedHashMapA10);
            while (itA10.hasNext()) {
                Map.Entry entryA13 = AnonymousClass001.A13(itA10);
                EnumC39788Iuv enumC39788Iuv = (EnumC39788Iuv) entryA13.getKey();
                List list = (List) entryA13.getValue();
                StringBuilder sbA0k = AnonymousClass001.A0k();
                AbstractC36438HSt.A1X("Found ", sbA0k, list);
                logTracing(AnonymousClass001.A0Z(enumC39788Iuv, " devices under category ", sbA0k));
                Object obj2 = null;
                AppLinksDevice appLinksDevice = (!zA1a || (listA0s = AbstractC12100Xa.A0s(list, new C270717q(new Function1[]{AppLinksTransportProvider$reconfigure$1$2$deviceToActivate$2.INSTANCE, AppLinksTransportProvider$reconfigure$1$2$deviceToActivate$3.INSTANCE, AppLinksTransportProvider$reconfigure$1$2$deviceToActivate$4.INSTANCE}, 2))) == null) ? null : (AppLinksDevice) AbstractC12100Xa.A0U(listA0s);
                Iterator it = list.iterator();
                while (true) {
                    if (!it.hasNext()) {
                        break;
                    }
                    Object next = it.next();
                    if (((AppLinksDevice) next).isStarted.get()) {
                        obj2 = next;
                        break;
                    }
                }
                AppLinksDevice appLinksDevice2 = (AppLinksDevice) obj2;
                if (!C24750yX.areEqual(appLinksDevice, appLinksDevice2)) {
                    StringBuilder sbA0k2 = AnonymousClass001.A0k();
                    sbA0k2.append("Decide to switch from (");
                    sbA0k2.append(appLinksDevice2 == null ? LigerHttpResponseHandler.DEFAULT_REASON : appLinksDevice2);
                    sbA0k2.append(") to device (");
                    logTracing(AnonymousClass001.A0a(appLinksDevice == null ? LigerHttpResponseHandler.DEFAULT_REASON : appLinksDevice, sbA0k2));
                    if (appLinksDevice2 != null) {
                        appLinksDevice2.stop();
                    }
                    if (appLinksDevice != null) {
                        appLinksDevice.startConnection();
                        if (this.wifiDirectRequestedForPeerVideo.get() && appLinksDevice.config.shouldSwitchToWifiDirectForPeerVideo()) {
                            appLinksDevice.linkSwitchToWifiDirect();
                        }
                    }
                }
            }
        }
    }

    public void removeOnDeviceStateChangedListener(InterfaceC44401Kw4 interfaceC44401Kw4) {
        C24750yX.A0G(interfaceC44401Kw4, 0);
        synchronized (this.onDeviceStateChangedListeners) {
            this.onDeviceStateChangedListeners.remove(interfaceC44401Kw4);
        }
    }

    @Override // com.meta.wearable.warp.core.intf.transport.IJavaTransport
    public boolean start() {
        if (this.inQueue == null) {
            throw C18N.A0k();
        }
        if (this.isStarted.getAndSet(true)) {
            logTracing("Already started.");
            return true;
        }
        this.transportEventLogger.Cbh(C0RG.A01, null);
        this.initStats = "Started. Awaiting device discovery...";
        this.linkedDeviceManager.addOnDeviceDiscoveredListener(new C0277x35086570(this.onDeviceDiscoveredListener));
        this.linkedDeviceManager.addOnDeviceGoneListener(new C0277x35086570(this.onDeviceGoneListener));
        this.linkedDeviceManager.addOnDeviceStatusUpdatedListener(this.onDeviceStatusUpdatedListener);
        this.linkedDeviceManager.start();
        return true;
    }

    @Override // com.meta.wearable.warp.core.intf.transport.IJavaTransport
    public void stop() {
        this.wifiDirectRequestedForPeerVideo.set(false);
        if (!this.isStarted.getAndSet(false)) {
            logTracing("Already stopped.");
        } else {
            this.initStats = "Pending stop";
            stopInternal();
        }
    }

    public final void stopInternal() {
        logTracing("Stopping...");
        this.linkedDeviceManager.removeOnDeviceDiscoveredListener(new C0277x35086570(this.onDeviceDiscoveredListener));
        this.linkedDeviceManager.removeOnDeviceGoneListener(new C0277x35086570(this.onDeviceGoneListener));
        this.linkedDeviceManager.removeOnDeviceStatusUpdatedListener(this.onDeviceStatusUpdatedListener);
        synchronized (this.linkedDevices) {
            Iterator itA12 = AnonymousClass001.A12(this.linkedDevices);
            while (itA12.hasNext()) {
                ((AppLinksDevice) C18P.A0g(itA12)).stop();
            }
            this.linkedDevices.clear();
        }
        synchronized (this.remoteNodeIdToLinkedDevices) {
            this.remoteNodeIdToLinkedDevices.clear();
        }
        this.linkedDeviceManager.stop();
        synchronized (this.deviceDebugStats) {
            this.deviceDebugStats.clear();
        }
        this.initStats = "Link Closed";
        logTracing("Stopped...");
        this.transportEventLogger.Cbi();
    }

    @Override // com.meta.wearable.warp.core.intf.transport.IJavaTransport
    public void write(int i, int i2, ByteBuffer byteBuffer, int i3) {
        C24750yX.A0G(byteBuffer, 2);
        synchronized (this.remoteNodeIdToLinkedDevices) {
            AppLinksDevice appLinksDevice = (AppLinksDevice) AbstractC93744aC.A0h(this.remoteNodeIdToLinkedDevices, i3);
            if (appLinksDevice == null) {
                logTracing(AbstractC10760Rg.A0q("Message with type ", " and size ", " dropped: No linked device found.", i, i2));
            } else {
                appLinksDevice.write(i, i2, byteBuffer);
            }
        }
    }

    public final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
        }

        public Companion() {
        }
    }

    public /* synthetic */ AppLinksTransportProvider(Context context, C4D0 c4d0, int i, LinkedDeviceManager linkedDeviceManager, Integer num, Integer num2, InterfaceC44618Kzc interfaceC44618Kzc, Map map, InterfaceC44501Kxj interfaceC44501Kxj, Function0 function0, boolean z, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this(context, c4d0, i, linkedDeviceManager, (i2 & 16) != 0 ? null : num, (i2 & 32) != 0 ? null : num2, (i2 & 64) != 0 ? new KQ2() : interfaceC44618Kzc, (i2 & 128) != 0 ? null : map, (i2 & 256) != 0 ? null : interfaceC44501Kxj, (i2 & 512) != 0 ? new C02731(context) : function0, (i2 & 1024) != 0 ? false : z);
    }
}
