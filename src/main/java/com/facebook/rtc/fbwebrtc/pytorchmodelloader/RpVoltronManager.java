package com.facebook.rtc.fbwebrtc.pytorchmodelloader;

import com.facebook.auth.usersession.FbUserSession;
import com.facebook.rtc.fbwebrtc.pytorchmodelloader.RpVoltronManager;
import java.util.concurrent.ExecutorService;
import p000X.C072509z;
import p000X.C0K8;
import p000X.C114975ay;
import p000X.C273418w;
import p000X.C273518x;
import p000X.C2pS;
import p000X.C60842pM;
import p000X.EnumC60882pR;
import p000X.InterfaceC75983eJ;

/* loaded from: classes4.dex */
public final class RpVoltronManager {
    public static final /* synthetic */ C0K8[] $$delegatedProperties = {new C072509z(RpVoltronManager.class, "appModuleManager", "getAppModuleManager()Lcom/facebook/voltron/api/AppModuleManager;"), new C072509z(RpVoltronManager.class, "executorService", "getExecutorService()Ljava/util/concurrent/ExecutorService;")};
    public static final C114975ay Companion = new C114975ay();
    public static final String EXECUTORCH_LIB_NAME = "dynamic_executorch";
    public static final String RP_EXECUTORCH_MODULE_NAME = "executorch";
    public static final String TAG = "RpVoltronManager";
    public volatile boolean _isAvailable;
    public final C273418w appModuleManager$delegate = C273518x.A00(16880);
    public final C273418w executorService$delegate = C273518x.A00(16414);

    private final C60842pM getAppModuleManager() {
        return (C60842pM) C273418w.A0D(this.appModuleManager$delegate);
    }

    private final ExecutorService getExecutorService() {
        return (ExecutorService) C273418w.A0D(this.executorService$delegate);
    }

    public final void fetchExecuTorchVoltronModule(FbUserSession fbUserSession) {
        if (this._isAvailable) {
            return;
        }
        C2pS c2pS = new C2pS(getAppModuleManager(), EnumC60882pR.A04);
        c2pS.A01("executorch");
        c2pS.A00().A06(new InterfaceC75983eJ() { // from class: X.5az
            @Override // p000X.InterfaceC75983eJ
            public final void Bwb(C60942pY c60942pY) {
                C60962pa c60962pa;
                C24750yX.A0G(c60942pY, 0);
                RpVoltronManager rpVoltronManager = this.A00;
                boolean z = false;
                if (!c60942pY.A09() || c60942pY.A04() == null || (c60962pa = (C60962pa) c60942pY.A04()) == null || !c60962pa.A04) {
                    AbstractC103564sq.A01(0, RpVoltronManager.TAG, "Voltron module Executorch load failed");
                } else {
                    try {
                        C20050pB.loadLibrary("dynamic_executorch", 16);
                        AbstractC103564sq.A01(0, RpVoltronManager.TAG, "Voltron module Executorch load success");
                        z = true;
                    } catch (UnsatisfiedLinkError e) {
                        AbstractC103564sq.A01(0, RpVoltronManager.TAG, AbstractC10760Rg.A1C("Executorch load failed: ", e));
                    }
                }
                rpVoltronManager._isAvailable = z;
            }
        }, getExecutorService());
    }

    public final boolean get_isAvailable() {
        return this._isAvailable;
    }
}
