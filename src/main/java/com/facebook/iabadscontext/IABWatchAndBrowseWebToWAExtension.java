package com.facebook.iabadscontext;

import android.os.Parcel;
import android.os.Parcelable;
import p000X.C0JW;
import p000X.C24750yX;
import p000X.C54144QqG;

/* loaded from: classes10.dex */
public final class IABWatchAndBrowseWebToWAExtension extends C0JW implements Parcelable {
    public static final Parcelable.Creator CREATOR = C54144QqG.A02(17);
    public MessagingExtensionType A00;

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    public boolean equals(Object obj) {
        return this == obj || ((obj instanceof IABWatchAndBrowseWebToWAExtension) && this.A00 == ((IABWatchAndBrowseWebToWAExtension) obj).A00);
    }

    public int hashCode() {
        return this.A00.hashCode();
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        C24750yX.A0G(parcel, 0);
        this.A00.writeToParcel(parcel, i);
    }
}
