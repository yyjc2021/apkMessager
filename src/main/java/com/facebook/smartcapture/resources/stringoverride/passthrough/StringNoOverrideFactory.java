package com.facebook.smartcapture.resources.stringoverride.passthrough;

import android.os.Parcel;
import android.os.Parcelable;
import com.facebook.smartcapture.resources.stringoverride.StringOverrideFactory;
import p000X.AbstractC22360AkL;
import p000X.C44839L7x;
import p000X.InterfaceC44338Kuz;
import p000X.O08;

/* loaded from: classes9.dex */
public final class StringNoOverrideFactory implements Parcelable, StringOverrideFactory {
    public static final Parcelable.Creator CREATOR = C44839L7x.A0H(91);

    @Override // com.facebook.smartcapture.resources.stringoverride.StringOverrideFactory
    public InterfaceC44338Kuz AJ0() {
        return new O08();
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        AbstractC22360AkL.A0y(parcel);
    }
}
