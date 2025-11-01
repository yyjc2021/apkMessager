package p000X;

import com.facebook.cameracore.litecamera.mediapipeline.iglu.filter.model.ValueMapFilterModel;
import com.facebook.cameracore.litecamera.mediapipeline.iglu.transformmatrix.model.TransformMatrixParams;

/* renamed from: X.JBp */
/* loaded from: classes8.dex */
public abstract class AbstractC40372JBp {
    public static C54044Qmv A00(PfR pfR, C53763Qaa c53763Qaa) {
        ValueMapFilterModel valueMapFilterModelA01 = AbstractC41810Jo3.A01("normal");
        Float fValueOf = Float.valueOf(0.5f);
        valueMapFilterModelA01.A04("strength", fValueOf);
        ValueMapFilterModel valueMapFilterModelA012 = AbstractC41810Jo3.A01("normal");
        valueMapFilterModelA012.A04("strength", fValueOf);
        ValueMapFilterModel valueMapFilterModelA013 = QSg.A01(new TransformMatrixParams(C0RG.A0N, C0RG.A0C, 1.0f, 0.0f, 0.0f, 0.0f, 0.0f, 1.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0, 0, false, false, false, false, false, false), AbstractC50862Ofx.A00(122), null, null, 110, false);
        valueMapFilterModelA013.A04("split", Float.valueOf(0.0f));
        valueMapFilterModelA013.A02(valueMapFilterModelA01, "left_filter");
        valueMapFilterModelA013.A02(valueMapFilterModelA012, "right_filter");
        c53763Qaa.A03(pfR, new P6Q(valueMapFilterModelA013), "swipe_filter_id");
        return new C54044Qmv(c53763Qaa);
    }
}
