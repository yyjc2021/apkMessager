package com.facebook.cameracore.mediapipeline.services.graphql.implementation;

import com.facebook.cameracore.mediapipeline.arengineservices.interfaces.ServiceConfiguration;
import com.facebook.cameracore.mediapipeline.arengineservices.interfaces.ServiceModule;
import com.facebook.jni.HybridData;
import p000X.AbstractC51709Oyc;
import p000X.C20050pB;
import p000X.C24750yX;
import p000X.C48619NCr;
import p000X.C52956PwI;
import p000X.C53710QYr;
import redex.C$StoreFenceHelper;

/* loaded from: classes10.dex */
public final class GraphQLServiceModule extends ServiceModule {
    public static final C52956PwI Companion = new C52956PwI();

    static {
        C20050pB.loadLibrary("graphqlservice");
    }

    public GraphQLServiceModule() {
        this.mHybridData = initHybrid();
    }

    public static final native HybridData initHybrid();

    @Override // com.facebook.cameracore.mediapipeline.arengineservices.interfaces.ServiceModule
    public ServiceConfiguration createConfiguration(C53710QYr c53710QYr) {
        int i;
        if (c53710QYr == null) {
            return null;
        }
        C48619NCr c48619NCr = AbstractC51709Oyc.A02;
        if (!c53710QYr.A08.containsKey(c48619NCr)) {
            return null;
        }
        AbstractC51709Oyc abstractC51709Oyc = (AbstractC51709Oyc) c53710QYr.A01(c48619NCr);
        C24750yX.A0G(abstractC51709Oyc, 1);
        String str = abstractC51709Oyc.A01;
        C24750yX.A0C(str);
        switch (abstractC51709Oyc.A00.intValue()) {
            case 1:
                i = 1;
                break;
            case 2:
                i = 2;
                break;
            case 3:
                i = 3;
                break;
            case 4:
                i = 4;
                break;
            case 5:
                i = 5;
                break;
            default:
                i = 0;
                break;
        }
        GraphQLServiceConfigurationHybrid graphQLServiceConfigurationHybrid = new GraphQLServiceConfigurationHybrid(GraphQLServiceConfigurationHybrid.initHybrid(str, "", "", i));
        graphQLServiceConfigurationHybrid.configuration = abstractC51709Oyc;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        return graphQLServiceConfigurationHybrid;
    }
}
