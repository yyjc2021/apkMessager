package com.facebook.cameracore.litecamera.mediapipeline.iglu.filter.model.detection;

import android.os.Parcelable;
import com.facebook.cameracore.litecamera.mediapipeline.iglu.filter.holder.FilterWeakPtr;
import com.facebook.cameracore.litecamera.mediapipeline.iglu.filter.model.FilterModel;
import com.facebook.cameracore.litecamera.mediapipeline.iglu.transformmatrix.model.TransformMatrixParams;
import java.nio.FloatBuffer;
import kotlin.jvm.internal.DefaultConstructorMarker;
import p000X.AbstractC165637oT;
import p000X.AbstractC50865Og0;
import p000X.C0RG;
import p000X.C24750yX;
import p000X.QSf;
import p000X.QV6;

/* loaded from: classes10.dex */
public abstract class DetectionFilterModel implements Parcelable, FilterModel {
    public final float[] contentTransform;
    public boolean isEnabled;
    public boolean isOverlay;
    public final float[] textureTransform;
    public final TransformMatrixParams transformMatrixParams;

    public /* synthetic */ DetectionFilterModel(float[] fArr, float[] fArr2, boolean z, TransformMatrixParams transformMatrixParams, boolean z2, int i, DefaultConstructorMarker defaultConstructorMarker) {
        boolean z3 = z2;
        TransformMatrixParams transformMatrixParams2 = transformMatrixParams;
        boolean z4 = z;
        float[] fArrA00 = fArr2;
        float[] fArrA002 = (i & 1) != 0 ? QV6.A00() : fArr;
        fArrA00 = (i & 2) != 0 ? QV6.A00() : fArrA00;
        z4 = (i & 4) != 0 ? true : z4;
        if ((i & 8) != 0) {
            Integer num = C0RG.A00;
            transformMatrixParams2 = new TransformMatrixParams(num, num, 1.0f, 0.0f, 0.0f, 0.0f, 0.0f, 1.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0, 0, false, false, false, false, false, false);
        }
        this(fArrA002, fArrA00, z4, transformMatrixParams2, (i & 16) != 0 ? false : z3);
    }

    public /* synthetic */ void copyContentTransform(float[] fArr) {
        QSf.A00(this, fArr);
    }

    public /* synthetic */ void copyTextureTransform(float[] fArr) {
        QSf.A01(this, fArr);
    }

    public /* synthetic */ void copyTransformMatrixParams(TransformMatrixParams transformMatrixParams) {
        C24750yX.A0G(transformMatrixParams, 1);
        TransformMatrixParams transformMatrixParams2 = this.transformMatrixParams;
        synchronized (transformMatrixParams2) {
            float f = transformMatrixParams.A07;
            boolean z = transformMatrixParams.A0E;
            transformMatrixParams2.A07 = f / (z ? transformMatrixParams.A03 : 1.0f);
            transformMatrixParams2.A06 = transformMatrixParams.A06 - (z ? transformMatrixParams.A02 : 0.0f);
            transformMatrixParams2.A08 = transformMatrixParams.A08 - (z ? transformMatrixParams.A04 : 0.0f);
            AbstractC50865Og0.A1O(transformMatrixParams2, transformMatrixParams, transformMatrixParams.A09 - (z ? transformMatrixParams.A05 : 0.0f));
            transformMatrixParams2.A0E = z;
            transformMatrixParams2.A0I = transformMatrixParams.A0I;
            transformMatrixParams2.A0J = transformMatrixParams.A0J;
            transformMatrixParams2.A0B = transformMatrixParams.A0B;
            transformMatrixParams2.A0A = transformMatrixParams.A0A;
            transformMatrixParams2.A0D = transformMatrixParams.A0D;
            transformMatrixParams2.A0C = transformMatrixParams.A0C;
        }
    }

    @Override // com.facebook.cameracore.litecamera.mediapipeline.iglu.filter.model.FilterModel
    public float[] getContentTransform() {
        return this.contentTransform;
    }

    @Override // com.facebook.cameracore.litecamera.mediapipeline.iglu.filter.model.FilterModel
    public float[] getTextureTransform() {
        return this.textureTransform;
    }

    public /* synthetic */ FloatBuffer getTextureTransformBuffer() {
        FloatBuffer floatBufferWrap = FloatBuffer.wrap(this.textureTransform);
        C24750yX.A0C(floatBufferWrap);
        return floatBufferWrap;
    }

    @Override // com.facebook.cameracore.litecamera.mediapipeline.iglu.filter.model.FilterModel
    public TransformMatrixParams getTransformMatrixParams() {
        return this.transformMatrixParams;
    }

    @Override // com.facebook.cameracore.litecamera.mediapipeline.iglu.filter.model.FilterModel
    public /* synthetic */ boolean hasInputDescriptor() {
        return false;
    }

    @Override // com.facebook.cameracore.litecamera.mediapipeline.iglu.filter.model.FilterModel
    public boolean hasOutputDescriptor() {
        return true;
    }

    @Override // com.facebook.cameracore.litecamera.mediapipeline.iglu.filter.model.FilterModel
    public boolean isEnabled() {
        return this.isEnabled;
    }

    @Override // com.facebook.cameracore.litecamera.mediapipeline.iglu.filter.model.FilterModel
    public boolean isOverlay() {
        return this.isOverlay;
    }

    @Override // com.facebook.cameracore.litecamera.mediapipeline.iglu.filter.model.FilterModel
    public void setEnabled(boolean z) {
        this.isEnabled = z;
    }

    @Override // com.facebook.cameracore.litecamera.mediapipeline.iglu.filter.model.FilterModel
    public void setOverlay(boolean z) {
        this.isOverlay = z;
    }

    public abstract void updateFrameCount(FilterWeakPtr filterWeakPtr);

    public DetectionFilterModel(float[] fArr, float[] fArr2, boolean z, TransformMatrixParams transformMatrixParams, boolean z2) {
        AbstractC165637oT.A1P(fArr, fArr2, transformMatrixParams);
        this.textureTransform = fArr;
        this.contentTransform = fArr2;
        this.isEnabled = z;
        this.transformMatrixParams = transformMatrixParams;
        this.isOverlay = z2;
    }
}
