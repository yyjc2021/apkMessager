package p000X;

import com.facebook.cameracore.ardelivery.xplat.assetmanager.XplatAssetManagerCompletionCallback;
import java.util.List;

/* renamed from: X.OAv */
/* loaded from: classes9.dex */
public final class RunnableC50057OAv implements Runnable {
    public static final String __redex_internal_original_name = "XplatAssetManagerCompletionCallback$onSuccess$1";
    public final /* synthetic */ XplatAssetManagerCompletionCallback A00;
    public final /* synthetic */ List A01;

    public RunnableC50057OAv(XplatAssetManagerCompletionCallback xplatAssetManagerCompletionCallback, List list) {
        this.A00 = xplatAssetManagerCompletionCallback;
        this.A01 = list;
    }

    @Override // java.lang.Runnable
    public final void run() {
        this.A00.stateListener.onSuccess(this.A01);
    }
}
