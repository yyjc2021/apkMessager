package com.facebook.cameracore.mediapipeline.arengineservices.modules;

import com.facebook.cameracore.mediapipeline.arengineservices.interfaces.ServiceConfiguration;
import com.facebook.cameracore.mediapipeline.arengineservices.interfaces.ServiceModule;
import com.facebook.jni.HybridData;
import p000X.AbstractC10760Rg;
import p000X.C0NH;
import p000X.C46945MXm;
import p000X.C53710QYr;
import p000X.InterfaceC50531OXc;

/* loaded from: classes9.dex */
public class DynamicServiceModule extends ServiceModule {
    public ServiceModule mBaseModule;
    public final C0NH mErrorReporter;
    public final InterfaceC50531OXc mModule;
    public final C46945MXm mModuleLoader;

    public DynamicServiceModule(InterfaceC50531OXc interfaceC50531OXc, C46945MXm c46945MXm, C0NH c0nh) {
        this.mModule = interfaceC50531OXc;
        this.mModuleLoader = c46945MXm;
        this.mErrorReporter = c0nh;
        this.mHybridData = initHybrid(interfaceC50531OXc.BDL().mCppValue);
    }

    private synchronized ServiceModule getBaseInstance() {
        if (this.mBaseModule == null) {
            try {
                C46945MXm c46945MXm = this.mModuleLoader;
                if (c46945MXm != null) {
                    c46945MXm.A00();
                }
                this.mBaseModule = (ServiceModule) Class.forName(this.mModule.B0v()).asSubclass(ServiceModule.class).newInstance();
            } catch (Exception e) {
                C0NH c0nh = this.mErrorReporter;
                if (c0nh != null) {
                    c0nh.softReport("DynamicServiceModule", AbstractC10760Rg.A0Z("ServiceModule instance creation failed for ", this.mModule.B0v()), e);
                }
            }
        }
        return this.mBaseModule;
    }

    private native HybridData initHybrid(int i);

    @Override // com.facebook.cameracore.mediapipeline.arengineservices.interfaces.ServiceModule
    public ServiceConfiguration createConfiguration(C53710QYr c53710QYr) {
        ServiceModule baseInstance;
        if (!this.mModule.BYA(c53710QYr) || (baseInstance = getBaseInstance()) == null) {
            return null;
        }
        return baseInstance.createConfiguration(c53710QYr);
    }
}
