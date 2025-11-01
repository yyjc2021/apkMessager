package com.facebook.cameracore.litecamera.mediapipeline.iglu.filter.model;

import android.os.Parcel;
import android.os.Parcelable;
import com.facebook.cameracore.litecamera.mediapipeline.iglu.filter.model.transition.ValueMapTransitionFilterModel;
import com.facebook.cameracore.litecamera.mediapipeline.iglu.transformmatrix.model.TransformMatrixParams;
import java.util.Arrays;
import java.util.concurrent.ConcurrentHashMap;
import p000X.AbstractC50865Og0;
import p000X.AbstractC56782gY;
import p000X.AbstractC93734aB;
import p000X.AbstractC93754aD;
import p000X.AnonymousClass002;
import p000X.C18N;
import p000X.C18Q;
import p000X.C24750yX;
import p000X.L85;
import redex.C$StoreFenceHelper;

/* loaded from: classes10.dex */
public class ValueMapFilterModel implements FilterModel {
    public static final Parcelable.Creator CREATOR = new L85(86);
    public boolean A00;
    public boolean A01;
    public final TypedParameterMap A02;
    public final TransformMatrixParams A03;
    public final String A04;
    public final float[] A05;
    public final float[] A06;

    public ValueMapFilterModel(TypedParameterMap typedParameterMap, TransformMatrixParams transformMatrixParams, String str, float[] fArr, float[] fArr2, boolean z, boolean z2) {
        C18Q.A0W(str, fArr, fArr2);
        AbstractC93754aD.A1M(transformMatrixParams, typedParameterMap);
        this.A04 = str;
        this.A06 = fArr;
        this.A05 = fArr2;
        this.A01 = z;
        this.A03 = transformMatrixParams;
        this.A02 = typedParameterMap;
        this.A00 = z2;
    }

    public TypedParameterMap A00() {
        return this instanceof ValueMapTransitionFilterModel ? ((ValueMapTransitionFilterModel) this).A01 : this.A02;
    }

    public ValueMapFilterModel A01() {
        String filterName = getFilterName();
        float[] textureTransform = getTextureTransform();
        float[] fArrCopyOf = Arrays.copyOf(textureTransform, textureTransform.length);
        C24750yX.A0C(fArrCopyOf);
        float[] contentTransform = getContentTransform();
        float[] fArrCopyOf2 = Arrays.copyOf(contentTransform, contentTransform.length);
        C24750yX.A0C(fArrCopyOf2);
        boolean zIsEnabled = isEnabled();
        TransformMatrixParams transformMatrixParams = getTransformMatrixParams();
        C24750yX.A0G(transformMatrixParams, 1);
        TransformMatrixParams transformMatrixParams2 = new TransformMatrixParams(transformMatrixParams.A0D, transformMatrixParams.A0C, 1.0f, 0.0f, 0.0f, 0.0f, 0.0f, 1.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0, 0, transformMatrixParams.A0H, false, false, false, false, false);
        transformMatrixParams2.A07 = transformMatrixParams.A07;
        transformMatrixParams2.A06 = transformMatrixParams.A06;
        transformMatrixParams2.A08 = transformMatrixParams.A08;
        AbstractC50865Og0.A1O(transformMatrixParams2, transformMatrixParams, transformMatrixParams.A09);
        transformMatrixParams2.A0E = transformMatrixParams.A0E;
        transformMatrixParams2.A0I = transformMatrixParams.A0I;
        transformMatrixParams2.A0J = transformMatrixParams.A0J;
        transformMatrixParams2.A0B = transformMatrixParams.A0B;
        transformMatrixParams2.A0A = transformMatrixParams.A0A;
        TypedParameterMap typedParameterMapA00 = A00();
        ConcurrentHashMap concurrentHashMap = new ConcurrentHashMap(typedParameterMapA00.A04);
        ConcurrentHashMap concurrentHashMap2 = new ConcurrentHashMap(typedParameterMapA00.A03);
        ConcurrentHashMap concurrentHashMap3 = new ConcurrentHashMap(typedParameterMapA00.A06);
        ConcurrentHashMap concurrentHashMap4 = new ConcurrentHashMap(typedParameterMapA00.A00);
        ConcurrentHashMap concurrentHashMap5 = new ConcurrentHashMap(typedParameterMapA00.A08);
        ConcurrentHashMap concurrentHashMap6 = new ConcurrentHashMap(typedParameterMapA00.A09);
        ConcurrentHashMap concurrentHashMap7 = new ConcurrentHashMap(typedParameterMapA00.A01);
        ConcurrentHashMap concurrentHashMap8 = new ConcurrentHashMap(typedParameterMapA00.A05);
        ConcurrentHashMap concurrentHashMap9 = new ConcurrentHashMap(typedParameterMapA00.A02);
        ConcurrentHashMap concurrentHashMap10 = new ConcurrentHashMap(typedParameterMapA00.A07);
        TypedParameterMap typedParameterMap = new TypedParameterMap();
        typedParameterMap.A04 = concurrentHashMap;
        typedParameterMap.A03 = concurrentHashMap2;
        typedParameterMap.A06 = concurrentHashMap3;
        typedParameterMap.A00 = concurrentHashMap4;
        typedParameterMap.A08 = concurrentHashMap5;
        typedParameterMap.A09 = concurrentHashMap6;
        typedParameterMap.A01 = concurrentHashMap7;
        typedParameterMap.A05 = concurrentHashMap8;
        typedParameterMap.A02 = concurrentHashMap9;
        typedParameterMap.A07 = concurrentHashMap10;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        return new ValueMapFilterModel(typedParameterMap, transformMatrixParams2, filterName, fArrCopyOf, fArrCopyOf2, zIsEnabled, this.A00);
    }

