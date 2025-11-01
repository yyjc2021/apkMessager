package com.facebook.mqtt.service;

import android.content.Context;
import com.facebook.jni.CppException;
import com.facebook.jni.HybridData;
import com.facebook.mqtt.service.ConnectionConfig;
import com.facebook.mqtt.service.MqttPublishExtListener;
import com.facebook.mqtt.service.MqttPublishListener;
import com.facebook.mqtt.service.MqttSubscribeListener;
import com.facebook.mqtt.service.XplatNativeClientWrapper;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Set;
import java.util.concurrent.Executor;
import java.util.concurrent.atomic.AtomicBoolean;
import p000X.AbstractC10760Rg;
import p000X.AnonymousClass001;
import p000X.C02M;
import p000X.C0RU;
import p000X.C18960nH;
import p000X.C20050pB;
import p000X.C24750yX;
import p000X.C2NV;
import p000X.C57982ij;
import p000X.EnumC58082it;
import p000X.EnumC58182j6;
import p000X.InterfaceC76323f1;
import p000X.InterfaceC76563fY;

/* loaded from: classes2.dex */
public final class XplatNativeClientWrapper implements InterfaceC76563fY {
    public static final C57982ij Companion = new C57982ij();
    public static final String TAG = "MqttXplatNativeClientWrapper";
    public static final String UPDATE_FOREGROUND_TOPIC = "/t_fs";
    public Executor callbackExecutor;
    public boolean isForeground;
    public HybridData mHybridData;
    public InterfaceC76323f1 stateCallback;
    public final AtomicBoolean started = new AtomicBoolean(false);
    public EnumC58082it connectionState = EnumC58082it.A05;
    public final HashSet observers = new HashSet();

    static {
        C20050pB.loadLibrary("xplatmqttclient-jni");
    }

    private final native synchronized void cancelPublishNative(int i);

    public static final native HybridData initHybrid(ConnectionConfig connectionConfig, ConnectionCallback connectionCallback);

    private final native synchronized int publishExtNative(String str, int i, byte[] bArr, MqttPublishExtListener mqttPublishExtListener);

    private final native synchronized int publishNative(String str, int i, byte[] bArr, MqttPublishListener mqttPublishListener);

    private final native synchronized void setForegroundNative(boolean z);

    private final native synchronized void startNative(Set set, int i, MqttSubscribeListener mqttSubscribeListener);

    private final native synchronized void stopNative();

    private final native synchronized void subscribeNative(String str, int i, MqttSubscribeListener mqttSubscribeListener);

    private final native synchronized void unsubscribeNative(String str);

    private final native synchronized void updateNetworkInterfaceNative(int i);

    private final native synchronized void updateNetworkStateNative(int i);

    private final native synchronized void updateRegionPreferenceNative(String str);

    private final native synchronized boolean verifyAuthTokenNative(String str);

    public void addObservers(List list) {
        C24750yX.A0G(list, 0);
        this.observers.addAll(list);
    }

    public boolean cancelPublish(int i) {
        StringBuilder sbA0n;
        if (!this.started.get()) {
            throw AnonymousClass001.A0P("Cannot cancel publish if not started");
        }
        try {
            cancelPublishNative(i);
            return true;
        } catch (CppException e) {
            e = e;
            sbA0n = AnonymousClass001.A0n("Error cancelling publish with id:");
            sbA0n.append(i);
            C18960nH.A0H(TAG, sbA0n.toString(), e);
            return false;
        } catch (NullPointerException e2) {
            e = e2;
            sbA0n = AnonymousClass001.A0n("Error cancelling publish with id:");
            sbA0n.append(i);
            sbA0n.append(". No native client");
            C18960nH.A0H(TAG, sbA0n.toString(), e);
            return false;
        }
    }

    @Override // p000X.InterfaceC76563fY
    public EnumC58082it getConnectionState() {
        return this.connectionState;
    }

    @Override // p000X.InterfaceC76563fY
    public String getMqttHealthStats() {
        return null;
    }

    @Override // p000X.InterfaceC76563fY
    public boolean isConnected() {
        return this.connectionState == EnumC58082it.A03;
    }

    @Override // p000X.InterfaceC76563fY
    public boolean isConnectedOrConnecting() {
        EnumC58082it enumC58082it = this.connectionState;
        return enumC58082it == EnumC58082it.A02 || enumC58082it == EnumC58082it.A03 || enumC58082it == EnumC58082it.A04;
    }

    public final boolean isStarted() {
        return this.started.get();
    }

    @Override // p000X.InterfaceC76563fY
    public void kickOffConnection() {
    }

    @Override // p000X.InterfaceC76563fY
    public void onNetworkAvailable() {
        String str;
        if (!this.started.get()) {
            throw AnonymousClass001.A0P("Cannot set network available if not started");
        }
        try {
            updateNetworkStateNative(1);
        } catch (CppException e) {
            e = e;
            str = "Error notifying network available";
            C18960nH.A0H(TAG, str, e);
        } catch (NullPointerException e2) {
            e = e2;
            str = "Error notifying network available. No native client";
            C18960nH.A0H(TAG, str, e);
        }
    }

