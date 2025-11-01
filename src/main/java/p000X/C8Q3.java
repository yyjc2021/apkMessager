package p000X;

import com.facebook.rsys.screenshare.gen.ScreenShareApi;

/* renamed from: X.8Q3 */
/* loaded from: classes5.dex */
public final class C8Q3 implements Runnable {
    public static final String __redex_internal_original_name = "ScreenShareControllerImpl$stopScreenShare$1";
    public final /* synthetic */ C8NV A00;

    public C8Q3(C8NV c8nv) {
        this.A00 = c8nv;
    }

    @Override // java.lang.Runnable
    public final void run() {
        ScreenShareApi screenShareApi = this.A00.A02;
        if (screenShareApi == null) {
            C24750yX.A0O("api");
            throw C0RU.createAndThrow();
        }
        screenShareApi.enableScreenShare(false, 0);
    }
}
