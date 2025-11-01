package com.facebook.photos.base.tagging;

import android.graphics.PointF;
import android.graphics.RectF;
import android.os.Parcel;
import android.os.Parcelable;
import java.util.List;
import p000X.AbstractC44815L6u;
import p000X.C24750yX;
import p000X.C44888LAh;

/* loaded from: classes9.dex */
public final class TagPoint implements TagTarget {
    public static final Parcelable.Creator CREATOR = C44888LAh.A00(58);
    public PointF A00;
    public RectF A01;
    public List A02;

    @Override // com.facebook.photos.base.tagging.TagTarget
    public RectF AcR() {
        return this.A01;
    }

    @Override // com.facebook.photos.base.tagging.TagTarget
    public PointF AeH() {
        return this.A00;
    }

    @Override // com.facebook.photos.base.tagging.TagTarget
    public PointF BHr() {
        return this.A00;
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        C24750yX.A0G(parcel, 0);
        AbstractC44815L6u.A0u(this.A01, parcel);
        PointF pointF = this.A00;
        parcel.writeFloat(pointF.x);
        parcel.writeFloat(pointF.y);
        if (this.A02 == null) {
            parcel.writeInt(1);
        } else {
            parcel.writeInt(0);
            parcel.writeList(this.A02);
        }
    }
}
