package com.facebook.avatar.autogen.flow;

import android.os.Parcel;
import android.os.Parcelable;
import com.facebook.smartcapture.facetracker.FaceTrackerModelsProvider;
import com.facebook.smartcapture.resources.DefaultResourcesProvider;
import p000X.AbstractC93764aE;
import p000X.C18P;
import p000X.C24750yX;
import p000X.C2N6;
import p000X.L85;

/* loaded from: classes9.dex */
public final class AESelfieCaptureConfig implements Parcelable {
    public static final Parcelable.Creator CREATOR = L85.A00(52);
    public FaceTrackerModelsProvider A00;
    public DefaultResourcesProvider A01;
    public Boolean A02;
    public Boolean A03;
    public Boolean A04;
    public String A05;

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof AESelfieCaptureConfig) {
                AESelfieCaptureConfig aESelfieCaptureConfig = (AESelfieCaptureConfig) obj;
                if (!C24750yX.areEqual(this.A02, aESelfieCaptureConfig.A02) || !C24750yX.areEqual(this.A00, aESelfieCaptureConfig.A00) || !C24750yX.areEqual(this.A03, aESelfieCaptureConfig.A03) || !C24750yX.areEqual(this.A01, aESelfieCaptureConfig.A01) || !C24750yX.areEqual(this.A04, aESelfieCaptureConfig.A04) || !C24750yX.areEqual(this.A05, aESelfieCaptureConfig.A05)) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        return C2N6.A04(this.A05, C2N6.A04(this.A04, C2N6.A04(this.A01, C2N6.A04(this.A03, C2N6.A04(this.A00, C2N6.A03(this.A02))))));
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        AbstractC93764aE.A0o(parcel, this.A02);
        C18P.A0w(parcel, this.A00, i);
        AbstractC93764aE.A0o(parcel, this.A03);
        C18P.A0w(parcel, this.A01, i);
        AbstractC93764aE.A0o(parcel, this.A04);
        String str = this.A05;
        if (str == null) {
            parcel.writeInt(0);
        } else {
            parcel.writeInt(1);
            parcel.writeString(str);
        }
    }
}
