package com.facebook.omnistore.mqtt;

import android.content.Context;
import android.content.Intent;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.inject.FbInjector;
import p000X.AbstractC58222jC;
import p000X.C0RG;
import p000X.C187698sN;
import p000X.C1Dq;
import p000X.C24750yX;
import p000X.C272118f;
import p000X.C27U;
import p000X.C28231Dh;
import p000X.C49Y;
import p000X.C4DX;
import p000X.InterfaceC162677j9;
import p000X.InterfaceC90414Jv;

/* loaded from: classes4.dex */
public final class ConnectionStarter implements InterfaceC90414Jv {
    public final Context appContext;
    public final C27U channelConnectivityTracker = (C27U) C272118f.A01(16750);
    public final C49Y localBroadcastManager;

    public ConnectionStarter() {
        Context contextA00 = FbInjector.A02 == null ? FbInjector.A00() : FbInjector.A02;
        C24750yX.A0C(contextA00);
        this.appContext = contextA00;
        this.localBroadcastManager = (C49Y) C28231Dh.A01(contextA00, 65619);
    }

    public final void handleIntent(Intent intent, InterfaceC162677j9 interfaceC162677j9) {
        if (C0RG.A01 == AbstractC58222jC.A01(intent.getIntExtra("event", AbstractC58222jC.A00(C0RG.A0N)))) {
            interfaceC162677j9.connectionEstablished();
        }
    }

    @Override // p000X.InterfaceC90414Jv
    public void onAppActive() {
    }

    @Override // p000X.InterfaceC90414Jv
    public void onAppPaused() {
    }

    @Override // p000X.InterfaceC90414Jv
    public void onAppStopped() {
    }

    @Override // p000X.InterfaceC90414Jv
    public void onDeviceActive() {
    }

    @Override // p000X.InterfaceC90414Jv
    public void onDeviceStopped() {
    }

    public final void startConnection(FbUserSession fbUserSession, InterfaceC162677j9 interfaceC162677j9) {
        C24750yX.A0G(interfaceC162677j9, 1);
        C1Dq.A01(new C1Dq((C4DX) this.localBroadcastManager), new C187698sN(this, interfaceC162677j9, 7), "com.facebook.push.mqtt.ACTION_CHANNEL_STATE_CHANGED");
        if (this.channelConnectivityTracker.A03()) {
            interfaceC162677j9.connectionEstablished();
        }
    }
}
