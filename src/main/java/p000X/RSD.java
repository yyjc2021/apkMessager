package p000X;

/* loaded from: classes10.dex */
public final class RSD implements Runnable {
    public static final String __redex_internal_original_name = "UploadSettingsAsyncListener$onFailure$1";
    public final /* synthetic */ RCJ A00;
    public final /* synthetic */ Exception A01;

    public RSD(RCJ rcj, Exception exc) {
        this.A00 = rcj;
        this.A01 = exc;
    }

    @Override // java.lang.Runnable
    public final void run() {
        this.A00.A00.onFailure(this.A01);
    }
}
