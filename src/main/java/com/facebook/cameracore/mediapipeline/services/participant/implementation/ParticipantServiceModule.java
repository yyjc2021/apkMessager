package com.facebook.cameracore.mediapipeline.services.participant.implementation;

import com.facebook.cameracore.mediapipeline.arengineservices.interfaces.ServiceConfiguration;
import com.facebook.cameracore.mediapipeline.arengineservices.interfaces.ServiceModule;
import com.facebook.jni.HybridData;
import p000X.C20050pB;
import p000X.C24750yX;
import p000X.C48619NCr;
import p000X.C51689OyG;
import p000X.C52961PwN;
import p000X.C53710QYr;
import p000X.Rk1;
import redex.C$StoreFenceHelper;

/* loaded from: classes10.dex */
public final class ParticipantServiceModule extends ServiceModule {
    public static final C52961PwN Companion = new C52961PwN();

    static {
        C20050pB.loadLibrary("participantservice");
    }

    public ParticipantServiceModule() {
        this.mHybridData = initHybrid();
    }

    public static final native HybridData initHybrid();

    @Override // com.facebook.cameracore.mediapipeline.arengineservices.interfaces.ServiceModule
    public ServiceConfiguration createConfiguration(C53710QYr c53710QYr) {
        if (c53710QYr == null) {
            return null;
        }
        C48619NCr c48619NCr = C51689OyG.A01;
        if (!c53710QYr.A08.containsKey(c48619NCr)) {
            return null;
        }
        C51689OyG c51689OyG = (C51689OyG) c53710QYr.A01(c48619NCr);
        C24750yX.A0G(c51689OyG, 1);
        Rk1 rk1 = c51689OyG.A00;
        ParticipantServiceDelegateBridge participantServiceDelegateBridge = new ParticipantServiceDelegateBridge();
        participantServiceDelegateBridge.delegate = rk1;
        ParticipantServiceConfigurationHybrid participantServiceConfigurationHybrid = new ParticipantServiceConfigurationHybrid(ParticipantServiceConfigurationHybrid.initHybrid(participantServiceDelegateBridge));
        participantServiceConfigurationHybrid.configuration = c51689OyG;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        return participantServiceConfigurationHybrid;
    }
}
