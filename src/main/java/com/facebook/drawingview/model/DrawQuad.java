package com.facebook.drawingview.model;

import android.os.Parcel;
import android.os.Parcelable;
import java.io.Serializable;
import p000X.C51270Op4;

/* loaded from: classes8.dex */
public final class DrawQuad extends DrawLine implements Serializable {
    public static final Parcelable.Creator CREATOR = new C51270Op4(72);
    public float mControlX;
    public float mControlY;

    @Override // com.facebook.drawingview.model.DrawLine, com.facebook.drawingview.model.DrawPoint, android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        super.writeToParcel(parcel, i);
        parcel.writeFloat(this.mControlX);
        parcel.writeFloat(this.mControlY);
    }
}