    @Override // p000X.InterfaceC76563fY
    public void onNetworkInterfaceChanged(int i) {
        StringBuilder sbA0k;
        if (!this.started.get()) {
            throw AnonymousClass001.A0P("Cannot set network interface if not started");
        }
        try {
            updateNetworkInterfaceNative(i);
            Iterator it = this.observers.iterator();
            while (it.hasNext()) {
                it.next();
            }
        } catch (CppException e) {
            e = e;
            sbA0k = AnonymousClass001.A0k();
            sbA0k.append("Error notifying network interface changed to ");
            sbA0k.append(i);
            C18960nH.A0H(TAG, sbA0k.toString(), e);
        } catch (NullPointerException e2) {
            e = e2;
            sbA0k = AnonymousClass001.A0k();
            sbA0k.append("Error notifying network changed to ");
            sbA0k.append(i);
            sbA0k.append(". No native client");
            C18960nH.A0H(TAG, sbA0k.toString(), e);
        }
    }

    @Override // p000X.InterfaceC76563fY
    public void onNetworkUnavailable() {
        String str;
        if (!this.started.get()) {
            throw AnonymousClass001.A0P("Cannot set network unavailable if not started");
        }
        try {
            updateNetworkStateNative(2);
        } catch (CppException e) {
            e = e;
            str = "Error notifying network unavailable";
            C18960nH.A0H(TAG, str, e);
        } catch (NullPointerException e2) {
            e = e2;
            str = "Error notifying network unavailable. No native client";
            C18960nH.A0H(TAG, str, e);
        }
    }

    @Override // p000X.InterfaceC76563fY
    public int publish(final String str, final byte[] bArr, EnumC58182j6 enumC58182j6, final MqttPublishListener mqttPublishListener) {
        int i;
        C24750yX.A0G(str, 0);
        C24750yX.A0G(bArr, 1);
        C24750yX.A0G(enumC58182j6, 2);
        if (!this.started.get()) {
            throw AnonymousClass001.A0P("Cannot publish if not started");
        }
        C02M.A05(AbstractC10760Rg.A0Z("mqtt:publish:", str), -928583546);
        try {
            try {
                final int iIncrementAndGet = C2NV.A06.incrementAndGet();
                publishNative(str, enumC58182j6.ordinal(), bArr, new MqttPublishListener() { // from class: X.2ll
                    @Override // com.facebook.mqtt.service.MqttPublishListener
                    public void onFailure(int i2, final int i3) {
                        final int i4 = iIncrementAndGet;
                        C02M.A05(AbstractC10760Rg.A0k("mqtt:puback:", str, ":fail"), 669340791);
                        final MqttPublishListener mqttPublishListener2 = mqttPublishListener;
                        if (mqttPublishListener2 != null) {
                            final XplatNativeClientWrapper xplatNativeClientWrapper = this;
                            final byte[] bArr2 = bArr;
                            C57982ij c57982ij = XplatNativeClientWrapper.Companion;
                            Executor executor = xplatNativeClientWrapper.callbackExecutor;
                            if (executor == null) {
                                C24750yX.A0O("callbackExecutor");
                                throw C0RU.createAndThrow();
                            }
                            executor.execute(new Runnable() { // from class: X.3a7
                                public static final String __redex_internal_original_name = "XplatNativeClientWrapper$publish$nativeId$1$onFailure$1$1";

                                @Override // java.lang.Runnable
                                public final void run() {
                                    XplatNativeClientWrapper xplatNativeClientWrapper2 = xplatNativeClientWrapper;
                                    C57982ij c57982ij2 = XplatNativeClientWrapper.Companion;
                                    Iterator it = xplatNativeClientWrapper2.observers.iterator();
                                    while (it.hasNext()) {
                                        it.next();
                                    }
                                    mqttPublishListener2.onFailure(i4, i3);
                                }
                            });
                        }
                        C02M.A00(869379229);
                    }

                    @Override // com.facebook.mqtt.service.MqttPublishListener
                    public void onSuccess(int i2) {
                        final int i3 = iIncrementAndGet;
                        C02M.A05(AbstractC10760Rg.A0k("mqtt:puback:", str, ":success"), -498907978);
                        final MqttPublishListener mqttPublishListener2 = mqttPublishListener;
                        if (mqttPublishListener2 != null) {
                            final XplatNativeClientWrapper xplatNativeClientWrapper = this;
                            final byte[] bArr2 = bArr;
                            C57982ij c57982ij = XplatNativeClientWrapper.Companion;
                            Executor executor = xplatNativeClientWrapper.callbackExecutor;
                            if (executor == null) {
                                C24750yX.A0O("callbackExecutor");
                                throw C0RU.createAndThrow();
                            }
                            executor.execute(new Runnable() { // from class: X.2nW
                                public static final String __redex_internal_original_name = "XplatNativeClientWrapper$publish$nativeId$1$onSuccess$1$1";

                                @Override // java.lang.Runnable
                                public final void run() {
                                    XplatNativeClientWrapper xplatNativeClientWrapper2 = xplatNativeClientWrapper;
                                    C57982ij c57982ij2 = XplatNativeClientWrapper.Companion;
                                    HashSet hashSet = xplatNativeClientWrapper2.observers;
                                    byte[] bArr3 = bArr2;
                                    Iterator it = hashSet.iterator();
                                    while (it.hasNext()) {
                                        it.next();
                                        C0E5 c0e5 = C0E5.A03;
                                        c0e5.A00(false);
                                        c0e5.A00(true);
                                        C0EU.A02.A00(bArr3.length, true);
                                    }
                                    mqttPublishListener2.onSuccess(i3);
                                }
                            });
                        }
                        C02M.A00(447638920);
                    }

                    @Override // com.facebook.mqtt.service.MqttPublishListener
                    public void onTimeout(int i2, final boolean z) {
                        final int i3 = iIncrementAndGet;
                        C02M.A05(AbstractC10760Rg.A0k("mqtt:puback:", str, ":timeout"), -1984710829);
                        final MqttPublishListener mqttPublishListener2 = mqttPublishListener;
                        if (mqttPublishListener2 != null) {
                            final XplatNativeClientWrapper xplatNativeClientWrapper = this;
                            final byte[] bArr2 = bArr;
                            C57982ij c57982ij = XplatNativeClientWrapper.Companion;
                            Executor executor = xplatNativeClientWrapper.callbackExecutor;
                            if (executor == null) {
                                C24750yX.A0O("callbackExecutor");
                                throw C0RU.createAndThrow();
                            }
                            executor.execute(new Runnable() { // from class: X.3a8
                                public static final String __redex_internal_original_name = "XplatNativeClientWrapper$publish$nativeId$1$onTimeout$1$1";

                                @Override // java.lang.Runnable
                                public final void run() {
                                    XplatNativeClientWrapper xplatNativeClientWrapper2 = xplatNativeClientWrapper;
                                    C57982ij c57982ij2 = XplatNativeClientWrapper.Companion;
                                    Iterator it = xplatNativeClientWrapper2.observers.iterator();
                                    while (it.hasNext()) {
                                        it.next();
                                    }
                                    mqttPublishListener2.onTimeout(i3, z);
                                }
                            });
                        }
                        C02M.A00(1214057830);
                    }
                });
                C02M.A00(605142803);
                return iIncrementAndGet;
            } catch (CppException e) {
                C18960nH.A0H(TAG, AbstractC10760Rg.A0Z("Error publishing to topic:", str), e);
                i = -1510967504;
                C02M.A00(i);
                return -1;
            } catch (NullPointerException e2) {
                C18960nH.A0H(TAG, AbstractC10760Rg.A0k("Error publishing to topic:", str, ". No native client"), e2);
                i = 621019430;
                C02M.A00(i);
                return -1;
            }
        } catch (Throwable th) {
            C02M.A00(-1982300446);
            throw th;
        }
    }

