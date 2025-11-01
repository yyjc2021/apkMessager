package com.facebook.wearable.common.comms.hera.host.applinks;

import android.content.Context;
import com.facebook.wearable.common.comms.hera.host.applinks.AppLinksDeviceConfig;
import com.meta.wearable.warp.core.utils.logging.WarpLog;
import java.util.Collection;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.UUID;
import java.util.concurrent.CopyOnWriteArrayList;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;
import p000X.AbstractC10760Rg;
import p000X.AbstractC12100Xa;
import p000X.AbstractC16250gj;
import p000X.AbstractC18130li;
import p000X.AbstractC22352AkD;
import p000X.AbstractC22353AkE;
import p000X.AbstractC22354AkF;
import p000X.AbstractC57230SjH;
import p000X.AbstractC93764aE;
import p000X.AnonymousClass001;
import p000X.C18N;
import p000X.C18P;
import p000X.C24750yX;
import p000X.C39708Itd;
import p000X.C39709Ite;
import p000X.C40307J9c;
import p000X.C40354JAx;
import p000X.C51251OoY;
import p000X.C52859Puf;
import p000X.C53914QiW;
import p000X.C53922Qix;
import p000X.E9A;
import p000X.EnumC39879IwO;
import p000X.EnumC39954Ixb;
import p000X.InterfaceC44401Kw4;
import p000X.InterfaceC44618Kzc;
import p000X.InterfaceC55838Rql;
import p000X.JZ8;
import p000X.KQ2;
import p000X.ST6;
import p000X.ST7;
import p000X.ST8;
import p000X.ST9;
import p000X.STA;
import p000X.STB;
import p000X.STC;
import p000X.STD;
import p000X.STL;
import p000X.STM;
import p000X.STN;
import p000X.STO;
import redex.C$StoreFenceHelper;

/* loaded from: classes8.dex */
public final class LinkedDeviceManager implements E9A {
    public static final Companion Companion = new Companion();
    public static final List DEFAULT_SUPPORTED_DEVICE_TYPES = AbstractC16250gj.A1H(EnumC39954Ixb.A03, EnumC39954Ixb.A05, EnumC39954Ixb.A07, EnumC39954Ixb.A09, EnumC39954Ixb.A0B, EnumC39954Ixb.A06, EnumC39954Ixb.A08, EnumC39954Ixb.A04, EnumC39954Ixb.A02);
    public static final String TAG = "Hera.LinkedDeviceMgr";
    public final Context applicationContext;
    public Function2 applinkErrorCallback;
    public String debugStat;
    public final boolean elevateLogLevel;
    public final boolean isReleaseBuild;
    public final Object lamLock;
    public C53922Qix linkedAppManager;
    public final InterfaceC55838Rql linkedAppStoreImpl;
    public final Map linkedDeviceConfigs;
    public final Map linkedDeviceConfigsCached;
    public boolean linkedDeviceConfigsReceived;
    public boolean linkedDeviceConfigsReceivedCached;
    public final Map linkedDeviceStatuses;
    public final CopyOnWriteArrayList onAllDevicesDiscoveredListeners;
    public final CopyOnWriteArrayList onDeviceDiscoveredListeners;
    public final List onDeviceGoneListeners;
    public final List onDeviceReadyStateListeners;
    public final CopyOnWriteArrayList onDeviceStateChangedListeners;
    public final List onDeviceStatusUpdatedListeners;
    public final List supportedDevices;
    public final InterfaceC44618Kzc transportEventLogger;

