package p000X;

import com.facebook.cameracore.litecamera.mediapipeline.iglu.filter.model.TypedParameterMap;
import com.facebook.cameracore.litecamera.mediapipeline.iglu.filter.model.ValueMapFilterModel;
import com.facebook.cameracore.litecamera.mediapipeline.iglu.transformmatrix.model.TransformMatrixParams;

/* loaded from: classes10.dex */
public abstract class QSg {
    public static /* synthetic */ ValueMapFilterModel A01(TransformMatrixParams transformMatrixParams, String str, float[] fArr, float[] fArr2, int i, boolean z) {
        TransformMatrixParams transformMatrixParams2 = transformMatrixParams;
        boolean z2 = z;
        float[] fArrA00 = fArr2;
        float[] fArrA002 = fArr;
        if ((i & 2) != 0) {
            fArrA002 = QV6.A00();
        }
        if ((i & 4) != 0) {
            fArrA00 = QV6.A00();
        }
        if ((i & 8) != 0) {
            z2 = true;
        }
        if ((i & 16) != 0) {
            Integer num = C0RG.A00;
            transformMatrixParams2 = new TransformMatrixParams(num, num, 1.0f, 0.0f, 0.0f, 0.0f, 0.0f, 1.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0, 0, false, false, false, false, false, false);
        }
        TypedParameterMap typedParameterMapA0Q = AbstractC50865Og0.A0Q();
        AbstractC165637oT.A1P(fArrA002, fArrA00, transformMatrixParams2);
        return new ValueMapFilterModel(typedParameterMapA0Q, transformMatrixParams2, str, fArrA002, fArrA00, z2, false);
    }
}