    @Override // p000X.InterfaceC76563fY
    public int publishExt(final String str, final byte[] bArr, EnumC58182j6 enumC58182j6, final MqttPublishExtListener mqttPublishExtListener) {
        int i;
        C24750yX.A0G(str, 0);
        C24750yX.A0G(bArr, 1);
        C24750yX.A0G(enumC58182j6, 2);
        C24750yX.A0G(mqttPublishExtListener, 3);
        if (!this.started.get()) {
            throw AnonymousClass001.A0P("Cannot publishExt if not started");
        }
        C02M.A05(AbstractC10760Rg.A0Z("mqtt:publish:", str), -249237317);
        try {
            try {
                try {
                    final int iIncrementAndGet = C2NV.A06.incrementAndGet();
                    publishExtNative(str, enumC58182j6.ordinal(), bArr, new MqttPublishExtListener() { // from class: X.2xv
                        @Override // com.facebook.mqtt.service.MqttPublishExtListener
                        public void onPublishAttempt(int i2, final int i3, final int i4, final int i5, final int i6) {
                            XplatNativeClientWrapper xplatNativeClientWrapper = this;
                            C57982ij c57982ij = XplatNativeClientWrapper.Companion;
                            Executor executor = xplatNativeClientWrapper.callbackExecutor;
                            if (executor == null) {
                                C24750yX.A0O("callbackExecutor");
                                throw C0RU.createAndThrow();
                            }
                            final MqttPublishExtListener mqttPublishExtListener2 = mqttPublishExtListener;
                            final int i7 = iIncrementAndGet;
                            executor.execute(new Runnable() { // from class: X.2xy
                                public static final String __redex_internal_original_name = "XplatNativeClientWrapper$publishExt$nativeId$1$onPublishAttempt$1";

                                @Override // java.lang.Runnable
                                public final void run() {
                                    mqttPublishExtListener2.onPublishAttempt(i7, i3, i4, i5, i6);
                                }
                            });
                        }

                        @Override // com.facebook.mqtt.service.MqttPublishExtListener
                        public void onPublishCompleted(int i2, final int i3, final int i4, final int i5, final int i6, final boolean z, final int i7) {
                            String strA0k;
                            int i8;
                            String str2 = str;
                            if (z) {
                                strA0k = AbstractC10760Rg.A0k("mqtt:puback:", str2, ":success");
                                i8 = 1339573902;
                            } else {
                                strA0k = AbstractC10760Rg.A0k("mqtt:puback:", str2, ":fail");
                                i8 = -361391219;
                            }
                            C02M.A05(strA0k, i8);
                            final XplatNativeClientWrapper xplatNativeClientWrapper = this;
                            C57982ij c57982ij = XplatNativeClientWrapper.Companion;
                            Executor executor = xplatNativeClientWrapper.callbackExecutor;
                            if (executor == null) {
                                C24750yX.A0O("callbackExecutor");
                                throw C0RU.createAndThrow();
                            }
                            final MqttPublishExtListener mqttPublishExtListener2 = mqttPublishExtListener;
                            final int i9 = iIncrementAndGet;
                            final byte[] bArr2 = bArr;
                            executor.execute(new Runnable() { // from class: X.2xs
                                public static final String __redex_internal_original_name = "XplatNativeClientWrapper$publishExt$nativeId$1$onPublishCompleted$1";

                                @Override // java.lang.Runnable
                                public final void run() {
                                    XplatNativeClientWrapper xplatNativeClientWrapper2 = xplatNativeClientWrapper;
                                    C57982ij c57982ij2 = XplatNativeClientWrapper.Companion;
                                    HashSet hashSet = xplatNativeClientWrapper2.observers;
                                    byte[] bArr3 = bArr2;
                                    boolean z2 = z;
                                    Iterator it = hashSet.iterator();
                                    while (it.hasNext()) {
                                        it.next();
                                        if (z2) {
                                            C0E5 c0e5 = C0E5.A03;
                                            c0e5.A00(false);
                                            c0e5.A00(true);
                                            C0EU.A02.A00(bArr3.length, true);
                                        }
                                    }
                                    mqttPublishExtListener2.onPublishCompleted(i9, i3, i4, i5, i6, z2, i7);
                                }
                            });
                            C02M.A00(-1629706810);
                        }
                    });
                    C02M.A00(-700027572);
                    return iIncrementAndGet;
                } catch (NullPointerException e) {
                    C18960nH.A0H(TAG, AbstractC10760Rg.A0k("Error publishingExt to topic:", str, ". No native client"), e);
                    i = 1519869827;
                    C02M.A00(i);
                    return -1;
                }
            } catch (CppException e2) {
                C18960nH.A0H(TAG, AbstractC10760Rg.A0Z("Error publishingExt to topic:", str), e2);
                i = -32485555;
                C02M.A00(i);
                return -1;
            }
        } catch (Throwable th) {
            C02M.A00(-1472002055);
            throw th;
        }
    }

