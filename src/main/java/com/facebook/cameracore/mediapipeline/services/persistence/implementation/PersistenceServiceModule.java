package com.facebook.cameracore.mediapipeline.services.persistence.implementation;

import com.facebook.cameracore.mediapipeline.arengineservices.interfaces.ServiceConfiguration;
import com.facebook.cameracore.mediapipeline.arengineservices.interfaces.ServiceModule;
import com.facebook.cameracore.mediapipeline.services.persistence.interfaces.PersistenceServiceDelegateHybrid;
import com.facebook.jni.HybridData;
import p000X.C20050pB;
import p000X.C24750yX;
import p000X.C48619NCr;
import p000X.C51702OyU;
import p000X.C52963PwP;
import p000X.C53710QYr;
import p000X.InterfaceC55643Rm6;

/* loaded from: classes10.dex */
public final class PersistenceServiceModule extends ServiceModule {
    public static final C52963PwP Companion = new C52963PwP();

    static {
        C20050pB.loadLibrary("arpersistenceservice");
    }

    public PersistenceServiceModule() {
        this.mHybridData = initHybrid();
    }

    public static final native HybridData initHybrid();

    @Override // com.facebook.cameracore.mediapipeline.arengineservices.interfaces.ServiceModule
    public ServiceConfiguration createConfiguration(C53710QYr c53710QYr) {
        if (c53710QYr == null) {
            return null;
        }
        C48619NCr c48619NCr = C51702OyU.A05;
        if (!c53710QYr.A08.containsKey(c48619NCr)) {
            return null;
        }
        C51702OyU c51702OyU = (C51702OyU) c53710QYr.A01(c48619NCr);
        C24750yX.A0G(c51702OyU, 1);
        PersistenceServiceDelegateHybrid persistenceServiceDelegateHybridAKZ = c51702OyU.A04.AKZ();
        PersistenceServiceDelegateHybrid persistenceServiceDelegateHybridAKZ2 = c51702OyU.A03.AKZ();
        PersistenceServiceDelegateHybrid persistenceServiceDelegateHybridAKZ3 = c51702OyU.A00.AKZ();
        InterfaceC55643Rm6 interfaceC55643Rm6 = c51702OyU.A01;
        PersistenceServiceDelegateHybrid persistenceServiceDelegateHybridAKZ4 = interfaceC55643Rm6 != null ? interfaceC55643Rm6.AKZ() : null;
        InterfaceC55643Rm6 interfaceC55643Rm62 = c51702OyU.A02;
        HybridData hybridDataInitHybrid = PersistenceServiceConfigurationHybrid.initHybrid(persistenceServiceDelegateHybridAKZ, persistenceServiceDelegateHybridAKZ2, persistenceServiceDelegateHybridAKZ3, persistenceServiceDelegateHybridAKZ4, interfaceC55643Rm62 != null ? interfaceC55643Rm62.AKZ() : null);
        C24750yX.A0F(hybridDataInitHybrid);
        return new PersistenceServiceConfigurationHybrid(hybridDataInitHybrid);
    }
}
