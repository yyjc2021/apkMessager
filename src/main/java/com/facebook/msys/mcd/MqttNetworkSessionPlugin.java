package com.facebook.msys.mcd;

import android.os.RemoteException;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.common.stringformat.StringFormatUtil;
import com.facebook.mqtt.service.ipc.IMqttPublishListener;
import com.facebook.mqtt.service.ipc.IMqttXplatService;
import com.facebook.msys.mca.Mailbox;
import com.facebook.msys.mcd.MqttNetworkSessionPlugin;
import com.facebook.msys.mci.AccountSession;
import com.facebook.msys.mci.AuthData;
import com.facebook.msys.mci.Execution;
import com.facebook.msys.mci.NetworkSession;
import com.facebook.simplejni.NativeHolder;
import p000X.AbstractC272018e;
import p000X.AbstractC76793hO;
import p000X.AbstractRunnableC50869Og6;
import p000X.C0C1;
import p000X.C0DX;
import p000X.C0RU;
import p000X.C18960nH;
import p000X.C19p;
import p000X.C1BN;
import p000X.C1RM;
import p000X.C1TH;
import p000X.C24750yX;
import p000X.C273418w;
import p000X.C2VK;
import p000X.C41931sY;
import p000X.C5Gg;
import p000X.C675134i;
import p000X.C81243pv;
import p000X.HOL;
import p000X.InterfaceC90234Iy;

/* loaded from: classes2.dex */
public class MqttNetworkSessionPlugin {
    public static MqttNetworkSessionPlugin sInstance;
    public volatile C41931sY mMqttClientCallbacks;
    public final NativeHolder mNativeHolder = initNativeHolder();

    static {
        C1TH.A00();
    }

    public static synchronized MqttNetworkSessionPlugin get() {
        MqttNetworkSessionPlugin mqttNetworkSessionPlugin;
        mqttNetworkSessionPlugin = sInstance;
        if (mqttNetworkSessionPlugin == null) {
            mqttNetworkSessionPlugin = new MqttNetworkSessionPlugin();
            sInstance = mqttNetworkSessionPlugin;
        }
        return mqttNetworkSessionPlugin;
    }

    private native NativeHolder initNativeHolder();

    public static void onCancelPublish(int i) {
        C41931sY c41931sY = get().mMqttClientCallbacks;
        C1RM.A00(c41931sY);
        C2VK.A01((C2VK) C273418w.A0D(c41931sY.A03), "[client_callback]", StringFormatUtil.formatStrLocaleSafe("cancel_publish (token: %d)", Integer.valueOf(i)));
    }

    public static int onGetConnectionState() {
        C41931sY c41931sY = get().mMqttClientCallbacks;
        if (c41931sY == null) {
            C1RM.A00(c41931sY);
            throw C0RU.createAndThrow();
        }
        C81243pv c81243pvCfH = null;
        int i = 0;
        try {
            try {
                c81243pvCfH = ((HOL) c41931sY.A02.A00.get()).CfH();
                int iOrdinal = c81243pvCfH.A06().ordinal();
                if (iOrdinal == 2) {
                    i = 2;
                } else if (iOrdinal == 0) {
                    i = 1;
                }
            } catch (RuntimeException e) {
                C18960nH.A0H("MessengerMsysMqttClientCallbacks", "onGetConnectionState failed", e);
                if (c81243pvCfH != null) {
                }
            }
            c81243pvCfH.A07();
            C2VK.A01((C2VK) c41931sY.A03.A00.get(), "[client_callback]", StringFormatUtil.formatStrLocaleSafe("get_state: %d", Integer.valueOf(i)));
            return i;
        } catch (Throwable th) {
            if (c81243pvCfH != null) {
                c81243pvCfH.A07();
            }
            throw th;
        }
    }

    public native void onMqttConnected();

    private native void onMqttConnectedAggressive();

    private native void onMqttConnectedAndAcked();

    public native void onMqttConnecting();

    public native void onMqttDisconnected();

    public native void onMqttPubAck(int i);

    public native void onMqttPubAckTimeout(int i);

    public native void onMqttPubError(int i, String str, int i2);

    public native void onMqttPublishReceived(String str, byte[] bArr);

