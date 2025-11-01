package com.facebook.messaging.business.mdotme.model;

import android.os.Parcel;
import android.os.Parcelable;
import dalvik.annotation.optimization.NeverInline;
import java.util.Arrays;
import p000X.C186178pZ;
import p000X.C24750yX;
import p000X.G39;

/* loaded from: classes4.dex */
public final class PlatformRefParams implements Parcelable {
    public static final Parcelable.Creator CREATOR = new C186178pZ(18);
    public String A00;
    public String A01;
    public String A02;
    public String A03;

    public PlatformRefParams(G39 g39) {
        this.A00 = g39.A00;
        this.A01 = g39.A01;
        this.A02 = g39.A02;
        this.A03 = g39.A03;
    }

    public PlatformRefParams(String str, String str2) {
        this.A00 = str;
        this.A01 = str2;
        this.A02 = null;
        this.A03 = null;
    }

    @NeverInline
    public final boolean A00() {
        String str = this.A00;
        return !(str == null || str.length() == 0) || "branded_camera".equals(this.A01);
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj != null && C24750yX.A0T(this, obj)) {
                PlatformRefParams platformRefParams = (PlatformRefParams) obj;
                if (!C24750yX.areEqual(this.A00, platformRefParams.A00) || !C24750yX.areEqual(this.A01, platformRefParams.A01) || !C24750yX.areEqual(this.A02, platformRefParams.A02) || !C24750yX.areEqual(this.A03, platformRefParams.A03)) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        return Arrays.hashCode(new Object[]{this.A00, this.A01, this.A02, this.A03});
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        C24750yX.A0G(parcel, 0);
        parcel.writeString(this.A00);
        parcel.writeString(this.A01);
        parcel.writeString(this.A02);
        parcel.writeString(this.A03);
    }
}
