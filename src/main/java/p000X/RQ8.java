package p000X;

import android.view.View;

/* loaded from: classes10.dex */
public final class RQ8 implements Runnable {
    public static final String __redex_internal_original_name = "PostCapturePhotoController$2";
    public final /* synthetic */ View A00;
    public final /* synthetic */ R2F A01;

    public RQ8(View view, R2F r2f) {
        this.A01 = r2f;
        this.A00 = view;
    }

    @Override // java.lang.Runnable
    public void run() {
        R2F r2f = this.A01;
        View view = this.A00;
        r2f.A03 = new C174378Ce(view.getWidth(), view.getHeight());
    }
}
