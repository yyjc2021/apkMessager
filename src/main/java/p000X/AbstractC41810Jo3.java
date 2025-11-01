package p000X;

import com.facebook.cameracore.litecamera.mediapipeline.iglu.filter.model.ValueMapFilterModel;
import com.facebook.cameracore.litecamera.mediapipeline.iglu.transformmatrix.model.TransformMatrixParams;

/* renamed from: X.Jo3 */
/* loaded from: classes8.dex */
public abstract class AbstractC41810Jo3 {
    public static final ValueMapFilterModel A00(int i, int i2) {
        float[] fArrA00 = AbstractC40373JBq.A00(i);
        float[] fArrA002 = AbstractC40373JBq.A00(i2);
        Integer num = C0RG.A0N;
        Integer num2 = C0RG.A00;
        AbstractC165637oT.A1O(num, num2);
        ValueMapFilterModel valueMapFilterModelA01 = QSg.A01(new TransformMatrixParams(num, num2, 1.0f, 0.0f, 0.0f, 0.0f, 0.0f, 1.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0, 0, false, false, false, false, false, false), "gradient_transform", null, null, 110, false);
        valueMapFilterModelA01.A07("u_topColor", fArrA00);
        valueMapFilterModelA01.A07("u_bottomColor", fArrA002);
        valueMapFilterModelA01.A03("u_isGainmapEnabled", false);
        valueMapFilterModelA01.A03("u_isInputSamplingDisabled", true);
        Float fValueOf = Float.valueOf(0.0f);
        valueMapFilterModelA01.A04("u_inputWidth", fValueOf);
        valueMapFilterModelA01.A04("u_inputHeight", fValueOf);
        valueMapFilterModelA01.A04("u_cornerRadius", fValueOf);
        valueMapFilterModelA01.A03("is_blend_enabled", false);
        return valueMapFilterModelA01;
    }

    public static final ValueMapFilterModel A01(String str) {
        C24750yX.A0G(str, 0);
        Integer num = C0RG.A0N;
        ValueMapFilterModel valueMapFilterModelA01 = QSg.A01(new TransformMatrixParams(num, num, 1.0f, 0.0f, 0.0f, 0.0f, 0.0f, 1.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0, 0, false, false, false, false, false, false), str, null, null, 110, false);
        valueMapFilterModelA01.A04("strength", Float.valueOf(1.0f));
        valueMapFilterModelA01.A03("is_blend_enabled", AnonymousClass001.A0K());
        return valueMapFilterModelA01;
    }

    public static final ValueMapFilterModel A02(boolean z) {
        ValueMapFilterModel valueMapFilterModelA01 = QSg.A01(new TransformMatrixParams(z ? C0RG.A0N : C0RG.A0C, C0RG.A0C, 1.0f, 0.0f, 0.0f, 0.0f, 0.0f, 1.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0, 0, false, false, false, false, false, false), "normal", null, null, 110, false);
        valueMapFilterModelA01.A03("is_blend_enabled", true);
        valueMapFilterModelA01.A04("strength", Float.valueOf(1.0f));
        return valueMapFilterModelA01;
    }
}
