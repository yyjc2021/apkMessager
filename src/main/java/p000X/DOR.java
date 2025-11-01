package p000X;

import com.facebook.messaging.montage.composer.model.MontageComposerFragmentParams;
import com.facebook.messaging.montage.plugins.camera.camerathreadviewlifecycle.CameraThreadViewLifecycleImplementation;

/* loaded from: classes6.dex */
public final class DOR implements InterfaceC44281Ku2 {
    public final /* synthetic */ CameraThreadViewLifecycleImplementation A00;

    public DOR(CameraThreadViewLifecycleImplementation cameraThreadViewLifecycleImplementation) {
        this.A00 = cameraThreadViewLifecycleImplementation;
    }

    @Override // p000X.InterfaceC44281Ku2
    public final void CfP(MontageComposerFragmentParams montageComposerFragmentParams) {
        C24750yX.A0G(montageComposerFragmentParams, 0);
        this.A00.A02.CfQ(montageComposerFragmentParams);
    }
}
