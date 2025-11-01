package com.facebook.videolite.transcoder.base;

import android.os.Parcel;
import android.os.Parcelable;
import java.util.Arrays;
import p000X.AbstractC10760Rg;
import p000X.AbstractC54086QoK;
import p000X.AnonymousClass001;
import p000X.C24750yX;
import p000X.C36455HTq;
import redex.C$StoreFenceHelper;

/* loaded from: classes10.dex */
public final class SphericalMetadata implements Parcelable {
    public static final Parcelable.Creator CREATOR = new C36455HTq(7);
    public String A00;
    public String A01;

    public SphericalMetadata(String str, String str2) {
        AbstractC54086QoK.A09(AnonymousClass001.A1S(str), "projectionType is null");
        this.A00 = String.valueOf(str);
        AbstractC54086QoK.A09(str2 != null, "stereoMode is null");
        this.A01 = String.valueOf(str2);
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public boolean equals(Object obj) {
        String str;
        SphericalMetadata sphericalMetadata;
        String str2;
        String str3;
        String str4;
        return this == obj || ((obj instanceof SphericalMetadata) && (((str = this.A00) == (str2 = (sphericalMetadata = (SphericalMetadata) obj).A00) || (str != null && str.equals(str2))) && ((str3 = this.A01) == (str4 = sphericalMetadata.A01) || (str3 != null && str3.equals(str4)))));
    }

    public int hashCode() {
        return Arrays.hashCode(new String[]{this.A00, this.A01});
    }

    public String toString() {
        return AbstractC10760Rg.A0y("SphericalMetadata{projectionType=", this.A00, ", stereoMode=", this.A01, '}');
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        C24750yX.A0G(parcel, 0);
        parcel.writeString(this.A00);
        parcel.writeString(this.A01);
    }
}
