package com.facebook.cameracore.litecamera.mediapipeline.iglu.filter.model.basic;

import android.os.Parcel;
import android.os.Parcelable;
import android.util.SparseArray;
import com.facebook.cameracore.litecamera.mediapipeline.iglu.filter.model.FilterModel;
import com.facebook.cameracore.litecamera.mediapipeline.iglu.transformmatrix.model.TransformMatrixParams;
import p000X.AbstractC22362AkN;
import p000X.AbstractC36435HSq;
import p000X.C0RG;
import p000X.C24750yX;
import p000X.L85;
import p000X.QV6;

/* loaded from: classes10.dex */
public final class FilterChain implements FilterModel {
    public static final Parcelable.Creator CREATOR = new L85(89);
    public boolean A00;
    public boolean A01;
    public boolean A02;
    public boolean A03;
    public final SparseArray A04;
    public final SparseArray A05;
    public final TransformMatrixParams A06;
    public final String A07;
    public final boolean A08;
    public final float[] A09;
    public final float[] A0A;

    public FilterChain(SparseArray sparseArray, SparseArray sparseArray2, TransformMatrixParams transformMatrixParams, String str, float[] fArr, float[] fArr2, boolean z, boolean z2, boolean z3, boolean z4, boolean z5) {
        C24750yX.A0G(str, 5);
        AbstractC22362AkN.A1U(fArr, fArr2, transformMatrixParams);
        this.A04 = sparseArray;
        this.A05 = sparseArray2;
        this.A02 = z;
        this.A03 = z2;
        this.A07 = str;
        this.A00 = z3;
        this.A0A = fArr;
        this.A09 = fArr2;
        this.A06 = transformMatrixParams;
        this.A01 = z4;
        this.A08 = z5;
    }

    public final void A00(FilterModel filterModel, int i) {
        SparseArray sparseArray = this.A04;
        if (filterModel != null) {
            sparseArray.put(i, filterModel);
        } else {
            sparseArray.remove(i);
            this.A05.remove(i);
        }
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    public boolean equals(Object obj) {
        if (this != obj) {
            if (C24750yX.areEqual(getClass(), obj != null ? obj.getClass() : null)) {
                C24750yX.A0K(obj, "null cannot be cast to non-null type com.facebook.cameracore.litecamera.mediapipeline.iglu.filter.model.basic.FilterChain");
                FilterChain filterChain = (FilterChain) obj;
                SparseArray sparseArray = this.A04;
                int size = sparseArray.size();
                SparseArray sparseArray2 = filterChain.A04;
                if (size == sparseArray2.size() && C24750yX.areEqual(this.A05, filterChain.A05) && C24750yX.areEqual(this.A07, filterChain.A07) && this.A00 == filterChain.A00 && this.A02 == filterChain.A02 && this.A03 == filterChain.A03) {
                    int size2 = sparseArray.size();
                    for (int i = 0; i < size2; i++) {
                        int iKeyAt = sparseArray.keyAt(i);
                        String filterName = ((FilterModel) sparseArray.valueAt(i)).getFilterName();
                        FilterModel filterModel = (FilterModel) sparseArray2.get(iKeyAt);
                        if (C24750yX.areEqual(filterName, filterModel != null ? filterModel.getFilterName() : null)) {
                        }
                    }
                }
            }
            return false;
        }
        return true;
    }

    @Override // com.facebook.cameracore.litecamera.mediapipeline.iglu.filter.model.FilterModel
    public float[] getContentTransform() {
        return this.A09;
    }

    @Override // com.facebook.cameracore.litecamera.mediapipeline.iglu.filter.model.FilterModel
    public String getFilterName() {
        return this.A07;
    }

    @Override // com.facebook.cameracore.litecamera.mediapipeline.iglu.filter.model.FilterModel
    public float[] getTextureTransform() {
        return this.A0A;
    }

    @Override // com.facebook.cameracore.litecamera.mediapipeline.iglu.filter.model.FilterModel
    public TransformMatrixParams getTransformMatrixParams() {
        return this.A06;
    }

    @Override // com.facebook.cameracore.litecamera.mediapipeline.iglu.filter.model.FilterModel
    public /* synthetic */ boolean hasInputDescriptor() {
        return false;
    }

    @Override // com.facebook.cameracore.litecamera.mediapipeline.iglu.filter.model.FilterModel
    public /* synthetic */ boolean hasOutputDescriptor() {
        return false;
    }

    @Override // com.facebook.cameracore.litecamera.mediapipeline.iglu.filter.model.FilterModel
    public boolean isEnabled() {
        return this.A00;
    }

    @Override // com.facebook.cameracore.litecamera.mediapipeline.iglu.filter.model.FilterModel
    public boolean isOverlay() {
        return this.A01;
    }

    @Override // com.facebook.cameracore.litecamera.mediapipeline.iglu.filter.model.FilterModel
    public void setEnabled(boolean z) {
        this.A00 = z;
    }

    @Override // com.facebook.cameracore.litecamera.mediapipeline.iglu.filter.model.FilterModel
    public void setOverlay(boolean z) {
        this.A01 = z;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        C24750yX.A0G(parcel, 0);
        SparseArray sparseArray = this.A04;
        int size = sparseArray.size();
        parcel.writeInt(size);
        for (int i2 = 0; i2 != size; i2++) {
            parcel.writeInt(sparseArray.keyAt(i2));
            parcel.writeParcelable((Parcelable) sparseArray.valueAt(i2), i);
        }
        SparseArray sparseArray2 = this.A05;
        int size2 = sparseArray2.size();
        parcel.writeInt(size2);
        for (int i3 = 0; i3 != size2; i3++) {
            parcel.writeInt(sparseArray2.keyAt(i3));
            parcel.writeParcelable((Parcelable) sparseArray2.valueAt(i3), i);
        }
        parcel.writeInt(this.A02 ? 1 : 0);
        parcel.writeInt(this.A03 ? 1 : 0);
        parcel.writeString(this.A07);
        parcel.writeInt(this.A00 ? 1 : 0);
        parcel.writeFloatArray(this.A0A);
        parcel.writeFloatArray(this.A09);
        parcel.writeParcelable(this.A06, i);
        parcel.writeInt(this.A01 ? 1 : 0);
        parcel.writeInt(this.A08 ? 1 : 0);
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public FilterChain() {
        SparseArray sparseArrayA0f = AbstractC36435HSq.A0f();
        SparseArray sparseArrayA0f2 = AbstractC36435HSq.A0f();
        float[] fArrA00 = QV6.A00();
        float[] fArrA002 = QV6.A00();
        Integer num = C0RG.A00;
        this(sparseArrayA0f, sparseArrayA0f2, new TransformMatrixParams(num, num, 1.0f, 0.0f, 0.0f, 0.0f, 0.0f, 1.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0, 0, false, false, false, false, false, false), "filter_chain", fArrA00, fArrA002, true, true, true, false, false);
    }
}
