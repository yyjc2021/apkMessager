package com.facebook.omnistore.mqtt;

import android.content.Context;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.inject.FbInjector;
import com.facebook.omnistore.MqttProtocolProvider;
import com.facebook.omnistore.OmnistoreMqtt;
import com.facebook.omnistore.mqtt.FacebookOmnistoreMqtt;
import dalvik.annotation.optimization.NeverInline;
import java.util.concurrent.ExecutorService;
import p000X.AbstractC272018e;
import p000X.AbstractC93754aD;
import p000X.C072509z;
import p000X.C0K8;
import p000X.C0NH;
import p000X.C110445Ft;
import p000X.C18960nH;
import p000X.C19p;
import p000X.C1BN;
import p000X.C1E6;
import p000X.C203489kt;
import p000X.C24750yX;
import p000X.C272118f;
import p000X.C273318u;
import p000X.C273418w;
import p000X.C273518x;
import p000X.C3VN;
import p000X.C48J;
import p000X.C58722kM;
import p000X.C8sB;
import p000X.InterfaceC162677j9;
import p000X.InterfaceC90234Iy;

/* loaded from: classes4.dex */
public final class FacebookOmnistoreMqtt implements InterfaceC162677j9, OmnistoreMqtt.Publisher {
    public static final /* synthetic */ C0K8[] $$delegatedProperties = {new C072509z(FacebookOmnistoreMqtt.class, "viewerContextManager", "getViewerContextManager()Lcom/facebook/auth/viewercontext/ViewerContextManager;"), new C072509z(FacebookOmnistoreMqtt.class, "fbErrorReporter", "getFbErrorReporter()Lcom/facebook/common/errorreporting/FbErrorReporter;"), new C072509z(FacebookOmnistoreMqtt.class, "defaultExecutor", "getDefaultExecutor()Ljava/util/concurrent/ExecutorService;")};
    public static final C110445Ft Companion = new C110445Ft();
    public static final String TAG = "OmnistoreMqttJniHandler";
    public final C273418w defaultExecutor$delegate;
    public final C273418w fbErrorReporter$delegate;
    public volatile boolean isOnConnectionEstablishedJobScheduled;
    public final MessagePublisher messagePublisher;
    public MqttProtocolProvider mqttProtocolProviderInstance;
    public final OmnistoreMqtt omnistoreMqtt;
    public final C203489kt omnistoreMqttFactory;
    public String userIdWhenOpened;
    public final C273418w viewerContextManager$delegate = C273318u.A00(65552);
    public final C48J executorService = (C48J) AbstractC272018e.A05(16442);
    public final ConnectionStarter connectionStarter = (ConnectionStarter) C272118f.A01(67160);

    public FacebookOmnistoreMqtt() {
        Context contextA00 = FbInjector.A02 == null ? FbInjector.A00() : FbInjector.A02;
        C24750yX.A0C(contextA00);
        this.messagePublisher = (MessagePublisher) AbstractC272018e.A07(contextA00, 66615);
        this.fbErrorReporter$delegate = C273518x.A00(65727);
        this.defaultExecutor$delegate = C273518x.A00(16414);
        this.omnistoreMqttFactory = (C203489kt) C272118f.A01(67161);
        this.omnistoreMqtt = new OmnistoreMqtt(this, new C58722kM());
    }

    private final synchronized void ensureInitialized() {
        if (this.mqttProtocolProviderInstance == null) {
            this.mqttProtocolProviderInstance = this.omnistoreMqtt.getProtocolProvider();
        }
    }

    private final ExecutorService getDefaultExecutor() {
        return (ExecutorService) C273418w.A0D(this.defaultExecutor$delegate);
    }

    private final C0NH getFbErrorReporter() {
        return C273418w.A06(this.fbErrorReporter$delegate);
    }

    private final InterfaceC90234Iy getViewerContextManager() {
        return (InterfaceC90234Iy) C273418w.A0D(this.viewerContextManager$delegate);
    }

    /* renamed from: isOnConnectionEstablishedJobScheduled$fbandroid_java_com_facebook_omnistore_mqtt_mqtt$annotations */
    public static /* synthetic */ void m308x81ec3adb() {
    }

    @Override // p000X.InterfaceC162677j9
    public void connectionEstablished() {
        if (this.isOnConnectionEstablishedJobScheduled) {
            return;
        }
        getDefaultExecutor().execute(new Runnable() { // from class: X.3X7
            public static final String __redex_internal_original_name = "FacebookOmnistoreMqtt$connectionEstablished$1";

            @Override // java.lang.Runnable
            public final void run() {
                try {
                    FacebookOmnistoreMqtt facebookOmnistoreMqtt = this.A00;
                    facebookOmnistoreMqtt.omnistoreMqtt.onConnectionEstablished();
                    facebookOmnistoreMqtt.isOnConnectionEstablishedJobScheduled = false;
                } catch (Throwable th) {
                    this.A00.isOnConnectionEstablishedJobScheduled = false;
                    throw th;
                }
            }
        });
        this.isOnConnectionEstablishedJobScheduled = true;
    }

    @Override // com.facebook.omnistore.OmnistoreMqtt.Publisher
    public void ensureConnection() {
        this.connectionStarter.startConnection(C1BN.A03(), this);
    }

    public final MqttProtocolProvider getProtocolProvider() {
        this.userIdWhenOpened = (String) AbstractC93754aD.A0l(66270);
        ensureInitialized();
        return this.mqttProtocolProviderInstance;
    }

    @NeverInline
    public final void handleOmnistoreSyncMessage(byte[] bArr) {
        C24750yX.A0G(bArr, 0);
        ensureInitialized();
        this.omnistoreMqtt.handleOmnistoreSyncMessage(bArr);
    }

    /* renamed from: isOnConnectionEstablishedJobScheduled$fbandroid_java_com_facebook_omnistore_mqtt_mqtt */
    public final boolean m309x35a1eedb() {
        return this.isOnConnectionEstablishedJobScheduled;
    }

    @Override // com.facebook.omnistore.OmnistoreMqtt.Publisher
    public void publishMessage(String str, byte[] bArr, OmnistoreMqtt.PublishCallback publishCallback) {
        C24750yX.A0I(str, bArr);
        C24750yX.A0G(publishCallback, 2);
        Object objA0l = AbstractC93754aD.A0l(66270);
        if (objA0l == null || !objA0l.equals(this.userIdWhenOpened)) {
            C18960nH.A0P(TAG, "Omnistore expected user ID to still be %s, but it was %s", this.userIdWhenOpened, objA0l);
        }
        FbUserSession fbUserSession = C19p.A07;
        C1BN.A06(getViewerContextManager());
        C1E6.A0E(new C3VN(this, publishCallback, str, 2), this.executorService.submit(new C8sB(bArr, this.messagePublisher, str, 2)), this.executorService);
    }

    /* renamed from: setOnConnectionEstablishedJobScheduled$fbandroid_java_com_facebook_omnistore_mqtt_mqtt */
    public final void m310xe56084a3(boolean z) {
        this.isOnConnectionEstablishedJobScheduled = z;
    }
}
