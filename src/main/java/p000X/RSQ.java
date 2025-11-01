package p000X;

import com.meta.metaai.aistudio.immersivethread.embodiment.render.AlphaMaskTextureViewRenderer;

/* loaded from: classes10.dex */
public final class RSQ implements Runnable {
    public static final String __redex_internal_original_name = "AlphaMaskTextureViewRenderer$onFrameResolutionChanged$1";
    public final /* synthetic */ AlphaMaskTextureViewRenderer A00;
    public final /* synthetic */ boolean A01;

    public RSQ(AlphaMaskTextureViewRenderer alphaMaskTextureViewRenderer, boolean z) {
        this.A01 = z;
        this.A00 = alphaMaskTextureViewRenderer;
    }

    @Override // java.lang.Runnable
    public final void run() {
        boolean z = this.A01;
        AlphaMaskTextureViewRenderer alphaMaskTextureViewRenderer = this.A00;
        if (z) {
            AlphaMaskTextureViewRenderer.A00(alphaMaskTextureViewRenderer);
        } else {
            alphaMaskTextureViewRenderer.requestLayout();
        }
    }
}