    @Override // p000X.InterfaceC76563fY
    public void setForeground(boolean z, byte[] bArr, MqttPublishListener mqttPublishListener) {
        StringBuilder sbA0n;
        if (!this.started.get()) {
            throw AnonymousClass001.A0P("Cannot set foreground if not started");
        }
        try {
            setForegroundNative(z);
            if (this.isForeground != z) {
                this.isForeground = z;
                if (bArr != null) {
                    publish(UPDATE_FOREGROUND_TOPIC, bArr, EnumC58182j6.A02, mqttPublishListener);
                }
            }
        } catch (CppException e) {
            e = e;
            sbA0n = AnonymousClass001.A0n("Error notifying foreground ");
            sbA0n.append(z);
            C18960nH.A0H(TAG, sbA0n.toString(), e);
        } catch (NullPointerException e2) {
            e = e2;
            sbA0n = AnonymousClass001.A0n("Error notifying foreground ");
            sbA0n.append(z);
            sbA0n.append(". No native client");
            C18960nH.A0H(TAG, sbA0n.toString(), e);
        }
    }

    @Override // p000X.InterfaceC76563fY
    public boolean start(Context context, final ConnectionConfig connectionConfig, final InterfaceC76323f1 interfaceC76323f1, final MqttSubscribeListener mqttSubscribeListener) {
        C24750yX.A0G(connectionConfig, 1);
        C24750yX.A0G(interfaceC76323f1, 2);
        if (this.started.get()) {
            throw AnonymousClass001.A0P("Client already initialized");
        }
        Executor executor = connectionConfig.callbackExecutor;
        this.callbackExecutor = executor;
        this.connectionState = EnumC58082it.A04;
        this.stateCallback = interfaceC76323f1;
        this.isForeground = !connectionConfig.isAppInBackground;
        if (executor != null) {
            executor.execute(new Runnable() { // from class: X.2iz
                public static final String __redex_internal_original_name = "XplatNativeClientWrapper$start$2";

                @Override // java.lang.Runnable
                public final void run() {
                    XplatNativeClientWrapper xplatNativeClientWrapper = this;
                    C57982ij c57982ij = XplatNativeClientWrapper.Companion;
                    Iterator it = xplatNativeClientWrapper.observers.iterator();
                    while (it.hasNext()) {
                        ((InterfaceC76613fd) it.next()).CG5(C50982Nj.A00);
                    }
                    interfaceC76323f1.Bxe(EnumC58082it.A04, "");
                }
            });
            try {
                this.mHybridData = initHybrid(connectionConfig, new ConnectionCallback() { // from class: X.2j0
                    @Override // com.facebook.mqtt.service.ConnectionCallback
                    public void onConnectionChanged(int i, final String str, final String str2) {
                        C24750yX.A0G(str, 1);
                        C24750yX.A0G(str2, 2);
                        final EnumC58082it enumC58082itA00 = AbstractC58232jD.A00(i);
                        final XplatNativeClientWrapper xplatNativeClientWrapper = this;
                        C57982ij c57982ij = XplatNativeClientWrapper.Companion;
                        if (enumC58082itA00 != xplatNativeClientWrapper.connectionState) {
                            xplatNativeClientWrapper.connectionState = enumC58082itA00;
                            Executor executor2 = xplatNativeClientWrapper.callbackExecutor;
                            if (executor2 == null) {
                                C24750yX.A0O("callbackExecutor");
                                throw C0RU.createAndThrow();
                            }
                            executor2.execute(new Runnable() { // from class: X.2jw
                                public static final String __redex_internal_original_name = "XplatNativeClientWrapper$start$3$onConnectionChanged$1";

                                @Override // java.lang.Runnable
                                public final void run() {
                                    EnumC58082it enumC58082it = enumC58082itA00;
                                    if (enumC58082it == EnumC58082it.A04) {
                                        XplatNativeClientWrapper xplatNativeClientWrapper2 = xplatNativeClientWrapper;
                                        C57982ij c57982ij2 = XplatNativeClientWrapper.Companion;
                                        Iterator it = xplatNativeClientWrapper2.observers.iterator();
                                        while (it.hasNext()) {
                                            ((InterfaceC76613fd) it.next()).CG5(C50982Nj.A00);
                                        }
                                    } else if (enumC58082it == EnumC58082it.A03) {
                                        XplatNativeClientWrapper xplatNativeClientWrapper3 = xplatNativeClientWrapper;
                                        C57982ij c57982ij3 = XplatNativeClientWrapper.Companion;
                                        Iterator it2 = xplatNativeClientWrapper3.observers.iterator();
                                        while (it2.hasNext()) {
                                            it2.next();
                                            C0E5 c0e5 = C0E5.A03;
                                            c0e5.A00(true);
                                            c0e5.A00(false);
                                            C06W c06wA00 = C06V.A00();
                                            List list = c06wA00.A01;
                                            synchronized (list) {
                                                c06wA00.A00 = true;
                                                Iterator it3 = list.iterator();
                                                while (it3.hasNext()) {
                                                    ((InterfaceC09490Kz) it3.next()).CGB();
                                                }
                                            }
                                        }
                                    } else if (enumC58082it == EnumC58082it.A05) {
                                        XplatNativeClientWrapper xplatNativeClientWrapper4 = xplatNativeClientWrapper;
                                        C57982ij c57982ij4 = XplatNativeClientWrapper.Companion;
                                        HashSet hashSet = xplatNativeClientWrapper4.observers;
                                        String str3 = str;
                                        Iterator it4 = hashSet.iterator();
                                        while (it4.hasNext()) {
                                            ((InterfaceC76613fd) it4.next()).CG6(str3);
                                        }
                                    }
                                    XplatNativeClientWrapper xplatNativeClientWrapper5 = xplatNativeClientWrapper;
                                    C57982ij c57982ij5 = XplatNativeClientWrapper.Companion;
                                    InterfaceC76323f1 interfaceC76323f12 = xplatNativeClientWrapper5.stateCallback;
                                    if (interfaceC76323f12 == null) {
                                        C24750yX.A0O("stateCallback");
                                        throw C0RU.createAndThrow();
                                    }
                                    interfaceC76323f12.Bxe(enumC58082it, str2);
                                }
                            });
                        }
                    }

                    @Override // com.facebook.mqtt.service.ConnectionCallback
                    public void onConnectionError(int i) {
                        final Integer num = i != 3005 ? i != 3010 ? i != 3013 ? i != 3014 ? C0RG.A00 : C0RG.A0C : C0RG.A01 : C0RG.A0Y : C0RG.A0N;
                        final XplatNativeClientWrapper xplatNativeClientWrapper = this;
                        C57982ij c57982ij = XplatNativeClientWrapper.Companion;
                        Executor executor2 = xplatNativeClientWrapper.callbackExecutor;
                        if (executor2 == null) {
                            C24750yX.A0O("callbackExecutor");
                            throw C0RU.createAndThrow();
                        }
                        final ConnectionConfig connectionConfig2 = connectionConfig;
                        executor2.execute(new Runnable() { // from class: X.3ZG
                            public static final String __redex_internal_original_name = "XplatNativeClientWrapper$start$3$onConnectionError$1";

                            @Override // java.lang.Runnable
                            public final void run() {
                                XplatNativeClientWrapper xplatNativeClientWrapper2 = xplatNativeClientWrapper;
                                C57982ij c57982ij2 = XplatNativeClientWrapper.Companion;
                                InterfaceC76323f1 interfaceC76323f12 = xplatNativeClientWrapper2.stateCallback;
                                if (interfaceC76323f12 == null) {
                                    C24750yX.A0O("stateCallback");
                                    throw C0RU.createAndThrow();
                                }
                                interfaceC76323f12.BxW(connectionConfig2, num);
                            }
                        });
                    }

                    @Override // com.facebook.mqtt.service.ConnectionCallback
                    public void onMessageDropped(final String str, final byte[] bArr, final long j) {
                        C24750yX.A0I(str, bArr);
                        final XplatNativeClientWrapper xplatNativeClientWrapper = this;
                        C57982ij c57982ij = XplatNativeClientWrapper.Companion;
                        Executor executor2 = xplatNativeClientWrapper.callbackExecutor;
                        if (executor2 == null) {
                            C24750yX.A0O("callbackExecutor");
                            throw C0RU.createAndThrow();
                        }
                        executor2.execute(new Runnable() { // from class: X.3Zk
                            public static final String __redex_internal_original_name = "XplatNativeClientWrapper$start$3$onMessageDropped$1";

                            @Override // java.lang.Runnable
                            public final void run() {
                                XplatNativeClientWrapper xplatNativeClientWrapper2 = xplatNativeClientWrapper;
                                C57982ij c57982ij2 = XplatNativeClientWrapper.Companion;
                                HashSet hashSet = xplatNativeClientWrapper2.observers;
                                String str2 = str;
                                byte[] bArr2 = bArr;
                                Iterator it = hashSet.iterator();
                                while (it.hasNext()) {
                                    ((InterfaceC76613fd) it.next()).BzA(bArr2);
                                }
                                InterfaceC76323f1 interfaceC76323f12 = xplatNativeClientWrapper2.stateCallback;
                                if (interfaceC76323f12 == null) {
                                    C24750yX.A0O("stateCallback");
                                    throw C0RU.createAndThrow();
                                }
                                interfaceC76323f12.onMessageDropped(str2, bArr2, j);
                            }
                        });
                    }
                });
                startNative(connectionConfig.subscribeTopics, EnumC58182j6.A02.value, new MqttSubscribeListener() { // from class: X.2j9
                    @Override // com.facebook.mqtt.service.MqttSubscribeListener
                    public void onData(final String str, final byte[] bArr, final long j) {
                        C24750yX.A0G(str, 0);
                        C24750yX.A0G(bArr, 1);
                        final MqttSubscribeListener mqttSubscribeListener2 = mqttSubscribeListener;
                        if (mqttSubscribeListener2 != null) {
                            final XplatNativeClientWrapper xplatNativeClientWrapper = this;
                            C57982ij c57982ij = XplatNativeClientWrapper.Companion;
                            Executor executor2 = xplatNativeClientWrapper.callbackExecutor;
                            if (executor2 == null) {
                                C24750yX.A0O("callbackExecutor");
                                throw C0RU.createAndThrow();
                            }
                            executor2.execute(new Runnable() { // from class: X.5RY
                                public static final String __redex_internal_original_name = "XplatNativeClientWrapper$start$4$onData$1$1";

                                @Override // java.lang.Runnable
                                public final void run() {
                                    XplatNativeClientWrapper xplatNativeClientWrapper2 = xplatNativeClientWrapper;
                                    C57982ij c57982ij2 = XplatNativeClientWrapper.Companion;
                                    HashSet hashSet = xplatNativeClientWrapper2.observers;
                                    String str2 = str;
                                    byte[] bArr2 = bArr;
                                    Iterator it = hashSet.iterator();
                                    while (it.hasNext()) {
                                        ((InterfaceC76613fd) it.next()).BzA(bArr2);
                                    }
                                    mqttSubscribeListener2.onData(str2, bArr2, j);
                                }
                            });
                        }
                    }

                    @Override // com.facebook.mqtt.service.MqttSubscribeListener
                    public void onSubscriptionResponse(final String str, final boolean z, final int i) {
                        C24750yX.A0G(str, 0);
                        final MqttSubscribeListener mqttSubscribeListener2 = mqttSubscribeListener;
                        if (mqttSubscribeListener2 != null) {
                            final XplatNativeClientWrapper xplatNativeClientWrapper = this;
                            C57982ij c57982ij = XplatNativeClientWrapper.Companion;
                            Executor executor2 = xplatNativeClientWrapper.callbackExecutor;
                            if (executor2 == null) {
                                C24750yX.A0O("callbackExecutor");
                                throw C0RU.createAndThrow();
                            }
                            executor2.execute(new Runnable() { // from class: X.3a9
                                public static final String __redex_internal_original_name = "XplatNativeClientWrapper$start$4$onSubscriptionResponse$1$1";

                                @Override // java.lang.Runnable
                                public final void run() {
                                    XplatNativeClientWrapper xplatNativeClientWrapper2 = xplatNativeClientWrapper;
                                    C57982ij c57982ij2 = XplatNativeClientWrapper.Companion;
                                    HashSet hashSet = xplatNativeClientWrapper2.observers;
                                    String str2 = str;
                                    boolean z2 = z;
                                    Iterator it = hashSet.iterator();
                                    while (it.hasNext()) {
                                        it.next();
                                    }
                                    mqttSubscribeListener2.onSubscriptionResponse(str2, z2, i);
                                }
                            });
                        }
                    }
                });
                if (this.started.compareAndSet(false, true)) {
                    return true;
                }
                throw AnonymousClass001.A0P("Client already initialized");
            } catch (CppException e) {
                C18960nH.A0H(TAG, AnonymousClass001.A0Z(connectionConfig, "Error starting client with config:", AnonymousClass001.A0k()), e);
                this.connectionState = EnumC58082it.A05;
                Executor executor2 = this.callbackExecutor;
                if (executor2 != null) {
                    executor2.execute(new Runnable() { // from class: X.3X1
                        public static final String __redex_internal_original_name = "XplatNativeClientWrapper$start$6";

                        @Override // java.lang.Runnable
                        public final void run() {
                            interfaceC76323f1.Bxe(EnumC58082it.A05, "");
                        }
                    });
                    return false;
                }
            }
        }
        C24750yX.A0O("callbackExecutor");
        throw C0RU.createAndThrow();
    }

