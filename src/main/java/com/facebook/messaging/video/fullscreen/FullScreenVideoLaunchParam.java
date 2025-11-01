package com.facebook.messaging.video.fullscreen;

import android.os.Parcel;
import android.os.Parcelable;
import com.facebook.common.callercontext.CallerContext;
import com.facebook.video.engine.api.VideoPlayerParams;
import p000X.C24750yX;
import p000X.GUZ;

/* loaded from: classes7.dex */
public final class FullScreenVideoLaunchParam implements Parcelable {
    public static final Parcelable.Creator CREATOR = GUZ.A01(91);
    public double A00;
    public double A01;
    public double A02;
    public int A03;
    public CallerContext A04;
    public VideoPlayerParams A05;

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        C24750yX.A0G(parcel, 0);
        parcel.writeParcelable(this.A05, i);
        parcel.writeDouble(this.A02);
        parcel.writeDouble(this.A01);
        parcel.writeDouble(this.A00);
        parcel.writeInt(this.A03);
        parcel.writeParcelable(this.A04, i);
    }
}
