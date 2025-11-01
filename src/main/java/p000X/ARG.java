package p000X;

import android.graphics.Bitmap;

/* loaded from: classes5.dex */
public final class ARG implements Runnable {
    public static final String __redex_internal_original_name = "MediaPipelineController$3$2";
    public final /* synthetic */ Bitmap A00;
    public final /* synthetic */ C209389xU A01;

    public ARG(Bitmap bitmap, C209389xU c209389xU) {
        this.A01 = c209389xU;
        this.A00 = bitmap;
    }

    @Override // java.lang.Runnable
    public void run() {
        this.A01.A00.Btf("MediaPipelineController", this.A00);
    }
}
