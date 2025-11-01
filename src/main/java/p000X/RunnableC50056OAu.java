package p000X;

import com.facebook.cameracore.ardelivery.xplat.assetmanager.XplatAssetManagerCompletionCallback;

/* renamed from: X.OAu */
/* loaded from: classes9.dex */
public final class RunnableC50056OAu implements Runnable {
    public static final String __redex_internal_original_name = "XplatAssetManagerCompletionCallback$onFail$1";
    public final /* synthetic */ XplatAssetManagerCompletionCallback A00;
    public final /* synthetic */ String A01;

    public RunnableC50056OAu(XplatAssetManagerCompletionCallback xplatAssetManagerCompletionCallback, String str) {
        this.A00 = xplatAssetManagerCompletionCallback;
        this.A01 = str;
    }

    @Override // java.lang.Runnable
    public final void run() {
        OW7 ow7 = this.A00.stateListener;
        C48338MzY c48338MzY = new C48338MzY();
        c48338MzY.A00 = EnumC46609MHr.DOWNLOAD_ERROR;
        c48338MzY.A01 = this.A01;
        ow7.C4T(c48338MzY.A00());
    }
}
