package com.facebook.distribgw.client.presence.binding;

import com.facebook.distribgw.client.DGWClient;
import com.facebook.distribgw.client.presence.stream.PresenceStreamSendCallback;
import com.facebook.distribgw.client.presence.streamhandler.PresenceStreamHandler;
import com.facebook.jni.HybridData;
import java.util.concurrent.ScheduledExecutorService;
import p000X.C20050pB;
import p000X.C24750yX;
import p000X.C47134Mcu;

/* loaded from: classes9.dex */
public final class DgwPresenceClient {
    public static final C47134Mcu Companion = new C47134Mcu();
    public static final String defaultServiceId = "mqttbypass";
    public HybridData mHybridData;

    static {
        C20050pB.loadLibrary("presencedgw-jni");
    }

    public static /* synthetic */ void establishStream$default(DgwPresenceClient dgwPresenceClient, String str, String str2, int i, String str3, String str4, String str5, String str6, PresenceStreamHandler presenceStreamHandler, PresenceStreamSendCallback presenceStreamSendCallback, String str7, int i2, Object obj) {
        if ((i2 & 512) != 0) {
            str7 = defaultServiceId;
        }
        dgwPresenceClient.establishStream(str, str2, i, str3, str4, str5, str6, presenceStreamHandler, presenceStreamSendCallback, str7);
    }

    public static /* synthetic */ void getMHybridData$annotations() {
    }

    public final native void establishStream(String str, String str2, int i, String str3, String str4, String str5, String str6, PresenceStreamHandler presenceStreamHandler, PresenceStreamSendCallback presenceStreamSendCallback, String str7);

    public final native HybridData initHybrid(DGWClient dGWClient, ScheduledExecutorService scheduledExecutorService);

    public final synchronized void setHybridData(DGWClient dGWClient, ScheduledExecutorService scheduledExecutorService) {
        C24750yX.A0I(dGWClient, scheduledExecutorService);
        this.mHybridData = initHybrid(dGWClient, scheduledExecutorService);
    }
}
