package com.facebook.mantle.messenger.voltronmanager;

import java.util.concurrent.ExecutorService;
import p000X.AbstractC44811L6q;
import p000X.C072509z;
import p000X.C0K8;
import p000X.C18N;
import p000X.C1BN;
import p000X.C1CO;
import p000X.C273418w;
import p000X.C273518x;
import p000X.C2pS;
import p000X.C47176Mdg;
import p000X.C49832O0k;
import p000X.C60842pM;
import p000X.ECF;
import p000X.ECH;
import p000X.EnumC60882pR;

/* loaded from: classes9.dex */
public final class MantleVoltronManager {
    public static final /* synthetic */ C0K8[] $$delegatedProperties = {new C072509z(MantleVoltronManager.class, "appModuleManager", "getAppModuleManager()Lcom/facebook/voltron/api/AppModuleManager;"), new C072509z(MantleVoltronManager.class, "executorService", "getExecutorService()Ljava/util/concurrent/ExecutorService;")};
    public static final C47176Mdg Companion = new C47176Mdg();
    public static final String EXECUTORCH_LIB_NAME = "dynamic_executorch";
    public static final String EXECUTORCH_MODULE_NAME = "executorch";
    public static final String TAG = "MantleVoltronManager";
    public final C273418w appModuleManager$delegate = C273518x.A00(16880);
    public final C273418w executorService$delegate = ECF.A0Y();
    public volatile boolean isAvailable;

    private final C60842pM getAppModuleManager() {
        return (C60842pM) C273418w.A0D(this.appModuleManager$delegate);
    }

    private final ExecutorService getExecutorService() {
        return ECH.A18(this.executorService$delegate);
    }

    public final void fetchExecuTorchVoltronModule() {
        C1BN.A0A();
        if (!C18N.A1X(C1CO.A08(), 36320451068379517L) || this.isAvailable) {
            return;
        }
        AbstractC44811L6q.A0N(new C2pS(getAppModuleManager(), EnumC60882pR.A04), "executorch").A06(new C49832O0k(this, 0), ECH.A18(this.executorService$delegate));
    }

    public final boolean isAvailable() {
        return this.isAvailable;
    }
}