    @Override // p000X.InterfaceC76563fY
    public void stop() {
        String str;
        if (!this.started.compareAndSet(true, false)) {
            throw AnonymousClass001.A0P("Client already stopped");
        }
        try {
            stopNative();
            HybridData hybridData = this.mHybridData;
            if (hybridData == null) {
                C24750yX.A0O("mHybridData");
            } else {
                hybridData.resetNative();
                this.connectionState = EnumC58082it.A05;
                Executor executor = this.callbackExecutor;
                if (executor != null) {
                    executor.execute(new Runnable() { // from class: X.5in
                        public static final String __redex_internal_original_name = "XplatNativeClientWrapper$stop$2";

                        @Override // java.lang.Runnable
                        public final void run() {
                            XplatNativeClientWrapper xplatNativeClientWrapper = this.A00;
                            C57982ij c57982ij = XplatNativeClientWrapper.Companion;
                            Iterator it = xplatNativeClientWrapper.observers.iterator();
                            while (it.hasNext()) {
                                ((InterfaceC76613fd) it.next()).CG6("Stopped");
                            }
                            InterfaceC76323f1 interfaceC76323f1 = xplatNativeClientWrapper.stateCallback;
                            if (interfaceC76323f1 == null) {
                                C24750yX.A0O("stateCallback");
                                throw C0RU.createAndThrow();
                            }
                            interfaceC76323f1.Bxe(EnumC58082it.A05, "");
                        }
                    });
                    return;
                }
                C24750yX.A0O("callbackExecutor");
            }
            throw C0RU.createAndThrow();
        } catch (CppException e) {
            e = e;
            str = "Error stopping client";
            C18960nH.A0H(TAG, str, e);
        } catch (NullPointerException e2) {
            e = e2;
            str = "Error stopping client. No native client";
            C18960nH.A0H(TAG, str, e);
        }
    }

