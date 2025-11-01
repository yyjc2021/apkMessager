package p000X;

import com.facebook.cameracore.litecamera.mediapipeline.iglu.filter.model.FilterModel;
import com.facebook.cameracore.litecamera.mediapipeline.iglu.filter.model.basic.FilterGroup;
import com.facebook.cameracore.litecamera.mediapipeline.iglu.transformmatrix.model.TransformMatrixParams;
import com.facebook.videolite.transcoder.base.composition.MediaEffect;

/* renamed from: X.R5o, reason: case insensitive filesystem */
/* loaded from: classes10.dex */
public final class C54432R5o implements InterfaceC55909RsB {
    @Override // p000X.InterfaceC55909RsB
    public void A5k(C53912QiU c53912QiU, MediaEffect mediaEffect, String str, String str2) {
        FilterModel filterModel;
        boolean zA0V = C24750yX.A0V(c53912QiU, mediaEffect);
        C24750yX.A0G(str2, 3);
        R71 r71A04 = c53912QiU.A04(str2);
        if (r71A04 == null || !(mediaEffect instanceof P6O)) {
            return;
        }
        InterfaceC56156Rwv interfaceC56156Rwv = ((P6O) mediaEffect).A01;
        if (interfaceC56156Rwv instanceof P32) {
            InterfaceC55982Rti interfaceC55982Rti = ((P32) interfaceC56156Rwv).A02;
            FilterModel filterModelAor = interfaceC55982Rti != null ? interfaceC55982Rti.Aor() : null;
            if (!(filterModelAor instanceof FilterGroup) || (filterModel = (FilterModel) ((FilterGroup) filterModelAor).A00.get(17)) == null) {
                return;
            }
            TransformMatrixParams transformMatrixParams = filterModel.getTransformMatrixParams();
            float f = transformMatrixParams.A07;
            boolean z = transformMatrixParams.A0E;
            r71A04.A01(f / (z ? transformMatrixParams.A03 : 1.0f), transformMatrixParams.A06 - (z ? transformMatrixParams.A02 : 0.0f), transformMatrixParams.A08 - (z ? transformMatrixParams.A04 : 0.0f), transformMatrixParams.A09 - (z ? transformMatrixParams.A05 : 0.0f), zA0V ? 1 : 0, transformMatrixParams.A0F, transformMatrixParams.A0G);
        }
    }

    @Override // p000X.InterfaceC55909RsB
    public void CoV(C53912QiU c53912QiU, MediaEffect mediaEffect, String str, String str2) {
    }

    @Override // p000X.InterfaceC55909RsB
    public boolean DHz(C53912QiU c53912QiU) {
        return false;
    }

    @Override // p000X.InterfaceC55909RsB
    public boolean isEffectSupported(MediaEffect mediaEffect) {
        C24750yX.A0G(mediaEffect, 0);
        return (mediaEffect instanceof P6O) && ((P6O) mediaEffect).A00 == EnumC52202Pfk.A05;
    }
}
