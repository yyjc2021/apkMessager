package p000X;

import kotlin.jvm.functions.Function0;
import org.webrtc.legacy.SurfaceTextureHelper;

/* loaded from: classes5.dex */
public final class AXR extends C0RQ implements Function0 {
    public static final AXR A00 = new AXR();

    public AXR() {
        super(0);
    }

    @Override // kotlin.jvm.functions.Function0
    public /* bridge */ /* synthetic */ Object invoke() {
        SurfaceTextureHelper surfaceTextureHelperCreate = SurfaceTextureHelper.create("ScreenShareController", null);
        C24750yX.A0C(surfaceTextureHelperCreate);
        return surfaceTextureHelperCreate;
    }
}