    /* JADX WARN: Removed duplicated region for block: B:51:0x0065 A[DONT_GENERATE] */
    /* JADX WARN: Removed duplicated region for block: B:63:? A[RETURN, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static int onPublish(String str, int i, byte[] bArr) {
        int iCjm;
        C41931sY c41931sY = get().mMqttClientCallbacks;
        if (c41931sY == null) {
            C1RM.A00(c41931sY);
            throw C0RU.createAndThrow();
        }
        C24750yX.A0G(str, 0);
        C24750yX.A0G(bArr, 2);
        InterfaceC90234Iy interfaceC90234Iy = (InterfaceC90234Iy) AbstractC272018e.A05(65552);
        FbUserSession fbUserSession = C19p.A07;
        C1BN.A06(interfaceC90234Iy);
        C81243pv c81243pv = null;
        try {
            try {
                try {
                    final C81243pv c81243pvCfH = ((HOL) c41931sY.A02.A00.get()).CfH();
                    Integer numA01 = C0C1.A01(i);
                    final C5Gg c5Gg = new C5Gg(c41931sY);
                    IMqttXplatService iMqttXplatService = c81243pvCfH.A00;
                    if (iMqttXplatService != null) {
                        try {
                            iCjm = iMqttXplatService.Cjm(new IMqttPublishListener.Stub() { // from class: com.facebook.push.mqtt.service.xplat.MqttXplatPushServiceClientImpl$4
                                {
                                    C0DX.A09(1699019872, C0DX.A03(1697631469));
                                }

                                @Override // com.facebook.mqtt.service.ipc.IMqttPublishListener
                                public void onFailure(int i2, int i3) {
                                    int iA03 = C0DX.A03(-1235719091);
                                    C5Gg c5Gg2 = c5Gg;
                                    Execution.executeOnNetworkContext(new C675134i(c5Gg2.A00.A04, String.valueOf(i3), i2), 0, 0L, false);
                                    C0DX.A09(-1404169317, iA03);
                                }

                                @Override // com.facebook.mqtt.service.ipc.IMqttPublishListener
                                public void onSuccess(final int i2) {
                                    int iA03 = C0DX.A03(-1038297324);
                                    final MqttNetworkSessionPlugin mqttNetworkSessionPlugin = c5Gg.A00.A04;
                                    Execution.executeOnNetworkContext(new AbstractRunnableC50869Og6() { // from class: X.5Gi
                                        public static final String __redex_internal_original_name = "MqttNetworkSessionPlugin$7";

                                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                        {
                                            super("onMqttPubAck");
                                        }

                                        @Override // java.lang.Runnable
                                        public void run() {
                                            mqttNetworkSessionPlugin.onMqttPubAck(i2);
                                        }
                                    }, 0, 0L, false);
                                    C0DX.A09(704019079, iA03);
                                }

                                @Override // com.facebook.mqtt.service.ipc.IMqttPublishListener
                                public void onTimeout(final int i2, boolean z) {
                                    int iA03 = C0DX.A03(107152076);
                                    final MqttNetworkSessionPlugin mqttNetworkSessionPlugin = c5Gg.A00.A04;
                                    Execution.executeOnNetworkContext(new AbstractRunnableC50869Og6() { // from class: X.34f
                                        public static final String __redex_internal_original_name = "MqttNetworkSessionPlugin$8";

                                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                        {
                                            super("onMqttPubAckTimeout");
                                        }

                                        @Override // java.lang.Runnable
                                        public void run() {
                                            mqttNetworkSessionPlugin.onMqttPubAckTimeout(i2);
                                        }
                                    }, 0, 0L, false);
                                    C0DX.A09(-1572952385, iA03);
                                }
                            }, str, bArr, C0C1.A00(numA01));
                        } catch (RuntimeException e) {
                            C81243pv.A02(e);
                        }
                        c81243pvCfH.A07();
                        if (iCjm != -1) {
                            return iCjm;
                        }
                    } else {
                        iCjm = -1;
                        c81243pvCfH.A07();
                        if (iCjm != -1) {
                        }
                    }
                } catch (RemoteException e2) {
                    C18960nH.A0S("MessengerMsysMqttClientCallbacks", e2, "onPublish failed.");
                    int i2 = c41931sY.A00 - 1;
                    c41931sY.A00 = i2;
                    Execution.executeOnNetworkContext(new C675134i(c41931sY.A04, "SEND_FAILURE", i2), 0, 0L, false);
                    return c41931sY.A00;
                }
            } catch (RuntimeException e3) {
                C18960nH.A0S("MessengerMsysMqttClientCallbacks", e3, "onPublish failed.");
                int i22 = c41931sY.A00 - 1;
                c41931sY.A00 = i22;
                Execution.executeOnNetworkContext(new C675134i(c41931sY.A04, "SEND_FAILURE", i22), 0, 0L, false);
                return c41931sY.A00;
            }
            int i222 = c41931sY.A00 - 1;
            c41931sY.A00 = i222;
            Execution.executeOnNetworkContext(new C675134i(c41931sY.A04, "SEND_FAILURE", i222), 0, 0L, false);
            return c41931sY.A00;
        } finally {
            if (0 != 0) {
                c81243pv.A07();
            }
        }
    }

    private native void registerNative(NetworkSession networkSession, AccountSession accountSession, AuthData authData, Mailbox mailbox, String str, boolean z, boolean z2, boolean z3, boolean z4, boolean z5, boolean z6);

    public static void subscribeToTopic(String str) {
        C41931sY c41931sY = get().mMqttClientCallbacks;
        if (c41931sY != null) {
            return;
        }
        C1RM.A00(c41931sY);
        throw C0RU.createAndThrow();
    }

    private native void unregisterNative(AccountSession accountSession, NetworkSession networkSession);

    public static void unsubscribeFromTopic(String str) {
        C1RM.A00(get().mMqttClientCallbacks);
    }

    public static boolean verifyAuthToken(String str) {
        boolean zVerifyAuthToken;
        if (str == null) {
            return false;
        }
        C41931sY c41931sY = get().mMqttClientCallbacks;
        C1RM.A00(c41931sY);
        C81243pv c81243pv = null;
        try {
            try {
                C81243pv c81243pvCfH = ((HOL) C273418w.A0D(c41931sY.A02)).CfH();
                IMqttXplatService iMqttXplatService = c81243pvCfH.A00;
                if (iMqttXplatService != null) {
                    try {
                        zVerifyAuthToken = iMqttXplatService.verifyAuthToken(str);
                    } catch (RemoteException e) {
                        C18960nH.A0I(AbstractC76793hO.A00(319), "Error verifying auth token", e);
                    } catch (RuntimeException e2) {
                        C81243pv.A02(e2);
                    }
                } else {
                    zVerifyAuthToken = false;
                }
                c81243pvCfH.A07();
                return zVerifyAuthToken;
            } catch (RuntimeException e3) {
                C18960nH.A0S("MessengerMsysMqttClientCallbacks", e3, "verifyAuthToken failed.");
                if (0 == 0) {
                    return false;
                }
                c81243pv.A07();
                return false;
            }
        } catch (Throwable th) {
            if (0 != 0) {
                c81243pv.A07();
            }
            throw th;
        }
    }

    public void register(C41931sY c41931sY, NetworkSession networkSession, AccountSession accountSession, AuthData authData, Mailbox mailbox, String str, boolean z, boolean z2, boolean z3, boolean z4, boolean z5, boolean z6) {
        if (networkSession != null) {
            if (!z4) {
                C1RM.A00(mailbox);
            }
            if (str == null) {
                C1RM.A00(str);
            } else {
                if (c41931sY != null) {
                    this.mMqttClientCallbacks = c41931sY;
                    registerNative(networkSession, accountSession, authData, mailbox, str, z, z2, z3, z4, z5, z6);
                    return;
                }
                C1RM.A00(c41931sY);
            }
        } else {
            C1RM.A00(networkSession);
        }
        throw C0RU.createAndThrow();
    }

    public void unregister(AccountSession accountSession, NetworkSession networkSession) {
        C1RM.A00(networkSession);
        C1RM.A00(accountSession);
        unregisterNative(accountSession, networkSession);
    }
}
