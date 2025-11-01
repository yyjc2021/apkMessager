package com.facebook.tigon.interceptors.connectiontype;

import com.facebook.jni.HybridData;
import com.facebook.tigon.interceptors.RequestInterceptor;
import p000X.C072509z;
import p000X.C0K8;
import p000X.C20050pB;
import p000X.C273418w;
import p000X.C273518x;
import p000X.C2mV;
import p000X.C59382mS;
import p000X.C59392mT;
import p000X.InterfaceC22265Ail;
import p000X.InterfaceC75583dI;

/* loaded from: classes2.dex */
public final class ConnectionTypeInterceptor extends RequestInterceptor {
    public static final /* synthetic */ C0K8[] $$delegatedProperties = {new C072509z(ConnectionTypeInterceptor.class, "connectionTypeMonitor", "getConnectionTypeMonitor()Lcom/facebook/common/connectiontype/ConnectionTypeMonitor;")};
    public static final C59382mS Companion = new C59382mS();
    public final C273418w connectionTypeMonitor$delegate = C273518x.A00(65822);

    static {
        C20050pB.loadLibrary("connectiontypeinterceptor-jni");
    }

    public ConnectionTypeInterceptor() {
        this.mHybridData = initHybrid();
        InterfaceC22265Ail connectionTypeMonitor = getConnectionTypeMonitor();
        C2mV c2mV = new InterfaceC75583dI() { // from class: X.2mV
            public C2mV() {
            }

            @Override // p000X.InterfaceC75583dI
            public final void Bxg(String str) {
                C24750yX.A0G(str, 0);
                this.A00.updateConnectionType(str);
            }
        };
        C59392mT c59392mT = (C59392mT) connectionTypeMonitor;
        c59392mT.A01.add(c2mV);
        c2mV.Bxg(c59392mT.A02);
    }

    private final InterfaceC22265Ail getConnectionTypeMonitor() {
        return (InterfaceC22265Ail) this.connectionTypeMonitor$delegate.A00.get();
    }

    public static final native HybridData initHybrid();

    public final native void updateConnectionType(String str);
}
