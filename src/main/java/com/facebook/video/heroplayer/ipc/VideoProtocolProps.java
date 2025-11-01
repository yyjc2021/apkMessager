package com.facebook.video.heroplayer.ipc;

import android.os.Parcel;
import android.os.Parcelable;
import p000X.AnonymousClass001;
import p000X.C51248OoS;
import redex.C$StoreFenceHelper;

/* loaded from: classes10.dex */
public final class VideoProtocolProps implements Parcelable {
    public static final Parcelable.Creator CREATOR = C51248OoS.A00(97);
    public String A00 = "";
    public boolean A01 = false;
    public boolean A02 = false;

    public VideoProtocolProps() {
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public String toString() {
        StringBuilder sbA0k = AnonymousClass001.A0k();
        sbA0k.append("subscriptionUrl: '");
        sbA0k.append(this.A00);
        sbA0k.append("', broadcasterForcedPlayback: ");
        sbA0k.append(this.A01);
        sbA0k.append(", isVideoEligible: ");
        sbA0k.append(this.A02);
        return sbA0k.toString();
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        parcel.writeString(this.A00);
        parcel.writeInt(this.A01 ? 1 : 0);
        parcel.writeInt(this.A02 ? 1 : 0);
    }
}