    public final void A02(FilterModel filterModel, String str) {
        A00().A02.put(str, filterModel);
    }

    public final void A03(String str, Boolean bool) {
        ConcurrentHashMap concurrentHashMap = A00().A00;
        if (bool == null) {
            concurrentHashMap.remove(str);
        } else {
            concurrentHashMap.put(str, bool);
        }
    }

    public final void A04(String str, Float f) {
        C24750yX.A0G(str, 0);
        ConcurrentHashMap concurrentHashMap = A00().A04;
        if (f == null) {
            concurrentHashMap.remove(str);
        } else {
            concurrentHashMap.put(str, f);
        }
    }

    public final void A05(String str, Integer num) {
        ConcurrentHashMap concurrentHashMap = A00().A06;
        if (num == null) {
            concurrentHashMap.remove(str);
        } else {
            concurrentHashMap.put(str, num);
        }
    }

    public final void A06(String str, String str2) {
        ConcurrentHashMap concurrentHashMap = A00().A05;
        if (str2 == null) {
            concurrentHashMap.remove(str);
        } else {
            concurrentHashMap.put(str, str2);
        }
    }

    public final void A07(String str, float[] fArr) {
        TypedParameterMap typedParameterMapA00 = A00();
        if (fArr == null) {
            typedParameterMapA00.A03.remove(str);
            return;
        }
        ConcurrentHashMap concurrentHashMap = typedParameterMapA00.A03;
        float[] fArrCopyOf = Arrays.copyOf(fArr, fArr.length);
        C24750yX.A0C(fArrCopyOf);
        concurrentHashMap.put(str, fArrCopyOf);
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public boolean equals(Object obj) {
        if (this != obj) {
            if (C24750yX.areEqual(getClass(), AbstractC93754aD.A0i(obj))) {
                C24750yX.A0K(obj, "null cannot be cast to non-null type com.facebook.cameracore.litecamera.mediapipeline.iglu.filter.model.ValueMapFilterModel");
                ValueMapFilterModel valueMapFilterModel = (ValueMapFilterModel) obj;
                if (!C24750yX.areEqual(getFilterName(), valueMapFilterModel.getFilterName()) || !Arrays.equals(getTextureTransform(), valueMapFilterModel.getTextureTransform()) || !Arrays.equals(getContentTransform(), valueMapFilterModel.getContentTransform()) || isEnabled() != valueMapFilterModel.isEnabled() || !C24750yX.areEqual(getTransformMatrixParams(), valueMapFilterModel.getTransformMatrixParams()) || !C24750yX.areEqual(A00(), valueMapFilterModel.A00())) {
                }
            }
            return false;
        }
        return true;
    }

    @Override // com.facebook.cameracore.litecamera.mediapipeline.iglu.filter.model.FilterModel
    public float[] getContentTransform() {
        return this instanceof ValueMapTransitionFilterModel ? ((ValueMapTransitionFilterModel) this).A04 : this.A05;
    }

    @Override // com.facebook.cameracore.litecamera.mediapipeline.iglu.filter.model.FilterModel
    public String getFilterName() {
        return this instanceof ValueMapTransitionFilterModel ? ((ValueMapTransitionFilterModel) this).A03 : this.A04;
    }

    @Override // com.facebook.cameracore.litecamera.mediapipeline.iglu.filter.model.FilterModel
    public float[] getTextureTransform() {
        return this instanceof ValueMapTransitionFilterModel ? ((ValueMapTransitionFilterModel) this).A05 : this.A06;
    }

    @Override // com.facebook.cameracore.litecamera.mediapipeline.iglu.filter.model.FilterModel
    public TransformMatrixParams getTransformMatrixParams() {
        return this instanceof ValueMapTransitionFilterModel ? ((ValueMapTransitionFilterModel) this).A02 : this.A03;
    }

    @Override // com.facebook.cameracore.litecamera.mediapipeline.iglu.filter.model.FilterModel
    public boolean hasInputDescriptor() {
        return A00().A05.get("default") != null;
    }

    @Override // com.facebook.cameracore.litecamera.mediapipeline.iglu.filter.model.FilterModel
    public /* synthetic */ boolean hasOutputDescriptor() {
        return false;
    }

    public int hashCode() {
        return C18N.A07(A00(), AnonymousClass002.A03(getTransformMatrixParams(), AbstractC56782gY.A01((((AbstractC93734aB.A03(getFilterName()) + Arrays.hashCode(getTextureTransform())) * 31) + Arrays.hashCode(getContentTransform())) * 31, isEnabled())));
    }

    @Override // com.facebook.cameracore.litecamera.mediapipeline.iglu.filter.model.FilterModel
    public boolean isEnabled() {
        return this instanceof ValueMapTransitionFilterModel ? ((ValueMapTransitionFilterModel) this).A00 : this.A01;
    }

    @Override // com.facebook.cameracore.litecamera.mediapipeline.iglu.filter.model.FilterModel
    public boolean isOverlay() {
        return this.A00;
    }

    @Override // com.facebook.cameracore.litecamera.mediapipeline.iglu.filter.model.FilterModel
    public void setEnabled(boolean z) {
        if (this instanceof ValueMapTransitionFilterModel) {
            ((ValueMapTransitionFilterModel) this).A00 = z;
        } else {
            this.A01 = z;
        }
    }

    @Override // com.facebook.cameracore.litecamera.mediapipeline.iglu.filter.model.FilterModel
    public void setOverlay(boolean z) {
        this.A00 = z;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        if (this instanceof ValueMapTransitionFilterModel) {
            ValueMapTransitionFilterModel valueMapTransitionFilterModel = (ValueMapTransitionFilterModel) this;
            C24750yX.A0G(parcel, 0);
            parcel.writeString(valueMapTransitionFilterModel.A03);
            parcel.writeFloatArray(valueMapTransitionFilterModel.A05);
            parcel.writeFloatArray(valueMapTransitionFilterModel.A04);
            parcel.writeInt(valueMapTransitionFilterModel.A00 ? 1 : 0);
            parcel.writeParcelable(valueMapTransitionFilterModel.A02, i);
            parcel.writeParcelable(valueMapTransitionFilterModel.A01, i);
            return;
        }
        C24750yX.A0G(parcel, 0);
        parcel.writeString(this.A04);
        parcel.writeFloatArray(this.A06);
        parcel.writeFloatArray(this.A05);
        parcel.writeInt(this.A01 ? 1 : 0);
        parcel.writeParcelable(this.A03, i);
        this.A02.writeToParcel(parcel, i);
        parcel.writeInt(this.A00 ? 1 : 0);
    }
}
