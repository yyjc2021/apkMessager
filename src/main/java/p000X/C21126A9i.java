package p000X;

import com.facebook.cameracore.mediapipeline.dataproviders.facetracker.interfaces.FaceTrackerDataProviderConfiguration$FaceTrackerErrorHandler;
import java.io.IOException;

/* renamed from: X.A9i, reason: case insensitive filesystem */
/* loaded from: classes5.dex */
public final class C21126A9i implements FaceTrackerDataProviderConfiguration$FaceTrackerErrorHandler {
    public final /* synthetic */ C8F2 A00;
    public final /* synthetic */ C209529xi A01;

    public C21126A9i(C8F2 c8f2, C209529xi c209529xi) {
        this.A00 = c8f2;
        this.A01 = c209529xi;
    }

    @Override // com.facebook.cameracore.mediapipeline.dataproviders.facetracker.interfaces.FaceTrackerDataProviderConfiguration$FaceTrackerErrorHandler
    public void handleLoadError(String str) {
        this.A00.A03.A01(new IOException(str), this.A01.A0d);
    }
}
