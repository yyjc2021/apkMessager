package com.facebook.rtc.interfaces;

import android.os.Parcel;
import android.os.Parcelable;
import p000X.C24750yX;
import p000X.C2N6;
import p000X.C44839L7x;

/* loaded from: classes5.dex */
public final class CallSurfaceLoggingParams implements Parcelable {
    public static final Parcelable.Creator CREATOR = new C44839L7x(44);
    public final String A00;
    public final String A01;
    public final String A02;

    public CallSurfaceLoggingParams(Parcel parcel) {
        getClass().getClassLoader();
        this.A00 = parcel.readString();
        this.A01 = parcel.readString();
        this.A02 = parcel.readInt() == 0 ? null : parcel.readString();
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof CallSurfaceLoggingParams) {
                CallSurfaceLoggingParams callSurfaceLoggingParams = (CallSurfaceLoggingParams) obj;
                if (!C24750yX.areEqual(this.A00, callSurfaceLoggingParams.A00) || !C24750yX.areEqual(this.A01, callSurfaceLoggingParams.A01) || !C24750yX.areEqual(this.A02, callSurfaceLoggingParams.A02)) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        return C2N6.A04(this.A02, C2N6.A04(this.A01, C2N6.A03(this.A00)));
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        parcel.writeString(this.A00);
        parcel.writeString(this.A01);
        String str = this.A02;
        if (str == null) {
            parcel.writeInt(0);
        } else {
            parcel.writeInt(1);
            parcel.writeString(str);
        }
    }

    public CallSurfaceLoggingParams(String str, String str2) {
        this.A00 = "Thread";
        C2N6.A07(str, "callTrigger");
        this.A01 = str;
        this.A02 = str2;
    }
}
