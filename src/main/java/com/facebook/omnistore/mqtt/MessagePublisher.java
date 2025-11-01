package com.facebook.omnistore.mqtt;

import android.content.Context;
import com.facebook.auth.usersession.FbUserSession;
import java.util.concurrent.Callable;
import p000X.AbstractC272018e;
import p000X.C0Js;
import p000X.C110455Fv;
import p000X.C1Ae;
import p000X.C24750yX;
import p000X.C272118f;
import p000X.C28231Dh;
import p000X.C8sB;
import p000X.HOL;

/* loaded from: classes4.dex */
public final class MessagePublisher {
    public static final C110455Fv Companion = new C110455Fv();
    public static final long PUBLISH_TIMEOUT_MS = 60000;
    public final C1Ae kinjector;
    public final C0Js monotonicClock;
    public final HOL mqttPushServiceClientManager;

    public MessagePublisher(C1Ae c1Ae) {
        C24750yX.A0G(c1Ae, 1);
        this.kinjector = c1Ae;
        Context context = (Context) AbstractC272018e.A09(c1Ae.A00.A00, 66026);
        C24750yX.A0G(context, 1);
        this.mqttPushServiceClientManager = (HOL) C28231Dh.A01(context, 16843);
        this.monotonicClock = (C0Js) C272118f.A01(65751);
    }

    public final Callable makePublishMessageRunnable(FbUserSession fbUserSession, String str, byte[] bArr) {
        return new C8sB(bArr, this, str, 2);
    }
}
