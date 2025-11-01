package com.facebook.photos.base.tagging;

import android.graphics.PointF;
import android.graphics.RectF;
import android.os.Parcel;
import android.os.Parcelable;
import p000X.C24750yX;
import p000X.C44888LAh;

/* loaded from: classes9.dex */
public final class FaceBoxStub implements TagTarget {
    public static final Parcelable.Creator CREATOR = C44888LAh.A00(56);
    public PointF A00;
    public PointF A01;
    public RectF A02;

    @Override // com.facebook.photos.base.tagging.TagTarget
    public RectF AcR() {
        return this.A02;
    }

    @Override // com.facebook.photos.base.tagging.TagTarget
    public PointF AeH() {
        return this.A00;
    }

    @Override // com.facebook.photos.base.tagging.TagTarget
    public PointF BHr() {
        return this.A01;
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        C24750yX.A0G(parcel, 0);
        parcel.writeParcelable(this.A02, i);
        PointF pointF = this.A01;
        parcel.writeFloat(pointF.x);
        parcel.writeFloat(pointF.y);
        PointF pointF2 = this.A00;
        parcel.writeFloat(pointF2.x);
        parcel.writeFloat(pointF2.y);
    }
}
