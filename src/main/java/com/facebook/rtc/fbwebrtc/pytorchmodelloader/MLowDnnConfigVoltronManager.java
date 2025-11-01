package com.facebook.rtc.fbwebrtc.pytorchmodelloader;

import com.facebook.auth.usersession.FbUserSession;
import java.util.concurrent.ExecutorService;
import p000X.AbstractC44811L6q;
import p000X.C072509z;
import p000X.C0K8;
import p000X.C273418w;
import p000X.C273518x;
import p000X.C2pS;
import p000X.C47376Mh7;
import p000X.C49832O0k;
import p000X.C60842pM;
import p000X.ECF;
import p000X.ECH;
import p000X.EnumC60882pR;

/* loaded from: classes9.dex */
public final class MLowDnnConfigVoltronManager {
    public static final /* synthetic */ C0K8[] $$delegatedProperties = {new C072509z(MLowDnnConfigVoltronManager.class, "appModuleManager", "getAppModuleManager()Lcom/facebook/voltron/api/AppModuleManager;"), new C072509z(MLowDnnConfigVoltronManager.class, "executorService", "getExecutorService()Ljava/util/concurrent/ExecutorService;")};
    public static final C47376Mh7 Companion = new C47376Mh7();
    public static final String MLOW_DNN_CONFIG_LIB_NAME = "mlow_dnn_config";
    public static final String MLOW_DNN_CONFIG_MODULE_NAME = "mlow_dnn_config";
    public static final String TAG = "MLowDnnConfigVoltronManager";
    public volatile boolean _isAvailable;
    public final C273418w appModuleManager$delegate = C273518x.A00(16880);
    public final C273418w executorService$delegate = ECF.A0Y();

    private final C60842pM getAppModuleManager() {
        return (C60842pM) C273418w.A0D(this.appModuleManager$delegate);
    }

    private final ExecutorService getExecutorService() {
        return ECH.A18(this.executorService$delegate);
    }

    public final void fetchMLowDnnConfigVoltronModule(FbUserSession fbUserSession) {
        if (this._isAvailable) {
            return;
        }
        AbstractC44811L6q.A0N(new C2pS(getAppModuleManager(), EnumC60882pR.A04), "mlow_dnn_config").A06(new C49832O0k(this, 2), ECH.A18(this.executorService$delegate));
    }

    public final boolean get_isAvailable() {
        return this._isAvailable;
    }
}
