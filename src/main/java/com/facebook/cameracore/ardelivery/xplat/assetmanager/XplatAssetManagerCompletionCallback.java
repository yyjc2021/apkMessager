package com.facebook.cameracore.ardelivery.xplat.assetmanager;

import java.util.List;
import java.util.concurrent.Executor;
import p000X.C18P;
import p000X.C24750yX;
import p000X.OW7;
import p000X.RunnableC50056OAu;
import p000X.RunnableC50057OAv;

/* loaded from: classes9.dex */
public final class XplatAssetManagerCompletionCallback {
    public final Executor backgroundExecutor;
    public final OW7 stateListener;

    public XplatAssetManagerCompletionCallback(OW7 ow7, Executor executor) {
        C18P.A1I(ow7, executor);
        this.stateListener = ow7;
        this.backgroundExecutor = executor;
    }

    public final void onFail(String str) {
        C24750yX.A0G(str, 0);
        this.backgroundExecutor.execute(new RunnableC50056OAu(this, str));
    }

    public final void onSuccess(List list) {
        C24750yX.A0G(list, 0);
        this.backgroundExecutor.execute(new RunnableC50057OAv(this, list));
    }
}
