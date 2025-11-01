package p000X;

import com.facebook.cameracore.ardelivery.model.ModelPathsHolder;
import java.util.HashMap;

/* renamed from: X.9hx, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes5.dex */
public abstract class AbstractC201829hx {
    public static HashMap A00(ModelPathsHolder modelPathsHolder) {
        HashMap mapA0w = AnonymousClass001.A0w();
        mapA0w.put("face_tracker_model.bin", modelPathsHolder.getModelPath(C9ZA.A0A));
        mapA0w.put("face_detector_model.bin", modelPathsHolder.getModelPath(C9ZA.A0E));
        mapA0w.put("features_model.bin", modelPathsHolder.getModelPath(C9ZA.A0C));
        mapA0w.put("pdm_multires.bin", modelPathsHolder.getModelPath(C9ZA.A0G));
        return mapA0w;
    }
}