    public LinkedDeviceManager(Context context, boolean z, List list, InterfaceC44618Kzc interfaceC44618Kzc, boolean z2) {
        AbstractC93764aE.A0k(1, context, list, interfaceC44618Kzc);
        this.isReleaseBuild = z;
        this.supportedDevices = list;
        this.transportEventLogger = interfaceC44618Kzc;
        this.elevateLogLevel = z2;
        this.onDeviceDiscoveredListeners = new CopyOnWriteArrayList();
        this.onAllDevicesDiscoveredListeners = new CopyOnWriteArrayList();
        this.onDeviceStatusUpdatedListeners = AnonymousClass001.A0t();
        this.onDeviceGoneListeners = AnonymousClass001.A0t();
        this.onDeviceReadyStateListeners = AnonymousClass001.A0t();
        this.onDeviceStateChangedListeners = new CopyOnWriteArrayList();
        Context contextA08 = AbstractC22353AkE.A08(context);
        this.applicationContext = contextA08;
        this.linkedAppStoreImpl = new LinkedAppStoreImpl(new LinkedAppPrefs(contextA08).get(LinkedAppPrefsStore.APP_IDENTITY));
        this.linkedDeviceConfigs = C18N.A10();
        this.linkedDeviceConfigsCached = C18N.A10();
        this.linkedDeviceStatuses = C18N.A10();
        this.lamLock = AnonymousClass001.A0S();
    }

    private final void announceDeviceStatusUpdated(List list, AppLinksDeviceStatus appLinksDeviceStatus) {
        Iterator it = list.iterator();
        while (it.hasNext()) {
            AbstractC22352AkD.A1V(it.next(), appLinksDeviceStatus);
        }
    }

    private final void announceGoneDeviceConfigs(List list, Map map) {
        Iterator itA12 = AnonymousClass001.A12(map);
        while (itA12.hasNext()) {
            AppLinksDeviceConfig appLinksDeviceConfig = (AppLinksDeviceConfig) C18P.A0g(itA12);
            Iterator it = list.iterator();
            while (it.hasNext()) {
                ((AppLinksDeviceConfigListener) it.next()).invoke(appLinksDeviceConfig);
            }
        }
    }

    private final void announceLinkedDeviceConfigs(List list) {
        synchronized (this.linkedDeviceConfigs) {
            Iterator itA12 = AnonymousClass001.A12(this.linkedDeviceConfigs);
            while (itA12.hasNext()) {
                AppLinksDeviceConfig appLinksDeviceConfig = (AppLinksDeviceConfig) C18P.A0g(itA12);
                Iterator it = list.iterator();
                while (it.hasNext()) {
                    ((AppLinksDeviceConfigListener) it.next()).invoke(appLinksDeviceConfig);
                }
            }
        }
    }

    private final void announceLinkedDeviceConfigsToAllDevicesListeners(List list) {
        synchronized (this.linkedDeviceConfigs) {
            Iterator it = list.iterator();
            while (it.hasNext()) {
                ((AppLinksDeviceConfigsListener) it.next()).invoke(AbstractC12100Xa.A0m(this.linkedDeviceConfigs.values()));
            }
        }
    }

    private final void announceLinkedDeviceDiscovered(Collection collection, List list) {
        Iterator it = collection.iterator();
        while (it.hasNext()) {
            AppLinksDeviceConfig appLinksDeviceConfig = (AppLinksDeviceConfig) it.next();
            Iterator it2 = list.iterator();
            while (it2.hasNext()) {
                ((InterfaceC44401Kw4) it2.next()).invoke(appLinksDeviceConfig.toDeviceConfig(), C39708Itd.A00);
            }
        }
    }

    private final void announceLinkedDeviceGone(Collection collection, List list) {
        Iterator it = collection.iterator();
        while (it.hasNext()) {
            AppLinksDeviceConfig appLinksDeviceConfig = (AppLinksDeviceConfig) it.next();
            Iterator it2 = list.iterator();
            while (it2.hasNext()) {
                ((InterfaceC44401Kw4) it2.next()).invoke(appLinksDeviceConfig.toDeviceConfig(), C39709Ite.A00);
            }
        }
    }

    private final void clearLinkedDeviceConfigs() {
        this.linkedDeviceConfigs.clear();
        this.linkedDeviceConfigsReceived = false;
    }

    public static /* synthetic */ void getLinkedAppManager$annotations() {
    }

    public static /* synthetic */ void getLinkedDeviceConfigs$annotations() {
    }