    @Override // p000X.InterfaceC76563fY
    public boolean subscribe(String str, EnumC58182j6 enumC58182j6, final MqttSubscribeListener mqttSubscribeListener) {
        StringBuilder sbA0n;
        C24750yX.A0G(str, 0);
        C24750yX.A0G(enumC58182j6, 1);
        C24750yX.A0G(mqttSubscribeListener, 2);
        if (!this.started.get()) {
            throw AnonymousClass001.A0P("Cannot subscribe if not started");
        }
        try {
            subscribeNative(str, enumC58182j6.ordinal(), new MqttSubscribeListener() { // from class: X.5FZ
                @Override // com.facebook.mqtt.service.MqttSubscribeListener
                public void onData(final String str2, final byte[] bArr, final long j) {
                    C24750yX.A0G(str2, 0);
                    C24750yX.A0G(bArr, 1);
                    final XplatNativeClientWrapper xplatNativeClientWrapper = this;
                    C57982ij c57982ij = XplatNativeClientWrapper.Companion;
                    Executor executor = xplatNativeClientWrapper.callbackExecutor;
                    if (executor == null) {
                        C24750yX.A0O("callbackExecutor");
                        throw C0RU.createAndThrow();
                    }
                    final MqttSubscribeListener mqttSubscribeListener2 = mqttSubscribeListener;
                    executor.execute(new Runnable() { // from class: X.5Fk
                        public static final String __redex_internal_original_name = "XplatNativeClientWrapper$subscribe$2$onData$1";

                        @Override // java.lang.Runnable
                        public final void run() {
                            XplatNativeClientWrapper xplatNativeClientWrapper2 = xplatNativeClientWrapper;
                            C57982ij c57982ij2 = XplatNativeClientWrapper.Companion;
                            HashSet hashSet = xplatNativeClientWrapper2.observers;
                            String str3 = str2;
                            byte[] bArr2 = bArr;
                            Iterator it = hashSet.iterator();
                            while (it.hasNext()) {
                                ((InterfaceC76613fd) it.next()).BzA(bArr2);
                            }
                            mqttSubscribeListener2.onData(str3, bArr2, j);
                        }
                    });
                }

                @Override // com.facebook.mqtt.service.MqttSubscribeListener
                public void onSubscriptionResponse(final String str2, final boolean z, final int i) {
                    C24750yX.A0G(str2, 0);
                    final XplatNativeClientWrapper xplatNativeClientWrapper = this;
                    C57982ij c57982ij = XplatNativeClientWrapper.Companion;
                    Executor executor = xplatNativeClientWrapper.callbackExecutor;
                    if (executor == null) {
                        C24750yX.A0O("callbackExecutor");
                        throw C0RU.createAndThrow();
                    }
                    final MqttSubscribeListener mqttSubscribeListener2 = mqttSubscribeListener;
                    executor.execute(new Runnable() { // from class: X.5Fi
                        public static final String __redex_internal_original_name = "XplatNativeClientWrapper$subscribe$2$onSubscriptionResponse$1";

                        @Override // java.lang.Runnable
                        public final void run() {
                            XplatNativeClientWrapper xplatNativeClientWrapper2 = xplatNativeClientWrapper;
                            C57982ij c57982ij2 = XplatNativeClientWrapper.Companion;
                            HashSet hashSet = xplatNativeClientWrapper2.observers;
                            String str3 = str2;
                            boolean z2 = z;
                            Iterator it = hashSet.iterator();
                            while (it.hasNext()) {
                                it.next();
                            }
                            mqttSubscribeListener2.onSubscriptionResponse(str3, z2, i);
                        }
                    });
                }
            });
            return true;
        } catch (CppException e) {
            e = e;
            sbA0n = AnonymousClass001.A0n("Error subscribing to topic:");
            C18960nH.A0H(TAG, AnonymousClass001.A0e(str, sbA0n), e);
            return false;
        } catch (NullPointerException e2) {
            e = e2;
            sbA0n = AnonymousClass001.A0n("Error subscribing to topic:");
            sbA0n.append(str);
            str = ". No native client";
            C18960nH.A0H(TAG, AnonymousClass001.A0e(str, sbA0n), e);
            return false;
        }
    }

