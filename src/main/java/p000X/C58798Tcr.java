package p000X;

import com.facebook.cameracore.mediapipeline.services.platformalgorithmdata.interfaces.PlatformAlgorithmDataSource;
import com.facebook.onecamera.components.arcore.alwayson.recording.interfaces.PlatformAlgorithmAlwaysOnDataSource;

/* renamed from: X.Tcr, reason: case insensitive filesystem */
/* loaded from: classes11.dex */
public final class C58798Tcr implements PlatformAlgorithmDataSource {
    public U9N A00;

    @Override // com.facebook.cameracore.mediapipeline.services.platformalgorithmdata.interfaces.PlatformAlgorithmDataSource
    public synchronized void closeSession() {
        U9N u9n = this.A00;
        if (u9n != null) {
            u9n.onCloseSession();
        }
    }

    @Override // com.facebook.cameracore.mediapipeline.services.platformalgorithmdata.interfaces.PlatformAlgorithmDataSource
    public synchronized void registerListener(U9N u9n) {
        C24750yX.A0G(u9n, 0);
        this.A00 = u9n;
    }

    @Override // com.facebook.cameracore.mediapipeline.services.platformalgorithmdata.interfaces.PlatformAlgorithmDataSource
    public synchronized void updateFrame(long j, long j2, PlatformAlgorithmAlwaysOnDataSource platformAlgorithmAlwaysOnDataSource) {
        U9N u9n = this.A00;
        if (u9n != null) {
            u9n.onFrameUpdate(j, j2, platformAlgorithmAlwaysOnDataSource);
        }
    }
}