    public static /* synthetic */ void getLinkedDeviceConfigsCached$annotations() {
    }

    public static /* synthetic */ void getLinkedDeviceConfigsReceived$annotations() {
    }

    public static /* synthetic */ void getLinkedDeviceConfigsReceivedCached$annotations() {
    }

    public static /* synthetic */ void getOnAllDevicesDiscoveredListeners$annotations() {
    }

    public static /* synthetic */ void getOnDeviceDiscoveredListeners$annotations() {
    }

    public static /* synthetic */ void getOnDeviceGoneListeners$annotations() {
    }

    public static /* synthetic */ void getOnDeviceReadyStateListeners$annotations() {
    }

    public static /* synthetic */ void getOnDeviceStatusUpdatedListeners$annotations() {
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void logError(String str, String str2) {
        String strA0Z;
        WarpLog.Companion companion = WarpLog.Companion;
        if (str2 == null || (strA0Z = AbstractC10760Rg.A0Z(" - ", str2)) == null) {
            strA0Z = "";
        }
        companion.m481e(TAG, AbstractC10760Rg.A0k("LDM Error: ", str, strA0Z), new String[0]);
        this.transportEventLogger.Cbg(str, str2);
    }

    public static /* synthetic */ void logError$default(LinkedDeviceManager linkedDeviceManager, String str, String str2, int i, Object obj) {
        if ((i & 2) != 0) {
            str2 = null;
        }
        linkedDeviceManager.logError(str, str2);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void logTracing(String str) {
        WarpLog.Companion.m483i(TAG, AbstractC10760Rg.A0Z("LDM Tracing: ", str));
        this.transportEventLogger.Cbj(str);
    }

    private final void logWarning(String str) {
        WarpLog.Companion.m486w(TAG, AbstractC10760Rg.A0Z("LDM Warning: ", str), (Throwable) null);
        this.transportEventLogger.Cbj(str);
    }

    private final C53922Qix makeLam() {
        Context context = this.applicationContext;
        ExecutorService executorServiceNewCachedThreadPool = Executors.newCachedThreadPool();
        C24750yX.A0C(executorServiceNewCachedThreadPool);
        InterfaceC55838Rql interfaceC55838Rql = this.linkedAppStoreImpl;
        boolean z = this.isReleaseBuild;
        boolean z2 = this.elevateLogLevel;
        EnumC39879IwO enumC39879IwO = EnumC39879IwO.A02;
        JZ8 jz8 = new JZ8();
        jz8.A02 = z;
        jz8.A01 = z2;
        jz8.A00 = enumC39879IwO;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        C53922Qix c53922Qix = new C53922Qix(context, jz8, interfaceC55838Rql, executorServiceNewCachedThreadPool);
        LinkedDeviceManager$makeLam$1$1 linkedDeviceManager$makeLam$1$1 = new LinkedDeviceManager$makeLam$1$1(this);
        C51251OoY c51251OoY = c53922Qix.A04;
        c51251OoY.A0E = linkedDeviceManager$makeLam$1$1;
        c51251OoY.A0D = new LinkedDeviceManager$makeLam$1$2(this);
        c51251OoY.A0G = new LinkedDeviceManager$makeLam$1$3(this);
        c51251OoY.A0I = new LinkedDeviceManager$makeLam$1$4(this);
        c51251OoY.A0J = new LinkedDeviceManager$makeLam$1$5(this);
        c51251OoY.A0H = new LinkedDeviceManager$makeLam$1$6(this);
        c51251OoY.A0F = new LinkedDeviceManager$makeLam$1$7(this);
        return c53922Qix;
    }

    public final void addOnAllDevicesDiscoveredListener(AppLinksDeviceConfigsListener appLinksDeviceConfigsListener) {
        C24750yX.A0G(appLinksDeviceConfigsListener, 0);
        synchronized (this.onAllDevicesDiscoveredListeners) {
            if (!this.onAllDevicesDiscoveredListeners.contains(appLinksDeviceConfigsListener)) {
                this.onAllDevicesDiscoveredListeners.add(appLinksDeviceConfigsListener);
                announceLinkedDeviceConfigsToAllDevicesListeners(C24750yX.A07(appLinksDeviceConfigsListener));
            }
        }
    }

    public final void addOnDeviceDiscoveredListener(AppLinksDeviceConfigListener appLinksDeviceConfigListener) {
        C24750yX.A0G(appLinksDeviceConfigListener, 0);
        synchronized (this.onDeviceDiscoveredListeners) {
            if (!this.onDeviceDiscoveredListeners.contains(appLinksDeviceConfigListener)) {
                this.onDeviceDiscoveredListeners.add(appLinksDeviceConfigListener);
                announceLinkedDeviceConfigs(C24750yX.A07(appLinksDeviceConfigListener));
            }
        }
    }

    public final void addOnDeviceGoneListener(AppLinksDeviceConfigListener appLinksDeviceConfigListener) {
        C24750yX.A0G(appLinksDeviceConfigListener, 0);
        synchronized (this.onDeviceGoneListeners) {
            if (!this.onDeviceGoneListeners.contains(appLinksDeviceConfigListener)) {
                this.onDeviceGoneListeners.add(appLinksDeviceConfigListener);
            }
        }
    }

    public final void addOnDeviceReadyStateListener(Function2 function2) {
        C24750yX.A0G(function2, 0);
        synchronized (this.onDeviceReadyStateListeners) {
            if (!this.onDeviceReadyStateListeners.contains(function2)) {
                this.onDeviceReadyStateListeners.add(function2);
            }
        }
    }

    @Override // p000X.E9A
    public void addOnDeviceStateChangedListener(InterfaceC44401Kw4 interfaceC44401Kw4) {
        C24750yX.A0G(interfaceC44401Kw4, 0);
        synchronized (this.onDeviceStateChangedListeners) {
            this.onDeviceStateChangedListeners.add(interfaceC44401Kw4);
        }
        synchronized (this.linkedDeviceConfigs) {
            announceLinkedDeviceDiscovered(this.linkedDeviceConfigs.values(), C24750yX.A07(interfaceC44401Kw4));
        }
    }

    public final void addOnDeviceStatusUpdatedListener(Function1 function1) {
        C24750yX.A0G(function1, 0);
        synchronized (this.onDeviceStatusUpdatedListeners) {
            if (!this.onDeviceStatusUpdatedListeners.contains(function1)) {
                this.onDeviceStatusUpdatedListeners.add(function1);
            }
        }
    }

    public final void announceDeviceReadyState(C53914QiW c53914QiW, boolean z) {
        C24750yX.A0G(c53914QiW, 0);
        synchronized (this.onDeviceReadyStateListeners) {
            Iterator it = this.onDeviceReadyStateListeners.iterator();
            while (it.hasNext()) {
                AbstractC22354AkF.A1Y(c53914QiW, (Function2) it.next(), z);
            }
        }
    }

    public final Function2 getApplinkErrorCallback() {
        return this.applinkErrorCallback;
    }

    public final AppLinksDeviceStatus getCurrentStatusForDevice(UUID uuid) {
        AppLinksDeviceStatus appLinksDeviceStatus;
        C24750yX.A0G(uuid, 0);
        synchronized (this.linkedDeviceStatuses) {
            appLinksDeviceStatus = (AppLinksDeviceStatus) this.linkedDeviceStatuses.get(uuid);
        }
        return appLinksDeviceStatus;
    }

    public final String getDebugStat() {
        return this.debugStat;
    }

    public final C53922Qix getLinkedAppManager() {
        return this.linkedAppManager;
    }

    public final Map getLinkedDeviceConfigs() {
        return this.linkedDeviceConfigs;
    }

    public final Map getLinkedDeviceConfigsCached() {
        return this.linkedDeviceConfigsCached;
    }

    public final boolean getLinkedDeviceConfigsReceived() {
        return this.linkedDeviceConfigsReceived;
    }

    public final boolean getLinkedDeviceConfigsReceivedCached() {
        return this.linkedDeviceConfigsReceivedCached;
    }

    public final CopyOnWriteArrayList getOnAllDevicesDiscoveredListeners() {
        return this.onAllDevicesDiscoveredListeners;
    }

    public final CopyOnWriteArrayList getOnDeviceDiscoveredListeners() {
        return this.onDeviceDiscoveredListeners;
    }

    public final List getOnDeviceGoneListeners() {
        return this.onDeviceGoneListeners;
    }

    public final List getOnDeviceReadyStateListeners() {
        return this.onDeviceReadyStateListeners;
    }

    public final List getOnDeviceStatusUpdatedListeners() {
        return this.onDeviceStatusUpdatedListeners;
    }

    public final Boolean hasSupportedDevice() {
        Boolean boolA0q;
        synchronized (this.linkedDeviceConfigs) {
            boolA0q = this.linkedDeviceConfigsReceivedCached ? AbstractC22353AkE.A0q(this.linkedDeviceConfigsCached.isEmpty()) : null;
        }
        return boolA0q;
    }

    public final Boolean hasSupportedDeviceForPeerVideo() {
        Boolean boolValueOf;
        synchronized (this.linkedDeviceConfigs) {
            if (this.linkedDeviceConfigsReceivedCached) {
                Map map = this.linkedDeviceConfigsCached;
                boolean z = false;
                if (!map.isEmpty()) {
                    Iterator itA12 = AnonymousClass001.A12(map);
                    while (true) {
                        if (!itA12.hasNext()) {
                            break;
                        }
                        if (((AppLinksDeviceConfig) C18P.A0g(itA12)).deviceType.peerVideoSupported) {
                            z = true;
                            break;
                        }
                    }
                }
                boolValueOf = Boolean.valueOf(z);
            } else {
                boolValueOf = null;
            }
        }
        return boolValueOf;
    }

    public final void onDeviceConfig(List list) {
        int i;
        C24750yX.A0G(list, 0);
        logTracing(AbstractC10760Rg.A0i("Found ", " device config(s).", list.size()));
        LinkedHashMap linkedHashMapA10 = C18N.A10();
        LinkedHashMap linkedHashMapA102 = C18N.A10();
        synchronized (this.linkedDeviceConfigs) {
            linkedHashMapA10.putAll(this.linkedDeviceConfigs);
            this.linkedDeviceConfigs.clear();
            this.linkedDeviceConfigsCached.clear();
            StringBuilder sbA0k = AnonymousClass001.A0k();
            sbA0k.append("Currently supported device types: ");
            logTracing(AnonymousClass001.A0b(this.supportedDevices, sbA0k));
            Iterator it = list.iterator();
            i = 0;
            while (it.hasNext()) {
                C40354JAx c40354JAx = (C40354JAx) it.next();
                UUID uuid = c40354JAx.A0C;
                if (AbstractC18130li.A0Q(C24750yX.A03(uuid))) {
                    StringBuilder sbA0k2 = AnonymousClass001.A0k();
                    sbA0k2.append("Ignored device with config ");
                    sbA0k2.append(c40354JAx);
                    logWarning(AnonymousClass001.A0e(" due to missing serviceUUID.", sbA0k2));
                } else {
                    String str = c40354JAx.A01;
                    if (str == null || AbstractC18130li.A0Q(str)) {
                        StringBuilder sbA0k3 = AnonymousClass001.A0k();
                        sbA0k3.append("Ignored device with config ");
                        sbA0k3.append(c40354JAx);
                        logWarning(AnonymousClass001.A0e(" due to missing BtcAddress.", sbA0k3));
                    } else {
                        C52859Puf c52859Puf = c40354JAx.A00;
                        if (c52859Puf == null) {
                            StringBuilder sbA0k4 = AnonymousClass001.A0k();
                            sbA0k4.append("Ignored device with config ");
                            sbA0k4.append(c40354JAx);
                            logWarning(AnonymousClass001.A0e(" due to missing linkSecurity.", sbA0k4));
                        } else {
                            String str2 = c40354JAx.A05;
                            if (str2 == null || AbstractC18130li.A0Q(str2)) {
                                StringBuilder sbA0k5 = AnonymousClass001.A0k();
                                sbA0k5.append("Ignored device with config ");
                                sbA0k5.append(c40354JAx);
                                logWarning(AnonymousClass001.A0e(" due to missing deviceName.", sbA0k5));
                            } else {
                                EnumC39954Ixb deviceType = LinkedDeviceManagerKt.getDeviceType(c40354JAx);
                                if (deviceType == null) {
                                    logWarning(AnonymousClass001.A0Z(c40354JAx, "Ignored device with null deviceType, config ", AnonymousClass001.A0k()));
                                } else if (this.supportedDevices.contains(deviceType)) {
                                    AppLinksDeviceConfig.Companion companion = AppLinksDeviceConfig.Companion;
                                    AppLinksDeviceConfig appLinksDeviceConfig = new AppLinksDeviceConfig(uuid, c52859Puf, str, c40354JAx.A07, c40354JAx.A06, c40354JAx.A09, c40354JAx.A03, c40354JAx.A04, c40354JAx.A02, str2, c40354JAx.A08, c40354JAx.A0B, deviceType, this.linkedAppManager, null);
                                    this.linkedDeviceConfigs.put(str, appLinksDeviceConfig);
                                    this.linkedDeviceConfigsCached.put(str, appLinksDeviceConfig);
                                    if (linkedHashMapA10.remove(str) == null) {
                                        linkedHashMapA102.put(str, appLinksDeviceConfig);
                                    }
                                } else {
                                    StringBuilder sbA0k6 = AnonymousClass001.A0k();
                                    sbA0k6.append("Ignored device with deviceType=");
                                    sbA0k6.append(deviceType);
                                    sbA0k6.append(" and config ");
                                    sbA0k6.append(c40354JAx);
                                    logWarning(AnonymousClass001.A0e(" due to not being supported.", sbA0k6));
                                }
                            }
                        }
                    }
                }
                i++;
            }
            this.linkedDeviceConfigsReceived = true;
            this.linkedDeviceConfigsReceivedCached = true;
            announceLinkedDeviceDiscovered(linkedHashMapA102.values(), this.onDeviceStateChangedListeners);
            announceLinkedDeviceConfigs(this.onDeviceDiscoveredListeners);
            announceLinkedDeviceConfigsToAllDevicesListeners(this.onAllDevicesDiscoveredListeners);
            announceLinkedDeviceGone(linkedHashMapA10.values(), this.onDeviceStateChangedListeners);
            announceGoneDeviceConfigs(this.onDeviceGoneListeners, linkedHashMapA10);
        }
        synchronized (this.linkedDeviceStatuses) {
            Iterator itA11 = AnonymousClass001.A11(linkedHashMapA10);
            while (itA11.hasNext()) {
                this.linkedDeviceStatuses.remove(((AppLinksDeviceConfig) itA11.next()).serviceUUID);
            }
        }
        this.debugStat = AbstractC10760Rg.A0g("Device Config Received (", ", skipped: ", ')', list.size(), i);
    }

    public final void onMwaDeviceStatus(C40307J9c c40307J9c) {
        C24750yX.A0G(c40307J9c, 0);
        synchronized (this.linkedDeviceStatuses) {
            Map map = this.linkedDeviceStatuses;
            UUID uuid = c40307J9c.A01;
            AppLinksDeviceStatus appLinksDeviceStatus = (AppLinksDeviceStatus) map.get(uuid);
            AppLinksDeviceStatus appLinksDeviceStatus2 = appLinksDeviceStatus == null ? new AppLinksDeviceStatus(uuid, null, null, null) : appLinksDeviceStatus;
            AbstractC57230SjH abstractC57230SjH = c40307J9c.A00;
            if (C24750yX.areEqual(abstractC57230SjH, ST7.A00) || C24750yX.areEqual(abstractC57230SjH, ST6.A00)) {
                if (!C24750yX.areEqual(appLinksDeviceStatus2.hinge, abstractC57230SjH)) {
                    UUID uuid2 = appLinksDeviceStatus2.uuid;
                    AbstractC57230SjH abstractC57230SjH2 = appLinksDeviceStatus2.power;
                    AbstractC57230SjH abstractC57230SjH3 = appLinksDeviceStatus2.powerThrottling;
                    C24750yX.A0G(uuid2, 0);
                    appLinksDeviceStatus2 = new AppLinksDeviceStatus(uuid2, abstractC57230SjH, abstractC57230SjH2, abstractC57230SjH3);
                }
            } else if (C24750yX.areEqual(abstractC57230SjH, ST8.A00) || C24750yX.areEqual(abstractC57230SjH, STA.A00) || C24750yX.areEqual(abstractC57230SjH, STB.A00) || C24750yX.areEqual(abstractC57230SjH, STC.A00) || C24750yX.areEqual(abstractC57230SjH, ST9.A00) || C24750yX.areEqual(abstractC57230SjH, STD.A00)) {
                if (!C24750yX.areEqual(appLinksDeviceStatus2.power, abstractC57230SjH)) {
                    UUID uuid3 = appLinksDeviceStatus2.uuid;
                    AbstractC57230SjH abstractC57230SjH4 = appLinksDeviceStatus2.hinge;
                    AbstractC57230SjH abstractC57230SjH5 = appLinksDeviceStatus2.powerThrottling;
                    C24750yX.A0G(uuid3, 0);
                    appLinksDeviceStatus2 = new AppLinksDeviceStatus(uuid3, abstractC57230SjH4, abstractC57230SjH, abstractC57230SjH5);
                }
            } else if ((C24750yX.areEqual(abstractC57230SjH, STO.A00) || C24750yX.areEqual(abstractC57230SjH, STM.A00) || C24750yX.areEqual(abstractC57230SjH, STL.A00) || C24750yX.areEqual(abstractC57230SjH, STN.A00)) && !C24750yX.areEqual(appLinksDeviceStatus2.powerThrottling, abstractC57230SjH)) {
                UUID uuid4 = appLinksDeviceStatus2.uuid;
                AbstractC57230SjH abstractC57230SjH6 = appLinksDeviceStatus2.hinge;
                AbstractC57230SjH abstractC57230SjH7 = appLinksDeviceStatus2.power;
                C24750yX.A0G(uuid4, 0);
                appLinksDeviceStatus2 = new AppLinksDeviceStatus(uuid4, abstractC57230SjH6, abstractC57230SjH7, abstractC57230SjH);
            }
            if (appLinksDeviceStatus == null || !appLinksDeviceStatus.equals(appLinksDeviceStatus2)) {
                logTracing(AnonymousClass001.A0Z(uuid, "Updated device status for ", AnonymousClass001.A0k()));
                this.linkedDeviceStatuses.put(uuid, appLinksDeviceStatus2);
                announceDeviceStatusUpdated(this.onDeviceStatusUpdatedListeners, appLinksDeviceStatus2);
            }
        }
    }

    public final void removeOnAllDevicesDiscoveredListener(AppLinksDeviceConfigsListener appLinksDeviceConfigsListener) {
        C24750yX.A0G(appLinksDeviceConfigsListener, 0);
        synchronized (this.onAllDevicesDiscoveredListeners) {
            this.onAllDevicesDiscoveredListeners.remove(appLinksDeviceConfigsListener);
        }
    }

    public final void removeOnDeviceDiscoveredListener(AppLinksDeviceConfigListener appLinksDeviceConfigListener) {
        C24750yX.A0G(appLinksDeviceConfigListener, 0);
        synchronized (this.onDeviceDiscoveredListeners) {
            this.onDeviceDiscoveredListeners.remove(appLinksDeviceConfigListener);
        }
    }

    public final void removeOnDeviceGoneListener(AppLinksDeviceConfigListener appLinksDeviceConfigListener) {
        C24750yX.A0G(appLinksDeviceConfigListener, 0);
        synchronized (this.onDeviceGoneListeners) {
            this.onDeviceGoneListeners.remove(appLinksDeviceConfigListener);
        }
    }

    public final void removeOnDeviceReadyStateListener(Function2 function2) {
        C24750yX.A0G(function2, 0);
        synchronized (this.onDeviceReadyStateListeners) {
            this.onDeviceReadyStateListeners.remove(function2);
        }
    }

    public void removeOnDeviceStateChangedListener(InterfaceC44401Kw4 interfaceC44401Kw4) {
        C24750yX.A0G(interfaceC44401Kw4, 0);
        synchronized (this.onDeviceStateChangedListeners) {
            this.onDeviceStateChangedListeners.remove(interfaceC44401Kw4);
        }
    }

    public final void removeOnDeviceStatusUpdatedListener(Function1 function1) {
        C24750yX.A0G(function1, 0);
        synchronized (this.onDeviceStatusUpdatedListeners) {
            this.onDeviceStatusUpdatedListeners.remove(function1);
        }
    }

    public final void setApplinkErrorCallback(Function2 function2) {
        this.applinkErrorCallback = function2;
    }

    public final void setLinkedAppManager(C53922Qix c53922Qix) {
        this.linkedAppManager = c53922Qix;
    }

    public final void setLinkedDeviceConfigsReceived(boolean z) {
        this.linkedDeviceConfigsReceived = z;
    }

    public final void setLinkedDeviceConfigsReceivedCached(boolean z) {
        this.linkedDeviceConfigsReceivedCached = z;
    }

    public final void start() {
        logTracing("Starting LinkedDeviceManager and kicking off device discovery.");
        synchronized (this.linkedDeviceConfigs) {
            clearLinkedDeviceConfigs();
        }
        synchronized (this.lamLock) {
            if (this.linkedAppManager != null) {
                logTracing("Not starting LinkedDeviceManager again. Already started.");
            } else {
                this.debugStat = "Starting ldm and device discovery";
                C53922Qix c53922QixMakeLam = makeLam();
                c53922QixMakeLam.A02();
                this.linkedAppManager = c53922QixMakeLam;
            }
        }
    }

    public final void stop() {
        logTracing("Stopping LinkedAppManager.");
        synchronized (this.linkedDeviceConfigs) {
            announceGoneDeviceConfigs(this.onDeviceGoneListeners, this.linkedDeviceConfigs);
            announceLinkedDeviceGone(this.linkedDeviceConfigs.values(), this.onDeviceStateChangedListeners);
            clearLinkedDeviceConfigs();
        }
        synchronized (this.linkedDeviceStatuses) {
            this.linkedDeviceStatuses.clear();
        }
        synchronized (this.lamLock) {
            C53922Qix c53922Qix = this.linkedAppManager;
            if (c53922Qix != null) {
                C51251OoY c51251OoY = c53922Qix.A04;
                c51251OoY.A0E = null;
                c51251OoY.A0D = null;
                c51251OoY.A0G = null;
                c51251OoY.A0I = null;
                c51251OoY.A0J = null;
                c51251OoY.A0H = null;
                c51251OoY.A0F = null;
                c53922Qix.A03();
            }
            this.linkedAppManager = null;
        }
    }

    public final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
        }

        public final List getDEFAULT_SUPPORTED_DEVICE_TYPES() {
            return LinkedDeviceManager.DEFAULT_SUPPORTED_DEVICE_TYPES;
        }

        public Companion() {
        }
    }

    public /* synthetic */ LinkedDeviceManager(Context context, boolean z, List list, InterfaceC44618Kzc interfaceC44618Kzc, boolean z2, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this(context, z, (i & 4) != 0 ? DEFAULT_SUPPORTED_DEVICE_TYPES : list, (i & 8) != 0 ? new KQ2() : interfaceC44618Kzc, (i & 16) != 0 ? false : z2);
    }
}