    @Override // p000X.InterfaceC76563fY
    public boolean unsubscribe(List list) {
        StringBuilder sbA0n;
        C24750yX.A0G(list, 0);
        if (!this.started.get()) {
            throw AnonymousClass001.A0P("Cannot unsubscribe if not started");
        }
        Iterator it = list.iterator();
        while (it.hasNext()) {
            String strA0h = AnonymousClass001.A0h(it);
            try {
                unsubscribeNative(strA0h);
            } catch (CppException e) {
                e = e;
                sbA0n = AnonymousClass001.A0n("Error unsubscribing from topic:");
                C18960nH.A0H(TAG, AnonymousClass001.A0e(strA0h, sbA0n), e);
                return false;
            } catch (NullPointerException e2) {
                e = e2;
                sbA0n = AnonymousClass001.A0n("Error unsubscribing from topic:");
                sbA0n.append(strA0h);
                strA0h = ". No native client";
                C18960nH.A0H(TAG, AnonymousClass001.A0e(strA0h, sbA0n), e);
                return false;
            }
        }
        Iterator it2 = this.observers.iterator();
        while (it2.hasNext()) {
            it2.next();
        }
        return true;
    }

    @Override // p000X.InterfaceC76563fY
    public void updateRegionPreference(String str) {
        StringBuilder sbA0n;
        C24750yX.A0G(str, 0);
        if (str.length() != 0) {
            if (!this.started.get()) {
                throw AnonymousClass001.A0P("Cannot set region pref if not started");
            }
            try {
                updateRegionPreferenceNative(str);
            } catch (CppException e) {
                e = e;
                sbA0n = AnonymousClass001.A0n("Error setting Region pref = ");
                C18960nH.A0H(TAG, AnonymousClass001.A0e(str, sbA0n), e);
            } catch (NullPointerException e2) {
                e = e2;
                sbA0n = AnonymousClass001.A0n("Error setting Region pref = ");
                sbA0n.append(str);
                str = ". No native client";
                C18960nH.A0H(TAG, AnonymousClass001.A0e(str, sbA0n), e);
            }
        }
    }

    @Override // p000X.InterfaceC76563fY
    public boolean verifyAuthToken(String str) {
        C24750yX.A0G(str, 0);
        return verifyAuthTokenNative(str);
    }
}
