package com.facebook.messaging.montage.forked.viewer.overlays.slider.model;

import android.os.Parcel;
import android.os.Parcelable;
import com.facebook.messaging.montage.forked.viewer.model.ViewerInfo;
import p000X.C24750yX;
import p000X.C2N6;
import p000X.EDQ;

/* loaded from: classes7.dex */
public final class FbSliderVoteModel implements Parcelable {
    public static final Parcelable.Creator CREATOR = EDQ.A00(74);
    public float A00;
    public ViewerInfo A01;

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof FbSliderVoteModel) {
                FbSliderVoteModel fbSliderVoteModel = (FbSliderVoteModel) obj;
                if (this.A00 != fbSliderVoteModel.A00 || !C24750yX.areEqual(this.A01, fbSliderVoteModel.A01)) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        return C2N6.A04(this.A01, Float.floatToIntBits(this.A00) + 31);
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        parcel.writeFloat(this.A00);
        ViewerInfo viewerInfo = this.A01;
        if (viewerInfo == null) {
            parcel.writeInt(0);
        } else {
            parcel.writeInt(1);
            viewerInfo.writeToParcel(parcel, i);
        }
    }
}
