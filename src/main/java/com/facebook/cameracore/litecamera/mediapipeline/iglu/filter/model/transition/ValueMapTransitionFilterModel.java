package com.facebook.cameracore.litecamera.mediapipeline.iglu.filter.model.transition;

import android.os.Parcelable;
import com.facebook.cameracore.litecamera.mediapipeline.iglu.filter.model.TransitionFilter;
import com.facebook.cameracore.litecamera.mediapipeline.iglu.filter.model.TypedParameterMap;
import com.facebook.cameracore.litecamera.mediapipeline.iglu.filter.model.ValueMapFilterModel;
import com.facebook.cameracore.litecamera.mediapipeline.iglu.transformmatrix.model.TransformMatrixParams;
import p000X.AbstractC22355AkG;
import p000X.AbstractC50863Ofy;
import p000X.AnonymousClass001;
import p000X.L85;

/* loaded from: classes10.dex */
public final class ValueMapTransitionFilterModel extends ValueMapFilterModel implements TransitionFilter {
    public static final Parcelable.Creator CREATOR = new L85(91);
    public boolean A00;
    public final TypedParameterMap A01;
    public final TransformMatrixParams A02;
    public final String A03;
    public final float[] A04;
    public final float[] A05;

    public ValueMapTransitionFilterModel(TypedParameterMap typedParameterMap, TransformMatrixParams transformMatrixParams, String str, float[] fArr, float[] fArr2, boolean z) {
        super(typedParameterMap, transformMatrixParams, str, fArr, fArr2, z, false);
        this.A03 = str;
        this.A05 = fArr;
        this.A04 = fArr2;
        this.A00 = z;
        this.A02 = transformMatrixParams;
        this.A01 = typedParameterMap;
        A04("transition_progress", AbstractC22355AkG.A0o());
    }

    @Override // com.facebook.cameracore.litecamera.mediapipeline.iglu.filter.model.TransitionFilter
    public float BKt() {
        Number numberA0j = AbstractC50863Ofy.A0j("transition_progress", this.A01.A04);
        if (numberA0j != null) {
            return numberA0j.floatValue();
        }
        throw AnonymousClass001.A0O();
    }

    @Override // com.facebook.cameracore.litecamera.mediapipeline.iglu.filter.model.TransitionFilter
    public void D5n(float f) {
        AbstractC50863Ofy.A1L(this, "transition_progress", f);
    }
}
