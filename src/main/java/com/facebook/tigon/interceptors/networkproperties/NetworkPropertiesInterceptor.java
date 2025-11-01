package com.facebook.tigon.interceptors.networkproperties;

import android.content.Context;
import com.facebook.inject.FbInjector;
import com.facebook.jni.HybridData;
import com.facebook.mobileconfig.factory.MobileConfigUnsafeContext;
import com.facebook.tigon.interceptors.RequestInterceptor;
import p000X.C072509z;
import p000X.C0K8;
import p000X.C1Uu;
import p000X.C20050pB;
import p000X.C24750yX;
import p000X.C273418w;
import p000X.C273518x;
import p000X.C2mX;
import p000X.C2mY;
import p000X.InterfaceC88434Ac;
import p000X.InterfaceC90164Io;

/* loaded from: classes2.dex */
public final class NetworkPropertiesInterceptor extends RequestInterceptor {
    public static final /* synthetic */ C0K8[] $$delegatedProperties = {new C072509z(NetworkPropertiesInterceptor.class, "mobileConfig", "getMobileConfig()Lcom/facebook/mobileconfig/factory/module/UserIdMetaConfig;")};
    public static final C2mX Companion = new C2mX();
    public final Context appContext;
    public final C273418w mobileConfig$delegate;

    static {
        C20050pB.loadLibrary("networkpropertiesinterceptor-jni");
    }

    public NetworkPropertiesInterceptor() {
        Context contextA00 = FbInjector.A02 == null ? FbInjector.A00() : FbInjector.A02;
        C24750yX.A0C(contextA00);
        this.appContext = contextA00;
        this.mobileConfig$delegate = C273518x.A00(131091);
        this.mHybridData = initHybrid();
        if (((MobileConfigUnsafeContext) getMobileConfig()).Ac4(36323453250326743L)) {
            C1Uu c1UuA00 = C1Uu.A06.A00(contextA00);
            C2mY c2mY = new InterfaceC88434Ac() { // from class: X.2mY
                public C2mY() {
                }

                @Override // p000X.InterfaceC88434Ac
                public final void CH6(C61642qt c61642qt) {
                    C24750yX.A0G(c61642qt, 0);
                    this.A00.updateHeader(c61642qt.toString());
                }
            };
            c1UuA00.A02.add(c2mY);
            c2mY.CH6(c1UuA00.A04);
        }
    }

    private final InterfaceC90164Io getMobileConfig() {
        return (InterfaceC90164Io) this.mobileConfig$delegate.A00.get();
    }

    public static final native HybridData initHybrid();

    public final native void updateHeader(String str);
}
