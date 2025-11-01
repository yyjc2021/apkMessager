package com.facebook.cameracore.mediapipeline.services.platformalgorithmdata.interfaces;

import com.facebook.onecamera.components.arcore.alwayson.recording.interfaces.PlatformAlgorithmAlwaysOnDataSource;
import p000X.U9N;

/* loaded from: classes11.dex */
public interface PlatformAlgorithmDataSource {
    void closeSession();

    void registerListener(U9N u9n);

    void updateFrame(long j, long j2, PlatformAlgorithmAlwaysOnDataSource platformAlgorithmAlwaysOnDataSource);
}
