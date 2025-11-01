package com.facebook.messaging.montage.composer.model;

import android.os.Parcel;
import android.os.Parcelable;
import p000X.C0JW;
import p000X.C24750yX;
import p000X.EDQ;
import redex.C$StoreFenceHelper;

/* loaded from: classes4.dex */
public final class CameraPreviewConfig extends C0JW implements Parcelable {
    public static final Parcelable.Creator CREATOR = new EDQ(63);
    public Float A00 = null;

    public CameraPreviewConfig() {
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    public boolean equals(Object obj) {
        return this == obj || ((obj instanceof CameraPreviewConfig) && C24750yX.areEqual(this.A00, ((CameraPreviewConfig) obj).A00));
    }

    public int hashCode() {
        Float f = this.A00;
        if (f == null) {
            return 0;
        }
        return f.hashCode();
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        C24750yX.A0G(parcel, 0);
        Float f = this.A00;
        if (f == null) {
            parcel.writeInt(0);
        } else {
            parcel.writeInt(1);
            parcel.writeFloat(f.floatValue());
        }
    }
}
