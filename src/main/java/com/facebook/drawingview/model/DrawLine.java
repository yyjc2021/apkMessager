package com.facebook.drawingview.model;

import android.os.Parcel;
import android.os.Parcelable;
import android.view.View;
import java.io.Serializable;
import p000X.C51270Op4;

/* loaded from: classes8.dex */
public class DrawLine extends DrawPoint implements Serializable {
    public static final Parcelable.Creator CREATOR = new C51270Op4(70);
    public float mPreviousX;
    public float mPreviousY;

    public void A01(View view) {
        float f = this.mPreviousX;
        float f2 = this.f3521mX;
        float fMin = Math.min(f, f2);
        float f3 = this.mStrokeWidth;
        float f4 = this.mPreviousY;
        float f5 = this.f3522mY;
        view.invalidate((int) (fMin - f3), (int) (Math.min(f4, f5) - f3), (int) (Math.max(f, f2) + f3), (int) (Math.max(f4, f5) + f3));
    }

    @Override // com.facebook.drawingview.model.DrawPoint, android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        super.writeToParcel(parcel, i);
        parcel.writeFloat(this.mPreviousX);
        parcel.writeFloat(this.mPreviousY);
    }
}
