package com.facebook.rtc.interfaces;

import android.os.Parcel;
import android.os.Parcelable;
import p000X.C2N6;
import p000X.C44839L7x;

/* loaded from: classes5.dex */
public final class WebrtcUiHandlerListenerParams implements Parcelable {
    public static final Parcelable.Creator CREATOR = new C44839L7x(49);
    public final boolean A00;

    public WebrtcUiHandlerListenerParams() {
        this.A00 = true;
    }

    public WebrtcUiHandlerListenerParams(Parcel parcel) {
        getClass().getClassLoader();
        this.A00 = parcel.readInt() == 1;
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public boolean equals(Object obj) {
        return this == obj || ((obj instanceof WebrtcUiHandlerListenerParams) && this.A00 == ((WebrtcUiHandlerListenerParams) obj).A00);
    }

    public int hashCode() {
        return C2N6.A05(this.A00);
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        parcel.writeInt(this.A00 ? 1 : 0);
    }
}
