package p000X;

import android.view.TextureView;

/* renamed from: X.HWs, reason: case insensitive filesystem */
/* loaded from: classes8.dex */
public final class RunnableC36515HWs implements Runnable {
    public static final String __redex_internal_original_name = "TextureViewVideoSurface$onVisualPlayStateChanged$1";
    public final /* synthetic */ TextureView A00;
    public final /* synthetic */ boolean A01;

    public RunnableC36515HWs(TextureView textureView, boolean z) {
        this.A01 = z;
        this.A00 = textureView;
    }

    @Override // java.lang.Runnable
    public final void run() {
        TextureView textureView;
        if (this.A01 && (textureView = this.A00) != null && textureView.getScaleX() == 0.0f) {
            textureView.setScaleX(1.0f);
        }
    }
}
